package com.bytedance.android.ec.window.base.widget;

import X.C1CV4;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes43.dex */
public class WindowControllableAppBarSnapBehavior extends AppBarLayout.Behavior implements AppBarLayout.OnOffsetChangedListener {
    public static final C1CV4 Companion = new Object() { // from class: X.1CV4
    };
    public Integer bottomOffset;
    public boolean isOffsetDownEnable;
    public Integer lastOffset;
    public int lastStartedType;
    public Method methodAnimateOffsetTo;
    public Method methodGetTopBottomOffsetForScrollingSibling;
    public Method methodSetHeaderTopBottomOffset;
    public int offsetWhenDisableOffsetDown;
    public WindowScrollOrientation scrollOrientation;
    public int snapBottomOffset;
    public float snapBottomUpThreshold;
    public float snapTopDownThreshold;
    public Integer topOffset;
    public final Lazy touchSlop$delegate;

    public static /* synthetic */ void getLastStartedType$annotations() {
    }

    public WindowControllableAppBarSnapBehavior() {
        this(WindowSnapStrategy.EASY);
    }

    public final void clearLastNestedScrollingChildRef() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        updateLastNestedScrollingChildRef(null);
    }

    public final boolean couldOffsetDown() {
        if (!this.isOffsetDownEnable && currentOffset() >= this.offsetWhenDisableOffsetDown) {
            return false;
        }
        return true;
    }

    public final int getTouchSlop() {
        return ((Number) this.touchSlop$delegate.getValue()).intValue();
    }

    private final Class<? super WindowControllableAppBarSnapBehavior> headerBehaviorClass() throws WindowReflectFailedException {
        Class superclass = baseBehaviorClass().getSuperclass();
        if (superclass != null) {
            return superclass;
        }
        throw new WindowReflectFailedException("failed to get HeaderBehavior.class");
    }

    private final Class<? super WindowControllableAppBarSnapBehavior> baseBehaviorClass() throws WindowReflectFailedException {
        Class<? super WindowControllableAppBarSnapBehavior> superclass;
        if (WindowControllableAppBarSnapBehavior.class.getSuperclass() != null) {
            Class superclass2 = WindowControllableAppBarSnapBehavior.class.getSuperclass();
            if (superclass2 != null && (superclass = superclass2.getSuperclass()) != null) {
                return superclass;
            }
            throw new WindowReflectFailedException("failed to get AppBarLayout.BaseBehavior.class");
        }
        throw new WindowReflectFailedException("failed to get AppBarLayout.Behavior.class");
    }

    public final int currentOffset() {
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        try {
            if (this.methodGetTopBottomOffsetForScrollingSibling == null) {
                Method declaredMethod = baseBehaviorClass().getDeclaredMethod("getTopBottomOffsetForScrollingSibling", new Class[0]);
                declaredMethod.setAccessible(true);
                this.methodGetTopBottomOffsetForScrollingSibling = declaredMethod;
            }
            Method method = this.methodGetTopBottomOffsetForScrollingSibling;
            if (method != null) {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[0]);
            } else {
                objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = null;
            }
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
            return ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "cuoff1", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    private final WindowControllableAppBarSnapBehavior setSnapBottomUpThreshold(float f) {
        this.snapBottomUpThreshold = f;
        return this;
    }

    private final WindowControllableAppBarSnapBehavior setSnapTopDownThreshold(float f) {
        this.snapTopDownThreshold = f;
        return this;
    }

    private final void updateLastStartedType(int i) {
        this.lastStartedType = i;
    }

    public final void setSnapIntermediately(int i) {
        this.snapBottomOffset = i;
    }

    public final void updateOffsetDownLimit(Integer num) {
        int iCurrentOffset;
        if (this.isOffsetDownEnable) {
            iCurrentOffset = 0;
        } else if (num != null) {
            iCurrentOffset = num.intValue();
        } else {
            iCurrentOffset = currentOffset();
        }
        this.offsetWhenDisableOffsetDown = iCurrentOffset;
    }

    private final boolean updateLastNestedScrollingChildRef(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        WeakReference weakReference;
        try {
            Field declaredField = baseBehaviorClass().getDeclaredField("lastNestedScrollingChildRef");
            declaredField.setAccessible(true);
            if (view == null) {
                weakReference = null;
            } else {
                weakReference = new WeakReference(view);
            }
            declaredField.set(this, weakReference);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "ulasnesscr10chi1ref3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public WindowControllableAppBarSnapBehavior(WindowSnapStrategy snapStrategy) {
        this(snapStrategy.getTopDown(), snapStrategy.getBottomUp());
        Intrinsics.checkNotNullParameter(snapStrategy, "snapStrategy");
    }

    private final int updateOffsetAndGetSnapToBoundaryOffset(AppBarLayout appBarLayout) throws NoSuchMethodException, SecurityException {
        float f;
        int iCurrentOffset = currentOffset();
        int childIndexOnOffset = getChildIndexOnOffset(appBarLayout, iCurrentOffset);
        if (childIndexOnOffset < 0) {
            return Integer.MIN_VALUE;
        }
        View childAt = appBarLayout.getChildAt(childIndexOnOffset);
        Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        int scrollFlags = layoutParams2.getScrollFlags();
        Companion.getClass();
        if ((scrollFlags & 17) != 17) {
            return Integer.MIN_VALUE;
        }
        int i = -childAt.getTop();
        int iIntValue = -childAt.getBottom();
        if (childIndexOnOffset == appBarLayout.getChildCount() - 1) {
            try {
                Method declaredMethod = appBarLayout.getClass().getDeclaredMethod("getTopInset", new Class[0]);
                Intrinsics.checkNotNullExpressionValue(declaredMethod, "getDeclaredMethod(...)");
                declaredMethod.setAccessible(true);
                Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, appBarLayout, new Object[0]);
                Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Int");
                iIntValue += ((Integer) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).intValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "uoff1andgsnatbou2off1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        Companion.getClass();
        if ((scrollFlags & 2) == 2) {
            iIntValue += ViewCompat.getMinimumHeight(childAt);
        } else if ((scrollFlags & 5) == 5) {
            int minimumHeight = ViewCompat.getMinimumHeight(childAt) + iIntValue;
            if (iCurrentOffset < minimumHeight) {
                i = minimumHeight;
            } else {
                iIntValue = minimumHeight;
            }
        }
        if ((scrollFlags & 32) == 32) {
            i += ((LinearLayout.LayoutParams) layoutParams2).topMargin;
            iIntValue -= ((LinearLayout.LayoutParams) layoutParams2).bottomMargin;
        }
        this.topOffset = Integer.valueOf(i);
        this.bottomOffset = Integer.valueOf(iIntValue);
        int i2 = this.snapBottomOffset + iIntValue;
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iCurrentOffset);
        if (iAbs <= iAbs3 && iAbs3 <= iAbs2) {
            iIntValue = i2;
        } else {
            i = i2;
        }
        WindowScrollOrientation windowScrollOrientation = this.scrollOrientation;
        if (windowScrollOrientation != null) {
            if (windowScrollOrientation == WindowScrollOrientation.BOTTOM_UP) {
                f = this.snapBottomUpThreshold;
            } else {
                f = 1 - this.snapTopDownThreshold;
            }
        } else {
            f = 0.5f;
        }
        this.scrollOrientation = null;
        if (iCurrentOffset < i + ((iIntValue - i) * f)) {
            i = iIntValue;
        }
        return MathUtils.clamp(i, -appBarLayout.getTotalScrollRange(), 0);
    }

    private final void init(float f, float f2) {
        setSnapTopDownThreshold(f);
        setSnapBottomUpThreshold(f2);
    }

    public WindowControllableAppBarSnapBehavior(float f, float f2) {
        this.touchSlop$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(6));
        this.snapTopDownThreshold = 0.5f;
        this.snapBottomUpThreshold = 0.5f;
        this.isOffsetDownEnable = true;
        init(f, f2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        WindowScrollOrientation windowScrollOrientation;
        Integer num = this.lastOffset;
        if (num != null) {
            if (num.intValue() - i < 0) {
                windowScrollOrientation = WindowScrollOrientation.TOP_DOWN;
            } else {
                windowScrollOrientation = WindowScrollOrientation.BOTTOM_UP;
            }
            this.scrollOrientation = windowScrollOrientation;
        }
        this.lastOffset = Integer.valueOf(i);
    }

    public final void setOffsetDownEnable(boolean z, Integer num) {
        int iCurrentOffset;
        this.isOffsetDownEnable = z;
        if (z) {
            iCurrentOffset = 0;
        } else if (num != null) {
            iCurrentOffset = num.intValue();
        } else {
            iCurrentOffset = currentOffset();
        }
        this.offsetWhenDisableOffsetDown = iCurrentOffset;
    }

    public boolean snapToBoundaryIfNeed(CoordinatorLayout coordinatorLayout, AppBarLayout abl) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        return smoothSnapTo(updateOffsetAndGetSnapToBoundaryOffset(abl), coordinatorLayout, abl);
    }

    public WindowControllableAppBarSnapBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.touchSlop$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(6));
        this.snapTopDownThreshold = 0.5f;
        this.snapBottomUpThreshold = 0.5f;
        this.isOffsetDownEnable = true;
        WindowSnapStrategy windowSnapStrategy = WindowSnapStrategy.EASY;
        init(windowSnapStrategy.getTopDown(), windowSnapStrategy.getBottomUp());
    }

    private final int getChildIndexOnOffset(AppBarLayout appBarLayout, int i) {
        int childCount = appBarLayout.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = appBarLayout.getChildAt(i2);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            int top = childAt.getTop();
            int bottom = childAt.getBottom();
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
            AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
            if ((layoutParams2.getScrollFlags() & 32) == 32) {
                top -= ((LinearLayout.LayoutParams) layoutParams2).topMargin;
                bottom += ((LinearLayout.LayoutParams) layoutParams2).bottomMargin;
            }
            int i3 = -i;
            if (top <= i3 && i3 <= bottom) {
                return i2;
            }
        }
        return -1;
    }

    public final void dispatchOffsetChangedOf(AppBarLayout appBarLayout, int i) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        try {
            Method declaredMethod = appBarLayout.getClass().getDeclaredMethod("dispatchOffsetUpdates", Integer.TYPE);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, appBarLayout, new Object[]{Integer.valueOf(i)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "dis2off1cha1of", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final boolean setLiftedState(AppBarLayout appBarLayout, View view) throws NoSuchMethodException, SecurityException {
        boolean z = false;
        try {
            Method declaredMethod = appBarLayout.getClass().getDeclaredMethod("shouldLift", View.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, appBarLayout, new Object[]{view});
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke).booleanValue();
            Method declaredMethod2 = appBarLayout.getClass().getDeclaredMethod("setLiftedState", Boolean.TYPE);
            Intrinsics.checkNotNullExpressionValue(declaredMethod2, "getDeclaredMethod(...)");
            declaredMethod2.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, appBarLayout, new Object[]{Boolean.valueOf(zBooleanValue)});
            z = true;
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "selif2sta1", "java/lang/Exception", ProfileManager.VERSION);
            return z;
        }
    }

    @Override // com.google.android.material.appbar.HeaderBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public boolean onTouchEvent(CoordinatorLayout parent, AppBarLayout child, MotionEvent ev) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!couldOffsetDown()) {
            return false;
        }
        return super.onTouchEvent(parent, (CoordinatorLayout) child, ev);
    }

    public final boolean smoothSnapTo(int i, CoordinatorLayout coordinatorLayout, AppBarLayout abl) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        if (i == Integer.MIN_VALUE) {
            return false;
        }
        try {
            if (this.methodAnimateOffsetTo == null) {
                Method declaredMethod = baseBehaviorClass().getDeclaredMethod("animateOffsetTo", CoordinatorLayout.class, AppBarLayout.class, Integer.TYPE, Float.TYPE);
                declaredMethod.setAccessible(true);
                this.methodAnimateOffsetTo = declaredMethod;
            }
            Method method = this.methodAnimateOffsetTo;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{coordinatorLayout, abl, Integer.valueOf(i), Float.valueOf(0.0f)});
                return true;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "smosnat", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void snapTo(int i, CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        if (appBarLayout == null || i == Integer.MIN_VALUE) {
            return;
        }
        try {
            if (this.methodSetHeaderTopBottomOffset == null) {
                Method declaredMethod = headerBehaviorClass().getDeclaredMethod("setHeaderTopBottomOffset", CoordinatorLayout.class, View.class, Integer.TYPE);
                declaredMethod.setAccessible(true);
                this.methodSetHeaderTopBottomOffset = declaredMethod;
            }
            Method method = this.methodSetHeaderTopBottomOffset;
            if (method != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, this, new Object[]{coordinatorLayout, appBarLayout, Integer.valueOf(i)});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "snat", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onStopNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i) {
        onStopNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i);
    }

    private final boolean delegateOnStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout appBarLayout, View view, int i) {
        if ((this.lastStartedType != 0 && i != 1) || !snapToBoundaryIfNeed(coordinatorLayout, appBarLayout) || !updateLastNestedScrollingChildRef(view)) {
            return false;
        }
        return true;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onStopNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout abl, View target, int i) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(abl, "abl");
        Intrinsics.checkNotNullParameter(target, "target");
        try {
            if (!delegateOnStopNestedScroll(coordinatorLayout, abl, target, i)) {
                super.onStopNestedScroll(coordinatorLayout, abl, target, i);
            } else if (abl.isLiftOnScroll()) {
                setLiftedState(abl, target);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "ostonesscr1", "java/lang/Exception", ProfileManager.VERSION);
            super.onStopNestedScroll(coordinatorLayout, abl, target, i);
        }
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, View view3, int i, int i2) {
        return onStartNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, view3, i, i2);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public boolean onStartNestedScroll(CoordinatorLayout parent, AppBarLayout child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        child.addOnOffsetChangedListener((AppBarLayout.OnOffsetChangedListener) this);
        updateLastStartedType(i2);
        boolean zOnStartNestedScroll = super.onStartNestedScroll(parent, child, directTargetChild, target, i, i2);
        try {
            if (this.topOffset == null || this.bottomOffset == null) {
                updateOffsetAndGetSnapToBoundaryOffset(child);
                return zOnStartNestedScroll;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.w.WindowControllableAppBarSnapBehavior", "ostnesscr1", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zOnStartNestedScroll;
    }

    @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior, androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public /* bridge */ /* synthetic */ void onNestedScroll(CoordinatorLayout coordinatorLayout, View view, View view2, int i, int i2, int i3, int i4, int i5) {
        onNestedScroll(coordinatorLayout, (CoordinatorLayout) view, view2, i, i2, i3, i4, i5);
    }

    @Override // com.google.android.material.appbar.AppBarLayout.Behavior, com.google.android.material.appbar.AppBarLayout.BaseBehavior
    public void onNestedScroll(CoordinatorLayout coordinatorLayout, AppBarLayout child, View target, int i, int i2, int i3, int i4, int i5) throws NoSuchMethodException, SecurityException {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (i4 < 0 && !this.isOffsetDownEnable) {
            int iCurrentOffset = currentOffset();
            int topAndBottomOffset = getTopAndBottomOffset() - i4;
            int i6 = this.offsetWhenDisableOffsetDown;
            if (topAndBottomOffset >= i6) {
                snapTo(iCurrentOffset - RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(i4, iCurrentOffset - i6), 0), coordinatorLayout, child);
                ViewCompat.stopNestedScroll(target, i5);
                return;
            }
        }
        super.onNestedScroll(coordinatorLayout, child, target, i, i2, i3, i4, i5);
    }
}
