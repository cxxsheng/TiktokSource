package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Zn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19564411Zn implements C11ZA {
    @Override // X.C11ZA
    public final boolean LIZ(C11XA c11xa, int i, InterfaceC19563411Zd interfaceC19563411Zd, boolean z, Context context, DownloadInfo downloadInfo) throws JSONException {
        if (c11xa == null || DownloadSetting.obtain(c11xa.LJFF).optInt("pause_optimise_mistake_click_interval_switch", 0) != 1) {
            return false;
        }
        if (System.currentTimeMillis() - c11xa.LJJIJ > DownloadSetting.obtain(c11xa.LJFF).optInt("pause_optimise_mistake_click_interval", 300)) {
            return false;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "mistake_click");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.pau1.MistakeClickInterceptor", "interceptor", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILJJIL(0, c11xa, "pause_optimise", jSONObject);
        return true;
    }
}
