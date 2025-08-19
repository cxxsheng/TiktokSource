package X;

import Y.ACListenerS8S0300000_7;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$2;
import com.bytedance.android.ec.core.anchorv3.AnchorV3TrackerHelper$postEvent$3;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.host.api.opt.IShoppingPerfOptService;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.inflowfeed.Promotion;
import com.bytedance.android.ec.model.response.anchorv3.ProductSpecInfoStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductBaseStruct;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductStruct;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv3.AnchorV3Param;
import com.bytedance.android.shopping.anchorv3.repository.dto.InnerFlowPageStyleDTO;
import com.bytedance.android.shopping.anchorv3.repository.dto.PageStyle;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.feed.event.FeedProductEventTracker;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0DEi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public abstract class AbstractC339970DEi extends FrameLayout {
    public ProductFeedViewModel a;
    public C339980DEj b;
    public final ViewGroup c;
    public View d;
    public ECDraweeView e;
    public TextView f;
    public boolean g;
    public FrameLayout h;
    public C339910DEc i;
    public Function3<? super View, ? super String, ? super String, Unit> j;
    public final C340470DGg k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public ECDraweeView f1483m;

    public void LIZJ() {
    }

    public abstract int getLayoutResId();

    public final FrameLayout getContainer() {
        return this.h;
    }

    public final C339910DEc getData() {
        return this.i;
    }

    public final Function3<View, String, String, Unit> getDetailOnClickListener() {
        return this.j;
    }

    public final ECDraweeView getDvTagIconView() {
        return this.e;
    }

    public final View getNewSameProductEntranceView() {
        return this.l;
    }

    public final ECDraweeView getSelectImageView() {
        return this.f1483m;
    }

    public final View getTagInfoView() {
        return this.d;
    }

    public final TextView getTvTagText() {
        return this.f;
    }

    public final C339980DEj getVideoProductFeedBanner() {
        return this.b;
    }

    public final ProductFeedViewModel getViewModel() {
        return this.a;
    }

    public final void setData(C339910DEc c339910DEc) {
        this.i = c339910DEc;
    }

    public final void setDetailOnClickListener(Function3<? super View, ? super String, ? super String, Unit> function3) {
        this.j = function3;
    }

    public final void setPicSliderEventRecorded(boolean z) {
        this.g = z;
    }

    public final void setSelectImageView(ECDraweeView eCDraweeView) {
        this.f1483m = eCDraweeView;
    }

    public final void setViewModel(ProductFeedViewModel productFeedViewModel) {
        this.a = productFeedViewModel;
    }

    public final void setContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.h = frameLayout;
    }

    public final void setDvTagIconView(ECDraweeView eCDraweeView) {
        Intrinsics.checkNotNullParameter(eCDraweeView, "<set-?>");
        this.e = eCDraweeView;
    }

    public final void setNewSameProductEntranceView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.l = view;
    }

    public final void setTagInfoView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.d = view;
    }

    public final void setTvTagText(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.f = textView;
    }

    public final void setVideoProductFeedBanner(C339980DEj c339980DEj) {
        Intrinsics.checkNotNullParameter(c339980DEj, "<set-?>");
        this.b = c339980DEj;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.BaseCardHeaderView", "com_bytedance_android_shopping_feed_widget_BaseCardHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void LIZIZ(ProductFeedViewModel viewModel, C0DE8 c0de8) {
        PageStyle pageStyle;
        Integer showCount;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        InnerFlowPageStyleDTO innerFlowPageStyleDTO = viewModel.z;
        if (innerFlowPageStyleDTO != null && (pageStyle = innerFlowPageStyleDTO.getPageStyle()) != null && (showCount = pageStyle.getShowCount()) != null && showCount.intValue() == 1) {
            TimonTransmit.android_view_View_post(this.l, new Runnable() { // from class: X.0DEu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup.MarginLayoutParams marginLayoutParams;
                    View newSameProductEntranceView = this.a.getNewSameProductEntranceView();
                    ViewGroup.LayoutParams layoutParams = newSameProductEntranceView.getLayoutParams();
                    if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                        marginLayoutParams.bottomMargin = C357840Dtj.LIZIZ(36);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(newSameProductEntranceView, marginLayoutParams);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.l, new ACListenerS8S0300000_7(this, viewModel, c0de8, 18));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v5, types: [java.util.List] */
    public void LIZ(C339910DEc data, Function3<? super View, ? super String, ? super String, Unit> detailOnClickListener) {
        Promotion promotionLJFF;
        ?? EmptyList;
        PromotionProductStruct promotionInfo;
        PromotionProductBaseStruct baseInfo;
        ProductSpecInfoStruct specInfo;
        List<SpecDetail> specList;
        List<SpecDetail> specList2;
        Object orNull;
        C0DIX c0dix;
        C0DIW c0diw;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(detailOnClickListener, "detailOnClickListener");
        this.i = data;
        C0DE8 c0de8 = data.LIZIZ;
        ProductFeedViewModel productFeedViewModel = null;
        if (c0de8 != null) {
            productFeedViewModel = c0de8.LJIJ;
        }
        this.a = productFeedViewModel;
        this.j = detailOnClickListener;
        C339980DEj c339980DEj = this.b;
        c339980DEj.setConfig(this.k);
        c339980DEj.setIndicatorNewStyleAB(c339980DEj.getConfig().LIZ);
        List<C0CYD> groupImages = data.LIZ.b;
        ArrayList arrayList = new ArrayList();
        Intrinsics.checkNotNullParameter(groupImages, "groupImages");
        ArrayList arrayList2 = new ArrayList();
        Iterator it = groupImages.iterator();
        while (it.hasNext()) {
            arrayList2.addAll(((C0CYD) it.next()).LIZJ);
        }
        arrayList.addAll(arrayList2);
        C0DE8 c0de82 = data.LIZIZ;
        if (c0de82 != null && (promotionLJFF = c0de82.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null && (specInfo = baseInfo.getSpecInfo()) != null && (specList = specInfo.getSpecList()) != null && specList.size() > 1) {
            EmptyList = new ArrayList();
            if (specInfo != null && (specList2 = specInfo.getSpecList()) != null) {
                Iterator it2 = specList2.iterator();
                while (it2.hasNext()) {
                    List<ECUrlModel> bigImgList = ((SpecDetail) it2.next()).getBigImgList();
                    if (bigImgList != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(bigImgList, 0)) != null) {
                        EmptyList.add(orNull);
                    }
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        arrayList.addAll(EmptyList);
        C339980DEj c339980DEj2 = this.b;
        ECUrlModel eCUrlModel = data.LIZ.h;
        int size = EmptyList.size();
        C0DE8 c0de83 = data.LIZIZ;
        c339980DEj2.getClass();
        c339980DEj2.i = size;
        c339980DEj2.q = c0de83;
        c339980DEj2.h = arrayList;
        if (arrayList.isEmpty()) {
            c339980DEj2.setVisibility(4);
        } else {
            c339980DEj2.setVisibility(0);
        }
        if (c339980DEj2.r) {
            RecyclerView.Adapter<C341030DIk> adapter = c339980DEj2.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                c0diw.a = arrayList;
                c0diw.c = eCUrlModel;
                c0diw.b = c0de83;
            }
        } else {
            RecyclerView.Adapter<C341030DIk> adapter2 = c339980DEj2.b;
            if ((adapter2 instanceof C0DIX) && (c0dix = (C0DIX) adapter2) != null) {
                c0dix.a = arrayList;
                c0dix.b = eCUrlModel;
            }
        }
        c339980DEj2.a.scrollToPosition(0);
        c339980DEj2.b.notifyDataSetChanged();
        c339980DEj2.f1485t = 0;
        c339980DEj2.f1484m = false;
        c339980DEj2.o = false;
        c339980DEj2.n = false;
        C0DFA c0dfa = c339980DEj2.z;
        c0dfa.g = 0.0f;
        c0dfa.LIZ();
        c339980DEj2.l.getClass();
        c339980DEj2.d.setVisibility(8);
        if (c339980DEj2.y) {
            c339980DEj2.f.setVisibility(0);
            c339980DEj2.e.setVisibility(8);
            c339980DEj2.f.LIZ(0, arrayList.size() - size);
        } else {
            c339980DEj2.e.setVisibility(0);
            c339980DEj2.f.setVisibility(8);
            c339980DEj2.e.LIZJ(0, arrayList.size());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC339970DEi(final Context context, AttributeSet attributeSet, int i) {
        FrameLayout frameLayout;
        Object value;
        Object value2;
        IECABHostService iECHostABService;
        Object rawValue;
        Object value3;
        Object value4;
        IECABHostService iECHostABService2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = new C340470DGg();
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZIZ());
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(getLayoutResId(), this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(getLayoutResId(), this, true);
        }
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9h), "findViewById(...)");
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9j), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.r9i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (zLJ) {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.e1d);
        } else {
            frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.container);
        }
        Intrinsics.checkNotNull(frameLayout);
        this.h = frameLayout;
        frameLayout.setVisibility(0);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.usd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.use);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uu0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ECDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uu4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        C339980DEj c339980DEj = new C339980DEj(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c339980DEj, new FrameLayout.LayoutParams(-1, -1));
        Object hostSettings = 0;
        if (OptSettingManager.autoAnalysisChangedConfig()) {
            IEShoppingHostService iEShoppingHostService = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService == null || (iECHostABService2 = iEShoppingHostService.getIECHostABService()) == null || (value3 = iECHostABService2.getRawValue("ec_product_inflow_feed_slide_angle")) == null) {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    IShoppingPerfOptService iShoppingPerfOptService = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    value3 = OptSettingManager.getHostSettings("ec_product_inflow_feed_slide_angle", (iShoppingPerfOptService == null || (value4 = iShoppingPerfOptService.getValue("ec_product_inflow_feed_slide_angle", hostSettings, true)) == null) ? hostSettings : value4, hostSettings);
                } else {
                    IShoppingPerfOptService iShoppingPerfOptService2 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                    if (iShoppingPerfOptService2 == null || (value3 = iShoppingPerfOptService2.getValue("ec_product_inflow_feed_slide_angle", hostSettings, true)) == null) {
                        value3 = hostSettings;
                    }
                }
            }
            hostSettings = OptSettingManager.getHostSettings("ec_product_inflow_feed_slide_angle", value3, hostSettings);
        } else {
            IEShoppingHostService iEShoppingHostService2 = (IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class);
            if (iEShoppingHostService2 != null && (iECHostABService = iEShoppingHostService2.getIECHostABService()) != null && (rawValue = iECHostABService.getRawValue("ec_product_inflow_feed_slide_angle")) != null) {
                hostSettings = rawValue;
            } else if (OptSettingManager.autoAnalysisChangedConfig()) {
                IShoppingPerfOptService iShoppingPerfOptService3 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                hostSettings = OptSettingManager.getHostSettings("ec_product_inflow_feed_slide_angle", (iShoppingPerfOptService3 == null || (value2 = iShoppingPerfOptService3.getValue("ec_product_inflow_feed_slide_angle", hostSettings, true)) == null) ? hostSettings : value2, hostSettings);
            } else {
                IShoppingPerfOptService iShoppingPerfOptService4 = (IShoppingPerfOptService) ECSdk.INSTANCE.getService(IShoppingPerfOptService.class);
                if (iShoppingPerfOptService4 != null && (value = iShoppingPerfOptService4.getValue("ec_product_inflow_feed_slide_angle", hostSettings, true)) != null) {
                    hostSettings = value;
                }
            }
        }
        c339980DEj.setInterceptAngle(((Number) hostSettings).intValue());
        this.b = c339980DEj;
        c339980DEj.setBackgroundResource(R.color.white);
        this.b.setOnOverScrollListener(new InterfaceC344340DVd() { // from class: X.0DF3
            @Override // X.InterfaceC344340DVd
            public final void LIZ() {
                Function3<View, String, String, Unit> detailOnClickListener = this.LIZ.getDetailOnClickListener();
                if (detailOnClickListener != null) {
                    detailOnClickListener.invoke(this.LIZ, "draw", null);
                }
            }
        });
        C339980DEj c339980DEj2 = this.b;
        InterfaceC340430DGc interfaceC340430DGc = new InterfaceC340430DGc() { // from class: X.0DEk
            @Override // X.InterfaceC340430DGc
            public final void LIZ(ECDraweeView eCDraweeView) {
                this.setSelectImageView(eCDraweeView);
            }

            @Override // X.InterfaceC340430DGc
            public final void onPageSelected(int i2, boolean z) {
                String productId;
                String str;
                boolean z2;
                String str2;
                int i3;
                final AnchorV3Param anchorV3ParamAl1;
                final boolean zKl1;
                final String productId2;
                String str3;
                C0DE8 c0de8;
                Promotion promotionLJFF;
                PromotionProductStruct promotionInfo;
                PromotionProductBaseStruct baseInfo;
                C0DE8 c0de82;
                C0DE8 c0de83;
                C0DE8 c0de84;
                Promotion promotionLJFF2;
                PromotionProductStruct promotionInfo2;
                PromotionProductBaseStruct baseInfo2;
                if (i2 > 0) {
                    FeedProductEventTracker feedProductEventTracker = FeedProductEventTracker.LIZ;
                    Context context2 = context;
                    C339910DEc data = this.getData();
                    String searchId = null;
                    if (data != null && (c0de84 = data.LIZIZ) != null && (promotionLJFF2 = c0de84.LJFF()) != null && (promotionInfo2 = promotionLJFF2.getPromotionInfo()) != null && (baseInfo2 = promotionInfo2.getBaseInfo()) != null) {
                        productId = baseInfo2.getProductId();
                    } else {
                        productId = null;
                    }
                    if (z) {
                        str = "auto";
                    } else {
                        str = "nonauto";
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    C339910DEc data2 = this.getData();
                    if (data2 != null && (c0de83 = data2.LIZIZ) != null && c0de83.LJIJJLI) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    final String str4 = "guess_you_like_product";
                    if (z2) {
                        str2 = "guess_you_like_product";
                    } else {
                        str2 = null;
                    }
                    feedProductEventTracker.getClass();
                    C340080DEt c340080DEt = new C340080DEt();
                    c340080DEt.a = productId;
                    c340080DEt.b = str2;
                    c340080DEt.c = str;
                    if (numValueOf != null && numValueOf.intValue() == 1) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    c340080DEt.d = i3;
                    C0D93.LIZLLL(c340080DEt, context2);
                    AbstractC339970DEi abstractC339970DEi = this;
                    if (!abstractC339970DEi.g) {
                        ProductFeedViewModel viewModel = abstractC339970DEi.getViewModel();
                        if (viewModel != null) {
                            anchorV3ParamAl1 = viewModel.al1();
                        } else {
                            anchorV3ParamAl1 = null;
                        }
                        final Integer numValueOf2 = Integer.valueOf(i2);
                        final Context context3 = context;
                        ProductFeedViewModel viewModel2 = this.getViewModel();
                        if (viewModel2 != null) {
                            zKl1 = viewModel2.kl1();
                        } else {
                            zKl1 = false;
                        }
                        C339910DEc data3 = this.getData();
                        if (data3 == null || (c0de82 = data3.LIZIZ) == null || !c0de82.LJIJJLI) {
                            str4 = null;
                        }
                        C339910DEc data4 = this.getData();
                        if (data4 != null && (c0de8 = data4.LIZIZ) != null && (promotionLJFF = c0de8.LJFF()) != null && (promotionInfo = promotionLJFF.getPromotionInfo()) != null && (baseInfo = promotionInfo.getBaseInfo()) != null) {
                            productId2 = baseInfo.getProductId();
                        } else {
                            productId2 = null;
                        }
                        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf("product_id");
                        C0D4L.LIZ.getClass();
                        C335740CzB.LIZ.getClass();
                        if (!C335740CzB.LIZ()) {
                            C340010DEm c340010DEm = new C340010DEm();
                            c340010DEm.b = numValueOf2;
                            if (anchorV3ParamAl1 != null) {
                                searchId = anchorV3ParamAl1.getSearchId();
                            }
                            c340010DEm.c = searchId;
                            if (zKl1) {
                                str3 = "full_screen";
                            } else {
                                str3 = "half_screen";
                            }
                            c340010DEm.d = str3;
                            c340010DEm.e = str4;
                            c340010DEm.a = productId2;
                            C335420Cyf.LIZJ(c340010DEm, context3, listMutableListOf);
                        } else {
                            Single.fromCallable(new Callable() { // from class: X.0DEo
                                public final /* synthetic */ int a = 2;

                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    String searchId2;
                                    String str5;
                                    C340010DEm c340010DEm2 = new C340010DEm();
                                    c340010DEm2.b = numValueOf2;
                                    AnchorV3Param anchorV3Param = anchorV3ParamAl1;
                                    if (anchorV3Param != null) {
                                        searchId2 = anchorV3Param.getSearchId();
                                    } else {
                                        searchId2 = null;
                                    }
                                    c340010DEm2.c = searchId2;
                                    if (zKl1) {
                                        str5 = "full_screen";
                                    } else {
                                        str5 = "half_screen";
                                    }
                                    c340010DEm2.d = str5;
                                    c340010DEm2.e = str4;
                                    c340010DEm2.a = productId2;
                                    int i4 = this.a;
                                    if (i4 != 0) {
                                        if (i4 == 2) {
                                            C335420Cyf.LIZ(c340010DEm2, context3);
                                        }
                                    } else {
                                        C335420Cyf.LIZIZ(c340010DEm2, context3);
                                    }
                                    c340010DEm2.buildLogParams();
                                    InterfaceC330220CqH.LIZ.getClass();
                                    c340010DEm2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                                    return c340010DEm2;
                                }
                            }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$2(), 4), new AConsumerS95S0100000_7((Function1) new AnchorV3TrackerHelper$postEvent$3(), 4));
                        }
                        this.setPicSliderEventRecorded(true);
                    }
                }
            }
        };
        c339980DEj2.getClass();
        c339980DEj2.p.add(interfaceC340430DGc);
        this.b.setOnItemClickListener(new C0DJM() { // from class: X.0DEy
            @Override // X.C0DJM
            public final void LIZ(View v) {
                Function3<View, String, String, Unit> detailOnClickListener;
                Intrinsics.checkNotNullParameter(v, "v");
                C339910DEc data = this.LIZ.getData();
                if (data != null && data.LIZIZ != null && (detailOnClickListener = this.LIZ.getDetailOnClickListener()) != null) {
                    detailOnClickListener.invoke(this.LIZ, "click", "pic");
                }
            }
        });
        this.h.addView(this.b);
    }
}
