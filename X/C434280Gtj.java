package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLDataLoaderListener;
import com.ss.mediakit.medialoader.AVMDLDataLoaderNotifyInfo;
import com.ss.ttm.player.MediaPlayer;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.a;
import com.ss.videoarch.liveplayer.log.MyLog;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Gtj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C434280Gtj implements AVMDLDataLoaderListener {
    public final AVMDLDataLoaderConfigure LIZ = AVMDLDataLoaderConfigure.getDefaultonfigure();
    public InterfaceC434570GuC LIZIZ;
    public MediaPlayer LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final String getCheckSumInfo(String str) {
        return null;
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final String getStringValue(int i, long j, String str) {
        return null;
    }

    public static C434280Gtj LIZ() {
        return C434490Gu4.LIZ;
    }

    public static String LIZJ() {
        MyLog.i("MediaLoaderWrapper", "get string value from loader");
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (aVMDLDataLoader == null) {
            return null;
        }
        return aVMDLDataLoader.getStringValue(11);
    }

    public final void LJFF() {
        if (this.LIZLLL) {
            return;
        }
        if (this.LJ && AVMDLDataLoader.init(false) != 0) {
            MyLog.d("MediaLoaderWrapper", String.format("library has not been loaded", new Object[0]));
        } else {
            try {
                AVMDLDataLoader.getInstance().setListener(107, this);
                JSONObject jSONObject = new JSONObject();
                try {
                    String str = a.LIZJ;
                    if (str != null) {
                        if (!TextUtils.isEmpty(str)) {
                            jSONObject.put("app_channel", a.LIZJ);
                        }
                        if (!TextUtils.isEmpty(a.LIZIZ)) {
                            jSONObject.put("app_name", a.LIZIZ);
                        }
                        if (!TextUtils.isEmpty(a.LJ)) {
                            jSONObject.put("device_id", a.LJ);
                        }
                        if (!TextUtils.isEmpty(a.LIZLLL)) {
                            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, a.LIZLLL);
                        }
                        jSONObject.put(Constants.APP_ID, a.LIZ);
                    }
                    this.LIZ.mAppInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    if (a.LIZ != -1) {
                        MyLog.i("MediaLoaderWrapper", "set config");
                        AVMDLDataLoader.getInstance().setConfigure(this.LIZ);
                    }
                    if (AVMDLDataLoader.getInstance().start() >= 0) {
                        this.LIZLLL = true;
                        return;
                    }
                    throw new Exception("start mediaLoader fail");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.medialoader.MediaLoaderWrapper", "st", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.medialoader.MediaLoaderWrapper", "inint1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                MyLog.i("MediaLoaderWrapper", String.format(O.C("create loader failed: exception is", e2.toString()), new Object[0]));
            }
        }
        throw new Exception("init mediaLoader fail");
    }

    public final void LJ(InterfaceC434570GuC interfaceC434570GuC) {
        this.LIZIZ = interfaceC434570GuC;
        try {
            AVMDLDataLoader.getInstance().setListener(107, this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.medialoader.MediaLoaderWrapper", "setListener", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            MyLog.i("MediaLoaderWrapper", String.format(O.C("create loader failed: exception is", e.toString()), new Object[0]));
        }
    }

    public static long LIZIZ(int i) {
        MyLog.i("MediaLoaderWrapper", "get long value from loader");
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (i != 7218) {
            switch (i) {
                case 8100:
                    if (aVMDLDataLoader == null) {
                        return -1L;
                    }
                    return aVMDLDataLoader.getLongValue(8100);
                case 8101:
                    if (aVMDLDataLoader == null) {
                        return -1L;
                    }
                    return aVMDLDataLoader.getLongValue(8101);
                case 8102:
                    if (aVMDLDataLoader != null && aVMDLDataLoader.getLongValue(8102) == 1) {
                        return 1L;
                    }
                    return 0L;
                default:
                    return -1L;
            }
        }
        if (aVMDLDataLoader == null) {
            return -1L;
        }
        return aVMDLDataLoader.getLongValue(7218);
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final void onNotify(AVMDLDataLoaderNotifyInfo aVMDLDataLoaderNotifyInfo) throws JSONException {
        C434240Gtf c434240Gtf;
        JSONObject jSONObjectLJIILL;
        C434240Gtf c434240Gtf2;
        JSONObject jSONObjectLJIILL2;
        if (aVMDLDataLoaderNotifyInfo != null && this.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("what:");
            sb.append(aVMDLDataLoaderNotifyInfo.what);
            MyLog.i("MediaLoaderWrapper", StringBuilderCache.release(sb));
            int i = aVMDLDataLoaderNotifyInfo.what;
            if (i != 9) {
                if (i == 12) {
                    InterfaceC434570GuC interfaceC434570GuC = this.LIZIZ;
                    if (interfaceC434570GuC != null) {
                        int i2 = (int) aVMDLDataLoaderNotifyInfo.parameter;
                        String str = aVMDLDataLoaderNotifyInfo.logInfo;
                        VideoLiveManager videoLiveManager = ((VideoLiveManager.g0) interfaceC434570GuC).LIZ.get();
                        if (videoLiveManager != null && videoLiveManager.mPlayer != null && (jSONObjectLJIILL2 = (c434240Gtf2 = videoLiveManager.mLogService).LJIILL()) != null) {
                            try {
                                if (str.equals("cdn_to_p2p")) {
                                    c434240Gtf2.a6 = 1;
                                }
                                jSONObjectLJIILL2.put("event_key", "p2p_switch").put("switch_info", str).put("p2p_vendor", "none").put(MiPushCommandMessage.KEY_REASON, i2);
                                c434240Gtf2.LJJJJZ("live_client_monitor_log", jSONObjectLJIILL2);
                                long j = c434240Gtf2.M4;
                                if (j > 0) {
                                    c434240Gtf2.M4 = j + 1;
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.vid8.liv16.log.LiveLoggerService", "onLoaderSwitch", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("switch reason:");
                    sb2.append(aVMDLDataLoaderNotifyInfo.parameter);
                    sb2.append(" switchInfo:");
                    sb2.append(aVMDLDataLoaderNotifyInfo.logInfo);
                    MyLog.i("MediaLoaderWrapper", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            InterfaceC434570GuC interfaceC434570GuC2 = this.LIZIZ;
            if (interfaceC434570GuC2 != null) {
                int i3 = (int) aVMDLDataLoaderNotifyInfo.parameter;
                String str2 = aVMDLDataLoaderNotifyInfo.logInfo;
                VideoLiveManager videoLiveManager2 = ((VideoLiveManager.g0) interfaceC434570GuC2).LIZ.get();
                if (videoLiveManager2 != null && videoLiveManager2.mPlayer != null && (jSONObjectLJIILL = (c434240Gtf = videoLiveManager2.mLogService).LJIILL()) != null) {
                    try {
                        jSONObjectLJIILL.put("event_key", "p2p_error").put("error_msg", str2).put("code", i3);
                        c434240Gtf.LJJJJZ("live_client_monitor_log", jSONObjectLJIILL);
                        long j2 = c434240Gtf.M4;
                        if (j2 > 0) {
                            c434240Gtf.M4 = j2 + 1;
                        }
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.vid8.liv16.log.LiveLoggerService", "onLoaderError", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("live loader errorCode:");
            sb3.append(aVMDLDataLoaderNotifyInfo.parameter);
            sb3.append(" errorInfo:");
            sb3.append(aVMDLDataLoaderNotifyInfo.logInfo);
            MyLog.i("MediaLoaderWrapper", StringBuilderCache.release(sb3));
        }
    }

    @Override // com.ss.mediakit.medialoader.AVMDLDataLoaderListener
    public final long getInt64Value(int i, long j) {
        InterfaceC434570GuC interfaceC434570GuC;
        VideoLiveManager videoLiveManager;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getInt64Value:");
        sb.append(i);
        MyLog.i("MediaLoaderWrapper", StringBuilderCache.release(sb));
        if (i != 8003) {
            if (i == 8004 && (interfaceC434570GuC = this.LIZIZ) != null && (videoLiveManager = ((VideoLiveManager.g0) interfaceC434570GuC).LIZ.get()) != null && videoLiveManager.mPlayer != null) {
                return videoLiveManager.mLogService.LJJIIZ(0, j);
            }
            return j;
        }
        MediaPlayer mediaPlayer = this.LIZJ;
        if (mediaPlayer != null) {
            return mediaPlayer.getLongOption(73, 0L);
        }
        return j;
    }

    public static void LIZLLL(int i, int i2, String str) {
        AVMDLDataLoader aVMDLDataLoader = AVMDLDataLoader.getInstance();
        if (aVMDLDataLoader == null) {
            return;
        }
        if (i != 7213 && i != 7215) {
            aVMDLDataLoader.setInt64ValueByStrKey(i, str, System.currentTimeMillis());
        } else {
            aVMDLDataLoader.setInt64ValueByStrKey(i, str, i2);
        }
    }
}
