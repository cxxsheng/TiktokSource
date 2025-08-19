package X;

import Y.ACListenerS66S0100000_29;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.view.MaxHeightRecyclerView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377580lqL {
    public static final int LJII;
    public static final int LJIIIIZZ;
    public final Fragment LIZ;
    public MaxHeightRecyclerView LIZIZ;
    public C1377560lqJ LIZJ;
    public View LIZLLL;
    public C1377430lq6 LJ;
    public View LJFF;
    public BottomSheetBehavior<View> LJI;

    static {
        int iLJIIIIZZ = DuxUnitExtensionKt.LJIIIIZZ(305);
        LJII = iLJIIIIZZ;
        LJIIIIZZ = Math.max(ScreenUtils.getScreenHeight(C1740710vI2.LIZJ()) / 2, iLJIIIIZZ + DuxUnitExtensionKt.LJIIIIZZ(72));
    }

    public C1377580lqL(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final void LIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LJFF = rootView;
        C1377430lq6 c1377430lq6 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.s2l);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        MaxHeightRecyclerView maxHeightRecyclerView = (MaxHeightRecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LIZIZ = maxHeightRecyclerView;
        if (maxHeightRecyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRecyclerView");
            maxHeightRecyclerView = null;
        }
        View view = this.LJFF;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view = null;
        }
        maxHeightRecyclerView.setLayoutManager(new GridLayoutManager(view.getContext(), 4));
        this.LIZJ = new C1377560lqJ(this.LIZ);
        MaxHeightRecyclerView maxHeightRecyclerView2 = this.LIZIZ;
        if (maxHeightRecyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRecyclerView");
            maxHeightRecyclerView2 = null;
        }
        C1377560lqJ c1377560lqJ = this.LIZJ;
        if (c1377560lqJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c1377560lqJ = null;
        }
        maxHeightRecyclerView2.setAdapter(c1377560lqJ);
        MaxHeightRecyclerView maxHeightRecyclerView3 = this.LIZIZ;
        if (maxHeightRecyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRecyclerView");
            maxHeightRecyclerView3 = null;
        }
        maxHeightRecyclerView3.setMaxHeight(LJII);
        MaxHeightRecyclerView maxHeightRecyclerView4 = this.LIZIZ;
        if (maxHeightRecyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("panelRecyclerView");
            maxHeightRecyclerView4 = null;
        }
        maxHeightRecyclerView4.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.08ju
            public final int a = 4;
            public int b;
            public int c;
            public int d;

            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                if (this.c == 0) {
                    this.c = ((parent.getMeasuredWidth() - parent.getPaddingStart()) - parent.getPaddingEnd()) / this.a;
                }
                if (view2.getLayoutParams().width != -1 && view2.getLayoutParams().width != -2) {
                    this.d = view2.getLayoutParams().width;
                } else {
                    view2.measure(View.MeasureSpec.makeMeasureSpec(this.c, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(parent.getMeasuredHeight(), Integer.MIN_VALUE));
                    this.d = view2.getMeasuredWidth();
                }
                if (this.b == 0) {
                    int measuredWidth = (parent.getMeasuredWidth() - parent.getPaddingStart()) - parent.getPaddingEnd();
                    int i = this.a;
                    this.b = (measuredWidth - (this.d * i)) / (i - 1);
                }
                int childAdapterPosition = parent.getChildAdapterPosition(view2) % this.a;
                int i2 = this.b;
                int i3 = this.d;
                int i4 = (i2 + i3) * childAdapterPosition;
                int i5 = this.c;
                outRect.left = i4 - (childAdapterPosition * i5);
                outRect.right = (i5 * (childAdapterPosition + 1)) - (i3 + i4);
            }
        });
        View view2 = this.LJFF;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view2 = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.xs_);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = this.LJFF;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behavior = ((CoordinatorLayout.LayoutParams) layoutParams).getBehavior();
        Intrinsics.checkNotNull(behavior, "null cannot be cast to non-null type com.google.android.material.bottomsheet.BottomSheetBehavior<android.view.View>");
        BottomSheetBehavior<View> bottomSheetBehavior = (BottomSheetBehavior) behavior;
        this.LJI = bottomSheetBehavior;
        if (bottomSheetBehavior == null) {
            Intrinsics.throwUninitializedPropertyAccessException("behavior");
            bottomSheetBehavior = null;
        }
        bottomSheetBehavior.setPeekHeight(LJIIIIZZ);
        bottomSheetBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0lqO
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View p0, float f) {
                Intrinsics.checkNotNullParameter(p0, "p0");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 5) {
                    C1377430lq6 c1377430lq62 = this.LIZ.LJ;
                    if (c1377430lq62 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                        c1377430lq62 = null;
                    }
                    C1377430lq6.Zk1(c1377430lq62);
                }
            }
        });
        this.LJ = C1377450lq8.LIZ(this.LIZ);
        View view4 = this.LIZLLL;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendMessageBtn");
            view4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new ACListenerS66S0100000_29(this, 29));
        C1377430lq6 c1377430lq62 = this.LJ;
        if (c1377430lq62 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c1377430lq62 = null;
        }
        c1377430lq62.g.observe(this.LIZ, new C514910K1e(new ALambdaS913S0100000_29(this, 372)));
        C1377430lq6 c1377430lq63 = this.LJ;
        if (c1377430lq63 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c1377430lq6 = c1377430lq63;
        }
        c1377430lq6.f.observe(this.LIZ, new C514910K1e(new ALambdaS913S0100000_29(this, 373)));
    }
}
