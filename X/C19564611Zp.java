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

/* renamed from: X.11Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564611Zp implements C11ZA {
    public static C19565211Zv LIZ;

    /* JADX WARN: Type inference failed for: r0v12, types: [X.11Zv] */
    @Override // X.C11ZA
    public final boolean LIZ(final C11XA c11xa, int i, final InterfaceC19563411Zd interfaceC19563411Zd, boolean z, Context context, DownloadInfo downloadInfo) {
        final int iLIZJ;
        String str;
        JSONObject jSONObjectLJIIIZ;
        if (c11xa == null || c11xa.LJJJZ) {
            return false;
        }
        if (!c11xa.LJJLI ? C11X4.LJIILIIL(c11xa).optInt("pause_optimise_download_percent_switch", 0) != 1 || !c11xa.LIZJ.LJIIIZ : (jSONObjectLJIIIZ = C11X4.LJIIIZ()) == null ? C11X4.LJIILIIL(c11xa).optInt("pause_optimise_download_percent_switch", 0) != 1 || !c11xa.LIZJ.LJIIIZ : jSONObjectLJIIIZ.optInt("pause_optimise_download_percent_switch", 0) != 1 || !c11xa.LIZJ.LJIIIZ) {
            return false;
        }
        long curBytes = downloadInfo.getCurBytes();
        long totalBytes = downloadInfo.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0 || (iLIZJ = C11YT.LIZJ(downloadInfo.getId(), (int) ((100 * curBytes) / totalBytes), totalBytes)) <= DownloadSetting.obtain(c11xa.LJFF).optInt("pause_optimise_download_percent", 50)) {
            return false;
        }
        LIZ = new InterfaceC1282104tE() { // from class: X.11Zv
            @Override // X.InterfaceC1282104tE
            public final void confirm() throws JSONException {
                C19564611Zp.LIZ = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                    jSONObject.putOpt("download_percent", Integer.valueOf(iLIZJ));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.DownloadPercentInterceptor$1", "confirm", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa2 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIILJJIL(0, c11xa2, "pause_optimise", jSONObject);
            }

            @Override // X.InterfaceC1282104tE
            public final void cancel() throws JSONException {
                C19564611Zp.LIZ = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "cancel");
                    jSONObject.putOpt("download_percent", Integer.valueOf(iLIZJ));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.DownloadPercentInterceptor$1", "can1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa2 = c11xa;
                adEventHandler.getClass();
                AdEventHandler.LJIILJJIL(0, c11xa2, "pause_optimise", jSONObject);
                interfaceC19563411Zd.LIZ(c11xa);
            }
        };
        String strLJIIZILJ = C11ZL.LJIIZILJ(C11YT.LIZIZ(c11xa.LJFF, curBytes, totalBytes));
        String strLJIIZILJ2 = C11ZL.LJIIZILJ(totalBytes - curBytes);
        if (c11xa.LJJLI) {
            str = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", strLJIIZILJ, strLJIIZILJ2);
        } else {
            str = String.format("已下载%s%%，即将下载完成，是否继续下载？", Integer.valueOf(iLIZJ));
        }
        TTDelegateActivity.LIZLLL(c11xa, 7, str, "继续", "暂停", "", z, context);
        c11xa.LJJJZ = true;
        return true;
    }
}
