package com.bytedance.android.gamecp.business.gamedetail.component.scaffold;

import X.C0PLE;
import X.C0WPS;
import X.C11U6;
import X.C1618880s7X;
import X.C1884240z1X;
import X.C1884260z1Z;
import X.C1884290z1c;
import X.C19545111Sc;
import X.C19619511ig;
import X.C19626811jr;
import X.C19634211l3;
import X.C19638211lh;
import X.C19650911nk;
import X.C19663611pn;
import X.C19665311q4;
import X.C19670511qu;
import X.C19671011qz;
import X.C19672911rI;
import X.C823010WAe;
import X.C826900WPd;
import X.InterfaceC19657211ol;
import X.InterfaceC19669411qj;
import X.InterfaceC19671611r5;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4;
import com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.ui.RoundRectLayoutV2;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.model.GameImageBundler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.imagepipeline.image.ImageInfo;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public final class ScaffoldWidgetV2 extends BaseMonitorRecyclerList<C19663611pn, DetailPageViewItemProps, NestedParentRecyclerView> implements InterfaceC19657211ol, InterfaceC19669411qj {
    public View A;
    public View B;
    public View C;
    public int C1;
    public View D;
    public View E;
    public final boolean F;
    public float G;
    public final Integer H;
    public View H0;
    public boolean H1;
    public float I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f5460J;
    public View K;
    public BottomSheetBehavior<View> L;
    public View L0;
    public float L1;
    public View M;
    public Boolean N;

    /* renamed from: O, reason: collision with root package name */
    public ViewGroup f5461O;
    public ViewGroup P;
    public View P0;
    public View Q;
    public final Lazy R;
    public RoundRectLayoutV2 S;
    public HSImageView T;
    public View U;
    public ViewGroup V;
    public float V0;
    public View W;

    /* renamed from: X, reason: collision with root package name */
    public RoundRectLayoutV2 f5462X;

    /* renamed from: Y, reason: collision with root package name */
    public HSImageView f5463Y;
    public View Z;
    public float b1;
    public final Lazy g1;
    public final C19619511ig h;
    public final C19626811jr i;
    public final PureWidget<DetailPageViewItemProps> j;
    public final PureWidget<DetailPageViewItemProps> k;
    public final PureWidget<DetailPageViewItemProps> l;

    /* renamed from: m, reason: collision with root package name */
    public final C19665311q4 f5464m;
    public final Function2<Integer, SVEAdapter<DetailPageViewItemProps, ?>, RecyclerViewItemWidget<? extends DetailPageViewItemProps>> n;
    public int o;
    public View p;
    public View p1;
    public Function1<? super ScaffoldWidgetV2, Unit> q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5465t;
    public final boolean u;
    public float u1;
    public final boolean v;
    public int v1;
    public final boolean w;
    public final boolean x;
    public int x1;
    public View y;
    public int y1;
    public View z;

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC19669411qj
    public final NestedParentRecyclerView H1() {
        return uh();
    }

    public final int Eh() {
        return ((Number) this.f5460J.getValue()).intValue();
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        if (C0WPS.LIZ()) {
            return R.layout.__res_0x7f0d143c;
        }
        return R.layout.__res_0x7f0d143b;
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        uh().setAdapter(null);
    }

    public final int Ch() {
        if (C0WPS.LIZ()) {
            return 0;
        }
        return C826900WPd.LIZIZ(44.0f) + Eh();
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: Dh, reason: merged with bridge method [inline-methods] */
    public final NestedParentRecyclerView uh() {
        NestedParentRecyclerView nestedParentRecyclerView;
        View view = this.contentView;
        if (view == null || (nestedParentRecyclerView = (NestedParentRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wn1)) == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            return new NestedParentRecyclerView(context, null, 6, 0);
        }
        return nestedParentRecyclerView;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        if (this.M == null) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            this.M = C823010WAe.LIZ(context, getLayoutId());
        }
        return this.M;
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        int itemCount;
        ListAdapter listAdapter = this.d;
        if (listAdapter != null) {
            itemCount = listAdapter.getItemCount();
        } else {
            itemCount = 0;
        }
        IntRange intRange = new IntRange(0, itemCount);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = uh().findViewHolderForAdapterPosition(first);
                if (viewHolderFindViewHolderForAdapterPosition != null && (viewHolderFindViewHolderForAdapterPosition instanceof C19672911rI)) {
                    LifecycleOwner lifecycleOwner = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner instanceof GameTabWidget) {
                        Intrinsics.checkNotNull(lifecycleOwner, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget");
                        BaseGameDetailTabWidget<?> baseGameDetailTabWidgetKh = ((GameTabWidget) lifecycleOwner).Kh();
                        if (baseGameDetailTabWidgetKh == null) {
                            return null;
                        }
                        return baseGameDetailTabWidgetKh.Zb();
                    }
                    LifecycleOwner lifecycleOwner2 = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner2 instanceof NavBarWidget) {
                        Intrinsics.checkNotNull(lifecycleOwner2, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget");
                        return ((NavBarWidget) lifecycleOwner2).Zb();
                    }
                    LifecycleOwner lifecycleOwner3 = ((C19672911rI) viewHolderFindViewHolderForAdapterPosition).a;
                    if (lifecycleOwner3 instanceof NavTabWidgetV4) {
                        Intrinsics.checkNotNull(lifecycleOwner3, "null cannot be cast to non-null type com.bytedance.android.gamecp.business.gamedetail.component.nav.NavTabWidgetV4");
                        return ((NavTabWidgetV4) lifecycleOwner3).Zb();
                    }
                }
                if (first == last) {
                    break;
                }
                first++;
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        boolean z;
        Integer numValueOf;
        final boolean z2;
        final C19638211lh c19638211lhLIZJ;
        int iLIZIZ;
        ViewGroup viewGroupLJFF;
        int measuredWidth;
        int measuredHeight;
        boolean z3;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ;
        Integer numValueOf2;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ2;
        GameImageBundler gameImageBundlerLIZIZ;
        String str;
        boolean z4;
        Object obj;
        String str2;
        int i;
        C19638211lh c19638211lhLIZJ4;
        C19650911nk c19650911nkLIZIZ3;
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        Drawable background;
        C19638211lh c19638211lhLIZJ5;
        C19650911nk c19650911nkLIZIZ4;
        Drawable drawableMutate2;
        GradientDrawable gradientDrawable2;
        Drawable background2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C19638211lh c19638211lhLIZJ6;
        Integer num;
        C19638211lh c19638211lhLIZJ7;
        C19650911nk c19650911nkLIZIZ5;
        View view;
        BottomSheetBehavior<View> bottomSheetBehavior;
        String str3 = ProfileManager.VERSION;
        super.onMount();
        Function1<? super ScaffoldWidgetV2, Unit> function1 = this.q;
        if (function1 != null) {
            function1.invoke(this);
        }
        C19619511ig c19619511ig = this.h;
        if (c19619511ig != null && c19619511ig.LIZLLL()) {
            z = true;
        } else {
            z = false;
        }
        try {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.ehu);
            this.K = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
            this.L = BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.sca5.sca47", "omou", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (!z && this.F && (bottomSheetBehavior = this.L) != null) {
            bottomSheetBehavior.setPeekHeight(MathKt__MathJVMKt.roundToInt(C19545111Sc.LIZ() + Ch()));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._0_o_res_0x7f0ab164);
        this.A = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (this.F && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setPadding(0, Eh(), 0, 0);
        }
        final NestedParentRecyclerView nestedParentRecyclerViewUh = uh();
        nestedParentRecyclerViewUh.setMChildNestedScrollViewProvider(this);
        nestedParentRecyclerViewUh.setItemAnimator(null);
        nestedParentRecyclerViewUh.LJJIFFI();
        nestedParentRecyclerViewUh.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.11qB
            public boolean a;
            public boolean b;
            public float c;

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrollStateChanged(RecyclerView recyclerView, int i2) {
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrollStateChanged(recyclerView, i2);
                float fComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - recyclerView.getMeasuredHeight();
                if (fComputeVerticalScrollRange > 0.0f) {
                    this.c = fComputeVerticalScrollRange;
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i2, int i3) {
                C19663511pm c19663511pm;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i2, i3);
                this.d.G += i3;
                float fComputeVerticalScrollRange = this.c;
                float f = 0.0f;
                if (fComputeVerticalScrollRange <= 0.0f) {
                    fComputeVerticalScrollRange = recyclerView.computeVerticalScrollRange() - recyclerView.getMeasuredHeight();
                }
                int top = 0;
                this.a = false;
                this.b = false;
                if (!recyclerView.canScrollVertically(1)) {
                    fComputeVerticalScrollRange = this.d.G;
                    this.a = true;
                } else if (!recyclerView.canScrollVertically(-1)) {
                    this.d.G = 0.0f;
                    this.b = true;
                }
                if (fComputeVerticalScrollRange > 0.0f) {
                    f = this.d.G / fComputeVerticalScrollRange;
                    if (f > 1.0f) {
                        f = 1.0f;
                    }
                }
                this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19665811q9(new C19664311pu(f, fComputeVerticalScrollRange, this.d.G, i3, this.a, this.b)));
                ScaffoldWidgetV2 scaffoldWidgetV2 = this.d;
                scaffoldWidgetV2.getClass();
                if (i3 > 0) {
                    scaffoldWidgetV2.sendIntent(new C1758370vkW(0, true));
                } else if (i3 < 0) {
                    scaffoldWidgetV2.sendIntent(new C1758370vkW(1, true));
                }
                if (nestedParentRecyclerViewUh.getLayoutManager() instanceof LinearLayoutManager) {
                    RecyclerView.LayoutManager layoutManager = nestedParentRecyclerViewUh.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
                    int i4 = this.d.o;
                    if (viewFindViewByPosition != null) {
                        top = viewFindViewByPosition.getTop();
                    }
                    if ((-top) > i4) {
                        if (nestedParentRecyclerViewUh.LJJII()) {
                            this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(3));
                            return;
                        } else {
                            this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(5));
                            return;
                        }
                    }
                    if (linearLayoutManager.findFirstVisibleItemPosition() != 0) {
                        if (nestedParentRecyclerViewUh.LJJII()) {
                            this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(3));
                            return;
                        } else {
                            this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(5));
                            return;
                        }
                    }
                    C19664211pt c19664211pt = (C19664211pt) ((InterfaceC19618411iV) this.d.useState(C19625611jf.LIZ(), null).getFirst()).LIZIZ();
                    if (c19664211pt == null || (c19663511pm = c19664211pt.LIZ) == null) {
                        return;
                    }
                    int i5 = c19663511pm.LIZJ;
                    if (i5 != 2 && i5 != 3 && i5 != 5) {
                        return;
                    }
                    this.d.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(6));
                }
            }
        });
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ocq);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ocr);
        this.z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ocs);
        if (this.u && (view = this.p) != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(view);
        }
        C19626811jr c19626811jr = this.i;
        if (c19626811jr != null && (c19638211lhLIZJ7 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ5 = c19638211lhLIZJ7.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ5.LIZ(R.color.__res_0x7f060cab));
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (num = this.H) != null && num.intValue() == 2) {
            float[] fArrLIZIZ = C19671011qz.LIZIZ(numValueOf.intValue());
            Intrinsics.checkNotNullExpressionValue(fArrLIZIZ, "colorInt2HSB(...)");
            int iLIZ = C19671011qz.LIZ(fArrLIZIZ[0], 0.6f, 0.46f);
            View view2 = this.p;
            if (view2 != null) {
                view2.setBackgroundColor(iLIZ);
            }
        }
        NestedParentRecyclerView nestedParentRecyclerViewUh2 = uh();
        C19626811jr c19626811jr2 = this.i;
        if (c19626811jr2 != null && (c19638211lhLIZJ6 = c19626811jr2.LIZJ()) != null && c19638211lhLIZJ6.LJIIIIZZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        C19626811jr c19626811jr3 = this.i;
        if (c19626811jr3 != null) {
            c19638211lhLIZJ = c19626811jr3.LIZJ();
        } else {
            c19638211lhLIZJ = null;
        }
        nestedParentRecyclerViewUh2.addItemDecoration(new RecyclerView.ItemDecoration(z2, c19638211lhLIZJ) { // from class: X.11uE
            public final boolean a;
            public final C19638211lh b;
            public final Paint c;

            {
                C19650911nk c19650911nkLIZIZ6;
                this.a = z2;
                this.b = c19638211lhLIZJ;
                Paint paint = new Paint();
                this.c = paint;
                paint.setAntiAlias(true);
                int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = 0;
                if (c19638211lhLIZJ != null && c19638211lhLIZJ.LJIIIIZZ && ((c19650911nkLIZIZ6 = c19638211lhLIZJ.LIZIZ()) == null || !c19650911nkLIZIZ6.LJ())) {
                    iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF3F3F4");
                }
                paint.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(c, "c");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childCount = parent.getChildCount();
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = parent.getChildAt(i2);
                    int childAdapterPosition = parent.getChildAdapterPosition(childAt);
                    if (childAdapterPosition != 0) {
                        if (childAdapterPosition != 1) {
                            c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(8.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.c);
                        } else {
                            c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(20.0f), C826900WPd.LJIIIIZZ(), childAt.getTop() + C826900WPd.LIZIZ(20.0f)), this.c);
                        }
                    }
                }
            }

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view3, RecyclerView parent, RecyclerView.State state) {
                C19650911nk c19650911nkLIZIZ6;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view3, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view3);
                int iLIZIZ2 = 0;
                if (childAdapterPosition != 0) {
                    if (childAdapterPosition != 1) {
                        outRect.top = C826900WPd.LIZIZ(8.0f);
                        return;
                    }
                    C19638211lh c19638211lh = this.b;
                    if (c19638211lh == null || !c19638211lh.LJIIIIZZ || (c19650911nkLIZIZ6 = c19638211lh.LIZIZ()) == null || !c19650911nkLIZIZ6.LJ()) {
                        if (this.a) {
                            iLIZIZ2 = C826900WPd.LIZIZ(8.0f);
                        } else {
                            iLIZIZ2 = C826900WPd.LIZIZ(16.0f);
                        }
                    }
                    outRect.top = iLIZIZ2;
                    return;
                }
                outRect.top = 0;
            }
        });
        if (!((C19619511ig) useConstant(C19634211l3.LIZIZ)).LIZJ() && this.F && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.wb0)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, Eh(), 0, 0);
        }
        if (C0WPS.LIZ()) {
            C826900WPd.LIZIZ(40.0f);
        }
        if (this.f5465t) {
            iLIZIZ = C826900WPd.LIZIZ(108.0f);
        } else {
            iLIZIZ = C826900WPd.LIZIZ(88.0f);
        }
        this.o = iLIZIZ;
        if (this.u) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jup);
            this.Q = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                C19670511qu.LJII(Ch(), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
            this.S = (RoundRectLayoutV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juq);
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jur);
            this.T = hSImageView;
            C1618880s7X.LJFF(hSImageView);
            this.U = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jus);
            this.V = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jui);
            this.W = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juh);
            this.f5462X = (RoundRectLayoutV2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juj);
            if (!this.F) {
                float fLIZ = C826900WPd.LIZ(12.0f);
                RoundRectLayoutV2 roundRectLayoutV2 = this.f5462X;
                if (roundRectLayoutV2 != null) {
                    roundRectLayoutV2.LIZ(fLIZ, 0.0f, 0.0f, 0.0f);
                }
            }
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juk);
            this.f5463Y = hSImageView2;
            C1618880s7X.LJFF(hSImageView2);
            this.Z = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jul);
            this.H0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jum);
            this.L0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jun);
            this.P0 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.juo);
            ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView.getRootView(), R.id.ehu);
            this.f5461O = viewGroup;
            if (viewGroup != null) {
                viewGroupLJFF = UtilityKotlinExtentionsKt.LJFF(viewGroup);
            } else {
                viewGroupLJFF = null;
            }
            this.P = viewGroupLJFF;
            C19626811jr c19626811jr4 = this.i;
            if (c19626811jr4 != null && (c19638211lhLIZJ5 = c19626811jr4.LIZJ()) != null && (c19650911nkLIZIZ4 = c19638211lhLIZJ5.LIZIZ()) != null) {
                int iLIZ2 = c19650911nkLIZIZ4.LIZ(R.color.__res_0x7f060cab);
                View view3 = this.Q;
                if (view3 != null && (background2 = view3.getBackground()) != null) {
                    drawableMutate2 = background2.mutate();
                } else {
                    drawableMutate2 = null;
                }
                if ((drawableMutate2 instanceof GradientDrawable) && (gradientDrawable2 = (GradientDrawable) drawableMutate2) != null) {
                    gradientDrawable2.setColor(iLIZ2);
                }
            }
            C19626811jr c19626811jr5 = this.i;
            if (c19626811jr5 != null && (c19638211lhLIZJ4 = c19626811jr5.LIZJ()) != null && (c19650911nkLIZIZ3 = c19638211lhLIZJ4.LIZIZ()) != null) {
                int iLIZ3 = c19650911nkLIZIZ3.LIZ(R.color.__res_0x7f060cab);
                if (this.F) {
                    View view4 = this.W;
                    if (view4 != null) {
                        view4.setBackgroundColor(iLIZ3);
                    }
                } else {
                    View view5 = this.W;
                    if (view5 != null) {
                        view5.setBackgroundResource(R.drawable.__res_0x7f0821f1);
                    }
                    View view6 = this.W;
                    if (view6 != null && (background = view6.getBackground()) != null) {
                        drawableMutate = background.mutate();
                    } else {
                        drawableMutate = null;
                    }
                    if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                        gradientDrawable.setColor(iLIZ3);
                    }
                }
            }
            ViewGroup viewGroup2 = this.V;
            if (viewGroup2 != null) {
                UtilsKt.LIZJ(viewGroup2);
                ViewGroup viewGroup3 = this.P;
                if (viewGroup3 != null) {
                    viewGroup3.addView(this.V, 0);
                }
            }
            ViewGroup viewGroup4 = this.f5461O;
            if (viewGroup4 != null) {
                ViewGroup viewGroup5 = this.V;
                if (viewGroup5 != null) {
                    C19670511qu.LJIIIIZZ(viewGroup5, C19670511qu.LIZIZ(viewGroup4));
                }
                ViewGroup viewGroup6 = this.V;
                if (viewGroup6 != null) {
                    ViewGroup.LayoutParams layoutParams = viewGroup4.getLayoutParams();
                    if (layoutParams != null) {
                        i = layoutParams.height;
                    } else {
                        i = 0;
                    }
                    C19670511qu.LIZLLL(viewGroup6, i);
                }
                ViewGroup viewGroup7 = this.V;
                if (viewGroup7 != null) {
                    C19670511qu.LIZJ(viewGroup7, C19670511qu.LIZ(viewGroup4));
                }
            }
            ViewGroup viewGroup8 = this.f5461O;
            if (viewGroup8 != null) {
                measuredWidth = viewGroup8.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
            this.y1 = measuredWidth;
            ViewGroup viewGroup9 = this.f5461O;
            if (viewGroup9 != null) {
                measuredHeight = viewGroup9.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            this.C1 = measuredHeight;
            C19619511ig c19619511ig2 = this.h;
            if (c19619511ig2 != null && c19619511ig2.LIZLLL()) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.H1 = z3;
            uh().LJIJJLI(new InterfaceC19671611r5() { // from class: X.11qt
                @Override // X.InterfaceC19671611r5
                public final void LIZ(int i2, int i3) {
                    int i4;
                    int i5;
                    if (this.LIZ.f5465t) {
                        int size = View.MeasureSpec.getSize(i2);
                        ScaffoldWidgetV2 scaffoldWidgetV2 = this.LIZ;
                        if (size != scaffoldWidgetV2.y1 && size > 0 && (i4 = scaffoldWidgetV2.v1) > 0 && (i5 = scaffoldWidgetV2.x1) > 0) {
                            scaffoldWidgetV2.y1 = size;
                            scaffoldWidgetV2.zh(i4, i5);
                        }
                    }
                    if (this.LIZ.H1) {
                        int size2 = View.MeasureSpec.getSize(i3);
                        ScaffoldWidgetV2 scaffoldWidgetV22 = this.LIZ;
                        if (size2 != scaffoldWidgetV22.C1 && size2 > 0) {
                            scaffoldWidgetV22.C1 = size2;
                            try {
                                ViewGroup viewGroup10 = scaffoldWidgetV22.f5461O;
                                if (viewGroup10 != null) {
                                    BottomSheetBehavior.from(viewGroup10).setPeekHeight(size2);
                                } else {
                                    viewGroup10 = null;
                                }
                                Result.m1866constructorimpl(viewGroup10);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.gam2.com3.sca5.ScaffoldWidgetV2$initFullHeadImageViewAdapterFoldScreen$1", "onPreMeasure", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th2));
                            }
                        }
                    }
                }
            });
            if (this.f5465t) {
                RoundRectLayoutV2 roundRectLayoutV22 = this.S;
                if (roundRectLayoutV22 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(roundRectLayoutV22);
                }
                RoundRectLayoutV2 roundRectLayoutV23 = this.S;
                if (roundRectLayoutV23 != null) {
                    C19670511qu.LJII(Ch(), roundRectLayoutV23);
                }
                RoundRectLayoutV2 roundRectLayoutV24 = this.f5462X;
                if (roundRectLayoutV24 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(roundRectLayoutV24);
                }
                C19626811jr c19626811jr6 = this.i;
                if (c19626811jr6 != null && (c19638211lhLIZJ3 = c19626811jr6.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ3.LIZIZ()) != null && (gameImageBundlerLIZIZ = c19650911nkLIZIZ2.LIZIZ()) != null) {
                    HSImageView hSImageView3 = this.T;
                    if (hSImageView3 != null) {
                        hSImageView3.setAlpha(0.0f);
                        C11U6.LIZ(hSImageView3, gameImageBundlerLIZIZ, null, gameImageBundlerLIZIZ.getThumbImageUrl());
                    }
                    HSImageView hSImageView4 = this.f5463Y;
                    if (hSImageView4 != null) {
                        hSImageView4.setAlpha(0.0f);
                        boolean z5 = C1884240z1X.LIZ;
                        Pair[] pairArr = new Pair[4];
                        C19619511ig c19619511ig3 = this.h;
                        String str4 = "";
                        if (c19619511ig3 == null || (str = c19619511ig3.LIZ) == null) {
                            str = "";
                        }
                        pairArr[0] = TuplesKt.to("game_id", str);
                        C19619511ig c19619511ig4 = this.h;
                        if (c19619511ig4 != null && (str2 = c19619511ig4.LJJLIL) != null) {
                            str4 = str2;
                        }
                        pairArr[1] = TuplesKt.to("game_name", str4);
                        String thumbImageUrl = gameImageBundlerLIZIZ.getThumbImageUrl();
                        if (thumbImageUrl != null && thumbImageUrl.length() > 0) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        if (!z4) {
                            obj = "0";
                        } else {
                            obj = ProfileManager.VERSION;
                        }
                        pairArr[2] = TuplesKt.to("has_thumb_image", obj);
                        String thumbHeifImageUrl = gameImageBundlerLIZIZ.getThumbHeifImageUrl();
                        if (thumbHeifImageUrl == null || thumbHeifImageUrl.length() <= 0) {
                            str3 = "0";
                        }
                        pairArr[3] = TuplesKt.to("has_thumb_heif_image", str3);
                        C11U6.LIZ(hSImageView4, gameImageBundlerLIZIZ, new C1884260z1Z(new C1884290z1c() { // from class: X.0z1d
                            @Override // X.C1884290z1c, X.InterfaceC1884280z1b
                            public final void LIZJ(String str5, ImageInfo imageInfo, Animatable animatable, long j, boolean z6) {
                                int width;
                                super.LIZJ(str5, imageInfo, animatable, j, z6);
                                ScaffoldWidgetV2 scaffoldWidgetV2 = this.LIZ;
                                int height = 0;
                                if (imageInfo != null) {
                                    width = imageInfo.getWidth();
                                    height = imageInfo.getHeight();
                                } else {
                                    width = 0;
                                }
                                scaffoldWidgetV2.zh(width, height);
                            }
                        }, "dygame_tech_detail_header_image_load", MapsKt__MapsKt.mutableMapOf(pairArr)), gameImageBundlerLIZIZ.getThumbImageUrl());
                    }
                }
                C19626811jr c19626811jr7 = this.i;
                if (c19626811jr7 != null && (c19638211lhLIZJ2 = c19626811jr7.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ2.LIZIZ()) != null && (numValueOf2 = Integer.valueOf(c19650911nkLIZIZ.LIZ(R.color.__res_0x7f060cab))) != null) {
                    int iLIZ4 = C0PLE.LIZ(0.75f, numValueOf2.intValue());
                    View view7 = this.Z;
                    if (view7 != null) {
                        view7.setBackground(Ah(iLIZ4, 0));
                    }
                    View view8 = this.H0;
                    if (view8 != null) {
                        view8.setBackground(Ah(numValueOf2.intValue(), iLIZ4));
                    }
                    View view9 = this.L0;
                    if (view9 != null) {
                        view9.setBackgroundColor(numValueOf2.intValue());
                    }
                    View view10 = this.P0;
                    if (view10 != null) {
                        view10.setBackgroundColor(numValueOf2.intValue());
                    }
                    View view11 = this.U;
                    if (view11 != null) {
                        view11.setBackground(Ah(numValueOf2.intValue(), 0));
                    }
                }
            }
        }
    }

    public final void Bh(boolean z) {
        if (z) {
            View view = this.Q;
            if (view != null) {
                UtilityKotlinExtentionsKt.LJIIJ(view);
            }
            View view2 = this.W;
            if (view2 != null) {
                view2.setAlpha(0.0f);
                return;
            }
            return;
        }
        View view3 = this.Q;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIIIIZZ(view3);
        }
        View view4 = this.W;
        if (view4 == null) {
            return;
        }
        view4.setAlpha(1.0f);
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: Fh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19663611pn props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 86));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 214));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 215));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 216));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 212));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidgetV2$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJIIIIZZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 213));
    }

    public final void Hh(boolean z) {
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ;
        C19638211lh c19638211lhLIZJ2;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ3;
        C19650911nk c19650911nkLIZIZ2;
        Integer num;
        if (z) {
            if (this.f5465t) {
                View view = this.p;
                if (view != null) {
                    view.setPadding(0, Ch(), 0, 0);
                }
                View view2 = this.z;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view2);
                }
                View view3 = this.y;
                if (view3 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view3);
                }
            } else {
                View view4 = this.p;
                if (view4 != null) {
                    view4.setPadding(0, Ch(), 0, 0);
                }
                View view5 = this.z;
                if (view5 != null) {
                    UtilityKotlinExtentionsKt.LJIIIIZZ(view5);
                }
                View view6 = this.y;
                if (view6 != null) {
                    UtilityKotlinExtentionsKt.LJIIJ(view6);
                }
            }
        } else {
            View view7 = this.p;
            if (view7 != null) {
                view7.setPadding(0, 0, 0, 0);
            }
        }
        if (!Intrinsics.areEqual(this.N, Boolean.valueOf(z))) {
            this.N = Boolean.valueOf(z);
            C19626811jr c19626811jr = this.i;
            if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ3.LIZIZ()) != null) {
                numValueOf = Integer.valueOf(c19650911nkLIZIZ2.LIZ(R.color.__res_0x7f060cab));
                if (numValueOf != null && (num = this.H) != null && num.intValue() == 2) {
                    float[] fArrLIZIZ = C19671011qz.LIZIZ(numValueOf.intValue());
                    Intrinsics.checkNotNullExpressionValue(fArrLIZIZ, "colorInt2HSB(...)");
                    numValueOf = Integer.valueOf(C19671011qz.LIZ(fArrLIZIZ[0], 0.5f, 0.35f));
                }
            } else {
                numValueOf = null;
            }
            C19626811jr c19626811jr2 = this.i;
            if (c19626811jr2 != null && (c19638211lhLIZJ = c19626811jr2.LIZJ()) != null && c19638211lhLIZJ.LJIIIIZZ()) {
                Integer num2 = this.H;
                if (num2 != null && num2.intValue() == 1) {
                    C19626811jr c19626811jr3 = this.i;
                    if (c19626811jr3 != null && (c19638211lhLIZJ2 = c19626811jr3.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ2.LIZIZ()) != null) {
                        numValueOf = Integer.valueOf(c19650911nkLIZIZ.LIZ(R.color.white));
                    } else {
                        numValueOf = Integer.valueOf(C826900WPd.LIZJ(R.color.white));
                    }
                } else {
                    numValueOf = Integer.valueOf(C826900WPd.LIZJ(R.color.__res_0x7f060ce5));
                }
            }
            if (z) {
                if (numValueOf != null) {
                    View view8 = this.y;
                    if (view8 != null) {
                        view8.setBackgroundColor(numValueOf.intValue());
                    }
                    View view9 = this.z;
                    if (view9 != null) {
                        view9.setBackgroundColor(numValueOf.intValue());
                    }
                } else {
                    View view10 = this.y;
                    if (view10 != null) {
                        view10.setBackgroundResource(R.color.__res_0x7f060cab);
                    }
                    View view11 = this.z;
                    if (view11 != null) {
                        view11.setBackgroundResource(R.color.__res_0x7f060cab);
                    }
                }
                View view12 = this.p;
                if (view12 != null) {
                    view12.setBackgroundResource(R.color.transparent);
                    return;
                }
                return;
            }
            if (numValueOf != null) {
                View view13 = this.p;
                if (view13 != null) {
                    view13.setBackgroundColor(numValueOf.intValue());
                }
            } else {
                View view14 = this.p;
                if (view14 != null) {
                    view14.setBackgroundResource(R.color.__res_0x7f060cab);
                }
            }
            View view15 = this.y;
            if (view15 != null) {
                view15.setBackgroundResource(R.color.transparent);
            }
            View view16 = this.z;
            if (view16 == null) {
                return;
            }
            view16.setBackgroundResource(R.color.transparent);
        }
    }

    public static GradientDrawable Ah(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.BOTTOM_TOP, new int[]{i, i2});
        gradientDrawable.setGradientType(0);
        return gradientDrawable;
    }

    public final void zh(int i, int i2) {
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        if (i > 0 && i2 > 0) {
            this.v1 = i;
            this.x1 = i2;
            int i3 = this.y1;
            if (i3 > 0) {
                int i4 = (int) (((i2 * 1.0f) / i) * i3);
                if (this.F) {
                    C19626811jr c19626811jr = this.i;
                    if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null && Intrinsics.areEqual(c19650911nkLIZIZ.LJFF(), Boolean.TRUE)) {
                        int iLIZIZ = C826900WPd.LIZIZ(200.0f);
                        if (i4 < iLIZIZ) {
                            iLIZIZ = i4;
                        }
                        RoundRectLayoutV2 roundRectLayoutV2 = this.f5462X;
                        if (roundRectLayoutV2 != null) {
                            C19670511qu.LIZLLL(roundRectLayoutV2, iLIZIZ);
                        }
                        HSImageView hSImageView = this.f5463Y;
                        if (hSImageView != null) {
                            C19670511qu.LIZLLL(hSImageView, i4);
                        }
                        HSImageView hSImageView2 = this.T;
                        if (hSImageView2 != null) {
                            C19670511qu.LIZLLL(hSImageView2, i4);
                        }
                        double d = iLIZIZ;
                        int i5 = (int) (0.325d * d);
                        View view = this.Z;
                        if (view != null) {
                            C19670511qu.LIZLLL(view, i5);
                        }
                        View view2 = this.H0;
                        if (view2 != null) {
                            C19670511qu.LIZLLL(view2, i5);
                        }
                        View view3 = this.L0;
                        if (view3 != null) {
                            C19670511qu.LIZLLL(view3, (int) (d * 0.1d));
                        }
                        View view4 = this.L0;
                        if (view4 != null) {
                            UtilityKotlinExtentionsKt.LJIIJ(view4);
                        }
                    } else {
                        RoundRectLayoutV2 roundRectLayoutV22 = this.f5462X;
                        if (roundRectLayoutV22 != null) {
                            C19670511qu.LIZLLL(roundRectLayoutV22, i4);
                        }
                        HSImageView hSImageView3 = this.f5463Y;
                        if (hSImageView3 != null) {
                            C19670511qu.LIZLLL(hSImageView3, i4);
                        }
                        HSImageView hSImageView4 = this.T;
                        if (hSImageView4 != null) {
                            C19670511qu.LIZLLL(hSImageView4, i4);
                        }
                        int i6 = (int) ((i4 * 0.75d) / 2);
                        View view5 = this.Z;
                        if (view5 != null) {
                            C19670511qu.LIZLLL(view5, i6);
                        }
                        View view6 = this.H0;
                        if (view6 != null) {
                            C19670511qu.LIZLLL(view6, i6);
                        }
                        View view7 = this.L0;
                        if (view7 != null) {
                            UtilityKotlinExtentionsKt.LJIIIIZZ(view7);
                        }
                    }
                } else {
                    int iLIZIZ2 = C826900WPd.LIZIZ(117.0f);
                    int i7 = iLIZIZ2 / 2;
                    RoundRectLayoutV2 roundRectLayoutV23 = this.f5462X;
                    if (roundRectLayoutV23 != null) {
                        C19670511qu.LIZLLL(roundRectLayoutV23, iLIZIZ2);
                    }
                    HSImageView hSImageView5 = this.f5463Y;
                    if (hSImageView5 != null) {
                        C19670511qu.LIZLLL(hSImageView5, i4);
                    }
                    View view8 = this.Z;
                    if (view8 != null) {
                        C19670511qu.LIZLLL(view8, i7);
                    }
                    View view9 = this.H0;
                    if (view9 != null) {
                        C19670511qu.LIZLLL(view9, i7);
                    }
                    View view10 = this.L0;
                    if (view10 != null) {
                        UtilityKotlinExtentionsKt.LJIIIIZZ(view10);
                    }
                }
            }
        }
        HSImageView hSImageView6 = this.T;
        if (hSImageView6 != null) {
            hSImageView6.setAlpha(1.0f);
        }
        HSImageView hSImageView7 = this.f5463Y;
        if (hSImageView7 != null) {
            hSImageView7.setAlpha(1.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScaffoldWidgetV2(C19619511ig c19619511ig, C19626811jr c19626811jr, PureWidget<DetailPageViewItemProps> pureWidget, PureWidget<DetailPageViewItemProps> pureWidget2, PureWidget<DetailPageViewItemProps> pureWidget3, C19665311q4 uiStyle, Function2<? super Integer, ? super SVEAdapter<DetailPageViewItemProps, ?>, ? extends RecyclerViewItemWidget<? extends DetailPageViewItemProps>> block) {
        boolean z;
        boolean zAreEqual;
        boolean zAreEqual2;
        boolean z2;
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        C19638211lh c19638211lhLIZJ2;
        C19638211lh c19638211lhLIZJ3;
        C19638211lh c19638211lhLIZJ4;
        C19638211lh c19638211lhLIZJ5;
        C19638211lh c19638211lhLIZJ6;
        C19650911nk c19650911nkLIZIZ2;
        super(block);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(block, "block");
        this.h = c19619511ig;
        this.i = c19626811jr;
        this.j = pureWidget;
        this.k = pureWidget2;
        this.l = pureWidget3;
        this.f5464m = uiStyle;
        this.n = block;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 114));
        boolean z3 = false;
        if (c19626811jr != null && (c19638211lhLIZJ6 = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ2 = c19638211lhLIZJ6.LIZIZ()) != null && c19650911nkLIZIZ2.LJ()) {
            z = true;
        } else {
            z = false;
        }
        this.f5465t = z;
        if (c19626811jr != null && (c19638211lhLIZJ5 = c19626811jr.LIZJ()) != null) {
            zAreEqual = Intrinsics.areEqual(c19638211lhLIZJ5.LJ(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        this.u = zAreEqual;
        if (c19626811jr != null && (c19638211lhLIZJ4 = c19626811jr.LIZJ()) != null) {
            zAreEqual2 = Intrinsics.areEqual(c19638211lhLIZJ4.LJFF(), Boolean.TRUE);
        } else {
            zAreEqual2 = false;
        }
        this.v = zAreEqual2;
        if (c19626811jr != null && (c19638211lhLIZJ3 = c19626811jr.LIZJ()) != null && c19638211lhLIZJ3.LJIIIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.w = z2;
        if (c19626811jr != null && (c19638211lhLIZJ2 = c19626811jr.LIZJ()) != null && c19638211lhLIZJ2.LJIIIIZZ) {
            z3 = true;
        }
        this.x = z3;
        this.F = true ^ C0WPS.LIZ();
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ.LIZJ());
        } else {
            numValueOf = null;
        }
        this.H = numValueOf;
        this.I = -1.0f;
        this.f5460J = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(110));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 113));
        this.V0 = -1.0f;
        this.b1 = -1.0f;
        this.g1 = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(8));
        this.u1 = -1.0f;
    }
}
