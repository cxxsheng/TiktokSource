package X;

import Y.ASListenerS1S0200000_7;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.SpecDetail;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.feed.banner.ImageSlideListProgressBar;
import com.bytedance.android.shopping.feed.banner.SlowScrollLinearLayoutManager;
import com.bytedance.android.shopping.feed.utils.RecyclerViewExtensionKt;
import com.bytedance.android.shopping.feed.viewmodel.ProductFeedViewModel;
import com.bytedance.android.shopping.feed.widget.InflowSkuWidget;
import com.bytedance.android.shopping.inflow.view.InFlowNumberBannerIndicatorView;
import com.bytedance.android.shopping.product.flow.indicator.DefaultBannerIndicatorView;
import com.bytedance.android.shopping.product.flow.indicator.MediaBannerIndicatorView;
import com.bytedance.android.shopping.widget.banner.BannerRecyclerView;
import com.bytedance.android.ui.ec.widget.ecdraweeview.ECDraweeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339980DEj extends FrameLayout {
    public final BannerRecyclerView a;
    public final RecyclerView.Adapter<C341030DIk> b;
    public final C344330DVc c;
    public final MediaBannerIndicatorView d;
    public final DefaultBannerIndicatorView e;
    public final InFlowNumberBannerIndicatorView f;
    public final ImageSlideListProgressBar g;
    public List<? extends ECUrlModel> h;
    public int i;
    public InflowSkuWidget j;
    public final OrientationHelper k;
    public C340470DGg l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f1484m;
    public boolean n;
    public boolean o;
    public final LinkedList<InterfaceC340430DGc> p;
    public C0DE8 q;
    public final boolean r;
    public InterfaceC344340DVd s;

    /* renamed from: t, reason: collision with root package name */
    public int f1485t;
    public boolean u;
    public boolean v;
    public final int w;
    public C0DJM x;
    public boolean y;
    public final C0DFA z;

    public final RecyclerView.Adapter<C341030DIk> getAdapter() {
        return this.b;
    }

    public final boolean getCanPullLeft() {
        return this.v;
    }

    public final boolean getCancelProgressTask() {
        return this.n;
    }

    public final C340470DGg getConfig() {
        return this.l;
    }

    public final int getCurPagePos() {
        return this.f1485t;
    }

    public final DefaultBannerIndicatorView getImageIndicator() {
        return this.e;
    }

    public final List<ECUrlModel> getImages() {
        return this.h;
    }

    public final boolean getIndicatorNewStyleAB() {
        return this.y;
    }

    public final MediaBannerIndicatorView getMediaIndicator() {
        return this.d;
    }

    public final InFlowNumberBannerIndicatorView getNumberIndicator() {
        return this.f;
    }

    public final C0DJM getOnItemClickListener() {
        return this.x;
    }

    public final InterfaceC344340DVd getOnOverScrollListener() {
        return this.s;
    }

    public final OrientationHelper getOrientationHelper() {
        return this.k;
    }

    public final ImageSlideListProgressBar getProgressBar() {
        return this.g;
    }

    public final boolean getShouldJump() {
        return this.u;
    }

    public final InflowSkuWidget getSkuWidget() {
        return this.j;
    }

    public final C344330DVc getSnapHelper() {
        return this.c;
    }

    public final boolean getStopByDrag() {
        return this.f1484m;
    }

    public final int getThreshold() {
        return this.w;
    }

    public final BannerRecyclerView getViewPager() {
        return this.a;
    }

    public final View getCenterView() {
        return RecyclerViewExtensionKt.findCenterView(this.a, this.k, null);
    }

    public final String getCurImageUrl() {
        C0DIX c0dix;
        List<? extends ECUrlModel> list;
        ECUrlModel eCUrlModel;
        C0DIW c0diw;
        String firstUrl = null;
        if (this.r) {
            RecyclerView.Adapter<C341030DIk> adapter = this.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                list = c0diw.a;
                if (list != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, this.f1485t)) != null) {
                    firstUrl = eCUrlModel.getFirstUrl();
                }
            }
        } else {
            RecyclerView.Adapter<C341030DIk> adapter2 = this.b;
            if ((adapter2 instanceof C0DIX) && (c0dix = (C0DIX) adapter2) != null) {
                list = c0dix.a;
                if (list != null) {
                    firstUrl = eCUrlModel.getFirstUrl();
                }
            }
        }
        return String.valueOf(firstUrl);
    }

    public final String getFirstImgUrl() {
        C0DIX c0dix;
        List<? extends ECUrlModel> list;
        ECUrlModel eCUrlModel;
        C0DIW c0diw;
        String firstUrl = null;
        if (this.r) {
            RecyclerView.Adapter<C341030DIk> adapter = this.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                list = c0diw.a;
                if (list != null && (eCUrlModel = (ECUrlModel) CollectionsKt___CollectionsKt.getOrNull(list, 0)) != null) {
                    firstUrl = eCUrlModel.getFirstUrl();
                }
            }
        } else {
            RecyclerView.Adapter<C341030DIk> adapter2 = this.b;
            if ((adapter2 instanceof C0DIX) && (c0dix = (C0DIX) adapter2) != null) {
                list = c0dix.a;
                if (list != null) {
                    firstUrl = eCUrlModel.getFirstUrl();
                }
            }
        }
        return String.valueOf(firstUrl);
    }

    public final void setAutoSlide(boolean z) {
        this.o = z;
    }

    public final void setCanPullLeft(boolean z) {
        this.v = z;
    }

    public final void setCancelProgressTask(boolean z) {
        this.n = z;
    }

    public final void setCurPagePos(int i) {
        this.f1485t = i;
    }

    public final void setImages(List<? extends ECUrlModel> list) {
        this.h = list;
    }

    public final void setIndicatorNewStyleAB(boolean z) {
        this.y = z;
    }

    public final void setShouldJump(boolean z) {
        this.u = z;
    }

    public final void setSkuWidget(InflowSkuWidget inflowSkuWidget) {
        this.j = inflowSkuWidget;
    }

    public final void setStopByDrag(boolean z) {
        this.f1484m = z;
    }

    public final void setConfig(C340470DGg c340470DGg) {
        Intrinsics.checkNotNullParameter(c340470DGg, "<set-?>");
        this.l = c340470DGg;
    }

    public final void setInterceptAngle(int i) {
        this.a.setInterceptAngle(i);
    }

    public final void setOnOverScrollListener(InterfaceC344340DVd interfaceC344340DVd) {
        this.c.LIZ = interfaceC344340DVd;
        this.s = interfaceC344340DVd;
    }

    public final void setOnItemClickListener(C0DJM c0djm) {
        C0DIX c0dix;
        C0DIW c0diw;
        if (this.r) {
            RecyclerView.Adapter<C341030DIk> adapter = this.b;
            if ((adapter instanceof C0DIW) && (c0diw = (C0DIW) adapter) != null) {
                c0diw.d = c0djm;
            }
        } else {
            RecyclerView.Adapter<C341030DIk> adapter2 = this.b;
            if ((adapter2 instanceof C0DIX) && (c0dix = (C0DIX) adapter2) != null) {
                c0dix.c = c0djm;
            }
        }
        this.x = c0djm;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.ban.VideoProductFeedBanner", "com_bytedance_android_shopping_feed_banner_VideoProductFeedBanner_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C339980DEj(Context context) {
        RecyclerView.Adapter<C341030DIk> c0dix;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new C340470DGg();
        LinkedList<InterfaceC340430DGc> linkedList = new LinkedList<>();
        this.p = linkedList;
        boolean zLJ = C337520D4x.LJ(C337520D4x.LIZIZ());
        this.r = zLJ;
        this.v = true;
        this.w = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 26, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        C0DG4 c0dg4 = new C0DG4() { // from class: X.0DEp
            @Override // X.C0DG4
            public final void LIZ() {
                this.LIZ.getConfig().getClass();
            }

            @Override // X.C0DG4
            public final void LIZIZ(float f, float f2) {
                int size;
                C339980DEj c339980DEj = this.LIZ;
                c339980DEj.getCurPagePos();
                c339980DEj.l.getClass();
                if (f == 100.0f) {
                    C339980DEj c339980DEj2 = this.LIZ;
                    if (!c339980DEj2.o) {
                        c339980DEj2.o = true;
                    }
                    List<? extends ECUrlModel> list = c339980DEj2.h;
                    if (list != null) {
                        size = list.size();
                    } else {
                        size = 0;
                    }
                    int i = c339980DEj2.f1485t + 1;
                    if (i <= size - 1) {
                        c339980DEj2.a.smoothScrollToPosition(i);
                    } else {
                        C0DFA c0dfa = c339980DEj2.z;
                        c0dfa.e = false;
                        c0dfa.f = false;
                        c0dfa.g = 0.0f;
                        c0dfa.LIZ();
                        c339980DEj2.n = true;
                    }
                    List<ECUrlModel> images = this.LIZ.getImages();
                    if (images != null) {
                        C339980DEj c339980DEj3 = this.LIZ;
                        if (c339980DEj3.getCurPagePos() != images.size() - 1) {
                            c339980DEj3.setCurPagePos(c339980DEj3.getCurPagePos() + 1);
                        }
                    }
                }
            }
        };
        C0DFA c0dfa = new C0DFA();
        c0dfa.d = c0dg4;
        this.z = c0dfa;
        if (C337190D3q.LIZ()) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d39, this, true);
        } else {
            ShoppingAsyncInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d39, this, true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.znt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        BannerRecyclerView bannerRecyclerView = (BannerRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = bannerRecyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.qnz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (MediaBannerIndicatorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.oz1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        DefaultBannerIndicatorView defaultBannerIndicatorView = (DefaultBannerIndicatorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.e = defaultBannerIndicatorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rz0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        InFlowNumberBannerIndicatorView inFlowNumberBannerIndicatorView = (InFlowNumberBannerIndicatorView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.f = inFlowNumberBannerIndicatorView;
        if (C337520D4x.LJ(C337520D4x.LIZIZ())) {
            ViewGroup.LayoutParams layoutParams = defaultBannerIndicatorView.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            } else {
                marginLayoutParams = null;
            }
            if (marginLayoutParams != null) {
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(defaultBannerIndicatorView, marginLayoutParams);
            }
            ViewGroup.LayoutParams layoutParams2 = inFlowNumberBannerIndicatorView.getLayoutParams();
            if ((layoutParams2 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
                marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(inFlowNumberBannerIndicatorView, marginLayoutParams2);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4pq_res_0x7f0ac721);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.g = (ImageSlideListProgressBar) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        if (zLJ) {
            c0dix = new C0DIW();
        } else {
            c0dix = new C0DIX();
        }
        this.b = c0dix;
        bannerRecyclerView.setAdapter(c0dix);
        SlowScrollLinearLayoutManager slowScrollLinearLayoutManager = new SlowScrollLinearLayoutManager(context);
        slowScrollLinearLayoutManager.a *= 2.5f;
        bannerRecyclerView.setLayoutManager(slowScrollLinearLayoutManager);
        C344330DVc c344330DVc = new C344330DVc();
        this.c = c344330DVc;
        c344330DVc.attachToRecyclerView(bannerRecyclerView);
        OrientationHelper orientationHelperCreateOrientationHelper = OrientationHelper.createOrientationHelper(bannerRecyclerView.getLayoutManager(), 0);
        Intrinsics.checkNotNullExpressionValue(orientationHelperCreateOrientationHelper, "createOrientationHelper(...)");
        this.k = orientationHelperCreateOrientationHelper;
        bannerRecyclerView.setNestedScrollingEnabled(false);
        bannerRecyclerView.addOnScrollListener(new ASListenerS1S0200000_7(this, 0));
        bannerRecyclerView.setScrollByDragListener(new InterfaceC1671106Zm() { // from class: X.0DFz
            @Override // X.InterfaceC1671106Zm
            public final void LIZ() {
                C339980DEj c339980DEj = this.LIZ;
                if (c339980DEj.o) {
                    c339980DEj.o = false;
                }
                c339980DEj.l.getClass();
            }
        });
        linkedList.add(new InterfaceC340430DGc() { // from class: X.0DEl
            @Override // X.InterfaceC340430DGc
            public final void LIZ(ECDraweeView eCDraweeView) {
            }

            @Override // X.InterfaceC340430DGc
            public final void onPageSelected(int i, boolean z) {
                Long lValueOf;
                SpecDetail specDetail;
                ProductFeedViewModel productFeedViewModel;
                C0DE8 c0de8;
                ProductFeedViewModel productFeedViewModel2;
                if (i > 0 && (c0de8 = this.LIZ.q) != null && (productFeedViewModel2 = c0de8.LJIJ) != null) {
                    productFeedViewModel2.y = true;
                }
                this.LIZ.setCurPagePos(i);
                C339980DEj c339980DEj = this.LIZ;
                C0DE8 c0de82 = c339980DEj.q;
                int size = 0;
                if (c0de82 != null && !c0de82.LJIJJLI && (productFeedViewModel = c0de82.LJIJ) != null) {
                    productFeedViewModel.e = i;
                }
                c339980DEj.getConfig().getClass();
                if (this.LIZ.getIndicatorNewStyleAB()) {
                    List<ECUrlModel> images = this.LIZ.getImages();
                    if (images != null) {
                        size = images.size() - this.LIZ.i;
                    }
                    if (i >= size) {
                        int i2 = i - size;
                        this.LIZ.getNumberIndicator().LIZ(i2, this.LIZ.i);
                        InflowSkuWidget skuWidget = this.LIZ.getSkuWidget();
                        if (skuWidget != null && i2 >= 0) {
                            List<SpecDetail> list = skuWidget.f.a;
                            if (list != null && (specDetail = (SpecDetail) CollectionsKt___CollectionsKt.getOrNull(list, i2)) != null) {
                                lValueOf = Long.valueOf(specDetail.getSpecDetailId());
                            } else {
                                lValueOf = null;
                            }
                            skuWidget.LIZ(String.valueOf(lValueOf));
                            return;
                        }
                        return;
                    }
                    this.LIZ.getNumberIndicator().LIZ(i, size);
                    InflowSkuWidget skuWidget2 = this.LIZ.getSkuWidget();
                    if (skuWidget2 == null) {
                        return;
                    }
                    skuWidget2.LIZ("");
                    return;
                }
                DefaultBannerIndicatorView imageIndicator = this.LIZ.getImageIndicator();
                List<ECUrlModel> images2 = this.LIZ.getImages();
                if (images2 != null) {
                    size = images2.size();
                }
                imageIndicator.LIZJ(i, size);
            }
        });
    }
}
