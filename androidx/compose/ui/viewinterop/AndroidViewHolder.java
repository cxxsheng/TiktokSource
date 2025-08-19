package androidx.compose.ui.viewinterop;

import X.C0XNL;
import X.InterfaceC2386321IMx;
import X.InterfaceC371120Ea3;
import X.InterfaceC387190Ezy;
import X.InterfaceC392770FLk;
import android.graphics.Rect;
import android.graphics.Region;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.OwnerSnapshotObserver;
import androidx.core.view.NestedScrollingParent3;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.savedstate.SavedStateRegistryOwner;
import androidx.savedstate.ViewTreeSavedStateRegistryOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;

/* loaded from: classes54.dex */
public class AndroidViewHolder extends ViewGroup implements NestedScrollingParent3, InterfaceC2386321IMx, InterfaceC392770FLk {
    public Function0<Unit> a;
    public Function0<Unit> b;
    public Function0<Unit> c;
    public InterfaceC387190Ezy d;
    public Function1<? super InterfaceC387190Ezy, Unit> e;
    public InterfaceC371120Ea3 f;
    public Function1<? super InterfaceC371120Ea3, Unit> g;
    public LifecycleOwner h;
    public SavedStateRegistryOwner i;
    public Function1<? super Boolean, Unit> j;

    public final View getInteropView() {
        return null;
    }

    public final LayoutNode getLayoutNode() {
        return null;
    }

