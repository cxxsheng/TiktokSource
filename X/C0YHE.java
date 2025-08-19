package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YHE, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YHE {
    @JvmStatic
    public static String LIZIZ(String str, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject != null && (strOptString = jSONObject.optString(str)) != null && strOptString.length() > 0) {
            return strOptString;
        }
        return null;
    }

    @JvmStatic
    public static void LIZJ(String str, Object obj, JSONObject jSONObject) {
        Object objCreateFailure;
        if (jSONObject == null) {
            return;
        }
        try {
            if (jSONObject.has(str)) {
                jSONObject.remove(str);
            }
            objCreateFailure = jSONObject.put(str, obj);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.sea58", "reporins", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
    }

    public static void LIZ(FragmentActivity fragmentActivity, JSONObject jSONObject, ItemMobParam itemMobParam, View view, String str, String str2, String str3, String str4, String str5, String str6) {
        String strLIZIZ;
        String strLIZIZ2;
        String str7;
        Object objCreateFailure;
        String str8 = str2;
        String str9 = str;
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        if (jSONObject == null || (strLIZIZ = LIZIZ("search_keyword", jSONObject)) == null || (strLIZIZ2 = LIZIZ("search_result_id", jSONObject)) == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("id", str4);
        bundle.putString("refer", "general_search");
        bundle.putString("video_from", "from_search_mix_user_bubble");
        String strLIZIZ3 = LIZIZ("enter_method", jSONObject);
        if (strLIZIZ3 == null) {
            str7 = "video_head";
        } else {
            str7 = strLIZIZ3;
        }
        bundle.putString("enter_method", str7);
        if (strLIZIZ3 == null) {
            strLIZIZ3 = "video_head";
        }
        bundle.putString("live_enter_method", strLIZIZ3);
        bundle.putString("search_keyword", strLIZIZ);
        bundle.putInt("page_type", 9);
        bundle.putInt("search_result_level", 2);
        LIZJ("token_type", "live_ing", jSONObject);
        LIZJ("pipeline_version", ProfileManager.VERSION, jSONObject);
        String strLIZIZ4 = LIZIZ("search_id", jSONObject);
        if (strLIZIZ4 != null) {
            bundle.putString("search_id", strLIZIZ4);
        }
        bundle.putString("search_result_id", strLIZIZ2);
        C0Y5X.LIZ.getClass();
        bundle.putString("search_type", C0YEU.LIZ(3));
        bundle.putString("search_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (C0YD1.LIZ() && str6 != null) {
            bundle.putString("source_btm_token", str6);
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("list_item_id", "group_id");
            jSONObject2.put("search_result_id", "group_id");
            objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.mix.sea58", "enlivstr1jsb", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "{}";
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
        bundle.putString("search_track_map", (String) objCreateFailure);
        String str10 = "";
        if (str9 == null) {
            str9 = "";
        }
        if (str8 == null) {
            str8 = "";
        }
        if (str3 != null) {
            str10 = str3;
        }
        C895810YyO c895810YyO = new C895810YyO(null, str9, str8, str10, strLIZIZ);
        String strLIZIZ5 = LIZIZ("enter_from", jSONObject);
        if (c895810YyO.g == null) {
            c895810YyO.g = strLIZIZ5;
        }
        if (c895810YyO.h == null) {
            c895810YyO.h = strLIZIZ2;
        }
        C0YHF c0yhf = new C0YHF();
        c0yhf.LIZ = strLIZIZ2;
        c0yhf.LIZIZ = itemMobParam.LJJLIIIJLLLLLLLZ;
        c0yhf.LIZJ = str5;
        if (c895810YyO.i == null) {
            c895810YyO.i = c0yhf;
        }
        C562600LvD.LIZ = c895810YyO;
        DetailFeedServiceImpl.LIZ().launchActivityUseScaleAnimForLive(fragmentActivity, bundle, view);
    }
}
