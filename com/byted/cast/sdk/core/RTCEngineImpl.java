package com.byted.cast.sdk.core;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.opengl.GLSurfaceView;
import android.text.TextUtils;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.api.CodecType;
import com.byted.cast.common.api.IAudioDataListener;
import com.byted.cast.common.api.ISinkDataListener;
import com.byted.cast.common.api.ISurfaceListener;
import com.byted.cast.engine.VoipEngine;
import com.byted.cast.mediacommon.IMediaRecorder;
import com.byted.cast.mediacommon.IMediaRecorderCallback;
import com.byted.cast.mediacommon.MediaSetting;
import com.byted.cast.mediacommon.render.IAudioFrameListener;
import com.byted.cast.mediacommon.render.ILatencyListener;
import com.byted.cast.mediacommon.render.IMediaRender;
import com.byted.cast.mediacommon.render.IVideoFrameListener;
import com.byted.cast.mediacommon.render.MediaRenderState;
import com.byted.cast.mediacommon.render.parameters.CodecId;
import com.byted.cast.mediacommon.render.parameters.MediaParameter;
import com.byted.cast.mediacommon.render.parameters.MediaRenderErrorCode;
import com.byted.cast.mediacommon.render.parameters.VideoParameter;
import com.byted.cast.mediacommon.utils.Logger;
import com.byted.cast.sdk.IRTCEngineEventListener;
import com.byted.cast.sdk.RTCAudioProfile;
import com.byted.cast.sdk.RTCEngine;
import com.byted.cast.sdk.RTCMediaKind;
import com.byted.cast.sdk.RTCScreenProfile;
import com.byted.cast.sdk.RTCSetting;
import com.byted.cast.sdk.RTCStatistics;
import com.byted.cast.sdk.RTCVideoProfile;
import com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback;
import com.byted.cast.sdk.core.rtc.IRemoteMirrorConnector;
import com.byted.cast.sdk.render.audio.AudioActivePlayer;
import com.byted.cast.sdk.render.audio.AudioPassivePlayer;
import com.byted.cast.sdk.render.audio.IAudioListener;
import com.byted.cast.sdk.render.video.NAL;
import com.byted.cast.sdk.render.video.SPS;
import com.byted.cast.sdk.render.video.VideoPlayer;
import com.byted.cast.sdk.render.video.golomb;
import com.byted.cast.sdk.utils.HexDump;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class RTCEngineImpl extends RTCEngine implements VoipEngine.OnVoipEngineListener, AudioActivePlayer.IAudioFrameReader, IAudioListener {
    public int jamLevel;
    public AudioActivePlayer mAudioActivePlayer;
    public IAudioDataListener mAudioDataListener;
    public Map<String, AudioPassivePlayer> mAudioPassivePlayers;
    public boolean mAutoPlayAudio;
    public Boolean mCallbackDataToUser;
    public Boolean mCallbackPcmToUser;
    public ContextManager.CastContext mCastContext;
    public final Object mCastStateLock;
    public Context mContext;
    public RtpAudioPacket mCurAudioData;
    public boolean mDupAudio;
    public int mDupAudioSeq;
    public Boolean mEnableAudioPlaying;
    public Boolean mEnablePlaying;
    public golomb mGolomb;
    public Map<String, Boolean> mIsCastingMap;
    public Map<String, Boolean> mIsFirstFrameMap;
    public boolean mIsMediaRender;
    public int mJitterMode;
    public CastLogger mLogger;
    public IMediaRecorder mMediaRecorder;
    public Map<String, IMediaRender> mMediaRenders;
    public MediaSetting mMediaSetting;
    public CastMonitor mMonitor;
    public RtpAudioPacket mPreAudioData;
    public RtpAudioPacket mPrePreAudioData;
    public Surface mPreviewSurface;
    public RTCEventNotifier mRTCEventNotifier;
    public final IRemoteMirrorCallback mRemoteMirrorCallback;
    public IRemoteMirrorConnector mRemoteMirrorConnector;
    public boolean mRemoteMirrorJoined;
    public boolean mRoleSource;
    public RTCSetting mSetting;
    public ISinkDataListener mSinkDataListener;
    public Map<String, VideoInfo> mSinkVideoInfos;
    public Map<String, Surface> mSurfaces;
    public int mTopBitrate;
    public int mTopFps;
    public int mTopHeight;
    public int mTopWidth;
    public byte[] mVideoCodecInfo;
    public Map<String, VideoPlayer> mVideoPlayers;
    public VoipEngine mVoipEngine;
    public IMediaRecorderCallback recorderCallback;
    public ExecutorService singleExecutor;
    public ISurfaceListener surfaceListener;

    private void registerServices(Context context) {
    }

    private void unregisterServices() {
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onVideoFrame(String str, RTCMediaKind rTCMediaKind, int i, int i2, int i3, boolean z) {
    }

    private void createMediaRecorderCallback() {
        this.mLogger.i("RTCEngineImpl", "createMediaRecorderCallback");
        this.recorderCallback = new IMediaRecorderCallback() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.1
            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onAudioEncoder(String str, int i, int i2, int i3, int i4) {
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onPaused() {
                RTCEngineImpl.this.mRTCEventNotifier.onPaused();
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onResumed() {
                RTCEngineImpl.this.mRTCEventNotifier.onResumed();
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onStopped() {
                RTCEngineImpl.this.mRTCEventNotifier.onStopped();
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onAudioRecordFailed(int i) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioRecordFailed: code=");
                sb.append(i);
                castLogger.e("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl.this.mRTCEventNotifier.onError(14004004, "onAudioRecordFailed");
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onFocusChanged(int i) throws JSONException {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFocusChanged: state=");
                sb.append(i);
                castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("cmd", "audioFocus");
                    jSONObject.put("state", i);
                    RTCEngineImpl.this.sendMetaData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onVideoRecordError(int i, String str) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoRecordError: code=");
                sb.append(i);
                sb.append(" message=");
                sb.append(str);
                castLogger.e("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl.this.mRTCEventNotifier.onError(i, str);
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onVideoFrameStatistic(double d, long j, long j2) throws JSONException {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoFrameStatistic: frequent=");
                sb.append(d);
                sb.append(" biterate=");
                sb.append(j);
                sb.append(" encode_time=");
                sb.append(j2);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                JSONObject jSONObject = new JSONObject();
                int i = (int) d;
                int i2 = (int) j;
                int i3 = (int) j2;
                try {
                    jSONObject.put("cmd", "streamInfo");
                    jSONObject.put("fps", i);
                    jSONObject.put("bitrate", i2);
                    jSONObject.put("enctime", i3);
                    RTCEngineImpl.this.sendMetaData(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onAudioFrameAvailable(byte[] bArr, int i, MediaSetting.ACODEC_ID acodec_id, long j) {
                RTCEngineImpl.this.mLogger.d("RTCEngineImpl", "onAudioFrameAvailable: size=" + i + " format=" + acodec_id + " timestampUs=" + j);
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mDupAudio) {
                    rTCEngineImpl.mPrePreAudioData = rTCEngineImpl.mPreAudioData;
                    rTCEngineImpl.mPreAudioData = rTCEngineImpl.mCurAudioData;
                    int i2 = rTCEngineImpl.mDupAudioSeq + 1;
                    rTCEngineImpl.mDupAudioSeq = i2;
                    rTCEngineImpl.mCurAudioData = rTCEngineImpl.new RtpAudioPacket(bArr, i2, i);
                    RTCEngineImpl rTCEngineImpl2 = RTCEngineImpl.this;
                    if (rTCEngineImpl2.mPrePreAudioData != null) {
                        rTCEngineImpl2.mLogger.d("RTCEngineImpl", "onAudioFrameAvailable: doInputAudioFrame, mPrePreAudioData:" + RTCEngineImpl.this.mPrePreAudioData.mSize + ", timestampUs:" + RTCEngineImpl.this.mPrePreAudioData.mRtpTimeStamp);
                        RTCEngineImpl rTCEngineImpl3 = RTCEngineImpl.this;
                        RtpAudioPacket rtpAudioPacket = rTCEngineImpl3.mPrePreAudioData;
                        rTCEngineImpl3.doInputAudioFrame(rtpAudioPacket.mData, rtpAudioPacket.mSize, acodec_id, rtpAudioPacket.mRtpTimeStamp);
                    }
                    RTCEngineImpl rTCEngineImpl4 = RTCEngineImpl.this;
                    if (rTCEngineImpl4.mPreAudioData != null) {
                        rTCEngineImpl4.mLogger.d("RTCEngineImpl", "onAudioFrameAvailable: doInputAudioFrame, mPreAudioData:" + RTCEngineImpl.this.mPreAudioData.mSize + ", timestampUs:" + RTCEngineImpl.this.mPreAudioData.mRtpTimeStamp);
                        RTCEngineImpl rTCEngineImpl5 = RTCEngineImpl.this;
                        RtpAudioPacket rtpAudioPacket2 = rTCEngineImpl5.mPreAudioData;
                        rTCEngineImpl5.doInputAudioFrame(rtpAudioPacket2.mData, rtpAudioPacket2.mSize, acodec_id, rtpAudioPacket2.mRtpTimeStamp);
                    }
                    RTCEngineImpl rTCEngineImpl6 = RTCEngineImpl.this;
                    if (rTCEngineImpl6.mCurAudioData != null) {
                        rTCEngineImpl6.mLogger.d("RTCEngineImpl", "onAudioFrameAvailable: doInputAudioFrame, mCurAudioData:" + RTCEngineImpl.this.mCurAudioData.mSize + ", timestampUs:" + RTCEngineImpl.this.mCurAudioData.mRtpTimeStamp);
                        RTCEngineImpl rTCEngineImpl7 = RTCEngineImpl.this;
                        RtpAudioPacket rtpAudioPacket3 = rTCEngineImpl7.mCurAudioData;
                        rTCEngineImpl7.doInputAudioFrame(rtpAudioPacket3.mData, rtpAudioPacket3.mSize, acodec_id, rtpAudioPacket3.mRtpTimeStamp);
                        return;
                    }
                    return;
                }
                rTCEngineImpl.doInputAudioFrame(bArr, i, acodec_id, j);
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onAudioPcm(byte[] bArr, int i, int i2, int i3, int i4, long j) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onAudioPcm: size=");
                sb.append(bArr.length);
                sb.append(" sampleRate=");
                sb.append(i);
                sb.append(" channel=");
                sb.append(i2);
                sb.append(" bitwidth=");
                sb.append(i3);
                sb.append(" bitrates=");
                sb.append(i4);
                sb.append(" timestampUs=");
                sb.append(j);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mRemoteMirrorJoined) {
                    rTCEngineImpl.inputAudioViaRTC(bArr, i, i2, i3, i4, j);
                }
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onVideoEncoder(String str, int i, int i2, int i3, int i4, boolean z, int i5) {
                RTCEngineImpl.this.mRTCEventNotifier.onVideoEncoder(str, i, i2, i3, i4, z, i5);
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onVideoFrameCodec(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoFrameCodec: size=");
                sb.append(i);
                sb.append(" w=");
                sb.append(i2);
                sb.append(" h=");
                sb.append(i3);
                sb.append(" timestamp=");
                sb.append(j);
                sb.append(" rotation=");
                sb.append(i4);
                sb.append(" dump=");
                sb.append(HexDump.toHexString(bArr, 0, bArr.length));
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl.this.mVideoCodecInfo = Arrays.copyOf(bArr, i);
            }

            @Override // com.byted.cast.mediacommon.IMediaRecorderCallback
            public void onVideoFrameAvailable(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4, int i5) {
                byte[] bArr2;
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onVideoFrameAvailable: size=");
                sb.append(i);
                sb.append(" w=");
                sb.append(i2);
                sb.append(" h=");
                sb.append(i3);
                sb.append(" timestamp=");
                sb.append(j);
                sb.append(" rotation=");
                sb.append(i4);
                sb.append(" idr=");
                sb.append(i5);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mRemoteMirrorJoined) {
                    rTCEngineImpl.inputVideoViaRTC(bArr, i, i2, i3, videoFormat, j, i4, i5);
                    return;
                }
                if (i5 == 1 && (bArr2 = rTCEngineImpl.mVideoCodecInfo) != null) {
                    rTCEngineImpl.doInputScreenFrame(bArr2, bArr2.length, i2, i3, videoFormat, j, i4, i5);
                }
                RTCEngineImpl.this.doInputScreenFrame(bArr, i, i2, i3, videoFormat, j, i4, i5);
            }
        };
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void castRequest() {
        this.mLogger.i("RTCEngineImpl", "castRequest");
        if (this.mRemoteMirrorJoined) {
            this.mRTCEventNotifier.onCastSuccess();
            return;
        }
        synchronized (this.mCastStateLock) {
            this.mVoipEngine.castRequest();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public RTCStatistics getStatistics() {
        RTCStatistics rTCStatisticsFromJson = RTCStatistics.fromJson(this.mVoipEngine.getStatistics());
        if (rTCStatisticsFromJson == null) {
            return new RTCStatistics();
        }
        return rTCStatisticsFromJson;
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCancelSuccess() {
        this.mLogger.i("RTCEngineImpl", "onCancelSuccess: Source +");
        this.mRTCEventNotifier.onCancelSuccess();
        this.mLogger.i("RTCEngineImpl", "onCancelSuccess: Source -");
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCastSuccess() {
        this.mLogger.i("RTCEngineImpl", "onCastSuccess: Source+");
        this.mDupAudioSeq = 0;
        this.mCurAudioData = null;
        this.mPreAudioData = null;
        this.mPrePreAudioData = null;
        this.mRTCEventNotifier.onCastSuccess();
        this.mLogger.i("RTCEngineImpl", "onCastSuccess: Source-");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void prepareVideoEncoder() {
        this.mLogger.i("RTCEngineImpl", "prepareVideoEncoder");
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.prepareVideoEncoder();
        }
    }

    /* renamed from: com.byted.cast.sdk.core.RTCEngineImpl$6, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass6 {
        public static final /* synthetic */ int[] $SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID;

        static {
            int[] iArr = new int[RTCSetting.VCODEC_ID.values().length];
            $SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID = iArr;
            try {
                iArr[RTCSetting.VCODEC_ID.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID[RTCSetting.VCODEC_ID.H264.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID[RTCSetting.VCODEC_ID.H265.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID[RTCSetting.VCODEC_ID.LOSSLESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getDynamicFps() {
        /*
            r2 = this;
            int r1 = r2.mTopFps
            int r0 = r2.jamLevel
            switch(r0) {
                case 1: goto L8;
                case 2: goto L8;
                case 3: goto L8;
                case 4: goto Ld;
                case 5: goto Ld;
                case 6: goto Ld;
                case 7: goto L12;
                case 8: goto L12;
                case 9: goto L12;
                case 10: goto L12;
                default: goto L7;
            }
        L7:
            return r1
        L8:
            r0 = 30
            if (r1 < r0) goto L7
            return r0
        Ld:
            r0 = 25
            if (r1 < r0) goto L7
            return r0
        L12:
            r0 = 20
            if (r1 < r0) goto L7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.core.RTCEngineImpl.getDynamicFps():int");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void startScreenRecord() {
        this.mLogger.i("RTCEngineImpl", "startScreenRecord");
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.addMediaRecorderCallback(this.recorderCallback);
            if (this.mMediaSetting.getVideoProfile().getSourceType() == MediaSetting.VIDEO_SOURCE_TYPE.SCREEN) {
                this.mMediaRecorder.requestMediaRecord();
            }
            this.mMediaRecorder.start();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void stopScreenRecord() {
        this.mLogger.i("RTCEngineImpl", "stopScreenRecord");
        synchronized (this.mCastStateLock) {
            if (this.mMediaRecorder != null) {
                IMediaRecorder.CC.removeLoggerCallback(this.mLogger);
                IMediaRecorder.CC.removeMonitorCallback(this.mMonitor);
                this.mMediaRecorder.removeMediaRecorderCallback(this.recorderCallback);
                this.mMediaRecorder.stop();
            }
        }
    }

    private boolean createConnector() {
        try {
            IRemoteMirrorConnector iRemoteMirrorConnector = (IRemoteMirrorConnector) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.rtc.ByteRtcConnector").newInstance();
            this.mRemoteMirrorConnector = iRemoteMirrorConnector;
            iRemoteMirrorConnector.setRTCCallback(this.mRemoteMirrorCallback);
            this.mRemoteMirrorConnector.init(this.mContext, this.mSetting.getScreenProfile().getWidth(), this.mSetting.getScreenProfile().getHeight(), this.mSetting.getScreenProfile().getFps(), this.mSetting.getScreenProfile().getMaxBitrate());
            return true;
        } catch (Exception e) {
            CastLogger castLogger = this.mLogger;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("can't find class ByteRTC:");
            sb.append(e);
            castLogger.w("RTCEngineImpl", StringBuilderCache.release(sb));
            this.mRemoteMirrorConnector = null;
            return false;
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void castCancel() {
        this.mLogger.i("RTCEngineImpl", "castCancel+");
        synchronized (this.mCastStateLock) {
            if (this.mMediaRecorder != null) {
                IMediaRecorder.CC.removeLoggerCallback(this.mLogger);
                IMediaRecorder.CC.removeMonitorCallback(this.mMonitor);
                this.mMediaRecorder.removeMediaRecorderCallback(this.recorderCallback);
                this.mMediaRecorder.stop();
                this.mDupAudioSeq = 0;
                this.mCurAudioData = null;
                this.mPreAudioData = null;
                this.mPrePreAudioData = null;
            }
            if (this.mRemoteMirrorJoined) {
                this.mRTCEventNotifier.onCancelSuccess();
                disconnect();
            } else {
                this.mVoipEngine.castCancel();
            }
        }
        this.mLogger.i("RTCEngineImpl", "castCancel-");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void disconnect() {
        this.mLogger.i("RTCEngineImpl", "disconnect");
        if (this.mRemoteMirrorJoined) {
            this.mLogger.i("RTCEngineImpl", "disconnect RTC");
            IRemoteMirrorConnector iRemoteMirrorConnector = this.mRemoteMirrorConnector;
            if (iRemoteMirrorConnector != null) {
                iRemoteMirrorConnector.leaveRoom();
            }
            this.mRTCEventNotifier.onMonitorEvent("rtclink_source_leave_room", "");
            this.mRemoteMirrorJoined = false;
            this.mRTCEventNotifier.onDisconnect(RTCEngine.ExitReason.REASON_KICK_OUT, "rtc_active");
            return;
        }
        synchronized (this.mCastStateLock) {
            this.mLogger.i("RTCEngineImpl", "disconnect Bytelink");
            this.mVoipEngine.disconnect();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void destroy() {
        this.mLogger.i("RTCEngineImpl", "destroy +");
        synchronized (this.mCastStateLock) {
            unregisterServices();
            try {
                this.mVoipEngine.setOnVoipEngineListener(null);
                if (!this.mRemoteMirrorJoined && this.mMediaRecorder != null) {
                    IMediaRecorder.CC.removeLoggerCallback(this.mLogger);
                    IMediaRecorder.CC.removeMonitorCallback(this.mMonitor);
                    this.mMediaRecorder.removeMediaRecorderCallback(this.recorderCallback);
                    this.mMediaRecorder.stop();
                }
                AudioActivePlayer audioActivePlayer = this.mAudioActivePlayer;
                if (audioActivePlayer != null) {
                    audioActivePlayer.stop();
                } else {
                    for (String str : this.mAudioPassivePlayers.keySet()) {
                        if (!TextUtils.equals(str, "bytelink-remote-mirror")) {
                            this.mAudioPassivePlayers.get(str).stopPlay();
                            this.mAudioPassivePlayers.remove(str);
                        }
                    }
                }
                for (String str2 : this.mVideoPlayers.keySet()) {
                    if (!TextUtils.equals(str2, "bytelink-remote-mirror")) {
                        this.mVideoPlayers.get(str2).stopPlay();
                        this.mVideoPlayers.remove(str2);
                    }
                }
                this.mVoipEngine.destroy();
                this.mRTCEventNotifier.remove();
                this.mSetting = null;
                this.mContext = null;
            } catch (Exception e) {
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Failed destroy:");
                sb.append(e);
                castLogger.w("RTCEngineImpl", StringBuilderCache.release(sb));
            }
        }
        this.mLogger.i("RTCEngineImpl", "destroy -");
    }

    public class VideoInfo {
        public int height;
        public int width;

        public VideoInfo() {
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onConnectStateChanged(RTCEngine.ConnectState connectState) {
        this.mRTCEventNotifier.onConnectStateChanged(connectState);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioMaxDelayByMs(int i) {
        this.mVoipEngine.setAudioMaxDelayByMs(i);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void enableSetMaxFps(boolean z) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSetMaxFps: enabled=");
        sb.append(z);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.enableSetMaxFps(z);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onStat(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStat:");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onStat(str);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onStuckStat(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStuckStat:");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onStuckStat(str);
        }
    }

    @Override // com.byted.cast.sdk.render.audio.AudioActivePlayer.IAudioFrameReader
    public int readAudioFrame(byte[] bArr) {
        return this.mVoipEngine.readRemoteAudioFrame(bArr, bArr.length, this.mSetting.getAudioProfile().getPlaySampleRate());
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void removePreviewSurface(Surface surface) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePreviewSurface: surface=");
        sb.append(surface);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.removeSurface(surface);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setApplication(Application application) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setApplication: app=");
        sb.append(application);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioEnable(boolean z) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioEnable: enabled=");
        sb.append(z);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setAudioEnable(z);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioMixScale(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioMixScale: factor=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setAudioMixScale(i);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setCastToken(String str) {
        this.mLogger.i("RTCEngineImpl", "setCastToken+");
        synchronized (this.mCastStateLock) {
            this.mVoipEngine.setCastToken(str);
        }
        this.mLogger.i("RTCEngineImpl", "setCastToken-");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setFlashEnable(boolean z) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setFlashEnable: enabled=");
        sb.append(z);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setFlashEnable(z);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setJitterMode(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setJitterMode: mode=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mJitterMode = i;
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setMediaProjection(MediaProjection mediaProjection) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMediaProjection");
        sb.append(mediaProjection);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setMediaProjection(mediaProjection);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setPinCode(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPinCode: pin=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mVoipEngine.setPinCode(str);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setRecorderNeedResize(boolean z) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecorderNeedResize: enabled=");
        sb.append(z);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setResizeScreen(z);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVirtualDisplayFlag(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVirtualDisplayFlag: flag=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayFlag(i);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVirtualDisplayName(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVirtualDisplayName: displayName=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayName(str);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void switchCamera(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchCamera: cameraId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.switchCamera(str);
        }
    }

    private void removeSurface(String str) {
        Surface surface = this.mSurfaces.get(str);
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeSurface:");
        sb.append(str);
        sb.append(", surface:");
        sb.append(surface);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (surface != null) {
            this.mSurfaces.remove(str);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void changeSurfaceFillType(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeSurfaceFillType: type=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.changeSurfaceFillType(MediaSetting.FILL_TYPE.values()[i]);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public int getAudioSessionId(String str) {
        for (String str2 : this.mAudioPassivePlayers.keySet()) {
            if (TextUtils.equals(str, str2)) {
                AudioPassivePlayer audioPassivePlayer = this.mAudioPassivePlayers.get(str2);
                if (audioPassivePlayer != null) {
                    return audioPassivePlayer.getAudioSessionId();
                }
                return -1;
            }
        }
        return -1;
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCancelRequest(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCancelRequest: userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        Map<String, Boolean> map = this.mIsFirstFrameMap;
        Boolean bool = Boolean.FALSE;
        map.put(str, bool);
        this.mIsCastingMap.put(str, bool);
        this.mRTCEventNotifier.onCancelRequest(str);
        stopAudioPlayback(str);
        stopVideoPlayback(str);
        if (this.mIsMediaRender && this.mMediaRenders.get(str) != null) {
            this.mMediaRenders.remove(str);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCastPause(RTCMediaKind rTCMediaKind) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastPause: ");
        sb.append(rTCMediaKind.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.pause();
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCastResume(RTCMediaKind rTCMediaKind) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastResume: ");
        sb.append(rTCMediaKind.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.resume();
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onIdrRequest(RTCMediaKind rTCMediaKind) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onIdrRequest: ");
        sb.append(rTCMediaKind.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.requestIDR();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void requestIdrFromSource(String str) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestIdrFromSource: userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cmd", "requestIDR");
            sendMetaData(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioMix(Boolean bool) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioMix: enable=");
        sb.append(bool);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        MediaSetting mediaSetting = this.mMediaSetting;
        if (mediaSetting != null) {
            mediaSetting.getAudioProfile().setEnableAudioMix(bool.booleanValue());
        }
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.enableAudioMix(bool.booleanValue());
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setInputPreviewSurface(Surface surface) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInputPreviewSurface: surface=");
        sb.append(surface);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mPreviewSurface = surface;
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setPreviewSurface(surface);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setInputSurfaceListener(ISurfaceListener iSurfaceListener) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInputSurfaceListener:");
        sb.append(iSurfaceListener);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.surfaceListener = iSurfaceListener;
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setInputSurfaceListener(iSurfaceListener);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setSinkFeatures(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSinkFeatures: features=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if ((i & 1) != 0) {
            this.mLogger.i("RTCEngineImpl", "setSinkFeatures: enable FEATURE_AUDIO_DUP");
            this.mDupAudio = true;
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVideoCodecID(RTCSetting.VCODEC_ID vcodec_id) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoCodecID: vcodecId=");
        sb.append(vcodec_id);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mMediaRecorder != null) {
            MediaSetting.VCODEC_ID vcodec_id2 = MediaSetting.VCODEC_ID.H264;
            int i = AnonymousClass6.$SwitchMap$com$byted$cast$sdk$RTCSetting$VCODEC_ID[vcodec_id.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            vcodec_id2 = MediaSetting.VCODEC_ID.LOSSLESS;
                        }
                    } else {
                        vcodec_id2 = MediaSetting.VCODEC_ID.H265;
                    }
                }
            } else {
                vcodec_id2 = MediaSetting.VCODEC_ID.AUTO;
            }
            this.mMediaRecorder.setVideoCodecID(vcodec_id2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVideoSourceType(RTCSetting.VIDEO_SOURCE_TYPE video_source_type) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSourceType: videoSourceType=");
        sb.append(video_source_type);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (!this.mSetting.isExternalScreenSource()) {
            this.mSetting.setVideoSourceType(video_source_type);
        }
    }

    public void stopVideoPlayback(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopVideoPlayback userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mIsMediaRender) {
            IMediaRender iMediaRender = this.mMediaRenders.get(str);
            if (iMediaRender != null) {
                iMediaRender.stopVideoPlayer(0);
            }
        } else {
            VideoPlayer videoPlayer = this.mVideoPlayers.get(str);
            if (videoPlayer != null) {
                this.mVideoPlayers.remove(str);
                videoPlayer.stopPlay();
            }
        }
        removeSurface(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[PHI: r2
      0x0007: PHI (r2v5 int) = (r2v0 int), (r2v1 int), (r2v2 int), (r2v4 int) binds: [B:3:0x0004, B:12:0x003f, B:9:0x002c, B:6:0x0019] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int getDynamicBitrate(int r4) {
        /*
            r3 = this;
            int r2 = r3.mTopBitrate
            int r0 = r3.jamLevel
            switch(r0) {
                case 1: goto L8;
                case 2: goto L8;
                case 3: goto L8;
                case 4: goto L1c;
                case 5: goto L1c;
                case 6: goto L1c;
                case 7: goto L2f;
                case 8: goto L2f;
                case 9: goto L2f;
                case 10: goto L2f;
                default: goto L7;
            }
        L7:
            return r2
        L8:
            int r0 = 10 - r0
            int r2 = r2 * r0
            int r2 = r2 / 10
            int r1 = r3.mTopWidth
            int r0 = r3.mTopHeight
            int r1 = r1 * r0
            int r1 = r1 * r4
            int r0 = r1 * 20
            int r0 = r0 / 100
            int r0 = r0 / 1024
            if (r2 <= r0) goto L7
            return r0
        L1c:
            int r0 = r2 * 5
            int r2 = r0 / 10
            int r1 = r3.mTopWidth
            int r0 = r3.mTopHeight
            int r1 = r1 * r0
            int r1 = r1 * r4
            int r0 = r1 * 15
            int r0 = r0 / 100
            int r0 = r0 / 1024
            if (r2 <= r0) goto L7
            return r0
        L2f:
            int r0 = r2 * 5
            int r2 = r0 / 10
            int r1 = r3.mTopWidth
            int r0 = r3.mTopHeight
            int r1 = r1 * r0
            int r1 = r1 * r4
            int r0 = r1 * 8
            int r0 = r0 / 100
            int r0 = r0 / 1024
            if (r2 <= r0) goto L7
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.core.RTCEngineImpl.getDynamicBitrate(int):int");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void kickOutSource(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kickOutSource: userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        synchronized (this.mCastStateLock) {
            stopAudioPlayback(str);
            stopVideoPlayback(str);
            if (this.mIsMediaRender && this.mMediaRenders.get(str) != null) {
                this.mMediaRenders.remove(str);
            }
            if ("bytelink-remote-mirror".equals(str)) {
                IRemoteMirrorConnector iRemoteMirrorConnector = this.mRemoteMirrorConnector;
                if (iRemoteMirrorConnector != null) {
                    iRemoteMirrorConnector.leaveRoom();
                }
                this.mRTCEventNotifier.onMonitorEvent("rtclink_sink_leave_room", "");
                this.mRemoteMirrorJoined = false;
            } else {
                this.mVoipEngine.kickOutSource(str);
            }
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void sendMetaData(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMetaData: json=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        synchronized (this.mCastStateLock) {
            this.mVoipEngine.sendMetaData(str);
        }
        this.mLogger.i("RTCEngineImpl", "sendMetaData-");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioProfile(RTCAudioProfile rTCAudioProfile) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioProfile: profile=");
        sb.append(rTCAudioProfile.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mVoipEngine.setAudioProfile(rTCAudioProfile);
        if (!this.mSetting.isExternalAudioSource()) {
            this.mSetting.setAudioProfile(rTCAudioProfile);
            this.mMediaSetting.getAudioProfile().setAudioSource(rTCAudioProfile.getAudioSource());
            this.mMediaSetting.getAudioProfile().setBitwidth(rTCAudioProfile.getBitwidth());
            this.mMediaSetting.getAudioProfile().setBitrate(rTCAudioProfile.getBitrate(), rTCAudioProfile.getMaxBitrate());
            this.mMediaSetting.getAudioProfile().setSampleRate(rTCAudioProfile.getRecordSampleRate());
            this.mMediaSetting.getAudioProfile().setEnabled(rTCAudioProfile.isEnabled());
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setCaptureSource(RTCSetting.VIDEO_SOURCE_TYPE video_source_type) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCaptureSource: type=");
        sb.append(video_source_type);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mMediaSetting.getVideoProfile().setSourceType(MediaSetting.VIDEO_SOURCE_TYPE.values()[video_source_type.ordinal()]);
        synchronized (this.mCastStateLock) {
            IMediaRecorder iMediaRecorder = this.mMediaRecorder;
            if (iMediaRecorder != null) {
                iMediaRecorder.setCaptureSource(MediaSetting.VIDEO_SOURCE_TYPE.values()[video_source_type.ordinal()]);
            }
        }
    }

    public void stopAudioPlayback(String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopAudioPlayback userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mIsMediaRender) {
            IMediaRender iMediaRender = this.mMediaRenders.get(str);
            if (iMediaRender != null) {
                iMediaRender.stopAudioPlayer(0);
                return;
            }
            return;
        }
        AudioActivePlayer audioActivePlayer = this.mAudioActivePlayer;
        if (audioActivePlayer != null) {
            audioActivePlayer.stop();
            return;
        }
        AudioPassivePlayer audioPassivePlayer = this.mAudioPassivePlayers.get(str);
        if (audioPassivePlayer == null) {
            return;
        }
        this.mAudioPassivePlayers.remove(str);
        audioPassivePlayer.stopPlay();
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onUpdateRtt(int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateRtt: rtt=");
        sb.append(i);
        sb.append(" jamLevel=");
        sb.append(this.jamLevel);
        sb.append(" mJitterMode=");
        sb.append(this.mJitterMode);
        sb.append(" mTopFps=");
        sb.append(this.mTopFps);
        sb.append(" mTopBitrate=");
        sb.append(this.mTopBitrate);
        sb.append(" mTopWidth=");
        sb.append(this.mTopWidth);
        sb.append(" mTopHeight=");
        sb.append(this.mTopHeight);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mJitterMode == 0 && this.jamLevel != i && i >= 0 && i <= 10) {
            this.jamLevel = i;
            int dynamicFps = getDynamicFps();
            int dynamicBitrate = getDynamicBitrate(dynamicFps);
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUpdateRtt: fps=");
            sb2.append(dynamicFps);
            sb2.append(" bitrate=");
            sb2.append(dynamicBitrate);
            castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
            try {
                IMediaRecorder iMediaRecorder = this.mMediaRecorder;
                if (iMediaRecorder != null) {
                    if (dynamicFps > 0) {
                        iMediaRecorder.setFps(dynamicFps);
                    }
                    if (dynamicBitrate > 0) {
                        this.mMediaRecorder.setBitrateKps(dynamicBitrate);
                    }
                }
            } catch (IllegalStateException e) {
                CastLogger castLogger3 = this.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setBitrate in wrong state:");
                sb3.append(e);
                castLogger3.w("RTCEngineImpl", StringBuilderCache.release(sb3));
            }
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setScreenProfile(RTCScreenProfile rTCScreenProfile) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScreenProfile: profile=");
        sb.append(rTCScreenProfile.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mTopFps = rTCScreenProfile.getFps();
        this.mTopBitrate = rTCScreenProfile.getBitrate();
        this.mTopWidth = rTCScreenProfile.getWidth();
        this.mTopHeight = rTCScreenProfile.getHeight();
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setScreenProfile: mTopFps=");
        sb2.append(this.mTopFps);
        sb2.append(" mTopBitrate=");
        sb2.append(this.mTopBitrate);
        sb2.append(" mTopWidth=");
        sb2.append(this.mTopWidth);
        sb2.append(" mTopHeight=");
        sb2.append(this.mTopHeight);
        castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
        this.mVoipEngine.setScreenProfile(rTCScreenProfile);
        if (!this.mSetting.isExternalScreenSource()) {
            this.mSetting.setScreenProfile(rTCScreenProfile);
            IMediaRecorder iMediaRecorder = this.mMediaRecorder;
            if (iMediaRecorder != null) {
                iMediaRecorder.setDisplay(rTCScreenProfile.getWidth(), rTCScreenProfile.getHeight(), rTCScreenProfile.getBitrate(), rTCScreenProfile.getFps());
                this.mMediaRecorder.setVirtualDisplayFlag(rTCScreenProfile.getVirtualDisplayFlag());
                this.mMediaRecorder.setVideoCodecID(MediaSetting.VCODEC_ID.values()[rTCScreenProfile.getCodecId().ordinal()]);
            }
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVideoProfile(RTCVideoProfile rTCVideoProfile) throws JSONException {
        String str;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoProfile: profile=");
        sb.append(rTCVideoProfile);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mTopFps = rTCVideoProfile.getCameraPreviewFps();
        this.mTopBitrate = rTCVideoProfile.getBitrate();
        this.mTopWidth = rTCVideoProfile.getCodecWidth();
        this.mTopHeight = rTCVideoProfile.getCodecHeight();
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setVideoProfile: mTopFps=");
        sb2.append(this.mTopFps);
        sb2.append(" mTopBitrate=");
        sb2.append(this.mTopBitrate);
        sb2.append(" mTopWidth=");
        sb2.append(this.mTopWidth);
        sb2.append(" mTopHeight=");
        sb2.append(this.mTopHeight);
        castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
        this.mVoipEngine.setVideoProfile(rTCVideoProfile);
        if (!this.mSetting.isExternalScreenSource()) {
            this.mSetting.setVideoProfile(rTCVideoProfile);
            this.mMediaSetting.getVideoProfile().setCameraInfo(rTCVideoProfile.getCameraId().ordinal());
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setVideoProfile: cameraId=");
            sb3.append(rTCVideoProfile.getCameraId());
            castLogger3.i("RTCEngineImpl", StringBuilderCache.release(sb3));
            IMediaRecorder iMediaRecorder = this.mMediaRecorder;
            if (iMediaRecorder != null) {
                if (rTCVideoProfile.getCameraId().ordinal() == 0) {
                    str = "0";
                } else {
                    str = ProfileManager.VERSION;
                }
                iMediaRecorder.switchCamera(str);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x00bc, code lost:
    
        r4 = new com.byted.cast.sdk.render.audio.AudioPassivePlayer(r10, r9.mCastContext, java.lang.Boolean.valueOf(r9.mAutoPlayAudio), r9.mSetting.getAudioProfile(), r9);
        r4.startPlay();
        r9.mAudioPassivePlayers.put(r10, r4);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startAudioPlayback(java.lang.String r10) {
        /*
            r9 = this;
            com.byted.cast.common.CastLogger r3 = r9.mLogger
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startAudioPlayback userId="
            r1.append(r0)
            r5 = r10
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r2 = "RTCEngineImpl"
            r3.i(r2, r0)
            boolean r0 = r9.mIsMediaRender
            if (r0 == 0) goto L68
            java.util.Map<java.lang.String, com.byted.cast.mediacommon.render.IMediaRender> r0 = r9.mMediaRenders
            java.lang.Object r1 = r0.get(r5)
            com.byted.cast.mediacommon.render.IMediaRender r1 = (com.byted.cast.mediacommon.render.IMediaRender) r1
            com.byted.cast.common.CastLogger r3 = r9.mLogger
            java.lang.String r0 = "mediarender start audio player"
            r3.i(r2, r0)
            com.byted.cast.mediacommon.render.parameters.AudioParameter r2 = new com.byted.cast.mediacommon.render.parameters.AudioParameter
            r2.<init>()
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r0 = r0.getPlaySampleRate()
            r2.sampleRate = r0
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r0 = r0.getNumberOfChannels()
            r2.channels = r0
            com.byted.cast.mediacommon.render.parameters.CodecId r0 = com.byted.cast.mediacommon.render.parameters.CodecId.AACLC
            r2.codecId = r0
            int r0 = r2.sampleRate
            int r0 = com.byted.cast.mediacommon.AudioProfile.getFrameSize(r0)
            r2.frameSize = r0
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r0 = r0.getBitwidth()
            r2.bitWidth = r0
            r0 = 0
            r1.setAudioParameter(r0, r2)
            r1.startAudioPlayer(r0)
            return
        L68:
            com.byted.cast.sdk.render.audio.AudioActivePlayer r4 = r9.mAudioActivePlayer
            if (r4 == 0) goto L98
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r3 = r0.getAudioStreamType()
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r2 = r0.getPlaySampleRate()
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r1 = r0.getNumberOfChannels()
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r0 = r0.getAudioProfile()
            int r0 = r0.getBitwidth()
            r4.start(r3, r2, r1, r0)
        L97:
            return
        L98:
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.audio.AudioPassivePlayer> r0 = r9.mAudioPassivePlayers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r3 = r0.iterator()
        La2:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lbc
            java.lang.Object r1 = r3.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.equals(r5, r1)
            if (r0 == 0) goto La2
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.audio.AudioPassivePlayer> r0 = r9.mAudioPassivePlayers
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto Ld7
        Lbc:
            com.byted.cast.sdk.render.audio.AudioPassivePlayer r4 = new com.byted.cast.sdk.render.audio.AudioPassivePlayer
            com.byted.cast.common.ContextManager$CastContext r6 = r9.mCastContext
            boolean r0 = r9.mAutoPlayAudio
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r0)
            com.byted.cast.sdk.RTCSetting r0 = r9.mSetting
            com.byted.cast.sdk.RTCAudioProfile r8 = r0.getAudioProfile()
            r4.<init>(r5, r6, r7, r8, r9)
            r4.startPlay()
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.audio.AudioPassivePlayer> r0 = r9.mAudioPassivePlayers
            r0.put(r5, r4)
        Ld7:
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.audio.AudioPassivePlayer> r0 = r9.mAudioPassivePlayers
            int r1 = r0.size()
            r0 = 5
            if (r1 <= r0) goto L97
            com.byted.cast.common.CastLogger r1 = r9.mLogger
            java.lang.String r0 = "There are already 5 AudioPlayers !"
            r1.e(r2, r0)
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.audio.AudioPassivePlayer> r0 = r9.mAudioPassivePlayers
            r0.remove(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.core.RTCEngineImpl.startAudioPlayback(java.lang.String):void");
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onRecvMetaData(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            String string = JSONObjectProtectorUtils.getString(jSONObject, "cmd");
            if (TextUtils.equals(string, "requestIDR")) {
                this.mLogger.i("RTCEngineImpl", "onRecvMetaData: receive CMD_REQUEST_IDR from sink!");
                onIdrRequest(RTCMediaKind.SCREEN);
            } else if (TextUtils.equals(string, "jitterMode")) {
                this.mLogger.i("RTCEngineImpl", "onRecvMetaData: receive CMD_JITTER_MODE from sink!");
                int i = JSONObjectProtectorUtils.getInt(jSONObject, "mode");
                CastLogger castLogger = this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onRecvMetaData: receive CMD_JITTER_MODE from sink! mode=");
                sb.append(i);
                castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
                if (i != this.mJitterMode) {
                    if (i == 0) {
                        this.mJitterMode = 0;
                    } else {
                        this.mJitterMode = 1;
                        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
                        if (iMediaRecorder != null) {
                            iMediaRecorder.setFps(this.mTopFps);
                            this.mMediaRecorder.setBitrateKps(this.mTopBitrate);
                        }
                    }
                }
            } else if (TextUtils.equals(string, "changeResolution")) {
                this.mLogger.i("RTCEngineImpl", "onRecvMetaData: receive CMD_CHANGE_RESOLUTION from sink!");
                int i2 = JSONObjectProtectorUtils.getInt(jSONObject, "width");
                int i3 = JSONObjectProtectorUtils.getInt(jSONObject, "height");
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRecvMetaData: receive CMD_CHANGE_RESOLUTION from sink! width=");
                sb2.append(i2);
                sb2.append(" height=");
                sb2.append(i3);
                castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
                setRecorderDisplay(i2, i3);
            } else if (TextUtils.equals(string, "changeAudioSrc")) {
                this.mLogger.i("RTCEngineImpl", "onRecvMetaData: receive CMD_CHANGE_AUDIO_SOURCE from sink!");
                int i4 = JSONObjectProtectorUtils.getInt(jSONObject, "scale");
                CastLogger castLogger3 = this.mLogger;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRecvMetaData: receive CMD_CHANGE_AUDIO_SOURCE from sink! scale=");
                sb3.append(i4);
                castLogger3.i("RTCEngineImpl", StringBuilderCache.release(sb3));
                IMediaRecorder iMediaRecorder2 = this.mMediaRecorder;
                if (iMediaRecorder2 != null && i4 >= 0 && i4 <= 100) {
                    iMediaRecorder2.setAudioEnable(true);
                    this.mMediaRecorder.enableAudioMix(true);
                    this.mMediaRecorder.setAudioSource(8);
                    this.mMediaRecorder.setAudioMixScale(i4);
                    this.mMediaRecorder.setSeparateAudio(false);
                }
            }
        } catch (JSONException unused) {
            this.mLogger.i("RTCEngineImpl", "onRecvMetaData: No cmd field");
        }
        this.mRTCEventNotifier.onRecvMetaData(str);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void decodeInput(String str, long j) {
        this.mVoipEngine.onDecodeIn(str, j);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void decodeOutput(String str, long j) {
        this.mVoipEngine.onDecoded(str, j);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onCastControl(int i, int i2) {
        this.mRTCEventNotifier.onCastControl(i, i2);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onLogMonitor(String str, String[][] strArr) {
        this.mRTCEventNotifier.onLogMonitor(str, strArr);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onMonitorEvent(String str, String str2) {
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onMonitorEvent(str, str2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void render(String str, long j) {
        this.mVoipEngine.onRendered(str, j);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioDropPolicyByMs(int i, int i2) {
        this.mVoipEngine.setAudioDropPolicyByMs(i, i2);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void dumpMediaData(int i, int i2) {
        this.mVoipEngine.dumpMediaData(i, i2);
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.requestIDR();
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public boolean inputExternalAudioFrame(byte[] bArr, int i) {
        if (!this.mSetting.isExternalAudioSource()) {
            this.mLogger.w("RTCEngineImpl", "inputExternalAudioFrame: Not enabled");
            return false;
        }
        doInputAudioFrame(bArr, i, MediaSetting.ACODEC_ID.AUTO, 0L);
        return true;
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void requestScreenRecord(Activity activity, int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestScreenRecord: requestCode=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setRecorderDisplay(int i, int i2) {
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null && i > 0 && i2 > 0) {
            iMediaRecorder.setDisplay(i, i2, 0, 0);
            this.mMediaRecorder.reStart();
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onConnect(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onConnect userId=");
        sb.append(str);
        sb.append(" name=");
        sb.append(str2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (!this.mRoleSource) {
            Map<String, Boolean> map = this.mIsFirstFrameMap;
            Boolean bool = Boolean.FALSE;
            map.put(str, bool);
            this.mIsCastingMap.put(str, bool);
        }
        this.mRTCEventNotifier.onConnect(str, str2);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onDisconnect(RTCEngine.ExitReason exitReason, String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisconnect: reason=");
        sb.append(exitReason);
        sb.append(" message=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mMediaRecorder != null) {
            IMediaRecorder.CC.removeLoggerCallback(this.mLogger);
            IMediaRecorder.CC.removeMonitorCallback(this.mMonitor);
            this.mMediaRecorder.removeMediaRecorderCallback(this.recorderCallback);
            this.mMediaRecorder.stop();
        }
        this.mRTCEventNotifier.onDisconnect(exitReason, str);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onError(int i, String str) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(i);
        sb.append(" ");
        sb.append(str);
        castLogger.e("RTCEngineImpl", StringBuilderCache.release(sb));
        Iterator<String> it = this.mIsFirstFrameMap.keySet().iterator();
        while (it.hasNext()) {
            this.mIsFirstFrameMap.put(it.next(), Boolean.FALSE);
        }
        this.mRTCEventNotifier.onError(i, str);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onRecvMetaData(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecvMetaData: userId=");
        sb.append(str);
        sb.append(", json=");
        sb.append(str2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mRTCEventNotifier.onRecvMetaData(str, str2);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onSetbitrateRequest(RTCMediaKind rTCMediaKind, int i) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSetbitrateRequest: ");
        sb.append(rTCMediaKind.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setBitrateKps(i);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onSinkLatencyStat(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSinkLatencyStat: stat=");
        sb.append(str2);
        sb.append(" ip=");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onSinkLatencyStat(str, str2);
        }
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onSinkStuckStat(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSinkStuckStat: stat=");
        sb.append(str2);
        sb.append(" ip=");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onSinkStuckStat(str, str2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void sendMetaData(String str, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMetaData: userId=");
        sb.append(str);
        sb.append(" json=");
        sb.append(str2);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        synchronized (this.mCastStateLock) {
            this.mVoipEngine.sendMetaData(str, str2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioDataListener(Boolean bool, IAudioDataListener iAudioDataListener) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioDataListener, autoPlayAudio:");
        sb.append(bool);
        sb.append(", listener:");
        sb.append(iAudioDataListener);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mAudioDataListener = iAudioDataListener;
        this.mAutoPlayAudio = bool.booleanValue();
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setAudioVolume(float f, float f2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioVolume: ratio=");
        sb.append(f);
        sb.append(" volume=");
        sb.append(f2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        synchronized (this.mCastStateLock) {
            this.mVoipEngine.setAudioVolume(f, f2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setSinkDataListenerAudio(Boolean bool, Boolean bool2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSinkDataListenerAudio, callbackPcmToUser:");
        sb.append(bool);
        sb.append(", enableAudioPlaying:");
        sb.append(bool2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mCallbackPcmToUser = bool;
        this.mEnableAudioPlaying = bool2;
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setTransType(RTCSetting.TRANS_TYPE trans_type, RTCSetting.TRANS_TYPE trans_type2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTransType: audio=");
        sb.append(trans_type.toString());
        sb.append(" video=");
        sb.append(trans_type2.toString());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mVoipEngine.setTransType(trans_type, trans_type2);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVirtualDisplayWH(int i, int i2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVirtualDisplayWH: w=");
        sb.append(i);
        sb.append(" h=");
        sb.append(i2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        IMediaRecorder iMediaRecorder = this.mMediaRecorder;
        if (iMediaRecorder != null) {
            iMediaRecorder.setVirtualDisplayWH(i, i2);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setCastControl(int i, int i2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCastControl: bitrate=");
        sb.append(i2);
        sb.append(" fps=");
        sb.append(i);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (i > 0) {
            this.mTopFps = i;
        }
        if (i2 > 0) {
            this.mTopBitrate = i2;
        }
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("setCastControl: mTopFps=");
        sb2.append(this.mTopFps);
        sb2.append(" mTopBitrate=");
        sb2.append(this.mTopBitrate);
        castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
        try {
            IMediaRecorder iMediaRecorder = this.mMediaRecorder;
            if (iMediaRecorder != null) {
                if (i > 0) {
                    iMediaRecorder.setFps(i);
                }
                if (i2 > 0) {
                    this.mMediaRecorder.setBitrateKps(i2);
                }
                this.mMediaRecorder.requestIDR();
            }
        } catch (IllegalStateException e) {
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("setCastControl: [IllegalStateException] ");
            sb3.append(e);
            castLogger3.w("RTCEngineImpl", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setPlayerVolume(String str, float f) {
        if (this.mIsMediaRender) {
            IMediaRender iMediaRender = this.mMediaRenders.get(str);
            if (iMediaRender != null) {
                float fFloatValue = ((Float) iMediaRender.getParameter(MediaParameter.Audio_Render_max_vol)).floatValue();
                iMediaRender.setParameter(MediaParameter.Audio_Render_volume, Float.valueOf(Math.max(Math.min(f, fFloatValue), ((Float) iMediaRender.getParameter(MediaParameter.Audio_Render_min_vol)).floatValue())));
                return;
            }
            return;
        }
        for (String str2 : this.mAudioPassivePlayers.keySet()) {
            if (TextUtils.equals(str, str2)) {
                AudioPassivePlayer audioPassivePlayer = this.mAudioPassivePlayers.get(str2);
                if (audioPassivePlayer == null) {
                    return;
                }
                audioPassivePlayer.setVolume(f);
                return;
            }
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setVideoSurface(String str, Surface surface) throws JSONException {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoSurface: userId=");
        sb.append(str);
        sb.append(", surface=");
        sb.append(surface);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        stopVideoPlayback(str);
        this.mSurfaces.put(str, surface);
        if (this.mSurfaces.size() > 5) {
            this.mLogger.e("RTCEngineImpl", "There are already 5 Surfaces !");
            this.mSurfaces.remove(str);
        }
        this.mVoipEngine.setVideoSurface(str, surface);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("cmd", "requestIDR");
            sendMetaData(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
    
        r2 = new com.byted.cast.sdk.render.video.VideoPlayer(r5, r4.mCastContext, r4.mRTCEventNotifier);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        if (r6 != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
    
        r2.setVideoFrameListener(r4.mVoipEngine);
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        r2.startPlay();
        r4.mVideoPlayers.put(r5, r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void startVideoPlayback(java.lang.String r5, boolean r6) {
        /*
            r4 = this;
            com.byted.cast.common.CastLogger r2 = r4.mLogger
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "startVideoPlayback userId="
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r3 = "RTCEngineImpl"
            r2.i(r3, r0)
            boolean r0 = r4.mIsMediaRender
            if (r0 == 0) goto L1c
            return
        L1c:
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.video.VideoPlayer> r0 = r4.mVideoPlayers
            java.util.Set r0 = r0.keySet()
            java.util.Iterator r2 = r0.iterator()
        L26:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L40
            java.lang.Object r1 = r2.next()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.equals(r5, r1)
            if (r0 == 0) goto L26
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.video.VideoPlayer> r0 = r4.mVideoPlayers
            java.lang.Object r0 = r0.get(r1)
            if (r0 != 0) goto L58
        L40:
            com.byted.cast.sdk.render.video.VideoPlayer r2 = new com.byted.cast.sdk.render.video.VideoPlayer
            com.byted.cast.common.ContextManager$CastContext r1 = r4.mCastContext
            com.byted.cast.sdk.core.RTCEventNotifier r0 = r4.mRTCEventNotifier
            r2.<init>(r5, r1, r0)
            if (r6 != 0) goto L50
            com.byted.cast.engine.VoipEngine r0 = r4.mVoipEngine
            r2.setVideoFrameListener(r0)
        L50:
            r2.startPlay()
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.video.VideoPlayer> r0 = r4.mVideoPlayers
            r0.put(r5, r2)
        L58:
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.video.VideoPlayer> r0 = r4.mVideoPlayers
            int r1 = r0.size()
            r0 = 5
            if (r1 <= r0) goto L6d
            com.byted.cast.common.CastLogger r1 = r4.mLogger
            java.lang.String r0 = "There are already 5 AudioPlayers !"
            r1.e(r3, r0)
            java.util.Map<java.lang.String, com.byted.cast.sdk.render.video.VideoPlayer> r0 = r4.mVideoPlayers
            r0.remove(r5)
        L6d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.core.RTCEngineImpl.startVideoPlayback(java.lang.String, boolean):void");
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public boolean onCastRequest(String str, String str2) {
        boolean z;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCastRequest: nativeDecode=");
        sb.append(this.mSetting.isEnableVideoNativeDecode());
        sb.append(" userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mIsMediaRender && !this.mMediaRenders.containsKey(str)) {
            try {
                IMediaRender iMediaRender = (IMediaRender) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.render.MediaRender").newInstance();
                iMediaRender.init(str);
                iMediaRender.setVideoFrameListener(new IVideoFrameListener() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.2
                    @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                    public void onError(String str3, int i, int i2) {
                        CastLogger castLogger2 = RTCEngineImpl.this.mLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onError: MediaRender, userId=");
                        sb2.append(str3);
                        sb2.append(", playerId=");
                        sb2.append(i);
                        sb2.append(", errorCode=");
                        sb2.append(i2);
                        castLogger2.e("RTCEngineImpl", StringBuilderCache.release(sb2));
                        if (i2 == MediaRenderErrorCode.MEDIARENDER_INIT_ERROR) {
                            CastLogger castLogger3 = RTCEngineImpl.this.mLogger;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("onError: MEDIARENDER_INIT_ERROR, userId=");
                            sb3.append(str3);
                            castLogger3.e("RTCEngineImpl", StringBuilderCache.release(sb3));
                            RTCEngineImpl.this.mRTCEventNotifier.onError(10011001, "MEDIARENDER_INIT_ERROR");
                            return;
                        }
                        if (i2 == MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR) {
                            CastLogger castLogger4 = RTCEngineImpl.this.mLogger;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onError: MEDIARENDER_DECODE_ERROR, userId=");
                            sb4.append(str3);
                            castLogger4.e("RTCEngineImpl", StringBuilderCache.release(sb4));
                            RTCEngineImpl.this.mRTCEventNotifier.onError(10011002, "MEDIARENDER_DECODE_ERROR");
                            return;
                        }
                        if (i2 == MediaRenderErrorCode.MEDIARENDER_SURFACE_ERROR) {
                            CastLogger castLogger5 = RTCEngineImpl.this.mLogger;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("onError: MEDIARENDER_SURFACE_ERROR, userId=");
                            sb5.append(str3);
                            castLogger5.e("RTCEngineImpl", StringBuilderCache.release(sb5));
                            RTCEngineImpl.this.mRTCEventNotifier.onError(10011003, "MEDIARENDER_SURFACE_ERROR");
                            return;
                        }
                        if (i2 != MediaRenderErrorCode.MEDIARENDER_RENDER_ERROR) {
                            return;
                        }
                        CastLogger castLogger6 = RTCEngineImpl.this.mLogger;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("onError: MEDIARENDER_RENDER_ERROR, userId=");
                        sb6.append(str3);
                        castLogger6.e("RTCEngineImpl", StringBuilderCache.release(sb6));
                        RTCEngineImpl.this.mRTCEventNotifier.onError(10011004, "MEDIARENDER_RENDER_ERROR");
                    }

                    @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                    public void OnVideoSizeChanged(String str3, int i, int i2, int i3, int i4) {
                        RTCEngineImpl.this.onVideoSizeChanged(str3, i2, i3);
                    }
                });
                if (this.mCallbackPcmToUser.booleanValue()) {
                    iMediaRender.setAudioFrameListener(new IAudioFrameListener() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.3
                        @Override // com.byted.cast.mediacommon.render.IAudioFrameListener
                        public void onError(String str3, int i, int i2) {
                            CastLogger castLogger2 = RTCEngineImpl.this.mLogger;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("onError: MediaRender, userId=");
                            sb2.append(str3);
                            sb2.append(", playerId=");
                            sb2.append(i);
                            sb2.append(", errorCode=");
                            sb2.append(i2);
                            castLogger2.e("RTCEngineImpl", StringBuilderCache.release(sb2));
                            if (i2 == MediaRenderErrorCode.MEDIARENDER_INIT_ERROR) {
                                CastLogger castLogger3 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onError: MEDIARENDER_INIT_ERROR, userId=");
                                sb3.append(str3);
                                castLogger3.e("RTCEngineImpl", StringBuilderCache.release(sb3));
                                RTCEngineImpl.this.mRTCEventNotifier.onError(10011001, "MEDIARENDER_INIT_ERROR");
                                return;
                            }
                            if (i2 == MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR) {
                                CastLogger castLogger4 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("onError: MEDIARENDER_DECODE_ERROR, userId=");
                                sb4.append(str3);
                                castLogger4.e("RTCEngineImpl", StringBuilderCache.release(sb4));
                                RTCEngineImpl.this.mRTCEventNotifier.onError(10011002, "MEDIARENDER_DECODE_ERROR");
                                return;
                            }
                            if (i2 == MediaRenderErrorCode.MEDIARENDER_SURFACE_ERROR) {
                                CastLogger castLogger5 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("onError: MEDIARENDER_SURFACE_ERROR, userId=");
                                sb5.append(str3);
                                castLogger5.e("RTCEngineImpl", StringBuilderCache.release(sb5));
                                RTCEngineImpl.this.mRTCEventNotifier.onError(10011003, "MEDIARENDER_SURFACE_ERROR");
                                return;
                            }
                            if (i2 != MediaRenderErrorCode.MEDIARENDER_RENDER_ERROR) {
                                return;
                            }
                            CastLogger castLogger6 = RTCEngineImpl.this.mLogger;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("onError: MEDIARENDER_RENDER_ERROR, userId=");
                            sb6.append(str3);
                            castLogger6.e("RTCEngineImpl", StringBuilderCache.release(sb6));
                            RTCEngineImpl.this.mRTCEventNotifier.onError(10011004, "MEDIARENDER_RENDER_ERROR");
                        }

                        @Override // com.byted.cast.mediacommon.render.IAudioFrameListener
                        public void onAudioOutput(String str3, int i, byte[] bArr, int i2, int i3, int i4, int i5, long j) {
                            RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                            ISinkDataListener iSinkDataListener = rTCEngineImpl.mSinkDataListener;
                            if (iSinkDataListener != null) {
                                iSinkDataListener.onAudioOutput(str3, CodecType.ACODEC_ID.PCM, bArr, rTCEngineImpl.mSetting.getAudioProfile().getRecordSampleRate(), RTCEngineImpl.this.mSetting.getAudioProfile().getNumberOfChannels(), RTCEngineImpl.this.mSetting.getAudioProfile().getBitwidth(), RTCEngineImpl.this.mSetting.getAudioProfile().getBitrate(), j);
                            }
                        }
                    });
                }
                MediaParameter mediaParameter = MediaParameter.Render_AudioDecodeWithoutPlay;
                if (!this.mEnableAudioPlaying.booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
                iMediaRender.setParameter(mediaParameter, Boolean.valueOf(z));
                MediaParameter mediaParameter2 = MediaParameter.Render_context;
                iMediaRender.setParameter(mediaParameter2, this.mContext);
                iMediaRender.setParameter(mediaParameter2, this.mLogger);
                iMediaRender.setParameter(MediaParameter.Render_IsOpenJitterBuffer, Boolean.TRUE);
                iMediaRender.setParameter(MediaParameter.Video_JitterBuffer_Mode, 0);
                iMediaRender.setParameter(MediaParameter.Render_videoLatencyListener, new ILatencyListener() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.4
                    @Override // com.byted.cast.mediacommon.render.ILatencyListener
                    public void onRenderIn(String str3, int i, long j, long j2) {
                    }

                    @Override // com.byted.cast.mediacommon.render.ILatencyListener
                    public void onDecodeIn(String str3, int i, long j, long j2) {
                        RTCEngineImpl.this.mVoipEngine.onDecodeIn(str3, j);
                    }

                    @Override // com.byted.cast.mediacommon.render.ILatencyListener
                    public void onDecoded(String str3, int i, long j, long j2) {
                        RTCEngineImpl.this.mVoipEngine.onDecoded(str3, j);
                    }

                    @Override // com.byted.cast.mediacommon.render.ILatencyListener
                    public void onRendered(String str3, int i, long j, long j2) {
                        RTCEngineImpl.this.mVoipEngine.onRendered(str3, j);
                    }
                });
                this.mMediaRenders.put(str, iMediaRender);
            } catch (Throwable th) {
                CastLogger castLogger2 = this.mLogger;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onCastRequest: Create MediaRender FAIL ");
                sb2.append(th.toString());
                castLogger2.e("RTCEngineImpl", StringBuilderCache.release(sb2));
            }
        }
        startAudioPlayback(str);
        if (!this.mSetting.isEnableVideoNativeDecode()) {
            startVideoPlayback(str, false);
        }
        Map<String, Boolean> map = this.mIsFirstFrameMap;
        Boolean bool = Boolean.TRUE;
        map.put(str, bool);
        this.mIsCastingMap.put(str, bool);
        return this.mRTCEventNotifier.onCastRequest(str, str2);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onAudioSetVolume(String str, float f, float f2) {
        this.mLogger.i("RTCEngineImpl", "onAudioSetVolume: Sink");
        this.mRTCEventNotifier.onAudioSetVolume(str, f, f2);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onConnectSuccess(int i, int i2, int i3) {
        this.mLogger.i("RTCEngineImpl", "onConnectSuccess: Source+");
        this.mRTCEventNotifier.onConnectSuccess(i, i2, i3);
        this.mLogger.i("RTCEngineImpl", "onConnectSuccess: Source-");
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onNotifyLatency(String str, Long l, HashMap<String, Long> map) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNotifyLatency: ip=");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        ISinkDataListener iSinkDataListener = this.mSinkDataListener;
        if (iSinkDataListener != null) {
            iSinkDataListener.onNotifyLatency(str, l, map);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void onScreenRecordRequestResult(int i, int i2, Intent intent) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenRecordRequestResult: requestCode=");
        sb.append(i);
        sb.append(" resultCode=");
        sb.append(i2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onAudioPcm(String str, byte[] bArr, long j) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioPcm: length=");
        sb.append(bArr.length);
        sb.append(" timestamp=");
        sb.append(j);
        sb.append(" userId=");
        sb.append(str);
        castLogger.v("RTCEngineImpl", StringBuilderCache.release(sb));
        AudioPassivePlayer audioPassivePlayer = this.mAudioPassivePlayers.get(str);
        if (audioPassivePlayer == null) {
            return;
        }
        audioPassivePlayer.addPcm(bArr, j);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onVideoSizeChanged(String str, int i, int i2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged: width=");
        sb.append(i);
        sb.append(" height=");
        sb.append(i2);
        sb.append(" userId=");
        sb.append(str);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (i < i2) {
            this.mRTCEventNotifier.OnVideoSizeChanged(str, i, i2, 0);
        } else {
            this.mRTCEventNotifier.OnVideoSizeChanged(str, i, i2, 1);
        }
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void setSinkDataListener(Boolean bool, Boolean bool2, ISinkDataListener iSinkDataListener) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSinkDataListener, ISinkDataListener:");
        sb.append(iSinkDataListener);
        sb.append(", callbackToUser:");
        sb.append(bool);
        sb.append(", enablePlaying:");
        sb.append(bool2);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        this.mCallbackDataToUser = bool;
        this.mEnablePlaying = bool2;
        this.mSinkDataListener = iSinkDataListener;
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onDisconnect(String str, RTCEngine.ExitReason exitReason, String str2) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDisconnect userId=");
        sb.append(str);
        sb.append(" reason=");
        sb.append(exitReason);
        sb.append(" message=");
        sb.append(str2);
        sb.append(" mRoleSource=");
        sb.append(this.mRoleSource);
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        if (!this.mRoleSource) {
            Map<String, Boolean> map = this.mIsFirstFrameMap;
            Boolean bool = Boolean.FALSE;
            map.put(str, bool);
            this.mIsCastingMap.put(str, bool);
            stopAudioPlayback(str);
            stopVideoPlayback(str);
            if (this.mIsMediaRender && this.mMediaRenders.get(str) != null) {
                this.mMediaRenders.remove(str);
            }
        }
        this.mRTCEventNotifier.onDisconnect(str, exitReason, str2);
    }

    public void doInputAudioFrame(byte[] bArr, int i, MediaSetting.ACODEC_ID acodec_id, long j) {
        this.mVoipEngine.inputAudioFrame(bArr, i, acodec_id, j);
    }

    public class RtpAudioPacket {
        public byte[] mData;
        public long mRtpTimeStamp;
        public int mSeq;
        public int mSize;

        public RtpAudioPacket(byte[] bArr, int i, int i2) {
            this.mData = bArr;
            this.mSeq = i;
            this.mSize = i2;
            this.mRtpTimeStamp = i * 1024;
        }
    }

    private void playAudio(String str, RTCSetting.ACODEC_ID acodec_id, byte[] bArr, long j) {
        if (this.mIsMediaRender) {
            IMediaRender iMediaRender = this.mMediaRenders.get(str);
            if (iMediaRender != null && iMediaRender.getAudioState(0) == MediaRenderState.STATE_EXECUTING) {
                iMediaRender.sendAudioPacket(0, bArr, j);
                return;
            }
            return;
        }
        AudioPassivePlayer audioPassivePlayer = this.mAudioPassivePlayers.get(str);
        if (audioPassivePlayer == null) {
            return;
        }
        audioPassivePlayer.addFrame(bArr, j);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0061 A[Catch: all -> 0x006c, TryCatch #0 {, blocks: (B:11:0x0053, B:13:0x005b, B:15:0x006a, B:14:0x0061), top: B:20:0x0053 }] */
    @Override // com.byted.cast.sdk.RTCEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void connect(java.lang.String r5, int r6, java.lang.String r7, java.lang.String r8) {
        /*
            r4 = this;
            com.byted.cast.common.CastLogger r3 = r4.mLogger
            java.lang.String r2 = "RTCEngineImpl"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "connect: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ":"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.i(r2, r0)
            boolean r0 = com.byted.cast.common.StringUtil.isEmpty(r7)
            if (r0 == 0) goto L27
            java.lang.String r7 = "DummyName"
        L27:
            boolean r0 = com.byted.cast.common.StringUtil.isEmpty(r8)
            if (r0 == 0) goto L2f
            java.lang.String r8 = "DummyPin"
        L2f:
            com.byted.cast.common.CastLogger r3 = r4.mLogger
            java.lang.String r2 = "RTCEngineImpl"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "connect: name="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " pin="
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.i(r2, r0)
            java.lang.Object r3 = r4.mCastStateLock
            monitor-enter(r3)
            if (r5 == 0) goto L61
            java.lang.String r0 = ""
            boolean r0 = r0.equals(r5)     // Catch: java.lang.Throwable -> L6c
            if (r0 != 0) goto L61
            com.byted.cast.engine.VoipEngine r0 = r4.mVoipEngine     // Catch: java.lang.Throwable -> L6c
            r0.connect(r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L6c
            goto L6a
        L61:
            com.byted.cast.common.CastLogger r2 = r4.mLogger     // Catch: java.lang.Throwable -> L6c
            java.lang.String r1 = "RTCEngineImpl"
            java.lang.String r0 = "connect failed, userId must be set !"
            r2.e(r1, r0)     // Catch: java.lang.Throwable -> L6c
        L6a:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6c
            return
        L6c:
            r0 = move-exception
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L6c
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byted.cast.sdk.core.RTCEngineImpl.connect(java.lang.String, int, java.lang.String, java.lang.String):void");
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public int sinkInitAndJoinRoom(String str, String str2, String str3, String str4) {
        if (this.mRemoteMirrorConnector == null && !createConnector()) {
            this.mLogger.e("RTCEngineImpl", "RTC: sinkInitAndJoinRoom: [ERROR] No RTC Impl");
            return -1;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTC: sinkInitAndJoinRoom: impl=");
        sb.append(this.mRemoteMirrorConnector.getClass().getName());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onMonitorEvent("rtclink_sink_join_room", "");
        }
        return this.mRemoteMirrorConnector.sinkInitAndJoinRoom(str, str2, str3, str4);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public int sourceInitAndJoinRoom(String str, String str2, String str3, String str4) {
        if (this.mRemoteMirrorConnector == null && !createConnector()) {
            this.mLogger.e("RTCEngineImpl", "RTC: sourceInitAndJoinRoom: [ERROR] No RTC Impl");
            return -1;
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTC: sourceInitAndJoinRoom: impl=");
        sb.append(this.mRemoteMirrorConnector.getClass().getName());
        castLogger.i("RTCEngineImpl", StringBuilderCache.release(sb));
        RTCEventNotifier rTCEventNotifier = this.mRTCEventNotifier;
        if (rTCEventNotifier != null) {
            rTCEventNotifier.onMonitorEvent("rtclink_source_join_room", "");
        }
        return this.mRemoteMirrorConnector.sourceInitAndJoinRoom(str, str2, str3, str4);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onAudioFrame(String str, RTCSetting.ACODEC_ID acodec_id, byte[] bArr, long j) {
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFrame: length=");
        sb.append(bArr.length);
        sb.append(" timestamp=");
        sb.append(j);
        sb.append(" userId=");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mCallbackDataToUser.booleanValue() && !this.mCallbackPcmToUser.booleanValue()) {
            CodecType.ACODEC_ID acodec_idValueOfAudio = CodecType.valueOfAudio(acodec_id.ordinal());
            ISinkDataListener iSinkDataListener = this.mSinkDataListener;
            if (iSinkDataListener != null) {
                iSinkDataListener.onAudioOutput(str, acodec_idValueOfAudio, bArr, this.mSetting.getAudioProfile().getRecordSampleRate(), this.mSetting.getAudioProfile().getNumberOfChannels(), this.mSetting.getAudioProfile().getBitwidth(), this.mSetting.getAudioProfile().getBitrate(), j);
            }
            if (this.mEnablePlaying.booleanValue()) {
                playAudio(str, acodec_id, bArr, j);
                return;
            }
            return;
        }
        playAudio(str, acodec_id, bArr, j);
    }

    @Override // com.byted.cast.engine.VoipEngine.OnVoipEngineListener
    public void onVideoFrame(String str, RTCSetting.VCODEC_ID vcodec_id, byte[] bArr, long j) {
        VideoInfo videoInfo;
        int i;
        int i2;
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFrame: timestamp=");
        sb.append(j);
        sb.append(" userId:");
        sb.append(str);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
        if (this.mIsFirstFrameMap.get(str).booleanValue()) {
            this.mIsFirstFrameMap.put(str, Boolean.FALSE);
            CastLogger castLogger2 = this.mLogger;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVideoFrame: callback first video frame! userId=");
            sb2.append(str);
            castLogger2.i("RTCEngineImpl", StringBuilderCache.release(sb2));
            this.mRTCEventNotifier.onFirstVideoFrame(str);
        }
        int iDetectNALType = NAL.detectNALType(new NAL(bArr, bArr.length, vcodec_id));
        if (iDetectNALType == 7) {
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onVideoFrame: isCasting=");
            sb3.append(this.mIsCastingMap.get(str));
            sb3.append(" nalType=SPS length=");
            sb3.append(bArr.length);
            sb3.append(" userId=");
            sb3.append(str);
            castLogger3.i("RTCEngineImpl", StringBuilderCache.release(sb3));
        }
        if (!this.mCallbackDataToUser.booleanValue()) {
            playVideo(str, vcodec_id, bArr, j, iDetectNALType);
            return;
        }
        if (this.mSinkVideoInfos.containsKey(str) && iDetectNALType != 7) {
            videoInfo = this.mSinkVideoInfos.get(str);
        } else {
            SPS spsParse = this.mGolomb.Parse(bArr, vcodec_id);
            if (spsParse.bVaild) {
                videoInfo = new VideoInfo();
                videoInfo.width = spsParse.width;
                videoInfo.height = spsParse.height;
                this.mSinkVideoInfos.put(str, videoInfo);
                CastLogger castLogger4 = this.mLogger;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onVideoFrame: nalType=");
                sb4.append(iDetectNALType);
                sb4.append(" width=");
                sb4.append(spsParse.width);
                sb4.append(" height=");
                sb4.append(spsParse.height);
                sb4.append(" userId=");
                sb4.append(str);
                castLogger4.i("RTCEngineImpl", StringBuilderCache.release(sb4));
            } else {
                videoInfo = null;
            }
        }
        CodecType.VCODEC_ID vcodec_idValueOfVideo = CodecType.valueOfVideo(vcodec_id.ordinal());
        ISinkDataListener iSinkDataListener = this.mSinkDataListener;
        if (iSinkDataListener != null) {
            if (videoInfo == null) {
                i = 0;
                i2 = 0;
            } else {
                i = videoInfo.width;
                i2 = videoInfo.height;
            }
            iSinkDataListener.onVideoOutput(str, vcodec_idValueOfVideo, bArr, i, i2, j, iDetectNALType);
        }
        if (!this.mEnablePlaying.booleanValue()) {
            return;
        }
        playVideo(str, vcodec_id, bArr, j, iDetectNALType);
    }

    public RTCEngineImpl(Context context, ContextManager.CastContext castContext, RTCSetting rTCSetting, IRTCEngineEventListener iRTCEngineEventListener, boolean z) {
        this(context, castContext, rTCSetting, null, iRTCEngineEventListener, z);
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public boolean inputExternalVideoFrame(byte[] bArr, int i, int i2, MediaSetting.VideoFormat videoFormat, int i3) {
        if (!this.mSetting.isExternalVideoSource()) {
            this.mLogger.w("RTCEngineImpl", "inputExternalVideoFrame: Not enabled");
            return false;
        }
        doInputVideoFrame(bArr, i, i2, videoFormat, i3, false);
        return true;
    }

    public void playVideo(final String str, final RTCSetting.VCODEC_ID vcodec_id, final byte[] bArr, final long j, final int i) {
        this.singleExecutor.execute(new Runnable() { // from class: X.1Bce
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$playVideo$0(str, i, bArr, vcodec_id, j);
            }
        });
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public boolean inputExternalScreenFrame(byte[] bArr, int i, int i2, MediaSetting.VideoFormat videoFormat, int i3) {
        if (!this.mSetting.isExternalScreenSource()) {
            this.mLogger.w("RTCEngineImpl", "inputExternalScreenFrame: Not enabled");
            return false;
        }
        doInputScreenFrame(bArr, 0, i, i2, videoFormat, 0L, i3, 0);
        return true;
    }

    @Override // com.byted.cast.sdk.RTCEngine
    public void reinit(Context context, RTCSetting rTCSetting, GLSurfaceView gLSurfaceView, IRTCEngineEventListener iRTCEngineEventListener, boolean z) throws JSONException {
        this.mRTCEventNotifier = new RTCEventNotifier(iRTCEngineEventListener);
        this.mContext = context;
        this.mRoleSource = z;
        this.mSetting = rTCSetting;
        MediaSetting mediaSetting = new MediaSetting(false, false);
        this.mMediaSetting = mediaSetting;
        mediaSetting.getAudioProfile().setHwNSEnabled(true);
        this.mMediaSetting.getAudioProfile().setHwAECEnabled(true);
        this.mMediaSetting.setConfig(ContextManager.getConfigManager(this.mCastContext).getInitConfig());
        if (this.mRoleSource) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.capture.ByteMediaRecorder");
                this.mMediaRecorder = (IMediaRecorder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", Context.class, MediaSetting.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{this.mContext, this.mMediaSetting});
            } catch (Throwable th) {
                this.mMediaRecorder = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reinit: ByteMediaRecorder Not Found! ");
                sb.append(th.toString());
                Logger.e("RTCEngineImpl", StringBuilderCache.release(sb));
            }
            if (this.mMediaRecorder != null) {
                IMediaRecorder.CC.addMonitorCallback(this.mMonitor);
            }
        }
        this.mVoipEngine.create(rTCSetting);
        this.mVoipEngine.setOnVoipEngineListener(this);
        if (this.mSetting.getAudioProfile().isEnabled() && !this.mSetting.isbEnableAudioCallback()) {
            this.mAudioActivePlayer = new AudioActivePlayer(this, this.mCastContext);
        }
        this.mVoipEngine.setVideoProfile(this.mSetting.getVideoProfile());
        this.mVoipEngine.setScreenProfile(this.mSetting.getScreenProfile());
        this.mVoipEngine.setAudioProfile(this.mSetting.getAudioProfile());
        registerServices(this.mContext);
        this.mLogger.i("RTCEngineImpl", "reinit: gitInfo=1.5dccba2");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$playVideo$0(String str, int i, byte[] bArr, RTCSetting.VCODEC_ID vcodec_id, long j) throws JSONException {
        CodecId codecId;
        if (this.mIsMediaRender) {
            IMediaRender iMediaRender = this.mMediaRenders.get(str);
            if (iMediaRender == null) {
                this.mLogger.w("RTCEngineImpl", "playVideo: no mediaRender");
                return;
            }
            if (!this.mSurfaces.containsKey(str)) {
                this.mLogger.w("RTCEngineImpl", "playVideo: no surface");
                return;
            }
            if (iMediaRender.getVideoState(0) == MediaRenderState.STATE_UNINITIALIZED) {
                if (i == 7) {
                    SPS spsParse = this.mGolomb.Parse(bArr, vcodec_id);
                    VideoParameter videoParameter = new VideoParameter();
                    if (vcodec_id == RTCSetting.VCODEC_ID.H264) {
                        codecId = CodecId.H264;
                    } else {
                        codecId = CodecId.H265;
                    }
                    videoParameter.codecId = codecId;
                    videoParameter.width = spsParse.width;
                    videoParameter.height = spsParse.height;
                    iMediaRender.setSurface(0, this.mSurfaces.get(str));
                    iMediaRender.setVideoParameter(0, videoParameter);
                    iMediaRender.startVideoPlayer(0);
                } else {
                    CastLogger castLogger = this.mLogger;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("need sps, this frame is ");
                    sb.append(i);
                    castLogger.w("RTCEngineImpl", StringBuilderCache.release(sb));
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("cmd", "requestIDR");
                        sendMetaData(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        return;
                    } catch (JSONException e) {
                        e.printStackTrace();
                        return;
                    }
                }
            }
            if (iMediaRender.getVideoState(0) == MediaRenderState.STATE_EXECUTING) {
                iMediaRender.sendVideoPacket(0, bArr, j);
                return;
            }
            return;
        }
        VideoPlayer videoPlayer = this.mVideoPlayers.get(str);
        if (videoPlayer == null) {
            return;
        }
        CastLogger castLogger2 = this.mLogger;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onVideoFrame, player.isInit():");
        sb2.append(videoPlayer.isInit());
        sb2.append(", surface:");
        sb2.append(this.mSurfaces.get(str));
        castLogger2.v("RTCEngineImpl", StringBuilderCache.release(sb2));
        if (!videoPlayer.isInit() && i == 7) {
            Surface surface = this.mSurfaces.get(str);
            CastLogger castLogger3 = this.mLogger;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onVideoFrame, player.isInit():");
            sb3.append(videoPlayer.isInit());
            sb3.append(", userId:");
            sb3.append(str);
            sb3.append(", surface:");
            sb3.append(surface);
            castLogger3.i("RTCEngineImpl", StringBuilderCache.release(sb3));
            if (surface != null) {
                videoPlayer.init(surface, vcodec_id, bArr);
                videoPlayer.queueBuffer(bArr, j);
                return;
            }
            return;
        }
        if (!videoPlayer.isInit()) {
            return;
        }
        videoPlayer.queueBuffer(bArr, j);
    }

    private void doInputVideoFrame(byte[] bArr, int i, int i2, MediaSetting.VideoFormat videoFormat, int i3, boolean z) {
        this.mVoipEngine.inputVideoFrame(bArr, i, i2, videoFormat, i3, z);
    }

    public void inputAudioViaRTC(byte[] bArr, int i, int i2, int i3, int i4, long j) {
        int iSendAudioFrame;
        IRemoteMirrorConnector iRemoteMirrorConnector = this.mRemoteMirrorConnector;
        if (iRemoteMirrorConnector == null) {
            iSendAudioFrame = -1;
        } else {
            iSendAudioFrame = iRemoteMirrorConnector.sendAudioFrame(bArr, i, i2, i3, i4, j);
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTC: inputAudioViaRTC: ret=");
        sb.append(iSendAudioFrame);
        sb.append(" dateLen=");
        sb.append(bArr.length);
        sb.append(" sampleRate=");
        sb.append(i);
        sb.append(" channel=");
        sb.append(i2);
        sb.append(" bitwidth=");
        sb.append(i3);
        sb.append(" bitrates=");
        sb.append(i4);
        sb.append(" timestampUs=");
        sb.append(j);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
    }

    public RTCEngineImpl(Context context, ContextManager.CastContext castContext, RTCSetting rTCSetting, GLSurfaceView gLSurfaceView, IRTCEngineEventListener iRTCEngineEventListener, boolean z) throws JSONException {
        this.mAudioPassivePlayers = new HashMap();
        this.mVideoPlayers = new HashMap();
        this.mSurfaces = new HashMap();
        this.mAudioDataListener = null;
        this.mSinkDataListener = null;
        Boolean bool = Boolean.FALSE;
        this.mCallbackDataToUser = bool;
        this.mCallbackPcmToUser = bool;
        Boolean bool2 = Boolean.TRUE;
        this.mEnablePlaying = bool2;
        this.mEnableAudioPlaying = bool2;
        this.mAutoPlayAudio = true;
        this.singleExecutor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
        this.mIsMediaRender = true;
        this.mMediaRenders = new HashMap();
        this.mDupAudio = false;
        this.mDupAudioSeq = 0;
        this.mCurAudioData = null;
        this.mPreAudioData = null;
        this.mPrePreAudioData = null;
        this.mJitterMode = 1;
        this.mTopFps = 30;
        this.mTopBitrate = 8000;
        this.mTopWidth = 1920;
        this.mTopHeight = 1080;
        this.mIsFirstFrameMap = new HashMap();
        this.mIsCastingMap = new HashMap();
        this.mCastStateLock = new Object();
        this.mSinkVideoInfos = new HashMap();
        this.mGolomb = new golomb(this.mCastContext);
        this.recorderCallback = null;
        this.jamLevel = 0;
        this.mRemoteMirrorCallback = new IRemoteMirrorCallback() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.5
            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onRequestKeyFrame() {
                IMediaRecorder iMediaRecorder = RTCEngineImpl.this.mMediaRecorder;
                if (iMediaRecorder != null) {
                    iMediaRecorder.requestIDR();
                }
            }

            private void cancelRtcCancel() {
                RTCEngineImpl.this.mLogger.i("RTCEngineImpl", "cancelRtcCancel+");
                synchronized (RTCEngineImpl.this.mCastStateLock) {
                    RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                    if (rTCEngineImpl.mMediaRecorder != null) {
                        IMediaRecorder.CC.removeLoggerCallback(rTCEngineImpl.mLogger);
                        IMediaRecorder.CC.removeMonitorCallback(RTCEngineImpl.this.mMonitor);
                        RTCEngineImpl rTCEngineImpl2 = RTCEngineImpl.this;
                        rTCEngineImpl2.mMediaRecorder.removeMediaRecorderCallback(rTCEngineImpl2.recorderCallback);
                        RTCEngineImpl.this.mMediaRecorder.stop();
                        RTCEngineImpl rTCEngineImpl3 = RTCEngineImpl.this;
                        rTCEngineImpl3.mDupAudioSeq = 0;
                        rTCEngineImpl3.mCurAudioData = null;
                        rTCEngineImpl3.mPreAudioData = null;
                        rTCEngineImpl3.mPrePreAudioData = null;
                    }
                    RTCEngineImpl rTCEngineImpl4 = RTCEngineImpl.this;
                    if (rTCEngineImpl4.mRemoteMirrorJoined) {
                        rTCEngineImpl4.mRTCEventNotifier.onCancelSuccess();
                        IRemoteMirrorConnector iRemoteMirrorConnector = RTCEngineImpl.this.mRemoteMirrorConnector;
                        if (iRemoteMirrorConnector != null) {
                            iRemoteMirrorConnector.leaveRoom();
                        }
                        RTCEngineImpl.this.mRTCEventNotifier.onMonitorEvent("rtclink_source_leave_room", "");
                        RTCEngineImpl rTCEngineImpl5 = RTCEngineImpl.this;
                        rTCEngineImpl5.mRemoteMirrorJoined = false;
                        rTCEngineImpl5.mRTCEventNotifier.onDisconnect(RTCEngine.ExitReason.REASON_KICK_OUT, "rtc_passive");
                    }
                }
                RTCEngineImpl.this.mLogger.i("RTCEngineImpl", "cancelRtcCancel-");
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onUserJoined(String str) {
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mRoleSource) {
                    rTCEngineImpl.mRTCEventNotifier.onMonitorEvent("rtclink_source_peer_join_room", "");
                } else {
                    rTCEngineImpl.mRTCEventNotifier.onMonitorEvent("rtclink_sink_peer_join_room", "");
                }
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onStreamAdd(String str) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RTC: onStreamAdd: uid=");
                sb.append(str);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mRoleSource) {
                    return;
                }
                rTCEngineImpl.mLogger.i("RTCEngineImpl", "RTC: onStreamAdd: invoke onCastRequest");
                RTCEngineImpl.this.mRTCEventNotifier.onCastRequest("bytelink-remote-mirror", str);
                RTCEngineImpl rTCEngineImpl2 = RTCEngineImpl.this;
                if (rTCEngineImpl2.mIsMediaRender && !rTCEngineImpl2.mMediaRenders.containsKey("bytelink-remote-mirror")) {
                    try {
                        IMediaRender iMediaRender = (IMediaRender) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.render.MediaRender").newInstance();
                        iMediaRender.init("bytelink-remote-mirror");
                        iMediaRender.setVideoFrameListener(new IVideoFrameListener() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.5.1
                            @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                            public void onError(String str2, int i, int i2) {
                                CastLogger castLogger2 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onError: MediaRender, userId=");
                                sb2.append(str2);
                                sb2.append(", playerId=");
                                sb2.append(i);
                                sb2.append(", errorCode=");
                                sb2.append(i2);
                                castLogger2.e("RTCEngineImpl", StringBuilderCache.release(sb2));
                                if (i2 == MediaRenderErrorCode.MEDIARENDER_INIT_ERROR) {
                                    CastLogger castLogger3 = RTCEngineImpl.this.mLogger;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("onError: MEDIARENDER_INIT_ERROR, userId=");
                                    sb3.append(str2);
                                    castLogger3.e("RTCEngineImpl", StringBuilderCache.release(sb3));
                                    RTCEngineImpl.this.mRTCEventNotifier.onError(10011001, "MEDIARENDER_INIT_ERROR");
                                    return;
                                }
                                if (i2 == MediaRenderErrorCode.MEDIARENDER_DECODE_ERROR) {
                                    CastLogger castLogger4 = RTCEngineImpl.this.mLogger;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("onError: MEDIARENDER_DECODE_ERROR, userId=");
                                    sb4.append(str2);
                                    castLogger4.e("RTCEngineImpl", StringBuilderCache.release(sb4));
                                    RTCEngineImpl.this.mRTCEventNotifier.onError(10011002, "MEDIARENDER_DECODE_ERROR");
                                    return;
                                }
                                if (i2 == MediaRenderErrorCode.MEDIARENDER_SURFACE_ERROR) {
                                    CastLogger castLogger5 = RTCEngineImpl.this.mLogger;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("onError: MEDIARENDER_SURFACE_ERROR, userId=");
                                    sb5.append(str2);
                                    castLogger5.e("RTCEngineImpl", StringBuilderCache.release(sb5));
                                    RTCEngineImpl.this.mRTCEventNotifier.onError(10011003, "MEDIARENDER_SURFACE_ERROR");
                                    return;
                                }
                                if (i2 != MediaRenderErrorCode.MEDIARENDER_RENDER_ERROR) {
                                    return;
                                }
                                CastLogger castLogger6 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("onError: MEDIARENDER_RENDER_ERROR, userId=");
                                sb6.append(str2);
                                castLogger6.e("RTCEngineImpl", StringBuilderCache.release(sb6));
                                RTCEngineImpl.this.mRTCEventNotifier.onError(10011004, "MEDIARENDER_RENDER_ERROR");
                            }

                            @Override // com.byted.cast.mediacommon.render.IVideoFrameListener
                            public void OnVideoSizeChanged(String str2, int i, int i2, int i3, int i4) {
                                RTCEngineImpl.this.onVideoSizeChanged(str2, i2, i3);
                            }
                        });
                        MediaParameter mediaParameter = MediaParameter.Render_context;
                        iMediaRender.setParameter(mediaParameter, RTCEngineImpl.this.mContext);
                        iMediaRender.setParameter(mediaParameter, RTCEngineImpl.this.mCastContext);
                        iMediaRender.setParameter(MediaParameter.Render_IsOpenJitterBuffer, Boolean.FALSE);
                        iMediaRender.setParameter(MediaParameter.Render_videoLatencyListener, new ILatencyListener() { // from class: com.byted.cast.sdk.core.RTCEngineImpl.5.2
                            @Override // com.byted.cast.mediacommon.render.ILatencyListener
                            public void onRenderIn(String str2, int i, long j, long j2) {
                            }

                            @Override // com.byted.cast.mediacommon.render.ILatencyListener
                            public void onDecodeIn(String str2, int i, long j, long j2) {
                                RTCEngineImpl.this.mVoipEngine.onDecodeIn(str2, j);
                            }

                            @Override // com.byted.cast.mediacommon.render.ILatencyListener
                            public void onDecoded(String str2, int i, long j, long j2) {
                                RTCEngineImpl.this.mVoipEngine.onDecoded(str2, j);
                            }

                            @Override // com.byted.cast.mediacommon.render.ILatencyListener
                            public void onRendered(String str2, int i, long j, long j2) {
                                RTCEngineImpl.this.mVoipEngine.onRendered(str2, j);
                            }
                        });
                        RTCEngineImpl.this.mMediaRenders.put("bytelink-remote-mirror", iMediaRender);
                    } catch (Throwable th) {
                        CastLogger castLogger2 = RTCEngineImpl.this.mLogger;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Create MediaRender FAIL : ");
                        sb2.append(th.toString());
                        castLogger2.e("RTCEngineImpl", StringBuilderCache.release(sb2));
                    }
                }
                RTCEngineImpl.this.startAudioPlayback("bytelink-remote-mirror");
                RTCEngineImpl.this.startVideoPlayback("bytelink-remote-mirror", true);
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onUserLeave(String str, int i) {
                RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                if (rTCEngineImpl.mRoleSource) {
                    cancelRtcCancel();
                    return;
                }
                rTCEngineImpl.stopAudioPlayback("bytelink-remote-mirror");
                RTCEngineImpl.this.stopVideoPlayback("bytelink-remote-mirror");
                RTCEngineImpl rTCEngineImpl2 = RTCEngineImpl.this;
                if (rTCEngineImpl2.mIsMediaRender && rTCEngineImpl2.mMediaRenders.get("bytelink-remote-mirror") != null) {
                    RTCEngineImpl.this.mMediaRenders.remove("bytelink-remote-mirror");
                }
                RTCEngineImpl.this.mRTCEventNotifier.onCancelRequest("bytelink-remote-mirror");
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onAudioFrame(byte[] bArr, long j) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RTC: onAudioFrame length=");
                sb.append(bArr.length);
                sb.append(", pts=");
                sb.append(j);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                if ((!RTCEngineImpl.this.mCallbackDataToUser.booleanValue() || RTCEngineImpl.this.mEnablePlaying.booleanValue()) && j != 0) {
                    RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                    if (rTCEngineImpl.mIsMediaRender) {
                        IMediaRender iMediaRender = rTCEngineImpl.mMediaRenders.get("bytelink-remote-mirror");
                        if (iMediaRender != null && iMediaRender.getAudioState(0) == MediaRenderState.STATE_EXECUTING) {
                            iMediaRender.sendAudioPacket(0, bArr, j);
                            return;
                        }
                        return;
                    }
                    AudioPassivePlayer audioPassivePlayer = rTCEngineImpl.mAudioPassivePlayers.get("bytelink-remote-mirror");
                    if (audioPassivePlayer == null) {
                        return;
                    }
                    audioPassivePlayer.addPcm(bArr, j);
                }
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onVideoFrame(byte[] bArr, long j) {
                CastLogger castLogger = RTCEngineImpl.this.mLogger;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RTC: onVideoFrame pts=");
                sb.append(j);
                castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
                if (!RTCEngineImpl.this.mCallbackDataToUser.booleanValue() || RTCEngineImpl.this.mEnablePlaying.booleanValue()) {
                    int length = bArr.length;
                    RTCSetting.VCODEC_ID vcodec_id = RTCSetting.VCODEC_ID.H264;
                    int iDetectNALType = NAL.detectNALType(new NAL(bArr, length, vcodec_id));
                    RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                    if (rTCEngineImpl.mIsMediaRender) {
                        IMediaRender iMediaRender = rTCEngineImpl.mMediaRenders.get("bytelink-remote-mirror");
                        if (iMediaRender == null) {
                            return;
                        }
                        if (iMediaRender.getVideoState(0) == MediaRenderState.STATE_UNINITIALIZED && RTCEngineImpl.this.mSurfaces.containsKey("bytelink-remote-mirror")) {
                            if (iDetectNALType == 7) {
                                SPS spsParse = RTCEngineImpl.this.mGolomb.Parse(bArr, vcodec_id);
                                VideoParameter videoParameter = new VideoParameter();
                                videoParameter.codecId = CodecId.H264;
                                videoParameter.width = spsParse.width;
                                videoParameter.height = spsParse.height;
                                iMediaRender.setSurface(0, RTCEngineImpl.this.mSurfaces.get("bytelink-remote-mirror"));
                                iMediaRender.setVideoParameter(0, videoParameter);
                                iMediaRender.startVideoPlayer(0);
                            } else {
                                CastLogger castLogger2 = RTCEngineImpl.this.mLogger;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("need sps, this frame is ");
                                sb2.append(iDetectNALType);
                                castLogger2.w("RTCEngineImpl", StringBuilderCache.release(sb2));
                                RTCEngineImpl.this.mLogger.i("RTCEngineImpl", "RTC: onVideoFrame: requestRemoteVideoKeyFrame");
                                IRemoteMirrorConnector iRemoteMirrorConnector = RTCEngineImpl.this.mRemoteMirrorConnector;
                                if (iRemoteMirrorConnector != null) {
                                    iRemoteMirrorConnector.requestRemoteVideoKeyFrame();
                                }
                            }
                        } else if (!RTCEngineImpl.this.mSurfaces.containsKey("bytelink-remote-mirror")) {
                            RTCEngineImpl.this.mLogger.w("RTCEngineImpl", "no surface");
                        }
                        if (iMediaRender.getVideoState(0) == MediaRenderState.STATE_EXECUTING) {
                            iMediaRender.sendVideoPacket(0, bArr, j);
                            return;
                        }
                        return;
                    }
                    VideoPlayer videoPlayer = rTCEngineImpl.mVideoPlayers.get("bytelink-remote-mirror");
                    if (videoPlayer == null) {
                        return;
                    }
                    CastLogger castLogger3 = RTCEngineImpl.this.mLogger;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onVideoFrame, player.isInit():");
                    sb3.append(videoPlayer.isInit());
                    sb3.append(", surface:");
                    sb3.append(RTCEngineImpl.this.mSurfaces.get("bytelink-remote-mirror"));
                    castLogger3.v("RTCEngineImpl", StringBuilderCache.release(sb3));
                    if (!videoPlayer.isInit() && iDetectNALType == 7) {
                        Surface surface = RTCEngineImpl.this.mSurfaces.get("bytelink-remote-mirror");
                        CastLogger castLogger4 = RTCEngineImpl.this.mLogger;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("onVideoFrame, player.isInit():");
                        sb4.append(videoPlayer.isInit());
                        sb4.append(", userId:");
                        sb4.append("bytelink-remote-mirror");
                        sb4.append(", surface:");
                        sb4.append(surface);
                        castLogger4.i("RTCEngineImpl", StringBuilderCache.release(sb4));
                        if (surface != null) {
                            videoPlayer.init(surface, vcodec_id, bArr);
                            RTCEngineImpl.this.mLogger.i("RTCEngineImpl", "RTC: onVideoFrame: requestRemoteVideoKeyFrame");
                            IRemoteMirrorConnector iRemoteMirrorConnector2 = RTCEngineImpl.this.mRemoteMirrorConnector;
                            if (iRemoteMirrorConnector2 != null) {
                                iRemoteMirrorConnector2.requestRemoteVideoKeyFrame();
                            }
                            videoPlayer.queueBuffer(bArr, j);
                            return;
                        }
                        CastLogger castLogger5 = RTCEngineImpl.this.mLogger;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("RTC: onVideoFrame pts=");
                        sb5.append(j);
                        sb5.append("  no surface");
                        castLogger5.d("RTCEngineImpl", StringBuilderCache.release(sb5));
                        return;
                    }
                    if (videoPlayer.isInit()) {
                        videoPlayer.queueBuffer(bArr, j);
                        return;
                    }
                    CastLogger castLogger6 = RTCEngineImpl.this.mLogger;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("RTC: onVideoFrame pts=");
                    sb6.append(j);
                    sb6.append("  drop");
                    castLogger6.d("RTCEngineImpl", StringBuilderCache.release(sb6));
                }
            }

            @Override // com.byted.cast.sdk.core.rtc.IRemoteMirrorCallback
            public void onJoinRoomResult(String str, String str2, int i) {
                if (i != 0) {
                    IRemoteMirrorConnector iRemoteMirrorConnector = RTCEngineImpl.this.mRemoteMirrorConnector;
                    if (iRemoteMirrorConnector != null) {
                        iRemoteMirrorConnector.leaveRoom();
                    }
                    RTCEngineImpl rTCEngineImpl = RTCEngineImpl.this;
                    rTCEngineImpl.mRemoteMirrorJoined = false;
                    if (rTCEngineImpl.mRoleSource) {
                        rTCEngineImpl.mRTCEventNotifier.onDisconnect(RTCEngine.ExitReason.REASON_KICK_OUT, "rtc_join");
                        RTCEngineImpl.this.mRTCEventNotifier.onMonitorEvent("rtclink_source_join_failure", "");
                        return;
                    } else {
                        rTCEngineImpl.mRTCEventNotifier.onDisconnect("bytelink-remote-mirror", RTCEngine.ExitReason.REASON_FATAL_ERROR, "rtc_join");
                        RTCEngineImpl.this.mRTCEventNotifier.onMonitorEvent("rtclink_sink_join_failure", "");
                        return;
                    }
                }
                RTCEngineImpl rTCEngineImpl2 = RTCEngineImpl.this;
                rTCEngineImpl2.mRemoteMirrorJoined = true;
                if (rTCEngineImpl2.mRoleSource) {
                    rTCEngineImpl2.mRTCEventNotifier.onConnectSuccess(rTCEngineImpl2.mSetting.getScreenProfile().getWidth(), RTCEngineImpl.this.mSetting.getScreenProfile().getHeight(), RTCEngineImpl.this.mSetting.getScreenProfile().getFps());
                    RTCEngineImpl.this.mRTCEventNotifier.onMonitorEvent("rtclink_source_join_success", "");
                } else {
                    rTCEngineImpl2.mLogger.i("RTCEngineImpl", "RTC: onJoinRoomResult: invoke onConnect");
                    RTCEngineImpl.this.mRTCEventNotifier.onConnect("bytelink-remote-mirror", str2);
                    RTCEngineImpl.this.mRTCEventNotifier.onMonitorEvent("rtclink_sink_join_success", "");
                }
            }
        };
        this.mCastContext = castContext;
        this.mVoipEngine = new VoipEngine(this.mCastContext);
        this.mLogger = ContextManager.getLogger(this.mCastContext);
        this.mMonitor = ContextManager.getMonitor(this.mCastContext);
        this.mRTCEventNotifier = new RTCEventNotifier(iRTCEngineEventListener);
        this.mContext = context;
        this.mRoleSource = z;
        this.mSetting = rTCSetting;
        MediaSetting mediaSetting = new MediaSetting(false, false);
        this.mMediaSetting = mediaSetting;
        mediaSetting.getAudioProfile().setHwNSEnabled(true);
        this.mMediaSetting.getAudioProfile().setHwAECEnabled(true);
        this.mMediaSetting.getAudioProfile().setAudioEnablePause(false);
        this.mLogger.i("RTCEngineImpl", "RTCEngineImpl: isEnableSourceOpengl=" + this.mSetting.isEnableSourceOpengl());
        this.mMediaSetting.getVideoProfile().enableOpenGL(this.mSetting.isEnableSourceOpengl());
        this.mMediaSetting.setConfig(ContextManager.getConfigManager(castContext).getInitConfig());
        this.mMediaSetting.getVideoProfile().setFrameInterval(10);
        this.mMediaSetting.getVideoProfile().enableModifyFps(true);
        this.mMediaSetting.getVideoProfile().enableSetMaxFps(false);
        if (this.mRoleSource) {
            createMediaRecorderCallback();
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.cast.capture.ByteMediaRecorder");
                this.mMediaRecorder = (IMediaRecorder) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("getInstance", Context.class, MediaSetting.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{this.mContext, this.mMediaSetting});
            } catch (Throwable th) {
                this.mMediaRecorder = null;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("RTCEngineImpl: ByteMediaRecorder Not Found! ");
                sb.append(th.toString());
                Logger.e("RTCEngineImpl", StringBuilderCache.release(sb));
            }
            if (this.mMediaRecorder != null) {
                IMediaRecorder.CC.addLoggerCallback(this.mLogger);
            }
        }
        this.mVoipEngine.create(rTCSetting);
        this.mVoipEngine.setOnVoipEngineListener(this);
        if (this.mSetting.getAudioProfile().isEnabled() && !this.mSetting.isbEnableAudioCallback()) {
            this.mAudioActivePlayer = new AudioActivePlayer(this, this.mCastContext);
        }
        this.mVoipEngine.setVideoProfile(this.mSetting.getVideoProfile());
        this.mVoipEngine.setScreenProfile(this.mSetting.getScreenProfile());
        this.mVoipEngine.setAudioProfile(this.mSetting.getAudioProfile());
        registerServices(context);
        this.mLogger.i("RTCEngineImpl", "RTCEngineImpl: gitInfo=1.5dccba2");
    }

    @Override // com.byted.cast.sdk.render.audio.IAudioListener
    public void onAudioOutput(String str, byte[] bArr, int i, int i2, int i3, int i4, long j) {
        IAudioDataListener iAudioDataListener = this.mAudioDataListener;
        if (iAudioDataListener != null) {
            iAudioDataListener.onAudioOutput(str, bArr, i, i2, i3, i4, j);
        }
    }

    public void doInputScreenFrame(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4, int i5) {
        this.mVoipEngine.inputScreenFrame(bArr, i, i2, i3, videoFormat, j, i4, i5);
    }

    public void inputVideoViaRTC(byte[] bArr, int i, int i2, int i3, MediaSetting.VideoFormat videoFormat, long j, int i4, int i5) {
        boolean zSendVideoFrame;
        IRemoteMirrorConnector iRemoteMirrorConnector = this.mRemoteMirrorConnector;
        if (iRemoteMirrorConnector == null) {
            zSendVideoFrame = false;
        } else {
            zSendVideoFrame = iRemoteMirrorConnector.sendVideoFrame(bArr, this.mVideoCodecInfo, i, i2, i3, j, i4, i5);
        }
        CastLogger castLogger = this.mLogger;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTC: inputVideoViaRTC: ret=");
        sb.append(zSendVideoFrame);
        sb.append(" dataLen=");
        sb.append(i);
        sb.append(" width=");
        sb.append(i2);
        sb.append(" height=");
        sb.append(i3);
        sb.append(" timestamp=");
        sb.append(j);
        sb.append(" rotation=");
        sb.append(i4);
        sb.append(" idr=");
        sb.append(i5);
        castLogger.d("RTCEngineImpl", StringBuilderCache.release(sb));
    }
}
