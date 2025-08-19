package com.bytedance.android.gamecp.business.gamedetail.component.scaffold;

import X.C0WPS;
import X.C0WTU;
import X.C19626811jr;
import X.C19638211lh;
import X.C19650911nk;
import X.C19663611pn;
import X.C19665311q4;
import X.C19672911rI;
import X.C826900WPd;
import X.InterfaceC19657211ol;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.nav.NavBarWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.tab.GameTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedParentRecyclerView;
import com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.ies.sve_list.SVEAdapter;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.IntRange;

/* loaded from: classes35.dex */
public final class ScaffoldWidget extends BaseMonitorRecyclerList<C19663611pn, DetailPageViewItemProps, NestedParentRecyclerView> implements InterfaceC19657211ol {
    public final PureWidget<DetailPageViewItemProps> h;
    public final C19626811jr i;
    public final C19665311q4 j;
    public final Function2<Integer, SVEAdapter<DetailPageViewItemProps, ?>, RecyclerViewItemWidget<? extends DetailPageViewItemProps>> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public View f5458m;
    public View n;
    public View o;
    public View p;
    public Function1<? super ScaffoldWidget, Unit> q;
    public boolean r;
    public final Integer s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f5459t;

    @Override // com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d143a;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        uh().setAdapter(null);
    }

    @Override // com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: zh, reason: merged with bridge method [inline-methods] */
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
        final int iLIZJ;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super.onMount();
        Function1<? super ScaffoldWidget, Unit> function1 = this.q;
        if (function1 != null) {
            function1.invoke(this);
        }
        if (this.f5459t) {
            this.contentView.setPadding(0, C0WTU.LIZLLL(), 0, 0);
        }
        final NestedParentRecyclerView nestedParentRecyclerViewUh = uh();
        nestedParentRecyclerViewUh.setMChildNestedScrollViewProvider(this);
        nestedParentRecyclerViewUh.setItemAnimator(null);
        nestedParentRecyclerViewUh.LJJIFFI();
        nestedParentRecyclerViewUh.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: X.11qC
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                C19663511pm c19663511pm;
                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                super.onScrolled(recyclerView, i, i2);
                ScaffoldWidget scaffoldWidget = this.a;
                scaffoldWidget.getClass();
                int top = 0;
                if (i2 > 0) {
                    scaffoldWidget.sendIntent(new C1758370vkW(0, true));
                } else if (i2 < 0) {
                    scaffoldWidget.sendIntent(new C1758370vkW(1, true));
                }
                if (nestedParentRecyclerViewUh.getLayoutManager() instanceof LinearLayoutManager) {
                    RecyclerView.LayoutManager layoutManager = nestedParentRecyclerViewUh.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                    View viewFindViewByPosition = linearLayoutManager.findViewByPosition(0);
                    int i3 = this.a.l;
                    if (viewFindViewByPosition != null) {
                        top = viewFindViewByPosition.getTop();
                    }
                    if ((-top) > i3) {
                        if (nestedParentRecyclerViewUh.LJJII()) {
                            this.a.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(3));
                            return;
                        } else {
                            this.a.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(5));
                            return;
                        }
                    }
                    if (linearLayoutManager.findFirstVisibleItemPosition() != 0) {
                        if (nestedParentRecyclerViewUh.LJJII()) {
                            this.a.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(3));
                            return;
                        } else {
                            this.a.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(5));
                            return;
                        }
                    }
                    C19664211pt c19664211pt = (C19664211pt) ((InterfaceC19618411iV) this.a.useState(C19625611jf.LIZ(), null).getFirst()).LIZIZ();
                    if (c19664211pt == null || (c19663511pm = c19664211pt.LIZ) == null) {
                        return;
                    }
                    int i4 = c19663511pm.LIZJ;
                    if (i4 != 2 && i4 != 3 && i4 != 5) {
                        return;
                    }
                    this.a.obtainStore().Yk1(C19625611jf.LIZ(), new C19666411qF(6));
                }
            }
        });
        this.f5458m = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ocp);
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jre);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.jrd);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._37v_res_0x7f0ac3b1);
        Integer num = this.s;
        if (num != null && num.intValue() == 1) {
            C19626811jr c19626811jr = this.i;
            if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
                iLIZJ = c19650911nkLIZIZ.LIZ(R.color.white);
            } else {
                iLIZJ = C826900WPd.LIZJ(R.color.white);
            }
            View view = this.n;
            if (view != null) {
                view.setBackgroundColor(iLIZJ);
            }
            View view2 = this.o;
            if (view2 != null) {
                view2.setBackgroundColor(iLIZJ);
            }
            View view3 = this.p;
            if (view3 != null) {
                view3.setBackgroundColor(iLIZJ);
            }
            uh().addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ) { // from class: X.07GP
                public final Paint a;

                {
                    Paint paint = new Paint();
                    this.a = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(iLIZJ);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childCount = parent.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = parent.getChildAt(i);
                        int childAdapterPosition = parent.getChildAdapterPosition(childAt);
                        if (childAdapterPosition != 0) {
                            if (childAdapterPosition != 1) {
                                c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(8.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.a);
                            } else {
                                c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(20.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.a);
                            }
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view4);
                    if (childAdapterPosition != 0) {
                        if (childAdapterPosition != 1) {
                            outRect.top = C826900WPd.LIZIZ(8.0f);
                            return;
                        } else {
                            outRect.top = C826900WPd.LIZIZ(16.0f);
                            return;
                        }
                    }
                    outRect.top = C826900WPd.LIZIZ(0.0f);
                }
            });
        } else {
            NestedParentRecyclerView nestedParentRecyclerViewUh2 = uh();
            final int iLIZJ2 = C826900WPd.LIZJ(R.color.__res_0x7f060ce5);
            nestedParentRecyclerViewUh2.addItemDecoration(new RecyclerView.ItemDecoration(iLIZJ2) { // from class: X.07GP
                public final Paint a;

                {
                    Paint paint = new Paint();
                    this.a = paint;
                    paint.setAntiAlias(true);
                    paint.setColor(iLIZJ2);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(c, "c");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childCount = parent.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View childAt = parent.getChildAt(i);
                        int childAdapterPosition = parent.getChildAdapterPosition(childAt);
                        if (childAdapterPosition != 0) {
                            if (childAdapterPosition != 1) {
                                c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(8.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.a);
                            } else {
                                c.drawRect(new Rect(0, childAt.getTop() - C826900WPd.LIZIZ(20.0f), C826900WPd.LJIIIIZZ(), childAt.getTop()), this.a);
                            }
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view4, RecyclerView parent, RecyclerView.State state) {
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view4, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view4);
                    if (childAdapterPosition != 0) {
                        if (childAdapterPosition != 1) {
                            outRect.top = C826900WPd.LIZIZ(8.0f);
                            return;
                        } else {
                            outRect.top = C826900WPd.LIZIZ(16.0f);
                            return;
                        }
                    }
                    outRect.top = C826900WPd.LIZIZ(0.0f);
                }
            });
        }
        View view4 = this.f5458m;
        if (view4 != null) {
            view4.setPadding(0, this.j.LIZ.LIZLLL, 0, 0);
        }
        this.l = this.j.LIZ.LIZJ;
    }

    @Override // com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerList, com.bytedance.ies.sve_list.RecyclerList
    /* renamed from: Ah, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final void J4(C19663611pn props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 85));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 210));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.scaffold.ScaffoldWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19663611pn) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 211));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScaffoldWidget(PureWidget<DetailPageViewItemProps> pureWidget, C19626811jr c19626811jr, C19665311q4 uiStyle, Function2<? super Integer, ? super SVEAdapter<DetailPageViewItemProps, ?>, ? extends RecyclerViewItemWidget<? extends DetailPageViewItemProps>> block) {
        Integer numValueOf;
        C19638211lh c19638211lhLIZJ;
        C19650911nk c19650911nkLIZIZ;
        super(block);
        Intrinsics.checkNotNullParameter(uiStyle, "uiStyle");
        Intrinsics.checkNotNullParameter(block, "block");
        this.h = pureWidget;
        this.i = c19626811jr;
        this.j = uiStyle;
        this.k = block;
        if (c19626811jr != null && (c19638211lhLIZJ = c19626811jr.LIZJ()) != null && (c19650911nkLIZIZ = c19638211lhLIZJ.LIZIZ()) != null) {
            numValueOf = Integer.valueOf(c19650911nkLIZIZ.LIZJ());
        } else {
            numValueOf = null;
        }
        this.s = numValueOf;
        this.f5459t = !C0WPS.LIZ();
    }
}
