package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qOw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552790qOw {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1552820qOz c1552820qOz) throws JSONException {
        if (c1552820qOz.LJFF) {
            return;
        }
        c1552820qOz.LJFF = true;
        LIZ("playable_load_result", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("load_status", c1552820qOz.LIZJ), TuplesKt.to("url", c1552820qOz.LIZ), TuplesKt.to("duration", Long.valueOf(System.currentTimeMillis() - c1552820qOz.LIZIZ)), TuplesKt.to("enable_prerender", Boolean.valueOf(c1552820qOz.LJI)), TuplesKt.to("prerender_before_ad", Boolean.FALSE), TuplesKt.to("delay_time", Long.valueOf(PageSessionHandleDelay.DEFAULT))));
    }

    public static void LIZ(String str, Map map) throws JSONException {
        IAppLogDepend iAppLogDepend;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("label", str);
            jSONObject.put("tag", "draw_ad");
            jSONObject.put("refer", "playable");
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    jSONObject.put((String) entry.getKey(), entry.getValue());
                }
            }
            if (str.length() > 0 && (iAppLogDepend = C1544500qBZ.LIZIZ) != null) {
                iAppLogDepend.onEventV3Json(str, jSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla5.pla102", "sene", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
