package X;

import android.media.MediaCodecInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.codec.MediaCodecUtils;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.utils.UrlUtils;
import com.ss.avframework.utils.TimeUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0OZI, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0OZI {
    public LiveStreamBuilder LIZ;
    public String LIZIZ;
    public long LIZJ;
    public LiveStreamLogService LJ;
    public boolean LIZLLL = true;
    public final AtomicInteger LJFF = new AtomicInteger(1);

    public final String LIZJ() {
        String str = this.LIZIZ;
        if (str == null) {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        try {
            return str.substring(0, str.lastIndexOf(47) + 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ieslivestreamsdk.t.LiveCoreAdaption", "grtmtcur", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public final String LIZLLL() {
        if (!TextUtils.isEmpty(this.LIZ.getStreamId())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.getStreamId());
            sb.append(".");
            sb.append(this.LIZJ);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public final void LJFF() {
        final int videoWidth;
        final int videoHeight;
        final LiveStreamLogService liveStreamLogService = this.LJ;
        if (liveStreamLogService != null) {
            final int i = this.LJFF.get();
            if (liveStreamLogService.i != 0) {
                final long j = liveStreamLogService.z;
                final long jCurrentTimeMillis = System.currentTimeMillis();
                LiveCore.Builder builder = liveStreamLogService.K;
                if (builder != null) {
                    videoWidth = builder.getVideoWidth();
                } else {
                    videoWidth = 0;
                }
                LiveCore.Builder builder2 = liveStreamLogService.K;
                if (builder2 != null) {
                    videoHeight = builder2.getVideoHeight();
                } else {
                    videoHeight = 0;
                }
                liveStreamLogService.a.post(new Runnable() { // from class: X.0Oav
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ boolean e = false;
                    public final /* synthetic */ String g = "CallStop";

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        int i2;
                        int i3;
                        long j2;
                        JSONObject jSONObjectLIZJ = liveStreamLogService.LIZJ(jCurrentTimeMillis);
                        if (jSONObjectLIZJ != null) {
                            try {
                                JSONObject jSONObjectPut = jSONObjectLIZJ.put("event_key", "connect_end").put("state", i);
                                liveStreamLogService.getClass();
                                JSONObject jSONObjectPut2 = jSONObjectPut.put("reconnect_count", 0).put("width", videoWidth).put("height", videoHeight);
                                if (this.e) {
                                    i2 = CameraPositionSearchWaitTime.DEFAULT;
                                } else {
                                    i2 = liveStreamLogService.x;
                                }
                                JSONObject jSONObjectPut3 = jSONObjectPut2.put("error_code", i2);
                                if (this.e) {
                                    i3 = 0;
                                } else {
                                    i3 = liveStreamLogService.y;
                                }
                                JSONObject jSONObjectPut4 = jSONObjectPut3.put("error_count", i3);
                                liveStreamLogService.getClass();
                                JSONObject jSONObjectPut5 = jSONObjectPut4.put("rate_adjust_times", 0);
                                liveStreamLogService.getClass();
                                JSONObject jSONObjectPut6 = jSONObjectPut5.put("rate_adjust_up_times", 0);
                                liveStreamLogService.getClass();
                                liveStreamLogService.getClass();
                                JSONObject jSONObjectPut7 = jSONObjectPut6.put("rate_adjust_down_times", 0);
                                liveStreamLogService.getClass();
                                JSONObject jSONObjectPut8 = jSONObjectPut7.put("fps_adjust_times", 0).put("send_package_slow_times", liveStreamLogService.p);
                                if (this.e) {
                                    j2 = (liveStreamLogService.E + 1) * 1000;
                                } else {
                                    j2 = jCurrentTimeMillis - liveStreamLogService.i;
                                }
                                JSONObject jSONObjectPut9 = jSONObjectPut8.put("push_duration", j2).put("push_stream_count", j);
                                String str = this.g;
                                if (str == null) {
                                    str = "Unknown";
                                }
                                jSONObjectPut9.put("stop_reason", str);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("omx_info", MediaCodecUtils.getOmxInfo());
                                MediaCodecInfo currentVideoCodec = MediaCodecUtils.getCurrentVideoCodec();
                                if (currentVideoCodec != null) {
                                    jSONObject.put("cur_video_omx", currentVideoCodec.getName());
                                }
                                MediaCodecInfo currentAudioCodec = MediaCodecUtils.getCurrentAudioCodec();
                                if (currentAudioCodec != null) {
                                    jSONObject.put("cur_audio_omx", currentAudioCodec.getName());
                                }
                                jSONObjectLIZJ.put("message", jSONObject);
                                liveStreamLogService.getClass();
                                liveStreamLogService.LIZ(jSONObjectLIZJ);
                                liveStreamLogService.h.uploadLog(jSONObjectLIZJ);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$15", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            LiveStreamLogService liveStreamLogService2 = liveStreamLogService;
                            liveStreamLogService2.i = 0L;
                            liveStreamLogService2.x = CameraPositionSearchWaitTime.DEFAULT;
                            liveStreamLogService2.y = 0;
                            liveStreamLogService2.z = 0L;
                        }
                    }
                });
            }
            QmiHandler.removeMessages2(this.LJ.e, 104);
            LiveStreamLogService liveStreamLogService2 = this.LJ;
            QmiHandler.removeMessages2(liveStreamLogService2.a, 101);
            QmiHandler.removeMessages2(liveStreamLogService2.a, 103);
            liveStreamLogService2.f7838t = false;
        }
        if (this.LJFF.get() != 8) {
            this.LJFF.set(4);
        }
    }

    public final void LIZ() {
        int i;
        int videoMaxBitrate = this.LIZ.getVideoMaxBitrate();
        int videoMinBitrate = this.LIZ.getVideoMinBitrate();
        int videoBitrate = this.LIZ.getVideoBitrate();
        if (videoMaxBitrate < videoBitrate) {
            videoMaxBitrate = (videoBitrate * 5) / 3;
        }
        if (videoMinBitrate < 1 || videoMinBitrate > videoBitrate) {
            videoMinBitrate = (videoBitrate * 2) / 5;
        }
        int bitrateAdjustSwitch = this.LIZ.getBitrateAdjustSwitch();
        if (this.LIZ.getSetInitBitrateToMax() > 0) {
            videoBitrate = videoMaxBitrate;
        }
        if (bitrateAdjustSwitch > 0) {
            videoMinBitrate = videoMaxBitrate;
            videoBitrate = videoMaxBitrate;
        }
        this.LIZ.setVideoMaxBitrate(videoMaxBitrate);
        this.LIZ.setVideoMinBitrate(videoMinBitrate);
        this.LIZ.setVideoBitrate(videoBitrate);
        LiveStreamBuilder liveStreamBuilder = this.LIZ;
        int i2 = 2;
        if (liveStreamBuilder != null) {
            float videoGopSec = liveStreamBuilder.getVideoGopSec();
            int videoGop = this.LIZ.getVideoGop();
            int videoFps = this.LIZ.getVideoFps();
            if (videoGopSec > 0.0f) {
                Math.round(videoGopSec * videoFps);
            } else if (videoGop <= 0) {
                this.LIZ.setVideoGopSec(2.0f);
                this.LIZ.setVideoGop(videoFps * 2);
            }
        }
        int videoWidth = this.LIZ.getVideoWidth();
        int videoHeight = this.LIZ.getVideoHeight();
        if (this.LIZ.isAlignTo16()) {
            i = 16;
        } else {
            i = 2;
        }
        int i3 = (((videoWidth + i) - 1) / i) * i;
        if (this.LIZ.isAlignTo16()) {
            i2 = 16;
        }
        this.LIZ.setVideoWidth(i3);
        this.LIZ.setVideoHeight((((videoHeight + i2) - 1) / i2) * i2);
        this.LIZ.getVideoBitrate();
        int vsyncModuleMaxIntevalOnNowMs = this.LIZ.getVsyncModuleMaxIntevalOnNowMs();
        if (this.LIZ.getVsyncModuleMaxIntevalOnFrameMs() < 300) {
            this.LIZ.setVsyncModuleMaxIntevalOnFrameMs(300);
        }
        if (vsyncModuleMaxIntevalOnNowMs < 300) {
            this.LIZ.setVsyncModuleMaxIntevalOnNowMs(300);
        }
        int captureAdaptedWidth = this.LIZ.getCaptureAdaptedWidth();
        if (this.LIZ.getCaptureAdaptedHeight() < 1 || captureAdaptedWidth < 1) {
            int videoHeight2 = this.LIZ.getVideoHeight();
            this.LIZ.setCaptureAdaptedWidth(this.LIZ.getVideoWidth());
            this.LIZ.setCaptureAdaptedHeight(videoHeight2);
        }
    }

    public final String LIZIZ() {
        String[] strArrSplit;
        String[] strArrSplit2;
        String strAddParam = this.LIZIZ;
        if (strAddParam == null) {
            strAddParam = null;
        }
        String strSubstring = "";
        if (strAddParam == null) {
            strAddParam = "";
        }
        LiveStreamBuilder liveStreamBuilder = this.LIZ;
        if (liveStreamBuilder != null && ((strArrSplit2 = strAddParam.split("\\?")) == null || strArrSplit2.length < 1 || !strArrSplit2[0].contains(".sdp"))) {
            String pushUrlPrefix = liveStreamBuilder.getPushUrlPrefix();
            int rtmpPort = liveStreamBuilder.getRtmpPort();
            if (pushUrlPrefix.length() > 0 && rtmpPort > 0) {
                int iIndexOf = strAddParam.indexOf("://");
                if (iIndexOf > 0) {
                    strAddParam = strAddParam.substring(iIndexOf + 3);
                }
                int iIndexOf2 = strAddParam.indexOf("/", 0);
                int iIndexOf3 = strAddParam.indexOf(Constants.COLON_SEPARATOR, 0);
                if (iIndexOf2 > 0) {
                    if (iIndexOf3 <= 0) {
                        iIndexOf3 = iIndexOf2;
                    }
                    String strSubstring2 = strAddParam.substring(0, iIndexOf3);
                    strSubstring = strAddParam.substring(iIndexOf2);
                    strAddParam = strSubstring2;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(pushUrlPrefix);
                sb.append(strAddParam);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(rtmpPort);
                sb.append(strSubstring);
                strAddParam = StringBuilderCache.release(sb);
            }
        }
        if (!TextUtils.isEmpty(strAddParam)) {
            long j = this.LIZJ;
            if (j != 0) {
                strAddParam = UrlUtils.AddParam(strAddParam, "pri", String.valueOf(j));
            }
        }
        if (!TextUtils.isEmpty(strAddParam) && !TextUtils.isEmpty(LIZLLL())) {
            strAddParam = UrlUtils.AddParam(strAddParam, "_session_id", LIZLLL());
        }
        if (!TextUtils.isEmpty(strAddParam) && (strArrSplit = strAddParam.split("\\?")) != null && strArrSplit.length >= 1 && strArrSplit[0].contains(".sdp") && this.LIZ.isEnableAddRtmNackList()) {
            return UrlUtils.AddParam(strAddParam, "nack_list_param", this.LIZ.getRtmNackListParam());
        }
        return strAddParam;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
        this.LIZJ = System.currentTimeMillis();
        int videoProfile = this.LIZ.getVideoProfile();
        if (this.LIZ.getVideoEncoder() == 1) {
            if (videoProfile != 1 && videoProfile != 2 && videoProfile != 3) {
                this.LIZ.setVideoProfile(1);
            }
        } else if (this.LIZ.getVideoEncoder() == 2 && videoProfile != 4) {
            this.LIZ.setVideoProfile(4);
        }
        this.LJFF.set(3);
        if (this.LIZLLL) {
            this.LIZLLL = false;
            LiveStreamLogService liveStreamLogService = this.LJ;
            if (liveStreamLogService != null) {
                liveStreamLogService.H = System.currentTimeMillis();
                liveStreamLogService.e.postDelayed(liveStreamLogService.D, liveStreamLogService.E * 1000);
                this.LJ.e.sendEmptyMessageDelayed(104, 5000L);
                LiveStreamLogService liveStreamLogService2 = this.LJ;
                QmiHandler.removeMessages2(liveStreamLogService2.a, 101);
                QmiHandler.removeMessages2(liveStreamLogService2.a, 103);
                liveStreamLogService2.f7838t = true;
                if (liveStreamLogService2.u == 0) {
                    liveStreamLogService2.u = TimeUtils.currentTimeMs();
                }
                liveStreamLogService2.a.sendEmptyMessageDelayed(101, liveStreamLogService2.g);
                if (liveStreamLogService2.F > 0) {
                    liveStreamLogService2.a.sendEmptyMessageDelayed(103, liveStreamLogService2.F * 1000);
                }
            }
        }
    }
}
