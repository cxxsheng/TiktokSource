package X;

import X.C0D9M;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.sku.SkuRestoreState;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.verify.AuthUtils;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0D9M, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D9M {
    public static final C0D9M LIZ = new C0D9M();

    public static void LJ(boolean z) {
        int i;
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (z) {
                i = R.string.__res_0x7f11173b;
            } else {
                i = R.string.__res_0x7f111759;
            }
            UIUtils.displayToast(currentActivity, PluginResourcesKt.string(currentActivity, i, PluginResourcesKt.string(currentActivity, R.string.__res_0x7f11175c)));
        }
    }

    public static void LJFF(boolean z) {
        int i;
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (z) {
                i = R.string.__res_0x7f11173b;
            } else {
                i = R.string.__res_0x7f111759;
            }
            UIUtils.displayToast(currentActivity, PluginResourcesKt.string(currentActivity, i, "喜欢"));
        }
    }

    public static void LIZLLL(View btmView, String url, String btmId) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(btmId, "btmId");
        Intrinsics.checkNotNullParameter(btmView, "btmView");
        Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            ECProcessMonitor.LIZ.getClass();
            ECProcessMonitor.LIZIZ("ec_product_detail", "enter_im").LJI();
            ECRouterService.INSTANCE.openAllSchema(C0D0O.LIZJ(url, btmView, btmId, new Pair[0]), currentActivity);
        }
    }

    public static void LIZ(C0D9M c0d9m, final Context context, final Fragment fragment, final FragmentManager fragmentManager, final AnchorV3Param anchorV3Param, final boolean z, final PromotionProductStruct promotionProductStruct, final BtmModel btmModel, final C0D9R c0d9r) {
        long jIntValue;
        PromotionProductBaseStruct baseInfo;
        Integer promotionSource;
        final boolean z2 = false;
        final String str = "";
        c0d9m.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        if (C336090Czk.LIZ()) {
            AuthUtils authUtils = AuthUtils.LIZ;
            if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && (promotionSource = baseInfo.getPromotionSource()) != null) {
                jIntValue = promotionSource.intValue();
            } else {
                jIntValue = 0;
            }
            Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.utils.NavBtnClickHelper$onClickAddShopCartBtn$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) throws JSONException, NumberFormatException {
                    boolean zBooleanValue = bool.booleanValue();
                    bool2.booleanValue();
                    if (zBooleanValue) {
                        C0D9M.LIZJ(C0D9M.LIZ, context, fragmentManager, fragment, anchorV3Param, null, z, z2, promotionProductStruct, str, btmModel, null, null, c0d9r, null, null, null, null, 124928);
                    }
                    return Unit.INSTANCE;
                }
            };
            authUtils.getClass();
            AuthUtils.LIZ(context, jIntValue, null, function2);
            return;
        }
        LIZJ(c0d9m, context, fragmentManager, fragment, anchorV3Param, null, z, false, promotionProductStruct, "", btmModel, null, null, c0d9r, null, null, null, null, 124928);
    }

    public static void LIZIZ(C0D9M c0d9m, final Fragment fragment, final AnchorV3Param anchorV3Param, ProductDetailPageParams productDetailPageParams, final boolean z, final boolean z2, final PromotionProductStruct promotionProductStruct, String str, BtmModel btmModel, InflowFeedPageParams inflowFeedPageParams, MallFeedActionParams mallFeedActionParams, SkuRestoreState skuRestoreState, Function1 function1, Function1 function12, String str2, int i) {
        long jIntValue;
        PromotionProductBaseStruct baseInfo;
        Integer promotionSource;
        BtmModel btmModel2 = btmModel;
        Function1 function13 = function12;
        MallFeedActionParams mallFeedActionParams2 = mallFeedActionParams;
        String str3 = str2;
        InflowFeedPageParams inflowFeedPageParams2 = inflowFeedPageParams;
        Function1 function14 = function1;
        String str4 = str;
        SkuRestoreState skuRestoreState2 = skuRestoreState;
        ProductDetailPageParams productDetailPageParams2 = productDetailPageParams;
        if ((i & 4) != 0) {
            productDetailPageParams2 = null;
        }
        if ((i & 64) != 0) {
            str4 = "";
        }
        if ((i & 128) != 0) {
            btmModel2 = null;
        }
        if ((i & 256) != 0) {
            inflowFeedPageParams2 = null;
        }
        if ((i & 512) != 0) {
            mallFeedActionParams2 = null;
        }
        if ((i & 1024) != 0) {
            skuRestoreState2 = null;
        }
        if ((i & 2048) != 0) {
            function14 = null;
        }
        if ((i & 4096) != 0) {
            function13 = null;
        }
        if ((i & 8192) != 0) {
            str3 = null;
        }
        c0d9m.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        final Context context = fragment.getContext();
        if (context != null) {
            if (C336090Czk.LIZ()) {
                AuthUtils authUtils = AuthUtils.LIZ;
                if (promotionProductStruct != null && (baseInfo = promotionProductStruct.getBaseInfo()) != null && (promotionSource = baseInfo.getPromotionSource()) != null) {
                    jIntValue = promotionSource.intValue();
                } else {
                    jIntValue = 0;
                }
                final ProductDetailPageParams productDetailPageParams3 = productDetailPageParams2;
                final String str5 = str4;
                final BtmModel btmModel3 = btmModel2;
                final InflowFeedPageParams inflowFeedPageParams3 = inflowFeedPageParams2;
                final MallFeedActionParams mallFeedActionParams3 = mallFeedActionParams2;
                final SkuRestoreState skuRestoreState3 = skuRestoreState2;
                final Function1 function15 = function14;
                final Function1 function16 = function13;
                final String str6 = str3;
                Function2<Boolean, Boolean, Unit> function2 = new Function2<Boolean, Boolean, Unit>() { // from class: com.bytedance.android.shopping.anchorv3.utils.NavBtnClickHelper$onClickAddShopCartBtn$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) throws JSONException, NumberFormatException {
                        boolean zBooleanValue = bool.booleanValue();
                        bool2.booleanValue();
                        if (zBooleanValue && fragment.isAdded()) {
                            C0D9M c0d9m2 = C0D9M.LIZ;
                            Context context2 = context;
                            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
                            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                            C0D9M.LIZJ(c0d9m2, context2, childFragmentManager, fragment, anchorV3Param, productDetailPageParams3, z, z2, promotionProductStruct, str5, btmModel3, inflowFeedPageParams3, mallFeedActionParams3, null, skuRestoreState3, function15, function16, str6, 4096);
                        }
                        return Unit.INSTANCE;
                    }
                };
                authUtils.getClass();
                AuthUtils.LIZ(context, jIntValue, null, function2);
                return;
            }
            if (!fragment.isAdded()) {
                return;
            }
            FragmentManager childFragmentManager = fragment.getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            LIZJ(c0d9m, context, childFragmentManager, fragment, anchorV3Param, productDetailPageParams2, z, z2, promotionProductStruct, str4, btmModel2, inflowFeedPageParams2, mallFeedActionParams2, null, skuRestoreState2, function14, function13, str3, 4096);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0228 A[PHI: r40
      0x0228: PHI (r40v6 java.lang.String) = (r40v0 java.lang.String), (r40v7 java.lang.String) binds: [B:135:0x0226, B:133:0x0222] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x022e A[PHI: r40
      0x022e: PHI (r40v5 java.lang.String) = (r40v0 java.lang.String), (r40v6 java.lang.String) binds: [B:135:0x0226, B:137:0x022c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0280  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0372  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x04f5 A[PHI: r42
      0x04f5: PHI (r42v3 java.lang.String) = (r42v1 java.lang.String), (r42v4 java.lang.String) binds: [B:248:0x03fa, B:246:0x03f6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0509  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x050d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x051b  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x051f  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x052b  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x052f  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0549  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x054f  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0555 A[PHI: r35
      0x0555: PHI (r35v1 java.lang.String) = (r35v4 java.lang.String), (r35v5 java.lang.String) binds: [B:129:0x020e, B:321:0x0553] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:323:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0567  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x0591  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C0D9M r96, android.content.Context r97, androidx.fragment.app.FragmentManager r98, androidx.fragment.app.Fragment r99, com.bytedance.android.shopping.anchorv3.AnchorV3Param r100, com.bytedance.android.ec.model.order.ProductDetailPageParams r101, boolean r102, boolean r103, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct r104, java.lang.String r105, com.bytedance.android.btm.api.model.BtmModel r106, com.bytedance.android.shopping.feed.model.InflowFeedPageParams r107, com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams r108, X.C0D9R r109, com.bytedance.android.ec.model.sku.SkuRestoreState r110, kotlin.jvm.functions.Function1 r111, kotlin.jvm.functions.Function1 r112, java.lang.String r113, int r114) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0D9M.LIZJ(X.0D9M, android.content.Context, androidx.fragment.app.FragmentManager, androidx.fragment.app.Fragment, com.bytedance.android.shopping.anchorv3.AnchorV3Param, com.bytedance.android.ec.model.order.ProductDetailPageParams, boolean, boolean, com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct, java.lang.String, com.bytedance.android.btm.api.model.BtmModel, com.bytedance.android.shopping.feed.model.InflowFeedPageParams, com.bytedance.android.shopping.anchorv3.utils.MallFeedActionParams, X.0D9R, com.bytedance.android.ec.model.sku.SkuRestoreState, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, java.lang.String, int):void");
    }
}
