package X;

import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ieslivestreamsdk.legacy.LiveStreamPrinter;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.bytedance.live.pipenode.VeLivePusherObserver$CC;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.engine.VeLivePusherNode;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.utils.AVLog;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Oau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public abstract class AbstractC626450Oau implements InterfaceC627390OcQ {
    public final RunnableC626500Oaz LIZ;
    public final VeLivePusherNode LIZIZ;
    public final C627090Obw LIZJ;

    public abstract void LIZ(int i, Exception exc);

    public abstract void LIZIZ(int i, int i2);

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Oaz] */
    public AbstractC626450Oau(VeLivePusherNode veLivePusherNode, C627090Obw c627090Obw) {
        Intrinsics.checkNotNullParameter(veLivePusherNode, "veLivePusherNode");
        this.LIZIZ = veLivePusherNode;
        this.LIZJ = c627090Obw;
        this.LIZ = new Runnable() { // from class: X.0Oaz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LIZIZ.getStatus() == VeLivePipeNode.VeLiveStatusPlaying) {
                    this.a.LIZIZ(42, 0);
                }
            }
        };
    }

    @Override // X.InterfaceC627390OcQ
    public final void onError(int i, int i2, String str) {
        VeLivePusherObserver$CC.$default$onError(this, i, i2, str);
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(str);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (i == 3) {
            LIZ(i2, new Exception("Rtmp connection fail"));
        }
    }

    @Override // X.InterfaceC627390OcQ
    public final void onEvent(int i, final int i2, int i3, String str) {
        LiveStreamLogService liveStreamLogService;
        final LiveStreamLogService liveStreamLogService2;
        Handler handler;
        final LiveStreamLogService liveStreamLogService3;
        final long j;
        final JSONObject jSONObject;
        LiveStreamLogService liveStreamLogService4;
        final String strRelease = str;
        VeLivePusherObserver$CC.$default$onEvent(this, i, i2, i3, strRelease);
        LiveStreamPrinter liveStreamPrinter = LiveStreamPrinter.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEvent: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", ");
        sb.append(i3);
        sb.append(", ");
        sb.append(strRelease);
        liveStreamPrinter.println(StringBuilderCache.release(sb));
        if (i != 14) {
            switch (i) {
                case 0:
                    LIZIZ(10, 0);
                    C627090Obw c627090Obw = this.LIZJ;
                    if (c627090Obw != null && (liveStreamLogService4 = c627090Obw.LIZJ) != null) {
                        liveStreamLogService4.w = System.currentTimeMillis();
                        break;
                    }
                    break;
                case 1:
                    C627090Obw c627090Obw2 = this.LIZJ;
                    if (c627090Obw2 != null && c627090Obw2.LIZJ != null && c627090Obw2.LIZJ != null) {
                        System.currentTimeMillis();
                    }
                    LIZIZ(11, 0);
                    LIZIZ(2, 0);
                    C627090Obw c627090Obw3 = this.LIZJ;
                    if (c627090Obw3 != null && (liveStreamLogService3 = c627090Obw3.LIZJ) != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        liveStreamLogService3.x = CameraPositionSearchWaitTime.DEFAULT;
                        liveStreamLogService3.G = CameraPositionSearchWaitTime.DEFAULT;
                        liveStreamLogService3.y = 0;
                        liveStreamLogService3.i = jCurrentTimeMillis;
                        long j2 = liveStreamLogService3.w;
                        if (j2 != 0) {
                            j = jCurrentTimeMillis - j2;
                        } else {
                            j = 0;
                        }
                        liveStreamLogService3.j = "";
                        LiveCore.Builder builder = liveStreamLogService3.K;
                        builder.getVideoBitrate();
                        liveStreamLogService3.k = builder.getVideoMinBitrate() / 1000;
                        liveStreamLogService3.l = builder.getVideoMaxBitrate() / 1000;
                        liveStreamLogService3.f7837m = builder.getAudioBitrate() / 1000;
                        liveStreamLogService3.n = builder.getVideoWidth();
                        liveStreamLogService3.o = builder.getVideoHeight();
                        final long jCurrentTimeMillis2 = System.currentTimeMillis();
                        if (builder.getSdkParams() != null) {
                            jSONObject = builder.getSdkParams();
                        } else {
                            jSONObject = new JSONObject();
                        }
                        liveStreamLogService3.a.post(new Runnable() { // from class: X.0Oaw
                            public final /* synthetic */ int c = CameraPositionSearchWaitTime.DEFAULT;
                            public final /* synthetic */ int e = 0;
                            public final /* synthetic */ long f = 0;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                boolean z;
                                LiveStreamLogService liveStreamLogService5 = liveStreamLogService3;
                                long j3 = jCurrentTimeMillis2;
                                int i4 = this.c;
                                long j4 = j;
                                int i5 = this.e;
                                long j5 = this.f;
                                JSONObject jSONObject2 = jSONObject;
                                String str2 = strRelease;
                                JSONObject jSONObjectLIZJ = liveStreamLogService5.LIZJ(j3);
                                if (jSONObjectLIZJ != null) {
                                    try {
                                        JSONObject jSONObjectPut = jSONObjectLIZJ.put("event_key", "connect_start");
                                        if (i4 == 200) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        JSONObject jSONObjectPut2 = jSONObjectPut.put("connect_status", z).put("connect_elapse", j4).put("error_code", i4).put("error_count", i5).put("dns_parse_time", j5).put("width", liveStreamLogService5.n).put("height", liveStreamLogService5.o);
                                        LiveCore.Builder builder2 = liveStreamLogService5.K;
                                        if (builder2 == null) {
                                            builder2 = null;
                                        }
                                        String str3 = "";
                                        if (builder2 != null) {
                                            String[] strArr = {"", "LC", "HE", "HEv2"};
                                            int audioProfile = builder2.getAudioProfile();
                                            if (audioProfile >= 0 && audioProfile <= 3) {
                                                str3 = strArr[audioProfile];
                                            }
                                        }
                                        jSONObjectPut2.put("audio_profile", str3).put("sdk_params", jSONObject2).put("request_id", "none");
                                        if (!TextUtils.isEmpty(str2)) {
                                            jSONObjectLIZJ.put("message", str2);
                                        }
                                        liveStreamLogService5.h.uploadLog(jSONObjectLIZJ);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.liv17", "lambda$onRTMPEnd$0", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                            }
                        });
                    }
                    C627090Obw c627090Obw4 = this.LIZJ;
                    if (c627090Obw4 != null && (handler = c627090Obw4.LIZLLL) != null) {
                        handler.postDelayed(this.LIZ, c627090Obw4.LJ.getStreamPublishSuccessInterval() * 1000);
                        break;
                    }
                    break;
                case 2:
                    LIZIZ(13, i2);
                    C627090Obw c627090Obw5 = this.LIZJ;
                    if (c627090Obw5 != null && (liveStreamLogService2 = c627090Obw5.LIZJ) != null) {
                        liveStreamLogService2.p++;
                        final long jCurrentTimeMillis3 = System.currentTimeMillis();
                        liveStreamLogService2.a.post(new Runnable() { // from class: X.0OZi
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() throws JSONException {
                                JSONObject jSONObjectLIZJ = liveStreamLogService2.LIZJ(jCurrentTimeMillis3);
                                if (jSONObjectLIZJ != null) {
                                    try {
                                        jSONObjectLIZJ.put("event_key", "send_package_slow").put("send_package_duration", i2);
                                        liveStreamLogService2.h.uploadLog(jSONObjectLIZJ);
                                    } catch (JSONException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.ieslivestreamsdk.log.LiveStreamLogService$14", "ru", "org/json/JSONException", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                }
                            }
                        });
                        break;
                    }
                    break;
                case 3:
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Rtmp connecting failed: code2 ");
                    sb2.append(i2);
                    sb2.append(", code3 ");
                    sb2.append(i3);
                    sb2.append(", reconnect counts ");
                    sb2.append(". error msg: ");
                    sb2.append(strRelease);
                    AVLog.ioe("LivePusherObserverAdapter", StringBuilderCache.release(sb2));
                    break;
                case 4:
                    if (TextUtils.isEmpty(strRelease)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("avSync error: ptsDiff ");
                        sb3.append(i3);
                        sb3.append(". ");
                        strRelease = StringBuilderCache.release(sb3);
                    }
                    AVLog.ioe("LivePusherObserverAdapter", strRelease);
                    break;
                case 5:
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("interleave fail: error code ");
                    sb4.append(i2);
                    AVLog.ioe("LivePusherObserverAdapter", StringBuilderCache.release(sb4));
                    break;
                case 6:
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Rtmp send package failed: error code ");
                    sb5.append(i2);
                    sb5.append(", code3 ");
                    sb5.append(i3);
                    sb5.append(", msg: ");
                    sb5.append(strRelease);
                    AVLog.ioe("LivePusherObserverAdapter", StringBuilderCache.release(sb5));
                    break;
                case 7:
                    LIZIZ(14, i2);
                    break;
            }
            return;
        }
        C627090Obw c627090Obw6 = this.LIZJ;
        if (c627090Obw6 == null || (liveStreamLogService = c627090Obw6.LIZJ) == null) {
            return;
        }
        StringBuffer stringBuffer = liveStreamLogService.q;
        stringBuffer.append(strRelease);
        stringBuffer.append("\n");
    }
}
