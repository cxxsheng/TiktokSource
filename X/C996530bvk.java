package X;

import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* renamed from: X.0bvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996530bvk {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(String str, Map map) {
        JSONObject jSONObject;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(map, "map");
        if (str == null) {
            return null;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview/?", false, 2, null)) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("is_right", map.get("is_right"));
            linkedHashMap.put("fresh_session_id", map.get("fresh_session_id"));
            linkedHashMap.put("life_dual_order", map.get("outer_card_order"));
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("surl");
                if (queryParameter == null) {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return str;
                }
                String strLIZIZ = C028I.LIZIZ(queryParameter, linkedHashMap);
                Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
                for (String str2 : uri.getQueryParameterNames()) {
                    if (Intrinsics.areEqual(str2, "surl")) {
                        builderClearQuery.appendQueryParameter(str2, strLIZIZ);
                    } else {
                        builderClearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                    }
                }
                String string = builderClearQuery.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                return C028I.LIZIZ(string, linkedHashMap);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.f.sch25", "updateLynxQuery", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return str;
            }
        }
        Uri uri2 = Uri.parse(str);
        Uri.Builder builderClearQuery2 = uri2.buildUpon().clearQuery();
        for (String str3 : uri2.getQueryParameterNames()) {
            if (!Intrinsics.areEqual("locallife_live_env_params", str3) || !Intrinsics.areEqual("locallife_live_params", str3)) {
                builderClearQuery2.appendQueryParameter(str3, uri2.getQueryParameter(str3));
            }
        }
        try {
            String queryParameter2 = uri2.getQueryParameter("locallife_live_params");
            if (queryParameter2 != null) {
                boolean z3 = true;
                if (queryParameter2.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    JSONObject jSONObject2 = new JSONObject(queryParameter2);
                    String strOptString = jSONObject2.optString("show_goods_detail");
                    Intrinsics.checkNotNull(strOptString);
                    if (strOptString.length() > 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        JSONObject jSONObject3 = new JSONObject(strOptString);
                        String strOptString2 = jSONObject3.optString("lynx_url");
                        Intrinsics.checkNotNull(strOptString2);
                        if (strOptString2.length() <= 0) {
                            z3 = false;
                        }
                        if (z3) {
                            Uri uri3 = Uri.parse(strOptString2);
                            Uri.Builder builderClearQuery3 = uri3.buildUpon().clearQuery();
                            for (String str4 : uri3.getQueryParameterNames()) {
                                if (!Intrinsics.areEqual("life_extra_info", str4)) {
                                    builderClearQuery3.appendQueryParameter(str4, uri3.getQueryParameter(str4));
                                }
                            }
                            String queryParameter3 = uri3.getQueryParameter("life_extra_info");
                            if (queryParameter3 != null) {
                                JSONObject jSONObject4 = new JSONObject(queryParameter3);
                                for (Map.Entry entry : map.entrySet()) {
                                    jSONObject4.put((String) entry.getKey(), entry.getValue());
                                }
                                builderClearQuery3.appendQueryParameter("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4));
                            }
                            jSONObject3.put("lynx_url", builderClearQuery3.build().toString());
                            jSONObject2.put("show_goods_detail", jSONObject3);
                        }
                    }
                    builderClearQuery2.appendQueryParameter("locallife_live_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                }
            }
            String queryParameter4 = uri2.getQueryParameter("locallife_live_env_params");
            if (queryParameter4 != null) {
                jSONObject = new JSONObject(queryParameter4);
                JSONObject jSONObject5 = JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(jSONObject, "log_info"), "life_extra_info");
                for (Map.Entry entry2 : map.entrySet()) {
                    jSONObject5.put((String) entry2.getKey(), entry2.getValue());
                }
            } else {
                jSONObject = new JSONObject();
            }
            builderClearQuery2.appendQueryParameter("locallife_live_env_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            String string2 = builderClearQuery2.build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            return string2;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bi.c2.f.pre.LiveSchemaUtil", "uloclifmpar", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
            return str;
        }
    }

    public static String LIZ(String str, View view, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        if (str != null && str.length() != 0) {
            return C1008860cFd.LIZ(view, str, C983810bbE.LIZ(pageType, ""), null);
        }
        return str;
    }
}