    public final View getView() {
        return null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final boolean onStartNestedScroll(View view, View view2, int i, int i2) {
        return ((i & 2) == 0 && (i & 1) == 0) ? false : true;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return true;
    }

    @Override // X.InterfaceC2386321IMx
    public final void LJ() {
        throw null;
    }

    public final InterfaceC371120Ea3 getDensity() {
        return this.f;
    }

    @Override // android.view.View
    public ViewGroup.LayoutParams getLayoutParams() {
        throw null;
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.h;
    }

    public final InterfaceC387190Ezy getModifier() {
        return this.d;
    }

    @Override // android.view.ViewGroup, androidx.core.view.NestedScrollingParent
    public int getNestedScrollAxes() {
        throw null;
    }

    public final Function1<InterfaceC371120Ea3, Unit> getOnDensityChanged$ui_release() {
        return this.g;
    }

    public final Function1<InterfaceC387190Ezy, Unit> getOnModifierChanged$ui_release() {
        return this.e;
    }

    public final Function1<Boolean, Unit> getOnRequestDisallowInterceptTouchEvent$ui_release() {
        return this.j;
    }

    public final Function0<Unit> getRelease() {
        return this.c;
    }

    public final Function0<Unit> getReset() {
        return this.b;
    }

    public final SavedStateRegistryOwner getSavedStateRegistryOwner() {
        return this.i;
    }

    public final Function0<Unit> getUpdate() {
        return this.a;
    }

    @Override // android.view.View
    public final boolean isNestedScrollingEnabled() {
        throw null;
    }

    @Override // X.InterfaceC392770FLk
    public final boolean LJJ() {
        return isAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        throw null;
    }

    @Override // X.InterfaceC2386321IMx
    public final void onRelease() {
        this.c.invoke();
    }

    static {
        AFLambdaS360S0000000_8.get$arr$(119);
    }

    @Override // X.InterfaceC2386321IMx
    public final void LJIIIZ() {
        this.b.invoke();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViewsInLayout(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return getClass().getName();
    }

    public final OwnerSnapshotObserver getSnapshotObserver() {
        if (!isAttachedToWindow()) {
            "Expected AndroidViewHolder to be attached when observing reads.".toString();
            throw new IllegalStateException("Expected AndroidViewHolder to be attached when observing reads.");
        }
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDetachedFromWindow() {
        /*
            r21 = this;
            r9 = r21
            super.onDetachedFromWindow()
            androidx.compose.ui.node.OwnerSnapshotObserver r0 = r9.getSnapshotObserver()
            androidx.compose.runtime.snapshots.SnapshotStateObserver r0 = r0.LIZ
            X.0FLp<X.0FOK> r5 = r0.LJFF
            monitor-enter(r5)
            X.0FLp<X.0FOK> r4 = r0.LJFF     // Catch: java.lang.Throwable -> L93
            int r3 = r4.c     // Catch: java.lang.Throwable -> L93
            r8 = 0
            r20 = 0
        L15:
            if (r8 >= r3) goto L87
            T[] r0 = r4.a     // Catch: java.lang.Throwable -> L93
            r13 = r0[r8]     // Catch: java.lang.Throwable -> L93
            X.0FOK r13 = (X.C0FOK) r13     // Catch: java.lang.Throwable -> L93
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r0 = r13.LJFF     // Catch: java.lang.Throwable -> L93
            java.lang.Object r0 = r0.remove(r9)     // Catch: java.lang.Throwable -> L93
            androidx.collection.MutableObjectIntMap r0 = (androidx.collection.MutableObjectIntMap) r0     // Catch: java.lang.Throwable -> L93
            if (r0 == 0) goto L6c
            java.lang.Object[] r12 = r0.keys     // Catch: java.lang.Throwable -> L93
            long[] r11 = r0.metadata     // Catch: java.lang.Throwable -> L93
            int r0 = r11.length     // Catch: java.lang.Throwable -> L93
            int r10 = r0 + (-2)
            if (r10 < 0) goto L6c
            r2 = 0
        L31:
            r6 = r11[r2]     // Catch: java.lang.Throwable -> L93
            long r0 = ~r6     // Catch: java.lang.Throwable -> L93
            r14 = 7
            long r0 = r0 << r14
            long r0 = r0 & r6
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r15
            int r14 = (r0 > r15 ? 1 : (r0 == r15 ? 0 : -1))
            if (r14 == 0) goto L67
            int r0 = r2 - r10
            int r0 = ~r0     // Catch: java.lang.Throwable -> L93
            int r0 = r0 >>> 31
            r15 = 8
            int r14 = 8 - r0
            r1 = 0
        L4b:
            if (r1 >= r14) goto L65
            r16 = 255(0xff, double:1.26E-321)
            long r18 = r6 & r16
            r16 = 128(0x80, double:6.32E-322)
            int r0 = (r18 > r16 ? 1 : (r18 == r16 ? 0 : -1))
            if (r0 >= 0) goto L61
            int r0 = r2 << 3
            int r0 = r0 + r1
            r0 = r12[r0]     // Catch: java.lang.Throwable -> L93
            r13.LIZLLL(r9, r0)     // Catch: java.lang.Throwable -> L93
            r15 = 8
        L61:
            long r6 = r6 >> r15
            int r1 = r1 + 1
            goto L4b
        L65:
            if (r14 != r15) goto L6c
        L67:
            if (r2 == r10) goto L6c
            int r2 = r2 + 1
            goto L31
        L6c:
            androidx.collection.MutableScatterMap<java.lang.Object, androidx.collection.MutableObjectIntMap<java.lang.Object>> r0 = r13.LJFF     // Catch: java.lang.Throwable -> L93
            boolean r0 = r0.isNotEmpty()     // Catch: java.lang.Throwable -> L93
            r0 = r0 ^ 1
            if (r0 == 0) goto L77
            goto L82
        L77:
            if (r20 <= 0) goto L84
            T[] r2 = r4.a     // Catch: java.lang.Throwable -> L93
            int r1 = r8 - r20
            r0 = r2[r8]     // Catch: java.lang.Throwable -> L93
            r2[r1] = r0     // Catch: java.lang.Throwable -> L93
            goto L84
        L82:
            int r20 = r20 + 1
        L84:
            int r8 = r8 + 1
            goto L15
        L87:
            T[] r2 = r4.a     // Catch: java.lang.Throwable -> L93
            int r1 = r3 - r20
            r0 = 0
            kotlin.collections.ArraysKt.fill(r2, r0, r1, r3)     // Catch: java.lang.Throwable -> L93
            r4.c = r1     // Catch: java.lang.Throwable -> L93
            monitor-exit(r5)
            return
        L93:
            r0 = move-exception
            monitor-exit(r5)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.ui.viewinterop.AndroidViewHolder.onDetachedFromWindow():void");
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
    }

    public final void setOnDensityChanged$ui_release(Function1<? super InterfaceC371120Ea3, Unit> function1) {
        this.g = function1;
    }

    public final void setOnModifierChanged$ui_release(Function1<? super InterfaceC387190Ezy, Unit> function1) {
        this.e = function1;
    }

    public final void setOnRequestDisallowInterceptTouchEvent$ui_release(Function1<? super Boolean, Unit> function1) {
        this.j = function1;
    }

    public final void setRelease(Function0<Unit> function0) {
        this.c = function0;
    }

    public final void setReset(Function0<Unit> function0) {
        this.b = function0;
    }

    public final void setUpdate(Function0<Unit> function0) {
        this.a = function0;
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean gatherTransparentRegion(Region region) {
        if (region == null) {
            return true;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(this, null);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.j;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    public final void setDensity(InterfaceC371120Ea3 interfaceC371120Ea3) {
        if (interfaceC371120Ea3 != this.f) {
            this.f = interfaceC371120Ea3;
            Function1<? super InterfaceC371120Ea3, Unit> function1 = this.g;
            if (function1 != null) {
                function1.invoke(interfaceC371120Ea3);
            }
        }
    }

    public final void setLifecycleOwner(LifecycleOwner lifecycleOwner) {
        if (lifecycleOwner != this.h) {
            this.h = lifecycleOwner;
            ViewTreeLifecycleOwner.LIZ(this, lifecycleOwner);
        }
    }

    public final void setModifier(InterfaceC387190Ezy interfaceC387190Ezy) {
        if (interfaceC387190Ezy != this.d) {
            this.d = interfaceC387190Ezy;
            Function1<? super InterfaceC387190Ezy, Unit> function1 = this.e;
            if (function1 != null) {
                function1.invoke(interfaceC387190Ezy);
            }
        }
    }

    public final void setSavedStateRegistryOwner(SavedStateRegistryOwner savedStateRegistryOwner) {
        if (savedStateRegistryOwner != this.i) {
            this.i = savedStateRegistryOwner;
            ViewTreeSavedStateRegistryOwner.LIZ(this, savedStateRegistryOwner);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onStopNestedScroll(View view, int i) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ViewParent invalidateChildInParent(int[] iArr, Rect rect) {
        super.invalidateChildInParent(iArr, rect);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onDescendantInvalidated(View view, View view2) {
        super.onDescendantInvalidated(view, view2);
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent, androidx.core.view.NestedScrollingParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScrollAccepted(View view, View view2, int i, int i2) {
        throw null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr, int i3) {
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent2
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5) {
        throw null;
    }

    @Override // androidx.core.view.NestedScrollingParent3
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        throw null;
    }
}
