package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.core.slice.ectag.ECTagViewWrapper;
import com.bytedance.android.ec.model.promotion.ECUIPromotionV2;
import com.bytedance.android.ec.model.response.ECPromotionAuctionInfo;
import com.bytedance.android.ec.model.response.Product;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.promotion.card.ILivePromotionCardContainerHandler;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.livesdk.livecommerce.promotion.card.UpdateType;
import com.bytedance.android.livesdk.livecommerce.promotion.card.utils.UIConfigHelper;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.LivePromotionCardArgsV2;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardButtonComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardImageComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardInfoComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardPriceComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.component.PromotionCardTitleComponent;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.info.PromotionCardInfoLineContainer;
import com.bytedance.android.livesdk.livecommerce.promotion.cardV2.utils.HotAtmosphereHelperV2;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.livecommerce.view.CustomBlockTagsTextWidget;
import com.bytedance.android.livesdk.livecommerce.view.ectag.ECTagLiveOptTextWidget;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0OOR, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OOR extends QPresenter {
    public final LivePromotionCardArgsV2 a;
    public final InterfaceC622650ONo b;
    public final Map<PromotionCardModuleName, Integer> c;
    public C0OO5 d;
    public boolean e;
    public boolean f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        release();
    }

    public final void U() {
        ECUIPromotionV2 eCUIPromotionV2;
        C0OOL purchase;
        C0OO5 c0oo5 = this.d;
        if (c0oo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            c0oo5 = null;
        }
        C0OP6 c0op6 = c0oo5.a.a;
        if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && (purchase = eCUIPromotionV2.getPurchase()) != null) {
            ((PromotionCardButtonComponent) getQuery().find(R.id.oq__res_0x7f0a627d).view()).LIZIZ(new C0OOK(purchase, c0oo5.b, c0oo5.c, eCUIPromotionV2.getPromotionId(), eCUIPromotionV2.getProductId(), eCUIPromotionV2.getIronIndex()));
        }
    }

    public final void V() {
        ECUIPromotionV2 eCUIPromotionV2;
        C0ONV image;
        String roomId;
        String roomUniqueKey;
        C0OO5 c0oo5 = this.d;
        if (c0oo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            c0oo5 = null;
        }
        C0OP6 c0op6 = c0oo5.a.a;
        if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && (image = eCUIPromotionV2.getImage()) != null) {
            UpdateType updateType = c0oo5.b;
            C0OIG c0oig = c0oo5.c;
            String promotionId = c0oo5.a.a.getPromotionId();
            String productId = c0oo5.a.a.getProductId();
            boolean zIsOnExplaining = c0oo5.a.a.isOnExplaining();
            int ironIndex = c0oo5.a.a.getIronIndex();
            boolean zIsAuction = c0oo5.a.a.isAuction();
            ECPromotionAuctionInfo auctionInfo = c0oo5.a.a.getAuctionInfo();
            LiveRoomParams liveRoomParams = (LiveRoomParams) c0oo5.a.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            String str = "";
            if (liveRoomParams == null || (roomId = liveRoomParams.getRoomId()) == null) {
                roomId = "";
            }
            LiveRoomParams liveRoomParams2 = (LiveRoomParams) c0oo5.a.getParamsModel(Reflection.getOrCreateKotlinClass(LiveRoomParams.class));
            if (liveRoomParams2 != null && (roomUniqueKey = liveRoomParams2.getRoomUniqueKey()) != null) {
                str = roomUniqueKey;
            }
            ((PromotionCardImageComponent) getQuery().find(R.id.ort).view()).LIZIZ(new C0ONW(image, updateType, c0oig, promotionId, productId, zIsOnExplaining, ironIndex, zIsAuction, auctionInfo, roomId, str));
        }
    }

    public final void release() {
        ECTagLiveOptTextWidget eCTagLiveOptTextWidget;
        Object objLJFF;
        InterfaceC623030OPa interfaceC623030OPa;
        List<C623150OPm> list;
        ILivePromotionCardContainerHandler containerHandler;
        C1896680zLb c1896680zLb;
        if (this.e) {
            this.f = true;
        }
        T(false);
        ((PromotionCardPriceComponent) getQuery().find(R.id.e1p).view()).LIZJ();
        PromotionCardInfoComponent promotionCardInfoComponent = (PromotionCardInfoComponent) getQuery().find(R.id.l6c).view();
        Iterator it = ((ArrayList) promotionCardInfoComponent.a).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            if (view.getVisibility() != 8) {
                view.setVisibility(8);
            }
        }
        Iterator it2 = ((ArrayList) promotionCardInfoComponent.a).iterator();
        while (it2.hasNext()) {
            ((PromotionCardInfoLineContainer) it2.next()).LIZLLL();
        }
        PromotionCardImageComponent promotionCardImageComponent = (PromotionCardImageComponent) getQuery().find(R.id.ort).view();
        promotionCardImageComponent.getClass();
        ECLiveABUtils eCLiveABUtils = ECLiveABUtils.INSTANCE;
        if (eCLiveABUtils.getLIST_FPS_OPT_CONFIG().getEnableIdleLoadCardNoImage()) {
            promotionCardImageComponent.d.setImageBitmap(null);
            promotionCardImageComponent.d.LIZ();
        }
        HotAtmosphereHelperV2 hotAtmosphereHelperV2 = promotionCardImageComponent.p;
        if (hotAtmosphereHelperV2 != null) {
            C0OR7.LIZ.LIZJ(hotAtmosphereHelperV2);
            Runnable runnable = hotAtmosphereHelperV2.k;
            if (runnable != null) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable);
            }
            Runnable runnable2 = hotAtmosphereHelperV2.k;
            if (runnable2 != null) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable2);
            }
            hotAtmosphereHelperV2.k = null;
            Runnable runnable3 = hotAtmosphereHelperV2.l;
            if (runnable3 != null) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable3);
            }
            Runnable runnable4 = hotAtmosphereHelperV2.l;
            if (runnable4 != null) {
                QmiHandler.removeCallbacks2(UtilityKotlinExtentionsKt.LIZIZ, runnable4);
            }
            hotAtmosphereHelperV2.l = null;
        }
        PromotionCardTitleComponent promotionCardTitleComponent = (PromotionCardTitleComponent) getQuery().find(R.id.tv_title).view();
        Disposable disposable = promotionCardTitleComponent.a;
        if (disposable != null) {
            disposable.dispose();
        }
        CustomBlockTagsTextWidget customBlockTagsTextWidget = promotionCardTitleComponent.d;
        customBlockTagsTextWidget.getClass();
        if (eCLiveABUtils.getEC_LIVE_LIST_CARD_TAG_SDK_CACHE()) {
            Integer numValueOf = Integer.valueOf(customBlockTagsTextWidget.c.getChildCount());
            if (numValueOf.intValue() > 0) {
                int iIntValue = numValueOf.intValue();
                for (int i = 0; i < iIntValue; i++) {
                    View childAt = customBlockTagsTextWidget.c.getChildAt(i);
                    if (childAt != null && (childAt instanceof ECTagViewWrapper) && (c1896680zLb = customBlockTagsTextWidget.g) != null) {
                        c1896680zLb.LIZIZ((ECTagViewWrapper) childAt);
                    }
                }
            }
        }
        customBlockTagsTextWidget.g = null;
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_OPT_EC_TAG_PERF() && (eCTagLiveOptTextWidget = promotionCardTitleComponent.f) != null) {
            LivePromotionCardArgsV2 livePromotionCardArgsV2 = promotionCardTitleComponent.b;
            if (livePromotionCardArgsV2 != null && (containerHandler = livePromotionCardArgsV2.getContainerHandler()) != null) {
                objLJFF = containerHandler.LJFF();
            } else {
                objLJFF = null;
            }
            if ((objLJFF instanceof InterfaceC623030OPa) && (interfaceC623030OPa = (InterfaceC623030OPa) objLJFF) != null && (list = eCTagLiveOptTextWidget.b) != null) {
                for (C623150OPm c623150OPm : list) {
                    if (c623150OPm != null) {
                        c623150OPm.LIZJ = null;
                        interfaceC623030OPa.LIZJ(c623150OPm);
                    }
                }
            }
            C0OPE c0ope = eCTagLiveOptTextWidget.a;
            c0ope.LIZLLL = null;
            c0ope.LJFF = null;
            eCTagLiveOptTextWidget.b = null;
        }
    }

    public final void W() {
        boolean zAreEqual;
        ECUIPromotionV2 eCUIPromotionV2;
        C0OQ5 benefits;
        boolean zIsAuction;
        long auctionType;
        IPromotionUIConfig.Layout layout;
        int iLIZJ;
        int iLIZJ2;
        int iLIZJ3;
        int iLIZJ4;
        int iLIZJ5;
        int iLIZJ6;
        int iLIZJ7;
        int iLIZJ8;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0OO5 c0oo5 = this.d;
        if (c0oo5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            c0oo5 = null;
        }
        IPromotionUIConfig.Style styleLIZ = c0oo5.c.LIZ(PromotionCardModuleName.InfoAreaModule);
        int size = 0;
        if (styleLIZ != null) {
            zAreEqual = Intrinsics.areEqual(styleLIZ.isVisibility(), Boolean.FALSE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            Iterator it = ((ArrayList) ((PromotionCardInfoComponent) getQuery().find(R.id.l6c).view()).a).iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view.getVisibility() != 8) {
                    view.setVisibility(8);
                }
            }
            return;
        }
        C0OO5 c0oo52 = this.d;
        if (c0oo52 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promotionCardItem");
            c0oo52 = null;
        }
        C0OP6 c0op6 = c0oo52.a.a;
        if ((c0op6 instanceof ECUIPromotionV2) && (eCUIPromotionV2 = (ECUIPromotionV2) c0op6) != null && (benefits = eCUIPromotionV2.getBenefits()) != null) {
            UpdateType updateType = c0oo52.b;
            C0OIG c0oig = c0oo52.c;
            String uniqueNodeId = eCUIPromotionV2.getUniqueNodeId();
            Product product = eCUIPromotionV2.getProduct();
            if (product != null) {
                zIsAuction = product.isAuction();
            } else {
                zIsAuction = false;
            }
            Product product2 = eCUIPromotionV2.getProduct();
            if (product2 != null) {
                auctionType = product2.getAuctionType();
            } else {
                auctionType = 0;
            }
            C622850OOi c622850OOi = new C622850OOi(benefits, updateType, c0oig, uniqueNodeId, zIsAuction, auctionType);
            PromotionCardInfoComponent promotionCardInfoComponent = (PromotionCardInfoComponent) getQuery().find(R.id.l6c).view();
            promotionCardInfoComponent.getClass();
            List<C623180OPp> listLIZ = c622850OOi.LIZ.LIZ();
            if (listLIZ != null) {
                int i = 0;
                for (Object obj : listLIZ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C623180OPp c623180OPp = (C623180OPp) obj;
                    Integer numValueOf = Integer.valueOf(((ArrayList) promotionCardInfoComponent.a).size());
                    if (numValueOf.intValue() <= i) {
                        numValueOf.intValue();
                        Context context = promotionCardInfoComponent.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        PromotionCardInfoLineContainer promotionCardInfoLineContainer = new PromotionCardInfoLineContainer(context, promotionCardInfoComponent.c, promotionCardInfoComponent.b);
                        ((ArrayList) promotionCardInfoComponent.a).add(promotionCardInfoLineContainer);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(promotionCardInfoLineContainer, new LinearLayout.LayoutParams(-1, -2));
                        if (i != 0) {
                            ViewGroup.LayoutParams layoutParams = promotionCardInfoLineContainer.getLayoutParams();
                            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                                marginLayoutParams.topMargin = UtilityKotlinExtentionsKt.LIZJ(5);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(promotionCardInfoLineContainer, marginLayoutParams);
                            }
                            IPromotionUIConfig.Style styleLIZ2 = c622850OOi.LIZJ.LIZ(PromotionCardModuleName.InfoAreaInnerModule);
                            if (styleLIZ2 != null && (layout = styleLIZ2.getLayout()) != null) {
                                Integer paddingLeft = layout.getPaddingLeft();
                                if (paddingLeft != null) {
                                    iLIZJ = UtilityKotlinExtentionsKt.LIZJ(paddingLeft);
                                } else {
                                    iLIZJ = 0;
                                }
                                Integer paddingTop = layout.getPaddingTop();
                                if (paddingTop != null) {
                                    iLIZJ2 = UtilityKotlinExtentionsKt.LIZJ(paddingTop);
                                } else {
                                    iLIZJ2 = 0;
                                }
                                Integer paddingRight = layout.getPaddingRight();
                                if (paddingRight != null) {
                                    iLIZJ3 = UtilityKotlinExtentionsKt.LIZJ(paddingRight);
                                } else {
                                    iLIZJ3 = 0;
                                }
                                Integer paddingBottom = layout.getPaddingBottom();
                                if (paddingBottom != null) {
                                    iLIZJ4 = UtilityKotlinExtentionsKt.LIZJ(paddingBottom);
                                } else {
                                    iLIZJ4 = 0;
                                }
                                promotionCardInfoLineContainer.setPadding(iLIZJ, iLIZJ2, iLIZJ3, iLIZJ4);
                                Integer marginLeft = layout.getMarginLeft();
                                if (marginLeft != null) {
                                    iLIZJ5 = UtilityKotlinExtentionsKt.LIZJ(marginLeft);
                                } else {
                                    iLIZJ5 = 0;
                                }
                                Integer marginTop = layout.getMarginTop();
                                if (marginTop != null) {
                                    iLIZJ6 = UtilityKotlinExtentionsKt.LIZJ(marginTop);
                                } else {
                                    iLIZJ6 = 0;
                                }
                                Integer marginRight = layout.getMarginRight();
                                if (marginRight != null) {
                                    iLIZJ7 = UtilityKotlinExtentionsKt.LIZJ(marginRight);
                                } else {
                                    iLIZJ7 = 0;
                                }
                                Integer marginBottom = layout.getMarginBottom();
                                if (marginBottom != null) {
                                    iLIZJ8 = UtilityKotlinExtentionsKt.LIZJ(marginBottom);
                                } else {
                                    iLIZJ8 = 0;
                                }
                                C0DU9.LJ(promotionCardInfoLineContainer, false, iLIZJ5, iLIZJ6, iLIZJ7, iLIZJ8);
                            }
                        }
                        promotionCardInfoComponent.addView(promotionCardInfoLineContainer);
                    }
                    PromotionCardInfoLineContainer promotionCardInfoLineContainer2 = (PromotionCardInfoLineContainer) CollectionsKt___CollectionsKt.getOrNull(promotionCardInfoComponent.a, i);
                    if (promotionCardInfoLineContainer2 != null) {
                        promotionCardInfoLineContainer2.LIZIZ(c623180OPp, c622850OOi.LJ, c622850OOi.LJFF, c622850OOi.LIZJ, c622850OOi.LIZLLL);
                    }
                    View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(promotionCardInfoComponent.a, i);
                    if (view2 != null && view2.getVisibility() != 0) {
                        view2.setVisibility(0);
                    }
                    i = i2;
                }
            }
            List<C623180OPp> listLIZ2 = c622850OOi.LIZ.LIZ();
            if (listLIZ2 != null) {
                size = listLIZ2.size();
            }
            ArrayList arrayList = (ArrayList) promotionCardInfoComponent.a;
            for (View view3 : arrayList.subList(size, arrayList.size())) {
                if (view3.getVisibility() != 8) {
                    view3.setVisibility(8);
                }
            }
            IPromotionUIConfig.Style styleLIZ3 = c622850OOi.LIZJ.LIZ(PromotionCardModuleName.InfoAreaModule);
            if (styleLIZ3 != null) {
                UIConfigHelper.LIZLLL(promotionCardInfoComponent, styleLIZ3);
            }
        }
    }

    public final void T(boolean z) {
        C2346221Gm1.LIZJ(getQuery().find(R.id.tv_title).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.l6c).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.e1p).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.oq__res_0x7f0a627d).view(), z);
        C2346221Gm1.LIZJ(getQuery().find(R.id.oq__res_0x7f0a627c).view(), z);
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x052d  */
    /* JADX WARN: Type inference failed for: r0v31, types: [X.03a4, com.bytedance.android.ec.core.utils.rotation.RotationHandler] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBind(com.ss.android.ugc.aweme.kiwi.model.QModel r23) {
        /*
            Method dump skipped, instructions count: 1458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OOR.onBind(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public C0OOR(LivePromotionCardArgsV2 argument, InterfaceC622650ONo containerAbility, Map<PromotionCardModuleName, Integer> moduleIdMap) {
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(containerAbility, "containerAbility");
        Intrinsics.checkNotNullParameter(moduleIdMap, "moduleIdMap");
        this.a = argument;
        this.b = containerAbility;
        this.c = moduleIdMap;
    }
}
