package com.bytedance.android.gamecp.business.gamedetail.page.lynx;

import X.C19654911oO;
import Y.ASListenerS27S0100000_39;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NestedChildRecyclerView;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class GameLynxTabWidgetV4 extends BaseGameDetailTabWidget<C19654911oO> {
    public GameDetailLynxCard i;
    public NestedChildRecyclerView j;
    public final Lazy k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final ASListenerS27S0100000_39 f5477m;

    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorPagerItemWidget, com.bytedance.ies.viewpager.PagerItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final View getLayoutView() {
        return (View) this.k.getValue();
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final void nf() {
        super.nf();
        GameDetailLynxCard gameDetailLynxCard = this.i;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String xh() {
        String str;
        C19654911oO c19654911oO = (C19654911oO) props();
        if (c19654911oO == null || (str = c19654911oO.LIZ) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget
    public final String zh() {
        String str;
        C19654911oO c19654911oO = (C19654911oO) props();
        if (c19654911oO == null || (str = c19654911oO.LIZIZ) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final boolean isMergeMode() {
        return Intrinsics.areEqual(this.k.getValue().getClass(), FrameLayout.class);
    }

    @Override // X.InterfaceC19657211ol
    public final NestedChildRecyclerView Zb() {
        GameDetailLynxCard gameDetailLynxCard;
        NestedChildRecyclerView nestedChildRecyclerView = this.j;
        if ((nestedChildRecyclerView == null || !nestedChildRecyclerView.isAttachedToWindow()) && (gameDetailLynxCard = this.i) != null) {
            NestedChildRecyclerView nestedChildRecyclerViewCh = Ch(gameDetailLynxCard);
            this.j = nestedChildRecyclerViewCh;
            if (nestedChildRecyclerViewCh != null) {
                nestedChildRecyclerViewCh.removeOnScrollListener(this.f5477m);
            }
            NestedChildRecyclerView nestedChildRecyclerView2 = this.j;
            if (nestedChildRecyclerView2 != null) {
                nestedChildRecyclerView2.addOnScrollListener(this.f5477m);
            }
        }
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0071 A[PHI: r7
      0x0071: PHI (r7v6 java.lang.String) = (r7v0 java.lang.String), (r7v7 java.lang.String) binds: [B:26:0x006f, B:24:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0075 A[PHI: r7
      0x0075: PHI (r7v5 java.lang.String) = (r7v0 java.lang.String), (r7v6 java.lang.String) binds: [B:26:0x006f, B:28:0x0073] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e A[PHI: r11
      0x009e: PHI (r11v6 java.lang.String) = (r11v0 java.lang.String), (r11v7 java.lang.String) binds: [B:45:0x009c, B:43:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a2 A[PHI: r11
      0x00a2: PHI (r11v5 java.lang.String) = (r11v0 java.lang.String), (r11v6 java.lang.String) binds: [B:45:0x009c, B:47:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00a5 A[PHI: r11 r12
      0x00a5: PHI (r11v1 java.lang.String) = (r11v5 java.lang.String), (r11v6 java.lang.String) binds: [B:49:0x00a3, B:47:0x00a0] A[DONT_GENERATE, DONT_INLINE]
      0x00a5: PHI (r12v0 java.lang.String) = (r12v4 java.lang.String), (r12v5 java.lang.String) binds: [B:49:0x00a3, B:47:0x00a0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a9 A[PHI: r11 r12
      0x00a9: PHI (r11v4 java.lang.String) = (r11v1 java.lang.String), (r11v5 java.lang.String) binds: [B:51:0x00a7, B:49:0x00a3] A[DONT_GENERATE, DONT_INLINE]
      0x00a9: PHI (r12v3 java.lang.String) = (r12v0 java.lang.String), (r12v4 java.lang.String) binds: [B:51:0x00a7, B:49:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ac A[PHI: r11 r12 r13
      0x00ac: PHI (r11v3 java.lang.String) = (r11v1 java.lang.String), (r11v4 java.lang.String) binds: [B:51:0x00a7, B:53:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r12v2 java.lang.String) = (r12v0 java.lang.String), (r12v3 java.lang.String) binds: [B:51:0x00a7, B:53:0x00aa] A[DONT_GENERATE, DONT_INLINE]
      0x00ac: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:51:0x00a7, B:53:0x00aa] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.android.gamecp.business.gamedetail.page.BaseGameDetailTabWidget, com.bytedance.ies.viewpager.PagerItemWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 283
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.gamedetail.page.lynx.GameLynxTabWidgetV4.uh():void");
    }

    public GameLynxTabWidgetV4(Function1<? super PureWidget<C19654911oO>, Unit> function1) {
        super(function1);
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, NitaOptAB.OPEN_ALL));
        this.l = true;
        this.f5477m = new ASListenerS27S0100000_39(this, 6);
    }

    public final NestedChildRecyclerView Ch(ViewGroup viewGroup) {
        NestedChildRecyclerView nestedChildRecyclerViewCh;
        if (viewGroup instanceof NestedChildRecyclerView) {
            NestedChildRecyclerView nestedChildRecyclerView = (NestedChildRecyclerView) viewGroup;
            if (nestedChildRecyclerView.isAttachedToWindow()) {
                return nestedChildRecyclerView;
            }
        }
        int childCount = viewGroup.getChildCount();
        if (childCount <= 0) {
            return null;
        }
        int i = 0;
        do {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof NestedChildRecyclerView) {
                NestedChildRecyclerView nestedChildRecyclerView2 = (NestedChildRecyclerView) childAt;
                if (nestedChildRecyclerView2.isAttachedToWindow()) {
                    return nestedChildRecyclerView2;
                }
            }
            if ((childAt instanceof ViewGroup) && (nestedChildRecyclerViewCh = Ch((ViewGroup) childAt)) != null) {
                return nestedChildRecyclerViewCh;
            }
            i++;
        } while (i < childCount);
        return null;
    }
}
