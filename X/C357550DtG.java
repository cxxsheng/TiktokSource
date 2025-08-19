package X;

import Y.ASListenerS3S0100000_7;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.widget.NestedScrollView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.collect.slice.CollectYataTemplateManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public class C357550DtG extends NestedScrollView {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public RecyclerView d;
    public RecyclerView e;
    public C357610DtM f;
    public C357610DtM g;
    public ViewGroup h;
    public Pair<? extends Object, Integer> i;
    public boolean j;
    public final C357560DtH k;
    public final ASListenerS3S0100000_7 l;

    public void LJ(int i) {
    }

    public final RecyclerView.OnScrollListener getFirstFpsHook() {
        return null;
    }

    public final ViewGroup getInnerLayout() {
        return this.h;
    }

    public final boolean getNeedBlockLongClick() {
        return this.j;
    }

    public final RecyclerView.OnScrollListener getSecondFpsHook() {
        return null;
    }

    public final void setInnerLayout(ViewGroup viewGroup) {
        this.h = viewGroup;
    }

    public final void setNeedBlockLongClick(boolean z) {
        this.j = z;
    }

    @Override // androidx.core.widget.NestedScrollView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.col.cus5.CollectGoodsTwoRevNestedScrollView", "com_bytedance_android_shopping_collect_custom_view_CollectGoodsTwoRevNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    @Override // androidx.core.widget.NestedScrollView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            java.lang.String r0 = "ev"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = r6.a
            if (r0 == 0) goto L33
            int r0 = r7.getAction()
            r2 = 1
            if (r0 != 0) goto L1c
            X.0DtH r0 = r6.k
            java.util.concurrent.atomic.AtomicBoolean r1 = r0.LIZ
            kotlin.Pair<? extends java.lang.Object, java.lang.Integer> r0 = r6.i
            if (r0 == 0) goto L31
            r0 = 1
        L19:
            r1.set(r0)
        L1c:
            X.0DtH r0 = r6.k
            android.view.GestureDetector r0 = r0.LIZJ
            boolean r0 = r0.onTouchEvent(r7)
            if (r0 == 0) goto L33
        L26:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            if (r0 == 0) goto L57
            boolean r5 = r0.booleanValue()
            goto L38
        L31:
            r0 = 0
            goto L19
        L33:
            boolean r2 = super.onInterceptTouchEvent(r7)
            goto L26
        L38:
            X.0XNM r0 = com.bytedance.android.replay.ReplayContext.LJFF     // Catch: java.lang.Exception -> L4a
            boolean r0 = r0.LIZIZ     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L56
            X.0XNL r0 = X.C0XNL.LIZLLL     // Catch: java.lang.Exception -> L4a
            boolean r0 = r0.LIZIZ()     // Catch: java.lang.Exception -> L4a
            if (r0 == 0) goto L56
            defpackage.v2.LIZIZ(r5, r7, r6)     // Catch: java.lang.Exception -> L4a
            return r5
        L4a:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.sh.col.cus5.CollectGoodsTwoRevNestedScrollView"
            java.lang.String r0 = "com_bytedance_android_shopping_collect_custom_view_CollectGoodsTwoRevNestedScrollView_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L56:
            return r5
        L57:
            java.lang.NullPointerException r1 = new java.lang.NullPointerException
            java.lang.String r0 = "null cannot be cast to non-null type kotlin.Boolean"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C357550DtG.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C357550DtG(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJFF(RecyclerView recyclerView, String revType) {
        RecyclerView recyclerView2;
        RecyclerView.OnScrollListener secondFpsHook;
        RecyclerView recyclerView3;
        Intrinsics.checkNotNullParameter(revType, "revType");
        C357560DtH c357560DtH = this.k;
        c357560DtH.getClass();
        C357610DtM c357610DtM = null;
        if (Intrinsics.areEqual(revType, "rev1")) {
            C357610DtM c357610DtM2 = c357560DtH.LIZLLL.f;
            if (c357610DtM2 != null) {
                recyclerView3 = c357610DtM2.LIZ;
            } else {
                recyclerView3 = null;
            }
            c357560DtH.LIZ(recyclerView3);
            c357560DtH.LIZLLL.f = null;
        } else if (Intrinsics.areEqual(revType, "rev2")) {
            C357610DtM c357610DtM3 = c357560DtH.LIZLLL.g;
            if (c357610DtM3 != null) {
                recyclerView2 = c357610DtM3.LIZ;
            } else {
                recyclerView2 = null;
            }
            c357560DtH.LIZ(recyclerView2);
            c357560DtH.LIZLLL.g = null;
        }
        C357560DtH c357560DtH2 = this.k;
        c357560DtH2.getClass();
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.addOnScrollListener(c357560DtH2.LIZLLL.l);
        }
        if (Intrinsics.areEqual(revType, "rev1")) {
            RecyclerView.OnScrollListener firstFpsHook = c357560DtH2.LIZLLL.getFirstFpsHook();
            if (firstFpsHook != null && recyclerView != null) {
                recyclerView.addOnScrollListener(firstFpsHook);
            }
        } else if (Intrinsics.areEqual(revType, "rev2") && (secondFpsHook = c357560DtH2.LIZLLL.getSecondFpsHook()) != null && recyclerView != null) {
            recyclerView.addOnScrollListener(secondFpsHook);
        }
        if (Intrinsics.areEqual(revType, "rev1")) {
            if (recyclerView != null) {
                c357610DtM = new C357610DtM(recyclerView);
            }
            this.f = c357610DtM;
            this.d = recyclerView;
            return;
        }
        if (!Intrinsics.areEqual(revType, "rev2")) {
            return;
        }
        if (recyclerView != null) {
            c357610DtM = new C357610DtM(recyclerView);
        }
        this.g = c357610DtM;
        this.e = recyclerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C357550DtG(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = true;
        this.b = true;
        this.c = true;
        C357560DtH c357560DtH = new C357560DtH(this);
        c357560DtH.LIZIZ = new InterfaceC357590DtK() { // from class: X.0Dsv
            @Override // X.InterfaceC357590DtK
            public final void LIZ() {
                if (this.LIZ.getNeedBlockLongClick()) {
                    C357350Dsw c357350Dsw = CollectYataTemplateManager.LIZ;
                    C357350Dsw c357350Dsw2 = CollectYataTemplateManager.LIZIZ;
                    if (c357350Dsw2 != null) {
                        c357350Dsw2.cancelLongPress();
                    }
                }
            }
        };
        this.k = c357560DtH;
        this.l = new ASListenerS3S0100000_7(this, 20);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View child, View target, int i, int i2) {
        Object first;
        Pair<? extends Object, Integer> pair;
        Object first2;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.b && i2 == 0) {
            Pair<? extends Object, Integer> pair2 = this.i;
            if (pair2 != null) {
                first = pair2.getFirst();
            } else {
                first = null;
            }
            if (!Intrinsics.areEqual(first, target) && (pair = this.i) != null && pair.getSecond().intValue() == 2) {
                Pair<? extends Object, Integer> pair3 = this.i;
                if (pair3 != null) {
                    first2 = pair3.getFirst();
                } else {
                    first2 = null;
                }
                if ((first2 instanceof RecyclerView) && (recyclerView = (RecyclerView) first2) != null) {
                    recyclerView.stopScroll();
                }
                this.i = null;
            }
        }
        super.onNestedScrollAccepted(child, target, i, i2);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View target, int i, int i2, int[] consumed, int i3) {
        int height;
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        Pair<? extends Object, Integer> pair = this.i;
        Object first = null;
        if (pair != null) {
            first = pair.getFirst();
        }
        if (!Intrinsics.areEqual(first, target)) {
            consumed[1] = i2;
            if ((target instanceof RecyclerView) && (recyclerView = (RecyclerView) target) != null) {
                recyclerView.stopScroll();
                return;
            }
            return;
        }
        if (this.c) {
            LJ(i2);
        }
        super.onNestedPreScroll(target, i, i2 - consumed[1], consumed, i3);
        int i4 = i2 - consumed[1];
        if (i4 < 0) {
            if (!Intrinsics.areEqual(target, this.d) || !canScrollVertically(i4)) {
                return;
            }
            int iMax = Math.max(-GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i4);
            consumed[1] = consumed[1] + iMax;
            scrollBy(0, iMax);
            return;
        }
        if (!Intrinsics.areEqual(target, this.e) || !canScrollVertically(i4)) {
            return;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            height = viewGroup.getHeight();
        } else {
            height = 0;
        }
        int iMin = Math.min((height - getHeight()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this), i4);
        consumed[1] = consumed[1] + iMin;
        scrollBy(0, iMin);
    }

    @Override // androidx.core.widget.NestedScrollView, androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View target, int i, int i2, int i3, int i4, int i5, int[] consumed) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (!this.c) {
            LJ(i2 + i4);
        }
        super.onNestedScroll(target, i, i2, i3, i4, i5, consumed);
    }
}
