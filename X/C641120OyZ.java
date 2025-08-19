package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.GlobalProxyLancet;
import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TimeUtils;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.live.MixedStreamType;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioVADType;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkDetectionStopReason;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.utils.LogUtil;
import java.nio.ByteBuffer;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OyZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C641120OyZ extends IRTCEngineEventHandler {
    public final /* synthetic */ C641090OyW a;

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTimeSynchronized() {
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 37, 0L, new Object[0]);
    }

    public C641120OyZ(C641090OyW c641090OyW) {
        this.a = c641090OyW;
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSimulcastSubscribeFallback(RemoteStreamSwitch remoteStreamSwitch) {
        AVLog.debugTrace(new Object[0]);
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioAEDStateUpdate(AudioAEDType audioAEDType) {
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 29, 0L, audioAEDType);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioRouteChanged(AudioRoute audioRoute) {
        AVLog.debugTrace(audioRoute.toString());
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioVADStateUpdate(AudioVADType audioVADType) {
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 28, 0L, audioVADType);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        AVLog.debugTrace(0);
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionStopped(NetworkDetectionStopReason networkDetectionStopReason) {
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW, 31, 0L, networkDetectionStopReason);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onError(int i) {
        AVLog.debugTrace(Integer.valueOf(i));
        this.a.LJLLLLLL.LIZIZ(i);
        C641090OyW c641090OyW = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, code: ");
        sb.append(i);
        c641090OyW.LJLLLL.LJJZ(c641090OyW, -3, i, new Exception(StringBuilderCache.release(sb)));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkTypeChanged(int i) {
        AVLog.debugTrace(Integer.valueOf(i));
        this.a.LJLLLLLL.LIZJ(i);
        final C640610Oxk c640610Oxk = this.a.LJII;
        if (c640610Oxk != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            final String strRelease = StringBuilderCache.release(sb);
            c640610Oxk.getClass();
            final long jCurrentTimeMillis = System.currentTimeMillis();
            C640690Oxs.LJ(new Runnable() { // from class: X.0Oit
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_network_changed");
                    if (jSONObjectLIZ == null) {
                        return;
                    }
                    try {
                        jSONObjectLIZ.put("access", strRelease);
                        c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$18", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                    }
                }
            });
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onWarning(int i) {
        AVLog.debugTrace(Integer.valueOf(i));
        this.a.LJLLLLLL.LJIIIZ(i);
        C641090OyW c641090OyW = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWarning, code: ");
        sb.append(i);
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 6, i, StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        AVLog.debugTrace(remoteStreamKey.getUserId(), remoteStreamKey.getRoomId());
        this.a.LJLLLLLL.getClass();
        if (remoteStreamKey.getUserId().equals(this.a.LJJJJZI)) {
            AVLog.iow("ClientImpl", "Received my onFirstRemoteAudioFrame");
            return;
        }
        this.a.LJII.LJIIJ(remoteStreamKey.getUserId(), true);
        String str = InterfaceC630700Ohl.LIZ;
        C641090OyW c641090OyW = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW, 10, 0L, remoteStreamKey.getUserId(), str);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        boolean z;
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        int i = c641090OyW.LJIIJJI.LJJIIJ;
        if (i <= 0) {
            i = 30;
        }
        String[] strArr = new String[1];
        boolean[] zArr = new boolean[1];
        int[] iArr = new int[1];
        int[] iArr2 = new int[1];
        StreamIndex streamIndex = StreamIndex.STREAM_INDEX_MAIN;
        if (c641090OyW.LJLI) {
            streamIndex = StreamIndex.STREAM_INDEX_3RD;
        }
        boolean z2 = false;
        for (int i2 = 0; i2 < localAudioPropertiesInfoArr.length; i2++) {
            LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr[i2];
            if (localAudioPropertiesInfo.streamIndex == streamIndex) {
                C641090OyW c641090OyW2 = this.a;
                int i3 = localAudioPropertiesInfo.audioPropertiesInfo.linearVolume;
                c641090OyW2.getClass();
                if (i3 > i) {
                    z = true;
                } else {
                    z = false;
                }
                c641090OyW2.LJJLIIIJJIZ = z;
                String str = c641090OyW2.LJJJJZI;
                strArr[0] = str;
                zArr[0] = z;
                iArr[0] = i3;
                boolean zLJIJ = c641090OyW2.LJIJ(str);
                C641090OyW c641090OyW3 = this.a;
                boolean z3 = c641090OyW3.LJJLIIIJJIZ;
                if (zLJIJ != z3) {
                    z2 = true;
                }
                ((ConcurrentHashMap) c641090OyW3.LJJIJ).put(c641090OyW3.LJJJJZI, Boolean.valueOf(z3));
                C641090OyW c641090OyW4 = this.a;
                ((ConcurrentHashMap) c641090OyW4.LJJIJIIJI).put(c641090OyW4.LJJJJZI, Boolean.valueOf(c641090OyW4.LJJLIIIJJIZ));
                iArr2[0] = localAudioPropertiesInfoArr[i2].audioPropertiesInfo.vad;
            }
        }
        this.a.LJJ(z2);
        C641090OyW c641090OyW5 = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW5.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW5, 9, 0L, strArr, zArr, iArr, iArr2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReportEx(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr) {
        boolean z;
        boolean z2;
        String str;
        this.a.LJLLLLLL.getClass();
        int length = remoteAudioPropertiesInfoArr.length;
        String[] strArr = new String[length];
        boolean[] zArr = new boolean[length];
        int[] iArr = new int[length];
        int i = this.a.LJIIJJI.LJJIIJ;
        if (i <= 0) {
            i = 30;
        }
        int[] iArr2 = new int[length];
        HashSet hashSet = new HashSet();
        boolean z3 = false;
        for (int i2 = 0; i2 < length; i2++) {
            RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = remoteAudioPropertiesInfoArr[i2];
            String userId = remoteAudioPropertiesInfo.streamKey.getUserId();
            hashSet.add(userId);
            int i3 = remoteAudioPropertiesInfo.audioPropertiesInfo.linearVolume;
            if (i3 >= i) {
                z2 = true;
            } else {
                z2 = false;
            }
            strArr[i2] = userId;
            zArr[i2] = z2;
            iArr[i2] = i3;
            if (this.a.LJIJI(userId) != z2) {
                z3 = true;
            }
            ((ConcurrentHashMap) this.a.LJJIJIIJI).put(userId, Boolean.valueOf(z2));
            if (z3) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userId);
                sb.append(" is ");
                if (z2) {
                    str = "talking";
                } else {
                    str = "not talking";
                }
                sb.append(str);
                objArr[0] = StringBuilderCache.release(sb);
                AVLog.debugTrace(objArr);
            }
            iArr2[i2] = remoteAudioPropertiesInfo.audioPropertiesInfo.vad;
        }
        boolean zLJIIL = C641090OyW.LJIIL(this.a.LJJIJIIJI, hashSet);
        C641090OyW c641090OyW = this.a;
        if (!z3 && !zLJIIL) {
            z = false;
        } else {
            z = true;
        }
        c641090OyW.LJJ(z);
        C641090OyW c641090OyW2 = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW2.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW2, 25, 0L, strArr, zArr, iArr, iArr2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLogReport(String str, JSONObject jSONObject) {
        this.a.LJLLLLLL.getClass();
        this.a.LIZIZ.LJ(str, jSONObject);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartAudioCapture(String str, String str2) {
        AVLog.debugTrace(str2, Boolean.TRUE);
        this.a.LJLLLLLL.getClass();
        this.a.LJII.LJIIL(1, "onUserStartAudioCapture", str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStartVideoCapture(String str, String str2) {
        AVLog.debugTrace(str2, Boolean.TRUE);
        this.a.LJLLLLLL.getClass();
        this.a.LJII.LJIIL(1, "onUserStartVideoCapture", str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopAudioCapture(String str, String str2) {
        AVLog.debugTrace(str2, Boolean.FALSE);
        this.a.LJLLLLLL.getClass();
        this.a.LJII.LJIIL(0, "onUserStopAudioCapture", str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserStopVideoCapture(String str, String str2) {
        AVLog.debugTrace(str2, Boolean.FALSE);
        this.a.LJLLLLLL.getClass();
        this.a.LJII.LJIIL(0, "onUserStopVideoCapture", str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        AVLog.debugTrace(Integer.valueOf(videoFrameInfo.getWidth()), Integer.valueOf(videoFrameInfo.getHeight()));
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onUserMessageReceivedOutsideRoom(String str, String str2) {
        AVLog.debugTrace(str, str2);
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 507, 0L, str, str2);
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onConnectionStateChanged(int i, int i2) {
        AVLog.debugTrace(Integer.valueOf(i), Integer.valueOf(i2));
        this.a.LJLLLLLL.LIZ(i, i2);
        C641090OyW c641090OyW = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
        if (interfaceC316300CLh != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConnectionStateChanged: state ");
            sb.append(i);
            sb.append(", reason ");
            sb.append(i2);
            interfaceC316300CLh.LJJLJLI(c641090OyW, 6, i, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoSizeChanged(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        AVLog.debugTrace(remoteStreamKey.getUserId(), Integer.valueOf(videoFrameInfo.getWidth()), Integer.valueOf(videoFrameInfo.getHeight()));
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 19, 0L, remoteStreamKey.getUserId(), Integer.valueOf(videoFrameInfo.getWidth()), Integer.valueOf(videoFrameInfo.getHeight()));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
        boolean z;
        boolean z2;
        String str;
        this.a.LJLLLLLL.getClass();
        int length = remoteAudioPropertiesInfoArr.length;
        String[] strArr = new String[length];
        boolean[] zArr = new boolean[length];
        int[] iArr = new int[length];
        int i2 = this.a.LJIIJJI.LJJIIJ;
        if (i2 <= 0) {
            i2 = 30;
        }
        int[] iArr2 = new int[length];
        HashSet hashSet = new HashSet();
        boolean z3 = false;
        for (int i3 = 0; i3 < length; i3++) {
            RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = remoteAudioPropertiesInfoArr[i3];
            String userId = remoteAudioPropertiesInfo.streamKey.getUserId();
            hashSet.add(userId);
            int i4 = remoteAudioPropertiesInfo.audioPropertiesInfo.linearVolume;
            if (i4 >= i2) {
                z2 = true;
            } else {
                z2 = false;
            }
            strArr[i3] = userId;
            zArr[i3] = z2;
            iArr[i3] = i4;
            if (this.a.LJIJ(userId) != z2) {
                z3 = true;
            }
            ((ConcurrentHashMap) this.a.LJJIJ).put(userId, Boolean.valueOf(z2));
            if (z3) {
                Object[] objArr = new Object[1];
                StringBuilder sb = StringBuilderCache.get();
                sb.append(userId);
                sb.append(" is ");
                if (z2) {
                    str = "talking";
                } else {
                    str = "not talking";
                }
                sb.append(str);
                objArr[0] = StringBuilderCache.release(sb);
                AVLog.debugTrace(objArr);
            }
            iArr2[i3] = remoteAudioPropertiesInfo.audioPropertiesInfo.vad;
        }
        boolean zLJIIL = C641090OyW.LJIIL(this.a.LJJIJ, hashSet);
        C641090OyW c641090OyW = this.a;
        if (!z3 && !zLJIIL) {
            z = false;
        } else {
            z = true;
        }
        c641090OyW.LJJ(z);
        C641090OyW c641090OyW2 = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW2.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW2, 9, 0L, strArr, zArr, iArr, iArr2);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer) {
        C639920Owd c639920Owd;
        Set<String> set;
        this.a.getClass();
        if (byteBuffer != null && !byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.capacity());
            byteBufferAllocateDirect.position(0);
            byteBufferAllocateDirect.put(byteBuffer);
            byteBuffer.rewind();
            byteBufferAllocateDirect.position(0);
            byteBuffer = byteBufferAllocateDirect;
        }
        TimeUtils.nanoTime();
        C640670Oxq c640670Oxq = this.a.LIZIZ;
        if (c640670Oxq != null && (c639920Owd = c640670Oxq.LIZIZ) != null && c639920Owd.LIZ() != null) {
            String stringFromByteBuffer = EffectWrapper.AlgorithmResult.parseStringFromByteBuffer(0, byteBuffer);
            if (stringFromByteBuffer != null) {
                try {
                    if (new JSONObject(stringFromByteBuffer).has("ktv_sei")) {
                        C641020OyP c641020OyP = this.a.LJIIJJI;
                        if (c641020OyP.LJJJJ && c641020OyP.LIZIZ()) {
                            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(stringFromByteBuffer.getBytes().length);
                            byteBufferAllocateDirect2.put(stringFromByteBuffer.getBytes());
                            byteBufferAllocateDirect2.rewind();
                            C641090OyW c641090OyW = this.a;
                            c641090OyW.LIZIZ.LJI(9999, c641090OyW.LJJJJZI, byteBufferAllocateDirect2);
                        }
                        C641090OyW c641090OyW2 = this.a;
                        if (c641090OyW2.LJJLIIJ && (set = c641090OyW2.LJJLIIIJL) != null) {
                            if (((HashSet) set).contains(remoteStreamKey.getUserId())) {
                                return;
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$45", "onSEIMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            C641090OyW c641090OyW3 = this.a;
            int iLJII = c641090OyW3.LIZIZ.LJII(c641090OyW3.LJJJJZI);
            C641090OyW c641090OyW4 = this.a;
            c641090OyW4.LIZIZ.LJI(iLJII, c641090OyW4.LJJJJZI, byteBuffer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onFirstRemoteVideoFrameDecoded(final RemoteStreamKey remoteStreamKey, final VideoFrameInfo videoFrameInfo) throws JSONException {
        TextureView textureView;
        AVLog.debugTrace(remoteStreamKey.getUserId(), Integer.valueOf(videoFrameInfo.getWidth()), Integer.valueOf(videoFrameInfo.getHeight()), 0);
        AVLog.ioi("ClientImpl", "onFirstRemoteVideoFrame");
        this.a.LJLLLLLL.getClass();
        if (remoteStreamKey.getUserId().equals(this.a.LJJJJZI)) {
            AVLog.iow("ClientImpl", "Received my onFirstRemoteVideoFrame");
            return;
        }
        this.a.LJII.LJIIJ(remoteStreamKey.getUserId(), false);
        if (!((ConcurrentHashMap) this.a.LJJIIJZLJL).containsKey(remoteStreamKey.getUserId())) {
            ((ConcurrentHashMap) this.a.LJJIIJZLJL).put(remoteStreamKey.getUserId(), Long.valueOf(System.currentTimeMillis()));
        }
        if (this.a.LJIIZILJ != null) {
            C640690Oxs.LJFF(new Runnable() { // from class: X.0OxQ
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:24:0x0087  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() throws org.json.JSONException {
                    /*
                        Method dump skipped, instructions count: 471
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC640410OxQ.run():void");
                }
            });
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mVideoSinkFactory is null [");
        sb.append(this);
        sb.append("]");
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb));
        if (this.a.LJIIJJI.LJIIL == Config.ViewType.SURFACE_VIEW) {
            SurfaceView surfaceView = new SurfaceView(this.a.LJIIJJI.LIZIZ);
            surfaceView.setZOrderMediaOverlay(false);
            this.a.LIZJ.setRemoteVideoCanvas(new RemoteStreamKey(this.a.LJJLIIIJJI, remoteStreamKey.getUserId(), StreamIndex.STREAM_INDEX_MAIN), new VideoCanvas(surfaceView, 1));
            textureView = surfaceView;
        } else {
            TextureView textureView2 = new TextureView(this.a.LJIIJJI.LIZIZ);
            this.a.LIZJ.setRemoteVideoCanvas(new RemoteStreamKey(this.a.LJJLIIIJJI, remoteStreamKey.getUserId(), StreamIndex.STREAM_INDEX_MAIN), new VideoCanvas(textureView2, 1));
            textureView = textureView2;
        }
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 11, 0L, remoteStreamKey.getUserId(), textureView, Integer.valueOf(this.a.LIZIZ.LJII(remoteStreamKey.getUserId())), Integer.valueOf(videoFrameInfo.getWidth()), Integer.valueOf(videoFrameInfo.getHeight()));
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "rtc_first_remote_video_msg_sent");
            jSONObject.put("rtc_channel_id", this.a.LJ.LIZLLL);
            jSONObject.put("timestamp", System.currentTimeMillis());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.ClientImpl$45", "ofirrem1vifradec5", "java/lang/Exception", ProfileManager.VERSION);
        }
        C640690Oxs.LJ(new Runnable() { // from class: X.0ObP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AVLog.logKibana(4, "ClientImpl", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
            }
        });
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MSG_INFO_FIRST_REMOTE_VIDEO with rtc render video internal: uid ");
        sb2.append(remoteStreamKey.getUserId());
        sb2.append(", view ");
        sb2.append(textureView);
        sb2.append(", width ");
        sb2.append(videoFrameInfo.getWidth());
        sb2.append(", height ");
        sb2.append(videoFrameInfo.getHeight());
        AVLog.ioi("ClientImpl", StringBuilderCache.release(sb2));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        AVLog.debugTrace(localVideoStreamState, localVideoStreamError);
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        AVLog.debugTrace(remoteStreamKey.getUserId(), remoteVideoState);
        this.a.LJLLLLLL.getClass();
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onAudioDeviceWarning(String str, AudioDeviceType audioDeviceType, int i) {
        super.onAudioDeviceWarning(str, audioDeviceType, i);
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 32, 0L, Integer.valueOf(audioDeviceType.value()), str, Integer.valueOf(i));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoginResult(String str, int i, int i2) {
        AVLog.debugTrace(str, Integer.valueOf(i), Integer.valueOf(i2));
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 506, i, str, Integer.valueOf(i2));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onStreamSyncInfoReceived(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
        AVLog.debugTrace(remoteStreamKey.getUserId(), remoteStreamKey.getRoomId());
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW, 17, 0L, remoteStreamKey, syncInfoStreamType, byteBuffer);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onLoggerMessage(LogUtil.LogLevel logLevel, String str, Throwable th) {
        this.a.LJLLLLLL.getClass();
        int i = C642300P1d.LIZJ[logLevel.ordinal()];
        int i2 = 2;
        if (i != 1) {
            if (i != 2) {
                i2 = 4;
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return;
                        } else {
                            i2 = 6;
                        }
                    } else {
                        i2 = 5;
                    }
                }
            } else {
                i2 = 3;
            }
        }
        AVLog.ILogFilter logIODevice = AVLog.getLogIODevice();
        if (logIODevice != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[");
            sb.append(i2);
            sb.append("] ");
            sb.append(str);
            logIODevice.print(5, "BYTE_RTC", StringBuilderCache.release(sb), th);
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public void onMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        if (mixedStreamTaskInfo.getTargetType() == MixedStreamPushTargetType.PUSH_TO_CDN && this.a.LJIIL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mix event: ");
            sb.append(mixedStreamTaskEvent.toString());
            sb.append(", taskId: ");
            sb.append(mixedStreamTaskInfo.getTaskId());
            sb.append(", error: ");
            sb.append(mixedStreamTaskErrorCode.toString());
            sb.append(", mixType: MIXED_STREAM_TYPE_BY_SERVER");
            this.a.LJIIL.onStreamMixEvent(mixedStreamTaskInfo.getTaskId(), mixedStreamTaskEvent, StringBuilderCache.release(sb), mixedStreamTaskErrorCode, MixedStreamType.MIXED_STREAM_TYPE_BY_SERVER.value());
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPushPublicStreamResult(String str, final String str2, PublicStreamErrorCode publicStreamErrorCode) {
        AVLog.debugTrace(str2, publicStreamErrorCode);
        this.a.LJLLLLLL.getClass();
        final C640610Oxk c640610Oxk = this.a.LJII;
        final int iValue = publicStreamErrorCode.value();
        c640610Oxk.getClass();
        final long jCurrentTimeMillis = System.currentTimeMillis();
        C640690Oxs.LJ(new Runnable() { // from class: X.0Orf
            public CallbackRunnable _d_p;
            public final /* synthetic */ String b = "onPushPublicStreamResult";

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                JSONObject jSONObjectLIZ = c640610Oxk.LIZ(jCurrentTimeMillis, "rtc_engine_callback");
                if (jSONObjectLIZ == null) {
                    return;
                }
                try {
                    jSONObjectLIZ.put("message", this.b).put("publicStreamId", str2).put("errCode", iValue);
                    c640610Oxk.LJIIZILJ(jSONObjectLIZ);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.liv6.sta4.InteractLogService$35", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    AVLog.ioe("live_client_monitor_log", String.valueOf(e));
                }
            }
        });
        C641090OyW c641090OyW = this.a;
        c641090OyW.LJLLLL.LJJLJLI(c641090OyW, 501, 0L, str2, Integer.valueOf(publicStreamErrorCode.value()));
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onPerformanceAlarms(PerformanceAlarmMode performanceAlarmMode, String str, PerformanceAlarmReason performanceAlarmReason, SourceWantedData sourceWantedData) {
        AVLog.debugTrace(new Object[0]);
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 12, Integer.valueOf(sourceWantedData.width), Integer.valueOf(sourceWantedData.height), Integer.valueOf(sourceWantedData.frameRate));
        }
        C641090OyW c641090OyW2 = this.a;
        C640450OxU c640450OxU = c641090OyW2.LJLLLL;
        if (c640450OxU != null) {
            c640450OxU.LJJLJLI(c641090OyW2, 13, 0L, Integer.valueOf(sourceWantedData.width), Integer.valueOf(sourceWantedData.height), Integer.valueOf(sourceWantedData.frameRate));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onVideoSolutionDescription(int i, int i2, int i3, int i4, int i5) {
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 34, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionResult(NetworkDetectionLinkType networkDetectionLinkType, int i, int i2, double d, int i3, int i4) {
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC316300CLh interfaceC316300CLh = c641090OyW.LJJJZ;
        if (interfaceC316300CLh != null) {
            interfaceC316300CLh.LJJLJLI(c641090OyW, 30, 0L, networkDetectionLinkType, Integer.valueOf(i), Integer.valueOf(i2), Double.valueOf(d), Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
    public final void onNetworkDetectionDuringTheCallResult(int i, float f, int i2, int i3, float f2, int i4) {
        this.a.LJLLLLLL.getClass();
        C641090OyW c641090OyW = this.a;
        InterfaceC640760Oxz interfaceC640760Oxz = c641090OyW.LJJIL;
        if (interfaceC640760Oxz != null) {
            ((C640750Oxy) interfaceC640760Oxz).LIZ(c641090OyW, c641090OyW.LJJJJZI, 33, Integer.valueOf(i), Float.valueOf(f), Integer.valueOf(i2), Integer.valueOf(i3), Float.valueOf(f2), Integer.valueOf(i4));
        }
    }
}
