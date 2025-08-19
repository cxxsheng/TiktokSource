package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.toutiao.proxyserver.Proxy;
import org.json.JSONObject;

/* renamed from: X.13Ur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20061413Ur implements C13VA {
    public final void LIZ(int i, String str) {
        if (PlayerSettingCenter.getDisableRedundantMonitor()) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("video_cache_error_code", i);
            if (str.length() > 1500) {
                str = str.substring(0, 1500);
            }
            jSONObject.put("video_cache_msg", str);
            jSONObject.put("video_cache_use_ttnet", Proxy.LJIIJJI);
            C20059413Tx.LJII().monitorCommonLog("video_cache_error_report", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.pre1.VideoCachePreloader$8", "oer", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
