package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.activity.TTDelegateActivity;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Zu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19565111Zu implements C11ZA {
    public static C19565311Zw LIZ;

    /* JADX WARN: Type inference failed for: r0v15, types: [X.11Zw] */
    @Override // X.C11ZA
    public final boolean LIZ(final C11XA c11xa, int i, final InterfaceC19563411Zd interfaceC19563411Zd, boolean z, Context context, DownloadInfo downloadInfo) {
        JSONObject jSONObjectLJIIIZ;
        if (c11xa == null || c11xa.LJJJLL) {
            return false;
        }
        if (!c11xa.LJJLI ? C11X4.LJIILIIL(c11xa).optInt("pause_optimise_apk_size_switch", 0) != 1 || !c11xa.LIZJ.LJIIIZ : (jSONObjectLJIIIZ = C11X4.LJIIIZ()) == null ? C11X4.LJIILIIL(c11xa).optInt("pause_optimise_apk_size_switch", 0) != 1 : jSONObjectLJIIIZ.optInt("pause_optimise_apk_size_switch", 0) != 1) {
            return false;
        }
        long jLIZIZ = C11YT.LIZIZ(downloadInfo.getId(), downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        long totalBytes = downloadInfo.getTotalBytes();
        if (jLIZIZ <= 0 || totalBytes <= 0 || totalBytes > DownloadSetting.obtain(c11xa.LJFF).optInt("pause_optimise_apk_size", 100) * 1024 * 1024) {
            return false;
        }
        LIZ = new InterfaceC1282104tE() { // from class: X.11Zw
            @Override // X.InterfaceC1282104tE
            public final void cancel() throws JSONException {
                C19565111Zu.LIZ = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", "cancel");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.ApkSizeInterceptor$1", "can1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa2 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIILJJIL(0, c11xa2, "pause_optimise", jSONObject);
                interfaceC19563411Zd.LIZ(c11xa);
            }

            @Override // X.InterfaceC1282104tE
            public final void confirm() throws JSONException {
                C19565111Zu.LIZ = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.ApkSizeInterceptor$1", "confirm", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa2 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIILJJIL(0, c11xa2, "pause_optimise", jSONObject);
            }
        };
        TTDelegateActivity.LIZLLL(c11xa, 8, String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", C11ZL.LJIIZILJ(totalBytes - jLIZIZ)), "继续", "暂停", "", z, context);
        c11xa.LJJJLL = true;
        return true;
    }
}
