package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0qri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570630qri {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(int i, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "mixed_area_info");
            int i2 = JSONObjectProtectorUtils.getInt(jSONObject2, "show_button_seconds");
            int i3 = JSONObjectProtectorUtils.getInt(jSONObject2, "show_button_color_seconds");
            int i4 = JSONObjectProtectorUtils.getInt(jSONObject2, "switch_style_seconds");
            jSONObject2.put("show_button_seconds", i);
            jSONObject2.put("show_button_color_seconds", (i3 - i2) + i);
            jSONObject2.put("switch_style_seconds", (i4 - i2) + i);
            Result.m1866constructorimpl(jSONObject.put("mixed_area_info", jSONObject2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ly.car.api.ut.rif14", "changeMixCardData", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public static void LIZ(AdLynxContainerModel adLynxContainerModel, JSONObject jsonObject, Function1 function1) {
        String strOptString;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (adLynxContainerModel == null) {
            return;
        }
        try {
            String templateUrl = adLynxContainerModel.getTemplateUrl();
            if (templateUrl != null && StringsKt__StringsKt.contains$default((CharSequence) templateUrl, (CharSequence) "all_industry_3_2", false, 2, (Object) null) && (((strOptString = JSONObjectProtectorUtils.getJSONObject(jsonObject, "mixed_area_info").optString("product_name")) == null || strOptString.length() == 0) && function1 != null)) {
                function1.invoke("product_name");
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ad.ly.car.api.ut.rif14", "backupProductName", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Map LIZJ(X.C1566260qkf r6, java.lang.Integer r7, kotlin.jvm.functions.Function1 r8) {
        /*
            r5 = 0
            if (r6 == 0) goto L22
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = r6.i
            if (r0 == 0) goto L22
            java.lang.String r0 = r0.getLynxRawData()
            if (r0 == 0) goto L22
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Exception -> L13
            r4.<init>(r0)     // Catch: java.lang.Exception -> L13
            goto L20
        L13:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.ad.ly.car.api.ut.rif14"
            java.lang.String r2 = "gglpro7ma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            r4 = r5
        L20:
            if (r4 != 0) goto L27
        L22:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
        L27:
            r3 = 1
            r2 = 0
            if (r6 == 0) goto L59
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = r6.i
            if (r0 == 0) goto L59
            int r1 = r0.getLynxType()
            r0 = 13
            if (r1 != r0) goto L59
            r0 = 1
        L38:
            if (r0 == 0) goto L43
            if (r7 == 0) goto L43
            int r0 = r7.intValue()
            LIZIZ(r0, r4)
        L43:
            if (r6 == 0) goto L47
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r5 = r6.i
        L47:
            LIZ(r5, r4, r8)
            kotlin.Pair[] r1 = new kotlin.Pair[r3]
            java.lang.String r0 = "lynx_raw_data"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r4)
            r1[r2] = r0
            java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r1)
            return r0
        L59:
            r0 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1570630qri.LIZJ(X.0qkf, java.lang.Integer, kotlin.jvm.functions.Function1):java.util.Map");
    }
}
