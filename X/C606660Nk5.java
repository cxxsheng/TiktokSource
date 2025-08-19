package X;

import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.api.ForceInsertInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606660Nk5 {
    public static TabNavigationParams LIZ(JSONObject params) {
        boolean z;
        Intrinsics.checkNotNullParameter(params, "params");
        Long lValueOf = Long.valueOf(params.optLong("sort_type", Long.MIN_VALUE));
        if (lValueOf.longValue() != Long.MIN_VALUE) {
            z = true;
        } else {
            z = false;
        }
        String str = null;
        if (!z) {
            lValueOf = null;
        }
        String strOptString = params.optString("category_id", "");
        if (!(!Intrinsics.areEqual(strOptString, ""))) {
            strOptString = null;
        }
        int iOptInt = params.optInt("tab_select", 100);
        String strOptString2 = params.optString("target_subcategory_id", "");
        if (!(!Intrinsics.areEqual(strOptString2, ""))) {
            strOptString2 = null;
        }
        String strOptString3 = params.optString("can_use_products", "");
        if (!Intrinsics.areEqual(strOptString3, "")) {
            try {
                new JSONObject(strOptString3);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.hom.tab.tab27.tab58", "pafor2insi", "java/lang/Exception", ProfileManager.VERSION);
                ForceInsertInfo forceInsertInfo = new ForceInsertInfo();
                forceInsertInfo.setPromotionIds(strOptString3);
                forceInsertInfo.setScene(1);
                strOptString3 = forceInsertInfo.serializeAsJson();
            }
            str = strOptString3;
        }
        WindowNavigationParam.Companion.getClass();
        WindowNavigationParam windowNavigationParamLIZIZ = C607310Nl8.LIZIZ(str);
        WindowNavigationParam windowNavigationParamLIZIZ2 = C607310Nl8.LIZIZ(strOptString);
        Integer numValueOf = Integer.valueOf(iOptInt);
        WindowNavigationParam windowNavigationParam = WindowNavigationParam.useLastParam;
        Intrinsics.checkNotNull(windowNavigationParam, "null cannot be cast to non-null type com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam<T of com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam.Companion.useLast>");
        return new TabNavigationParams(windowNavigationParamLIZIZ, lValueOf, windowNavigationParamLIZIZ2, strOptString2, numValueOf, windowNavigationParam);
    }
}
