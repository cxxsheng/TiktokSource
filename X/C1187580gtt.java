package X;

import Y.ASListenerS16S0100000_26;
import Y.AUListenerS211S0100000_26;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.discover.commodity.holder.selects.filters.items.FilterCornerBg;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderLine;
import com.ss.android.ugc.aweme.search.components.filter.FilterContainerView;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0gtt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public class C1187580gtt extends AbstractC1186690gsS {
    public static final /* synthetic */ int r = 0;
    public final View f;
    public final LinearLayout g;
    public final SmartImageView h;
    public final SmartImageView i;
    public final SmartImageView j;
    public final TextView k;
    public final FilterCornerBg l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3022m;
    public int n;
    public Function0<Unit> o;
    public String p;
    public boolean q;

    public int LJJIJL() {
        return ScreenUtils.getScreenWidth(this.f.getContext());
    }

    public void LJJIJIIJIL() {
        InterfaceC1186810gse interfaceC1186810gse;
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null && (interfaceC1186810gse = filterViewModel.p) != null) {
            interfaceC1186810gse.search(false, false, new SearchResultParam(), false);
        }
    }

    public final void LJJIZ() {
        RenderLine renderLine;
        FilterContainerView filterContainerViewLJJIJIL = LJJIJIL(this.a);
        if (filterContainerViewLJJIJIL == null) {
            return;
        }
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.a, iArr);
        int i = iArr[0];
        int width = this.a.getWidth() + i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(filterContainerViewLJJIJIL, iArr);
        int paddingLeft = iArr[0] + filterContainerViewLJJIJIL.getPaddingLeft();
        int width2 = (iArr[0] + filterContainerViewLJJIJIL.getWidth()) - filterContainerViewLJJIJIL.getPaddingRight();
        int iLJJIJLIJ = LJJIJLIJ(i, this.a.getWidth(), filterContainerViewLJJIJIL.getWidth(), paddingLeft);
        RenderItem renderItemLIZ = LIZ();
        if (renderItemLIZ != null && (renderLine = renderItemLIZ.getRenderLine()) != null && renderLine.getEnableCenterAlignment()) {
            filterContainerViewLJJIJIL.smoothScrollBy(iLJJIJLIJ, 0);
            return;
        }
        if (i < paddingLeft) {
            filterContainerViewLJJIJIL.smoothScrollBy(-((paddingLeft - i) - C1214150hak.LIZJ(this.a)), 0);
        }
        if (width <= width2) {
            return;
        }
        filterContainerViewLJJIJIL.smoothScrollBy(-(width2 - (width + C1214150hak.LIZJ(this.a))), 0);
    }

    public static FilterContainerView LJJIJIL(View view) {
        View view2 = null;
        if (view == null) {
            return null;
        }
        if (view.getParent() instanceof FilterContainerView) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.components.filter.FilterContainerView");
            return (FilterContainerView) parent;
        }
        Object parent2 = view.getParent();
        if (parent2 instanceof View) {
            view2 = (View) parent2;
        }
        return LJJIJIL(view2);
    }

    @Override // X.AbstractC1186690gsS, X.AbstractViewOnClickListenerC1187620gtx, android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        boolean zLIZIZ = LIZIZ();
        FilterViewModel filterViewModel = this.b;
        if (filterViewModel != null) {
            filterViewModel.Zk1(false);
        }
        super.onClick(view);
        if (zLIZIZ && this.c) {
            return;
        }
        LJJIJIIJIL();
        Function0<Unit> function0 = this.o;
        if (function0 != null) {
            function0.invoke();
        }
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0gv4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJJIZ();
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0162  */
    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.BaseSelectItemView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem r12) {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1187580gtt.LJIIJ(com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem):void");
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public void LJIJJLI(FilterViewModel viewModel, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJJLI(viewModel, renderItem);
        if (renderItem.getNeedMutex() != null && !Intrinsics.areEqual(renderItem.getCounterElection(), Boolean.TRUE)) {
            this.c = true;
        }
        RecyclerView recyclerView = viewModel.z;
        if (recyclerView != null) {
            recyclerView.addOnScrollListener(new ASListenerS16S0100000_26(this, 12));
        }
        this.q = viewModel.G;
    }

    public final void LJJIL(Integer num, Integer num2) {
        ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), num, num2);
        valueAnimatorOfObject.setDuration(CameraPositionSearchWaitTime.DEFAULT);
        valueAnimatorOfObject.addUpdateListener(new AUListenerS211S0100000_26(this, 29));
        valueAnimatorOfObject.start();
    }

    public int LJJIJLIJ(int i, int i2, int i3, int i4) {
        return (i + (i2 / 2)) - (i3 / 2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187580gtt(View root, LinearLayout linearLayout, SmartImageView smartImageView, SmartImageView smartImageView2, SmartImageView smartImageView3, TextView textView, FilterCornerBg filterCornerBg) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        this.f = root;
        this.g = linearLayout;
        this.h = smartImageView;
        this.i = smartImageView2;
        this.j = smartImageView3;
        this.k = textView;
        this.l = filterCornerBg;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        if (linearLayout != null) {
            linearLayout.setPadding(iRoundToInt, 0, iRoundToInt, 0);
        }
    }
}
