package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelFlow;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.ClickDescLayerMaskRelatedCommendExp;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RecycleViewParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.related.adapter.RelatedRecommendRecyclerAdapter;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.FakeLoadingView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskNestedScrollView;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.widget.LayerMaskRecyclerView;
import com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel;
import com.ss.android.ugc.aweme.feed.viewmodel.FlowAwemeSet;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import java.util.List;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0i1F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230580i1F extends AbstractC1230380i0v implements C1B8C {
    public final Fragment q;
    public final ILargeFontModeService r;
    public LayerMaskRecyclerView s;

    /* renamed from: t, reason: collision with root package name */
    public LayerMaskNestedScrollView f3096t;
    public FakeLoadingView u;
    public ViewGroup v;
    public TextView w;
    public RelatedRecommendRecyclerAdapter x;
    public View y;
    public ViewGroup z;

    @Override // X.C1B8C
    public final int E10() {
        return -1;
    }

    @Override // X.C1B8C
    public final void HG() {
    }

    @Override // X.C1B8C
    public final int HP0() {
        return 10;
    }

    @Override // X.C1B8C
    public final void Uk1() {
    }

    @Override // X.C1B8C
    public final boolean Z60() {
        return false;
    }

    @Override // X.C1B8C
    public final boolean z01() {
        return false;
    }

    @Override // X.C1B8C
    public final boolean Sp() {
        BaseDataFlowViewModel<T, K>.a aVar;
        DetailPagePanelFlow detailPagePanelFlow = this.j;
        if (detailPagePanelFlow != null && (aVar = detailPagePanelFlow.f10126t) != null) {
            return BaseDataFlowViewModel.this.q;
        }
        return false;
    }

    @Override // X.C1B8C
    public final void Wq0() {
        DetailPagePanelFlow detailPagePanelFlow = this.j;
        if (detailPagePanelFlow != null) {
            detailPagePanelFlow.rl1(null);
        }
    }

    @Override // X.C1B8C
    public final boolean Jh1() {
        BaseDataFlowViewModel<T, K>.a aVar;
        MutableLiveData<Boolean> mutableLiveData;
        Boolean value;
        DetailPagePanelFlow detailPagePanelFlow = this.j;
        if (detailPagePanelFlow != null && (aVar = detailPagePanelFlow.f10126t) != null && (mutableLiveData = BaseDataFlowViewModel.this.e) != null && (value = mutableLiveData.getValue()) != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final void LJJIZ() {
        TextView textView = this.w;
        if (textView != null) {
            textView.setVisibility(8);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(2000L);
        valueAnimatorOfFloat.setInterpolator(new InterpolatorC836940Wld(9));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1(this, 132));
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03fc
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ViewGroup viewGroup = this.a.v;
                if (viewGroup != null) {
                    viewGroup.setVisibility(0);
                }
                View view = this.a.y;
                int i = 8;
                if (view != null) {
                    view.setVisibility(8);
                }
                ViewGroup viewGroup2 = this.a.z;
                if (viewGroup2 != null) {
                    if (((Boolean) ClickDescLayerMaskRelatedCommendExp.LJI.getValue()).booleanValue()) {
                        i = 0;
                    }
                    viewGroup2.setVisibility(i);
                }
                FakeLoadingView fakeLoadingView = this.a.u;
                if (fakeLoadingView != null) {
                    fakeLoadingView.setVisibility(0);
                }
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.03fb
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
                ViewGroup viewGroup = this.a.z;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                FakeLoadingView fakeLoadingView = this.a.u;
                if (fakeLoadingView != null) {
                    fakeLoadingView.setVisibility(8);
                }
                C1230580i1F c1230580i1F = this.a;
                ViewGroup viewGroup2 = c1230580i1F.v;
                if (viewGroup2 != null) {
                    TimonTransmit.android_view_View_post(viewGroup2, new RunnableC942503fY(c1230580i1F));
                }
            }
        });
        valueAnimatorOfFloat.start();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1230580i1F(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = fragment;
        this.r = LargeFontModeService.LIZ();
    }

    @Override // X.AbstractC1230380i0v
    public final void LJJIL(QModel qModel) {
        BaseDataFlowViewModel<T, K>.a aVar;
        BaseDataFlowViewModel<T, K>.a aVar2;
        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter;
        int i;
        List<Aweme> listNl1;
        int i2 = 8;
        C1B8B c1b8b = null;
        View view = null;
        if (!Intrinsics.areEqual(this.i, "homepage_hot")) {
            ViewGroup viewGroup = (ViewGroup) getQuery().LJIIJ(R.id.vvc).LJJIJL();
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
            } else {
                viewGroup = null;
            }
            this.v = viewGroup;
            View viewLJJIJL = getQuery().LJIIJ(R.id.c_x_res_0x7f0a19ab).LJJIJL();
            if (viewLJJIJL != null) {
                viewLJJIJL.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLJJIJL, new ACListenerS40S0100000_2(this, 2090));
                view = viewLJJIJL;
            }
            this.y = view;
            this.f3096t = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
            ViewGroup viewGroup2 = this.v;
            if (viewGroup2 != null) {
                TimonTransmit.android_view_View_post(viewGroup2, new RunnableC942503fY(this));
            }
            getQuery().LJIIJ(R.id.vvb).LJJIJLIJ(8);
            getQuery().LJIIJ(R.id.vvs).LJJIJLIJ(8);
            return;
        }
        this.s = (LayerMaskRecyclerView) getQuery().LJIIJ(R.id.vvs).LJJIJL();
        this.f3096t = (LayerMaskNestedScrollView) getQuery().LJIIJ(R.id.sr_).LJJIJL();
        this.y = getQuery().LJIIJ(R.id.c_x_res_0x7f0a19ab).LJJIJL();
        getQuery().LJIIJ(R.id.fv__res_0x7f0a2a32).LJJIJL();
        ViewGroup viewGroup3 = (ViewGroup) getQuery().LJIIJ(R.id.vvc).LJJIJL();
        if (viewGroup3 != null) {
            viewGroup3.setVisibility(0);
        } else {
            viewGroup3 = null;
        }
        this.v = viewGroup3;
        FakeLoadingView fakeLoadingView = (FakeLoadingView) getQuery().LJIIJ(R.id.h63).LJJIJL();
        if (fakeLoadingView == null) {
            fakeLoadingView = null;
        }
        this.u = fakeLoadingView;
        TextView textView = (TextView) getQuery().LJIIJ(R.id._0w0_res_0x7f0aaf14).LJJIJL();
        if (textView != null) {
            DetailPagePanelFlow detailPagePanelFlow = this.j;
            if (detailPagePanelFlow != null && (listNl1 = detailPagePanelFlow.nl1()) != null && !listNl1.isEmpty()) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        } else {
            textView = null;
        }
        this.w = textView;
        ViewGroup viewGroup4 = (ViewGroup) getQuery().LJIIJ(R.id.vvb).LJJIJL();
        if (viewGroup4 != null) {
            if (((Boolean) ClickDescLayerMaskRelatedCommendExp.LJI.getValue()).booleanValue()) {
                i2 = 0;
            }
            viewGroup4.setVisibility(i2);
        } else {
            viewGroup4 = null;
        }
        this.z = viewGroup4;
        if (this.r.isLargeFontMode()) {
            getQuery().LJJ(new ALambdaS832S0100000_1(this, 224));
        }
        ViewGroup viewGroup5 = this.v;
        if (viewGroup5 != null) {
            TimonTransmit.android_view_View_post(viewGroup5, new Runnable() { // from class: X.03fa
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int top;
                    int height;
                    ViewGroup.LayoutParams layoutParams;
                    int i3;
                    int height2;
                    ViewGroup.LayoutParams layoutParams2;
                    FrameLayout.LayoutParams layoutParams3;
                    LinearLayout.LayoutParams layoutParams4;
                    ViewGroup viewGroup6 = this.a.v;
                    int i4 = 0;
                    if (viewGroup6 != null) {
                        top = viewGroup6.getTop();
                    } else {
                        top = 0;
                    }
                    ViewGroup viewGroup7 = this.a.z;
                    if (viewGroup7 != null) {
                        height = viewGroup7.getHeight();
                    } else {
                        height = 0;
                    }
                    ViewGroup viewGroup8 = this.a.z;
                    ViewGroup.LayoutParams layoutParams5 = null;
                    if (viewGroup8 != null) {
                        layoutParams = viewGroup8.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if ((layoutParams instanceof LinearLayout.LayoutParams) && (layoutParams4 = (LinearLayout.LayoutParams) layoutParams) != null) {
                        i3 = layoutParams4.topMargin;
                    } else {
                        i3 = 0;
                    }
                    LayerMaskNestedScrollView layerMaskNestedScrollView = this.a.f3096t;
                    if (layerMaskNestedScrollView != null) {
                        height2 = layerMaskNestedScrollView.getHeight();
                    } else {
                        height2 = 0;
                    }
                    FakeLoadingView fakeLoadingView2 = this.a.u;
                    if (fakeLoadingView2 != null) {
                        layoutParams5 = fakeLoadingView2.getLayoutParams();
                    }
                    if ((layoutParams5 instanceof FrameLayout.LayoutParams) && (layoutParams3 = (FrameLayout.LayoutParams) layoutParams5) != null) {
                        i4 = layoutParams3.topMargin;
                    }
                    FakeLoadingView fakeLoadingView3 = this.a.u;
                    if (fakeLoadingView3 != null && (layoutParams2 = fakeLoadingView3.getLayoutParams()) != null) {
                        layoutParams2.height = Math.max((((height2 - top) - i4) - height) - i3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                    FakeLoadingView fakeLoadingView4 = this.a.u;
                    if (fakeLoadingView4 != null) {
                        fakeLoadingView4.requestLayout();
                    }
                }
            });
        }
        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter2 = new RelatedRecommendRecyclerAdapter(this.l, this.f3093m, new RecycleViewParams(), this.q);
        LayerMaskRecyclerView layerMaskRecyclerView = this.s;
        if (layerMaskRecyclerView != null) {
            c1b8b = new C1B8B(layerMaskRecyclerView, this);
        }
        relatedRecommendRecyclerAdapter2.z = c1b8b;
        relatedRecommendRecyclerAdapter2.s = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        relatedRecommendRecyclerAdapter2.LLLLLIL("暂时没有更多了");
        relatedRecommendRecyclerAdapter2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060098);
        this.x = relatedRecommendRecyclerAdapter2;
        LayerMaskRecyclerView layerMaskRecyclerView2 = this.s;
        if (layerMaskRecyclerView2 != null) {
            layerMaskRecyclerView2.setLayoutManager(new StaggeredGridLayoutManager(2, 1));
            layerMaskRecyclerView2.setAdapter(this.x);
            float f = 4;
            layerMaskRecyclerView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            layerMaskRecyclerView2.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05aD
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                    RecyclerView.LayoutParams layoutParams;
                    int viewLayoutPosition;
                    int spanCount;
                    boolean z;
                    int itemCount;
                    StaggeredGridLayoutManager staggeredGridLayoutManager;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view2, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    if (layoutParams2 instanceof RecyclerView.LayoutParams) {
                        layoutParams = (RecyclerView.LayoutParams) layoutParams2;
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams != null) {
                        viewLayoutPosition = layoutParams.getViewLayoutPosition();
                    } else {
                        viewLayoutPosition = 0;
                    }
                    RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                    if ((layoutManager instanceof StaggeredGridLayoutManager) && (staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager) != null) {
                        spanCount = staggeredGridLayoutManager.getSpanCount();
                    } else {
                        spanCount = 2;
                    }
                    this.a.getClass();
                    if ((parent.getLayoutManager() instanceof StaggeredGridLayoutManager) && (viewLayoutPosition / spanCount) + 1 == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        float f2 = 4;
                        outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        return;
                    }
                    C1230580i1F c1230580i1F = this.a;
                    RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter3 = c1230580i1F.x;
                    if (relatedRecommendRecyclerAdapter3 != null) {
                        itemCount = relatedRecommendRecyclerAdapter3.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    c1230580i1F.getClass();
                    if (parent.getLayoutManager() instanceof StaggeredGridLayoutManager) {
                        int i3 = itemCount % spanCount;
                        int i4 = itemCount / spanCount;
                        if (i3 != 0) {
                            i4++;
                        }
                        if (i4 == (viewLayoutPosition / spanCount) + 1) {
                            float f3 = 4;
                            outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            return;
                        }
                    }
                    float f4 = 4;
                    outRect.set(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            });
            DetailPagePanelFlow detailPagePanelFlow2 = this.j;
            if (detailPagePanelFlow2 != null && (aVar2 = detailPagePanelFlow2.f10126t) != null && !BaseDataFlowViewModel.this.q && (relatedRecommendRecyclerAdapter = this.x) != null) {
                relatedRecommendRecyclerAdapter.LLLLLLLLLL();
            }
        }
        RelatedRecommendRecyclerAdapter relatedRecommendRecyclerAdapter3 = this.x;
        if (relatedRecommendRecyclerAdapter3 != null) {
            relatedRecommendRecyclerAdapter3.setShowFooter(true);
        }
        DetailPagePanelFlow detailPagePanelFlow3 = this.j;
        if (detailPagePanelFlow3 != null && (aVar = detailPagePanelFlow3.f10126t) != null) {
            BaseDataFlowViewModel.this.c.observe(this.q, new C942603fZ(new ALambdaS910S0100000_26(this, 174)));
            BaseDataFlowViewModel.this.j.observe(this.q, new C942603fZ(new ALambdaS499S0200000_26(this, (C1230580i1F) aVar, (BaseDataFlowViewModel<Aweme, FlowAwemeSet>.a) 28)));
            BaseDataFlowViewModel.this.i.observe(this.q, new C942603fZ(new ALambdaS910S0100000_26(this, 175)));
            BaseDataFlowViewModel.this.e.observe(this.q, new C942603fZ(new ALambdaS910S0100000_26(this, 176)));
            BaseDataFlowViewModel.this.n.observe(this.q, new C942603fZ(new ALambdaS499S0200000_26(this, (C1230580i1F) aVar, (BaseDataFlowViewModel<Aweme, FlowAwemeSet>.a) 29)));
            BaseDataFlowViewModel.this.g.observe(this.q, new C942603fZ(new ALambdaS910S0100000_26(this, 177)));
            BaseDataFlowViewModel.this.f10125m.observe(this.q, new C942603fZ(new ALambdaS910S0100000_26(this, 178)));
        }
    }
}
