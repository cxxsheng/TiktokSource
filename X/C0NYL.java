package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ECUrlBuilder;
import com.bytedance.android.ec.core.utils.GsonUtil;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ec.store.setting.SettingKeys;
import com.bytedance.android.shopping.store.home.api.InterceptBackPressKey;
import com.bytedance.android.shopping.store.utils.ECStoreCommonIntercept;
import com.bytedance.android.shopping.store.utils.ECStoreLeaveRedpackIntercept;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NYL, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NYL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context, ECStoreViewModel viewModel, String closeStoreMethod) {
        Object objCreateFailure;
        C0NYN eCStoreCommonIntercept;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(closeStoreMethod, "closeStoreMethod");
        if (C337620D5h.LIZJ(viewModel.J4)) {
            viewModel.f.setInterceptBackProcessType("leave_red_pack");
        }
        if (viewModel.f.getInterceptBackProcessType() == null) {
            return true;
        }
        try {
            objCreateFailure = C337620D5h.LJIJI(SettingKeys.getSTORE_EXIT_INTERCEPTION_CONFIGS());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ut.sto50", "intbacpre6", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        String strValueOf = String.valueOf(viewModel.f.getInterceptBackProcessType());
        final C0NYX c0nyx = (C0NYX) GsonUtil.fromJson(jSONObject.optString(strValueOf), C0NYX.class);
        if (c0nyx == null) {
            return true;
        }
        if (!Intrinsics.areEqual(strValueOf, InterceptBackPressKey.MALLPOPUPKEY.getType()) && !Intrinsics.areEqual(strValueOf, InterceptBackPressKey.MALLKEY.getType())) {
            if (Intrinsics.areEqual(strValueOf, InterceptBackPressKey.LEAVE_RED_PACK_KEY.getType())) {
                eCStoreCommonIntercept = new ECStoreLeaveRedpackIntercept(c0nyx, closeStoreMethod);
            } else {
                eCStoreCommonIntercept = new ECStoreCommonIntercept(c0nyx);
            }
        } else {
            eCStoreCommonIntercept = new C0NYN(c0nyx) { // from class: X.0NYM
                public final C0NYX LIZ;

                {
                    Intrinsics.checkNotNullParameter(c0nyx, "storeIntercept");
                    this.LIZ = c0nyx;
                }

                @Override // X.C0NYN
                public final boolean LIZ(ECStoreViewModel viewModel2, Context context2) {
                    Intrinsics.checkNotNullParameter(viewModel2, "viewModel");
                    Intrinsics.checkNotNullParameter(context2, "context");
                    if (this.LIZ.LIZIZ() != null) {
                        String strLIZIZ = this.LIZ.LIZIZ();
                        if (strLIZIZ.length() > 0) {
                            LIZIZ(context2, viewModel2, strLIZIZ);
                        }
                        return true;
                    }
                    if (this.LIZ.LIZJ() != null) {
                        String strLIZJ = this.LIZ.LIZJ();
                        if (strLIZJ.length() > 0) {
                            LIZIZ(context2, viewModel2, strLIZJ);
                        }
                    }
                    return false;
                }

                public static void LIZIZ(Context context2, ECStoreViewModel eCStoreViewModel, String str) {
                    String strLJ;
                    String strOptString;
                    String strOptString2;
                    String strLJ2 = null;
                    if (Intrinsics.areEqual(eCStoreViewModel.f.getInterceptBackProcessType(), InterceptBackPressKey.MALLPOPUPKEY.getType()) || Intrinsics.areEqual(eCStoreViewModel.f.getInterceptBackProcessType(), InterceptBackPressKey.MALLKEY.getType())) {
                        Activity activityFindActivity = ECUIExtensionsKt.findActivity(context2);
                        if (activityFindActivity != null) {
                            strLJ = C0NYP.LJ(activityFindActivity);
                        } else {
                            strLJ = null;
                        }
                        JSONObject jSONObjectLJIJI = C337620D5h.LJIJI(strLJ);
                        if (jSONObjectLJIJI != null) {
                            JSONObject jSONObjectLJIJI2 = C337620D5h.LJIJI(jSONObjectLJIJI.optString("log_extra"));
                            if (jSONObjectLJIJI2 != null) {
                                strOptString = jSONObjectLJIJI2.optString("ad_id");
                            } else {
                                strOptString = null;
                            }
                            strOptString2 = jSONObjectLJIJI.optString("creative_id", null);
                            if (strOptString2 == null) {
                                strOptString2 = jSONObjectLJIJI.optString("cid");
                            }
                        } else {
                            strOptString = null;
                            strOptString2 = null;
                        }
                        ECUrlBuilder eCUrlBuilder = new ECUrlBuilder(str);
                        eCUrlBuilder.addParam("enter_from", "goods_shop_back_buy");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("37_");
                        sb.append(eCStoreViewModel.f.getShopId());
                        sb.append('_');
                        sb.append(strOptString2);
                        sb.append('_');
                        sb.append(strOptString);
                        eCUrlBuilder.addParam("wysiwyg_items", StringBuilderCache.release(sb));
                        str = eCUrlBuilder.build();
                    }
                    ECUrlBuilder eCUrlBuilder2 = new ECUrlBuilder(str);
                    Activity activityFindActivity2 = ECUIExtensionsKt.findActivity(context2);
                    if (activityFindActivity2 != null) {
                        strLJ2 = C0NYP.LJ(activityFindActivity2);
                    }
                    eCUrlBuilder2.addParam("entrance_info", strLJ2);
                    eCUrlBuilder2.addParam("shop_id", eCStoreViewModel.f.getShopId());
                    ECRouterService.INSTANCE.openSchema(context2, eCUrlBuilder2.build());
                }
            };
        }
        return eCStoreCommonIntercept.LIZ(viewModel, context);
    }
}
