package X;

import Y.ACallableS0S1500000_7;
import Y.AConsumerS95S0100000_7;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.model.ECAdLogExtra;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.order.ProductDetailPageParams;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionDiscountLabelKt;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductCouponsStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductExtraStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPrivilegesStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.activities.vo.ActivityVO;
import com.bytedance.android.shopping.api.IEShoppingService;
import com.bytedance.android.shopping.api.anchorv3.ECLogExtraData;
import com.bytedance.android.shopping.api.anchorv3.IECAnchorV3Service;
import com.bytedance.android.shopping.api.anchorv3.PdpCustomizableParams;
import com.bytedance.android.shopping.feed.fullproductinflow.event.InflowFullProductTracker;
import com.bytedance.android.shopping.feed.fullproductinflow.utils.EventPostUtils;
import com.bytedance.android.shopping.feed.fullproductinflow.viewmodel.ProductCardViewModel;
import com.bytedance.android.shopping.feed.model.InflowFeedPageParams;
import com.bytedance.android.shopping.feed.utils.DataChecker;
import com.bytedance.android.shopping.feed.utils.ProductFeedActionHelper;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0DAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338880DAd {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZJ(C0DE8 c0de8) {
        AnchorV3Param anchorV3ParamLIZ;
        String eComEntranceForm;
        String str;
        String str2;
        String enterFrom;
        String videoId;
        ECLogExtraData logExtraData;
        ECLogExtraData logExtraData2;
        ProductCardViewModel productCardViewModel = c0de8.LJIJI;
        if (productCardViewModel != null) {
            anchorV3ParamLIZ = productCardViewModel.LIZ();
        } else {
            anchorV3ParamLIZ = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            String str3 = "";
            if (!c0de8.LJIJJLI) {
                if (anchorV3ParamLIZ == null || (logExtraData2 = anchorV3ParamLIZ.getLogExtraData()) == null || (eComEntranceForm = logExtraData2.getEComEntranceForm()) == null) {
                    eComEntranceForm = "";
                }
            } else {
                eComEntranceForm = "guess_you_like";
            }
            jSONObject.put("ecom_entrance_form", eComEntranceForm);
            jSONObject.put("display_rank", String.valueOf(c0de8.LJIL));
            if (!c0de8.LJIJJLI) {
                str = "";
            } else {
                str = "guess_you_like_product";
            }
            jSONObject.put("module_label", str);
            if (c0de8.LJIJJLI) {
                str2 = "product_card";
            } else {
                str2 = UGCMonitor.TYPE_VIDEO;
            }
            jSONObject.put("ecom_group_type", str2);
            if (anchorV3ParamLIZ == null || (logExtraData = anchorV3ParamLIZ.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
                enterFrom = "";
            }
            jSONObject.put("source_page", enterFrom);
            if (anchorV3ParamLIZ != null && (videoId = anchorV3ParamLIZ.getVideoId()) != null) {
                str3 = videoId;
            }
            Result.m1866constructorimpl(jSONObject.put("item_id", str3));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ut.inf9", "goppro5detp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return jSONObject;
        }
    }

    public static void LJ(Context context, boolean z, boolean z2) {
        String string;
        if (z) {
            if (z2) {
                string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f11274a, new Object[0]);
            } else {
                string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f1115d0, new Object[0]);
            }
        } else if (z2) {
            string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f1117e0, new Object[0]);
        } else {
            string = ResourceHelper.Companion.getString(context, R.string.__res_0x7f1117e1, new Object[0]);
        }
        UIUtils.displayToast(context, string);
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    @JvmStatic
    public static final void LIZLLL(Context context, C339620DCz inflowFullProduct, BtmModel btmModel) {
        AnchorV3Param anchorV3ParamLIZ;
        String str;
        String str2;
        String strOptString;
        IECAnchorV3Service anchorV3Service;
        Integer followStatus;
        String string;
        PromotionProductStruct promotionInfo;
        PromotionProductExtraStruct extraInfo;
        String logExtra;
        JSONObject jsonObject;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inflowFullProduct, "inflowFullProduct");
        Intrinsics.checkNotNullParameter(btmModel, "btmModel");
        C0DE8 c0de8LIZIZ = inflowFullProduct.LIZIZ();
        ProductCardViewModel productCardViewModel = c0de8LIZIZ.LJIJI;
        if (productCardViewModel != null) {
            anchorV3ParamLIZ = productCardViewModel.LIZ();
        } else {
            anchorV3ParamLIZ = null;
        }
        ProductCardViewModel productCardViewModel2 = c0de8LIZIZ.LJIJI;
        String str3 = "";
        if (productCardViewModel2 == null || (str = productCardViewModel2.LJIILL) == null) {
            str = "";
        }
        ArrayList arrayList = new ArrayList();
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
            while (it.hasNext()) {
                arrayList.add(it.next());
            }
        }
        if (c0de8LIZIZ.LJIJJLI) {
            arrayList.add("1061");
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        String btm = btmModel.getBtm();
        PageFinder pageFinder = btmModel.getPageFinder();
        BcmParams bcmParams = new BcmParams();
        if (c0de8LIZIZ.LJIJJLI) {
            str2 = "product";
        } else {
            str2 = UGCMonitor.TYPE_VIDEO;
        }
        bcmParams.put("bst_group_type", str2);
        Promotion promotionLJFF = c0de8LIZIZ.LJFF();
        if (promotionLJFF != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (extraInfo = promotionInfo.getExtraInfo()) != null && (logExtra = extraInfo.getLogExtra()) != null && (jsonObject = JsonUtilKt.toJsonObject(logExtra)) != null) {
            strOptString = jsonObject.optString("standard_chain_param");
        } else {
            strOptString = null;
        }
        C338990DAo.LIZ(bcmParams, strOptString);
        String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(btm, pageFinder, bcmParams);
        String strLJ = inflowFullProduct.LJ();
        if (strLJ == null) {
            strLJ = "";
        }
        String strLIZ = C0DA5.LIZ(strLJ, strCreateJumpSourceBtmToken);
        if (strLIZ == null) {
            strLIZ = "";
        }
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null && (anchorV3Service = iEShoppingService.getAnchorV3Service()) != null) {
            PdpCustomizableParams.Companion companion = PdpCustomizableParams.Companion;
            if (anchorV3ParamLIZ != null && (followStatus = anchorV3ParamLIZ.getFollowStatus()) != null && (string = followStatus.toString()) != null) {
                str3 = string;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                StringExtensionsKt.LIZIZ(jSONObject, LIZJ(c0de8LIZIZ));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.f.ful.ut.inf9", "oppro5det", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("ecom_scene_id", CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
                StringExtensionsKt.LIZIZ(jSONObject2, LIZJ(c0de8LIZIZ));
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.sh.f.ful.ut.inf9", "oppro5det", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
            anchorV3Service.startPDP(context, strLIZ, companion.buildFromFullInflow(false, str3, jSONObject, jSONObject2));
        }
    }

    public static void LIZ(Context context, C339620DCz c339620DCz, ECDraweeView view, Fragment fragment, BtmModel btmModel, C339380DCb c339380DCb) throws JSONException {
        C0DE8 c0de8LIZIZ;
        ProductCardViewModel productCardViewModel;
        PromotionProductStruct promotionInfo;
        ActivityVO activityVOLIZJ;
        long j;
        AnchorV3Param anchorV3ParamLIZ;
        String enterFrom;
        boolean z;
        Promotion promotionLJFF;
        PromotionProductStruct promotionInfo2;
        AnchorV3Param anchorV3ParamLIZ2;
        AnchorV3Param anchorV3ParamLIZ3;
        String adExtraData;
        PromotionDiscountLabel promotionDiscountLabel;
        String id;
        String creativeId;
        String shopId;
        String productId;
        String str;
        String str2;
        JSONObject jSONObjectOrNull;
        PromotionProductCouponsStruct coupons;
        List<PromotionDiscountLabel> discountLabels;
        PromotionDiscountLabel promotionDiscountLabel2;
        PromotionProductCouponsStruct coupons2;
        List<PromotionDiscountLabel> discountLabels2;
        String str3;
        boolean z2;
        String entranceInfo;
        ECLogExtraData logExtraData;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (c339620DCz != null && (productCardViewModel = (c0de8LIZIZ = c339620DCz.LIZIZ()).LJIJI) != null) {
            Promotion promotionLJFF2 = c0de8LIZIZ.LJFF();
            if (promotionLJFF2 != null) {
                promotionInfo = promotionLJFF2.getPromotionInfo();
            } else {
                promotionInfo = null;
            }
            boolean z3 = c0de8LIZIZ.LJIJJLI;
            if (!C322300CdV.LIZ(view.getId(), 800L)) {
                if (promotionInfo != null) {
                    activityVOLIZJ = C339470DCk.LIZJ(promotionInfo);
                } else {
                    activityVOLIZJ = null;
                }
                if (!productCardViewModel.LJIILIIL && C0DCA.LJIIIIZZ() == 0) {
                    j = 9;
                } else {
                    j = 8;
                }
                String strLIZ = C338910DAg.LIZ(Integer.valueOf(c0de8LIZIZ.LJIL), "c998135.d46439");
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder(strLIZ, Boolean.FALSE);
                btmItemBuilder.withView(view);
                String strCreateBtmId = btmSDK.createBtmId(btmItemBuilder.build());
                AnchorV3Param anchorV3ParamLIZ4 = productCardViewModel.LIZ();
                if (anchorV3ParamLIZ4 != null) {
                    anchorV3ParamLIZ = ProductFeedActionHelper.LIZ(anchorV3ParamLIZ4, c0de8LIZIZ);
                } else {
                    anchorV3ParamLIZ = null;
                }
                C0DAZ.LIZ(c0de8LIZIZ.LJIILLIIL);
                Lazy lazy = DataChecker.LIZ;
                Context context2 = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                AnchorV3Param anchorV3ParamLIZ5 = productCardViewModel.LIZ();
                String str4 = "";
                if (anchorV3ParamLIZ5 == null || (logExtraData = anchorV3ParamLIZ5.getLogExtraData()) == null || (enterFrom = logExtraData.getEnterFrom()) == null) {
                    enterFrom = "";
                }
                AnchorV3Param anchorV3ParamLIZ6 = productCardViewModel.LIZ();
                if (anchorV3ParamLIZ6 != null && (entranceInfo = anchorV3ParamLIZ6.getEntranceInfo()) != null) {
                    str4 = entranceInfo;
                }
                DataChecker.LIZ(context2, enterFrom, "add_cart", str4);
                IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
                String str5 = "full_screen";
                if (iEShoppingService != null) {
                    if (productCardViewModel.LJIILIIL) {
                        str3 = "full_screen";
                    } else {
                        str3 = "half_screen";
                    }
                    ProductDetailPageParams productDetailPageParams = new ProductDetailPageParams(null, null, null, false, false, null, null, null, 0L, null, null, str3, null, null, null, null, null);
                    if (activityVOLIZJ != null && activityVOLIZJ.getActivityType() == 1 && activityVOLIZJ.isOnActivity()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    z = false;
                    IEShoppingService.DefaultImpls.onClickAddShopCartBtn$default(iEShoppingService, fragment, anchorV3ParamLIZ, productDetailPageParams, z2, false, promotionInfo, null, btmModel, new InflowFeedPageParams(Long.valueOf(j), z3, c339380DCb, C0DAK.LIZ(c0de8LIZIZ)), null, productCardViewModel.LJIILJJIL, new ALambdaS891S0100000_7(productCardViewModel, 341), null, 576, null);
                } else {
                    z = false;
                }
                InflowFullProductTracker.LIZ.getClass();
                C0DE8 c0de8LIZIZ2 = c339620DCz.LIZIZ();
                ProductCardViewModel productCardViewModel2 = c0de8LIZIZ2.LJIJI;
                if (productCardViewModel2 != null && (promotionLJFF = c0de8LIZIZ2.LJFF()) != null && (promotionInfo2 = promotionLJFF.getPromotionInfo()) != null && (anchorV3ParamLIZ2 = productCardViewModel2.LIZ()) != null && (anchorV3ParamLIZ3 = ProductFeedActionHelper.LIZ(anchorV3ParamLIZ2, c0de8LIZIZ2)) != null) {
                    if (!C0DCA.LJIJJ()) {
                        Single.fromCallable(new ACallableS0S1500000_7(promotionInfo2, anchorV3ParamLIZ3, c339620DCz, productCardViewModel2, c0de8LIZIZ2, strCreateBtmId, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                        return;
                    }
                    Activity activityFindActivity = ECUIExtensionsKt.findActivity(context);
                    if ((activityFindActivity instanceof LifecycleOwner) && activityFindActivity != null) {
                        C0DA7 c0da7 = new C0DA7();
                        c0da7.b = anchorV3ParamLIZ3.getSearchId();
                        ECAdLogExtra adLogExtra = anchorV3ParamLIZ3.getAdLogExtra();
                        if (adLogExtra != null) {
                            adExtraData = adLogExtra.getAdExtraData();
                        } else {
                            adExtraData = null;
                        }
                        if (StringUtilKt.isNotNullOrEmpty(adExtraData)) {
                            c0da7.a = adExtraData;
                        }
                        if (!productCardViewModel2.LJIILIIL) {
                            str5 = "half_screen";
                        }
                        c0da7.e = str5;
                        PromotionProductPrivilegesStruct privilegeInfo = promotionInfo2.getPrivilegeInfo();
                        if (privilegeInfo != null && (coupons2 = privilegeInfo.getCoupons()) != null && (discountLabels2 = coupons2.getDiscountLabels()) != null) {
                            promotionDiscountLabel = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels2);
                        } else {
                            promotionDiscountLabel = null;
                        }
                        c0da7.d = String.valueOf(PromotionDiscountLabelKt.getCashRebate(promotionDiscountLabel));
                        PromotionProductPrivilegesStruct privilegeInfo2 = promotionInfo2.getPrivilegeInfo();
                        if (privilegeInfo2 != null && (coupons = privilegeInfo2.getCoupons()) != null && (discountLabels = coupons.getDiscountLabels()) != null && (promotionDiscountLabel2 = (PromotionDiscountLabel) CollectionsKt___CollectionsKt.firstOrNull((List) discountLabels)) != null) {
                            id = promotionDiscountLabel2.getId();
                        } else {
                            id = null;
                        }
                        c0da7.c = id;
                        ECAdLogExtra adLogExtra2 = anchorV3ParamLIZ3.getAdLogExtra();
                        if (adLogExtra2 != null) {
                            creativeId = adLogExtra2.getCreativeId();
                        } else {
                            creativeId = null;
                        }
                        c0da7.f = creativeId;
                        PromotionProductExtraStruct extraInfo = promotionInfo2.getExtraInfo();
                        if (extraInfo != null) {
                            shopId = extraInfo.getShopId();
                        } else {
                            shopId = null;
                        }
                        c0da7.g = shopId;
                        c0da7.h = C0D9W.LJIILL(promotionInfo2);
                        PromotionProductBaseStruct baseInfo = promotionInfo2.getBaseInfo();
                        if (baseInfo != null) {
                            productId = baseInfo.getProductId();
                        } else {
                            productId = null;
                        }
                        c0da7.l = productId;
                        boolean z4 = c0de8LIZIZ2.LJIJJLI;
                        if (z4) {
                            str = "product_card";
                        } else {
                            str = UGCMonitor.TYPE_VIDEO;
                        }
                        c0da7.k = str;
                        if (z4) {
                            str2 = "guess_you_like_product";
                        } else {
                            str2 = null;
                        }
                        c0da7.f1481m = str2;
                        String entranceInfo2 = anchorV3ParamLIZ3.getEntranceInfo();
                        if (entranceInfo2 != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo2)) != null) {
                            c0da7.i = jSONObjectOrNull.optString("search_params");
                            c0da7.j = jSONObjectOrNull.optString("previous_page");
                        }
                        if (c0de8LIZIZ2.LJIJJLI) {
                            c0da7.s = "product";
                        } else {
                            c0da7.s = UGCMonitor.TYPE_VIDEO;
                        }
                        c0da7.n = c0de8LIZIZ2.LJJIIJZLJL;
                        c0da7.o = String.valueOf(C0DAJ.LJFF(promotionInfo2.getProductPrice()));
                        c0da7.p = String.valueOf(C0DAJ.LJIIJ(promotionInfo2.getProductPrice()));
                        c0da7.q = String.valueOf(C0DAJ.LJIIIZ(promotionInfo2.getProductPrice()));
                        c0da7.r = String.valueOf(C0DAJ.LJI(promotionInfo2.getProductPrice()));
                        if (strCreateBtmId != null && StringUtilsKt.takeIfNotEmpty(strCreateBtmId) != null) {
                            InterfaceC330220CqH.LIZ.getClass();
                            c0da7.appendParam("btm_id", strCreateBtmId, C330200CqF.LIZIZ);
                        }
                        c0da7.appendParam("entrance_info", InflowFullProductTracker.LIZIZ(c339620DCz, InflowFullProductTracker.LIZLLL()));
                        c0da7.appendParam(InflowFullProductTracker.LIZ(c339620DCz.LIZIZ()));
                        EventPostUtils.LIZ(c0da7, InflowFullProductTracker.LIZIZ.get(activityFindActivity), z, null);
                        return;
                    }
                    Single.fromCallable(new ACallableS0S1500000_7(promotionInfo2, anchorV3ParamLIZ3, c339620DCz, productCardViewModel2, c0de8LIZIZ2, strCreateBtmId, 3)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(186), 62), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(187), 62));
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:61|(17:63|(0)(1:67)|(18:69|(1:71)|72|156|(13:82|(1:85)(1:88)|89|(1:91)(1:93)|92|(2:95|97)(1:96)|98|(1:100)(1:104)|101|(3:108|(2:111|109)|160)|112|(1:114)|115)(1:116)|117|(1:119)(1:131)|120|(1:122)(1:130)|123|(1:129)(1:127)|128|(1:143)(4:139|(2:142|140)|159|144)|145|148|(1:150)(1:153)|151|152)(1:75)|76|72|156|(0)(0)|117|(0)(0)|120|(0)(0)|123|(4:125|129|128|(3:133|143|145)(0))(0)|148|(0)(0)|151|152)(1:77)|78|(0)(0)|76|72|156|(0)(0)|117|(0)(0)|120|(0)(0)|123|(0)(0)|148|(0)(0)|151|152) */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x024f, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x0250, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r9, "c.b.a.sh.f.ful.ut.inf9", "gandcom10inf6feordsc", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        kotlin.Result.m1866constructorimpl(kotlin.ResultKt.createFailure(r9));
     */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01e5 A[Catch: all -> 0x024f, TryCatch #1 {all -> 0x024f, blocks: (B:116:0x01e5, B:119:0x01ee, B:120:0x01f2, B:122:0x01f9, B:123:0x01fb, B:125:0x0202, B:127:0x0208, B:128:0x020c, B:133:0x0218, B:135:0x021e, B:137:0x0224, B:139:0x022a, B:140:0x0233, B:142:0x0239, B:144:0x0249, B:145:0x024b, B:82:0x0142, B:86:0x014a, B:88:0x0150, B:89:0x0154, B:91:0x015b, B:92:0x015d, B:97:0x0168, B:98:0x016e, B:100:0x0175, B:101:0x0179, B:106:0x0197, B:108:0x01a8, B:109:0x01ac, B:111:0x01b2, B:112:0x01bc, B:114:0x01c4, B:115:0x01c9), top: B:156:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x01ee A[Catch: all -> 0x024f, TryCatch #1 {all -> 0x024f, blocks: (B:116:0x01e5, B:119:0x01ee, B:120:0x01f2, B:122:0x01f9, B:123:0x01fb, B:125:0x0202, B:127:0x0208, B:128:0x020c, B:133:0x0218, B:135:0x021e, B:137:0x0224, B:139:0x022a, B:140:0x0233, B:142:0x0239, B:144:0x0249, B:145:0x024b, B:82:0x0142, B:86:0x014a, B:88:0x0150, B:89:0x0154, B:91:0x015b, B:92:0x015d, B:97:0x0168, B:98:0x016e, B:100:0x0175, B:101:0x0179, B:106:0x0197, B:108:0x01a8, B:109:0x01ac, B:111:0x01b2, B:112:0x01bc, B:114:0x01c4, B:115:0x01c9), top: B:156:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01f9 A[Catch: all -> 0x024f, TryCatch #1 {all -> 0x024f, blocks: (B:116:0x01e5, B:119:0x01ee, B:120:0x01f2, B:122:0x01f9, B:123:0x01fb, B:125:0x0202, B:127:0x0208, B:128:0x020c, B:133:0x0218, B:135:0x021e, B:137:0x0224, B:139:0x022a, B:140:0x0233, B:142:0x0239, B:144:0x0249, B:145:0x024b, B:82:0x0142, B:86:0x014a, B:88:0x0150, B:89:0x0154, B:91:0x015b, B:92:0x015d, B:97:0x0168, B:98:0x016e, B:100:0x0175, B:101:0x0179, B:106:0x0197, B:108:0x01a8, B:109:0x01ac, B:111:0x01b2, B:112:0x01bc, B:114:0x01c4, B:115:0x01c9), top: B:156:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0202 A[Catch: all -> 0x024f, TryCatch #1 {all -> 0x024f, blocks: (B:116:0x01e5, B:119:0x01ee, B:120:0x01f2, B:122:0x01f9, B:123:0x01fb, B:125:0x0202, B:127:0x0208, B:128:0x020c, B:133:0x0218, B:135:0x021e, B:137:0x0224, B:139:0x022a, B:140:0x0233, B:142:0x0239, B:144:0x0249, B:145:0x024b, B:82:0x0142, B:86:0x014a, B:88:0x0150, B:89:0x0154, B:91:0x015b, B:92:0x015d, B:97:0x0168, B:98:0x016e, B:100:0x0175, B:101:0x0179, B:106:0x0197, B:108:0x01a8, B:109:0x01ac, B:111:0x01b2, B:112:0x01bc, B:114:0x01c4, B:115:0x01c9), top: B:156:0x0132 }] */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0212  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0142 A[Catch: all -> 0x024f, TRY_ENTER, TryCatch #1 {all -> 0x024f, blocks: (B:116:0x01e5, B:119:0x01ee, B:120:0x01f2, B:122:0x01f9, B:123:0x01fb, B:125:0x0202, B:127:0x0208, B:128:0x020c, B:133:0x0218, B:135:0x021e, B:137:0x0224, B:139:0x022a, B:140:0x0233, B:142:0x0239, B:144:0x0249, B:145:0x024b, B:82:0x0142, B:86:0x014a, B:88:0x0150, B:89:0x0154, B:91:0x015b, B:92:0x015d, B:97:0x0168, B:98:0x016e, B:100:0x0175, B:101:0x0179, B:106:0x0197, B:108:0x01a8, B:109:0x01ac, B:111:0x01b2, B:112:0x01bc, B:114:0x01c4, B:115:0x01c9), top: B:156:0x0132 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.View r49, androidx.fragment.app.FragmentActivity r50, X.C339620DCz r51, X.C339570DCu r52, kotlin.jvm.functions.Function1 r53, com.bytedance.android.btm.api.model.BtmItemBuilder r54, com.bytedance.android.btm.api.model.BtmModel r55, boolean r56) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 727
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C338880DAd.LIZIZ(android.view.View, androidx.fragment.app.FragmentActivity, X.0DCz, X.0DCu, kotlin.jvm.functions.Function1, com.bytedance.android.btm.api.model.BtmItemBuilder, com.bytedance.android.btm.api.model.BtmModel, boolean):void");
    }
}
