package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import org.json.JSONObject;

/* renamed from: X.161l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207498161l {
    public static JSONObject LIZ() {
        Object objCreateFailure;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("bpea-familiar_feed_tryToLocate_index", "24");
            jSONObject2.put("bpea-follow_feed_tryToLocate_index", "24");
            jSONObject2.put("bpea-recommend_feed_tryToLocate_first_refirst_index", "24");
            C20575415Wj.LIZ(jSONObject2);
            jSONObject2.put("bpea-recommend_feed_monitor_location_district_change", "31");
            jSONObject2.put("bpea-contact_minigame_garden_task_request_permission", "56");
            jSONObject2.put("bpea-minigame_continue_loacte", GeckoXAdapter.DEFAULT_BUCKET_ID);
            jSONObject2.put("bpea-minigame_get_cache_location", "24");
            jSONObject2.put("bpea-minigame_try_to_locate", "5");
            C207497161k.LIZ(jSONObject2);
            C1328040kYR.LIZ(jSONObject2);
            AnonymousClass1154.LIZ(jSONObject2);
            jSONObject2.put("bpea-contact_lucky_cat_request_permission", "56");
            jSONObject2.put("bpea-ug_location", "12");
            jSONObject2.put("bpea-miniapp_continue_loacte", GeckoXAdapter.DEFAULT_BUCKET_ID);
            jSONObject2.put("bpea-miniapp_get_cache_location_from_host", "3");
            jSONObject2.put("bpea-miniapp_get_location_cache", "3");
            jSONObject2.put("bpea-bpea_main_tryLocate_after_permission", "25");
            jSONObject2.put("bpea-hybrid_requestPermission_xbridge_request_location_permission", "12");
            jSONObject2.put("bpea-contact_jsb_ec_choose_contact_method", "56");
            jSONObject2.put("bpea-main_big_enter_live_trytolocate_cache_first", "24");
            jSONObject2.put("bpea-main_live_click_enter_trytolocate_cache_first", "24");
            C21615719bs.LIZ(jSONObject2);
            jSONObject2.put("bpea-search_filter_fuzzy_location", "6");
            jSONObject2.put("bpea-search_filter_location_city", "24");
            jSONObject2.put("bpea-search_filter_location_requset_permission", "12");
            jSONObject2.put("bpea-search_requset_net_trytolocate_cache_first", "24");
            jSONObject.put("certToLimit", jSONObject2);
            C2401371Ism.LIZ(jSONObject);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bp.sto.lim1.def27", "glimcon", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
        }
        return jSONObject;
    }
}
