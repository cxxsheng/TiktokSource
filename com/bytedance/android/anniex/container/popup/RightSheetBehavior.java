package com.bytedance.android.anniex.container.popup;

import X.C184M;
import X.C1ECI;
import X.C1ECL;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.container.popup.RightSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class RightSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    public Map<View, Integer> A;
    public final C1ECI B;
    public boolean g;
    public final float h;
    public int i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5273m;
    public int n;
    public int o;
    public ViewDragHelper p;
    public boolean q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f5274t;
    public WeakReference<V> u;
    public WeakReference<View> v;
    public VelocityTracker w;
    public int x;
    public int y;
    public boolean z;

    public final int getExpandedOffset() {
        if (this.g) {
            return this.l;
        }
        return 0;
    }

    public final void dispatchOnSlide(int i) {
        C184M c184m;
        WeakReference<V> weakReference = this.u;
        Intrinsics.checkNotNull(weakReference);
        V v = weakReference.get();
        if (v != null && (c184m = this.b) != null) {
            if (i > this.n) {
                Intrinsics.checkNotNull(c184m);
                int i2 = this.n;
                c184m.LIZ(v, (i2 - i) / (this.f5274t - i2));
            } else {
                Intrinsics.checkNotNull(c184m);
                int i3 = this.n;
                c184m.LIZ(v, (i3 - i) / (i3 - getExpandedOffset()));
            }
        }
    }

    @Override // com.bytedance.android.anniex.container.popup.SheetBaseBehavior
    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.j) {
                this.j = true;
            } else {
                return;
            }
        } else {
            if (!this.j && this.i == i) {
                return;
            }
            this.j = false;
            this.i = Math.max(0, i);
            this.n = this.f5274t - i;
        }
        if (this.o == 4 && (weakReference = this.u) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        C184M c184m;
        if (this.o != i) {
            this.o = i;
            if (i != 6 && i != 3) {
                if (i == 4 || i == 5) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.u;
            Intrinsics.checkNotNull(weakReference);
            V v = weakReference.get();
            if (v != null && (c184m = this.b) != null) {
                Intrinsics.checkNotNull(c184m);
                c184m.onStateChanged(v, i);
            }
        }
    }

    @Override // com.bytedance.android.anniex.container.popup.SheetBaseBehavior
    public final void setState(final int i) {
        if (i != this.o) {
            WeakReference<V> weakReference = this.u;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
                    this.o = i;
                    return;
                }
                return;
            }
            final V v = weakReference.get();
            if (v == null) {
                return;
            }
            ViewParent parent = v.getParent();
            if (parent != null && parent.isLayoutRequested() && ViewCompat.isAttachedToWindow(v)) {
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.startSettlingAnimation(v, i);
                    }
                });
            } else {
                startSettlingAnimation(v, i);
            }
        }
    }

    public final void updateImportantForAccessibility(boolean z) {
        WeakReference<V> weakReference = this.u;
        if (weakReference != null) {
            V v = weakReference.get();
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type android.view.View");
            ViewParent parent = v.getParent();
            if (parent instanceof CoordinatorLayout) {
                ViewGroup viewGroup = (ViewGroup) parent;
                int childCount = viewGroup.getChildCount();
                if (z) {
                    if (this.A != null) {
                        return;
                    } else {
                        this.A = new HashMap(childCount);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    Intrinsics.checkNotNullExpressionValue(childAt, "parent.getChildAt(i)");
                    WeakReference<V> weakReference2 = this.u;
                    if (weakReference2 == null || childAt != weakReference2.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.A;
                            if (map != null) {
                                Intrinsics.checkNotNull(map);
                                if (map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.A;
                                    Intrinsics.checkNotNull(map2);
                                    Integer num = map2.get(childAt);
                                    Intrinsics.checkNotNull(num);
                                    ViewCompat.setImportantForAccessibility(childAt, num.intValue());
                                }
                            }
                        } else {
                            Map<View, Integer> map3 = this.A;
                            Intrinsics.checkNotNull(map3);
                            map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.A = null;
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        if (parcelableOnSaveInstanceState != null) {
            return new SavedState(parcelableOnSaveInstanceState, this.o);
        }
        return null;
    }

    public final boolean shouldHide(View child, float f) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (this.c) {
            float f2 = f * 0.1f;
            if (f2 > 500.0f) {
                return true;
            }
            if (f2 >= -30.0f && (this.f5274t - (child.getLeft() + f2)) / child.getWidth() < 0.5f) {
                return true;
            }
            return false;
        }
        if (child.getLeft() >= this.n && Math.abs((child.getLeft() + (f * 0.1f)) - this.n) / this.i > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View child, int i) {
        int expandedOffset;
        int i2;
        Intrinsics.checkNotNullParameter(child, "child");
        if (i == 4) {
            expandedOffset = this.n;
        } else if (i == 6) {
            expandedOffset = this.f5273m;
            if (this.g && expandedOffset <= (i2 = this.l)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.f5274t;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.p;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, expandedOffset, child.getTop())) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new C1ECL(this, child, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ECI] */
    public RightSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.o = 4;
        this.B = new ViewDragHelper.Callback(this) { // from class: X.1ECI
            public final /* synthetic */ RightSheetBehavior<View> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i3) {
                if (i3 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewHorizontalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getContext().getResources().getDisplayMetrics().widthPixels;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i3) {
                Intrinsics.checkNotNullParameter(child, "child");
                RightSheetBehavior<View> rightSheetBehavior = this.LIZ;
                int i4 = rightSheetBehavior.o;
                if (i4 == 1 || rightSheetBehavior.z) {
                    return false;
                }
                if (i4 == 3 && rightSheetBehavior.x == i3) {
                    WeakReference<View> weakReference = rightSheetBehavior.v;
                    Intrinsics.checkNotNull(weakReference);
                    View view = weakReference.get();
                    if (view != null && view.canScrollHorizontally(-1)) {
                        return false;
                    }
                }
                Reference reference = this.LIZ.u;
                if (reference == null || reference.get() != child) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getTop();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                return RangesKt___RangesKt.coerceAtLeast(this.LIZ.f5274t - child.getWidth(), i3);
            }

            /* JADX WARN: Removed duplicated region for block: B:52:0x00e1  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r6, float r7, float r8) {
                /*
                    Method dump skipped, instructions count: 241
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ECI.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i3, int i4, int i5, int i6) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.dispatchOnSlide(i3);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "context.obtainStyledAttr…ttomSheetBehavior_Layout)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!this.g) {
            this.g = true;
            if (this.u != null) {
                this.n = Math.max(this.f5274t - this.k, this.l);
            }
            if (this.g && this.o == 6) {
                i = 3;
            } else {
                i = this.o;
            }
            setStateInternal(i);
        }
        this.c = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.h = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        SavedState savedState = (SavedState) state;
        if (savedState.getSuperState() != null) {
            Parcelable superState = savedState.getSuperState();
            Intrinsics.checkNotNull(superState);
            super.onRestoreInstanceState(parent, child, superState);
        }
        int i = savedState.a;
        if (i != 1 && i != 2) {
            this.o = i;
        } else {
            this.o = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (child.isShown()) {
            int actionMasked = event.getActionMasked();
            if (this.o == 1 && actionMasked == 0) {
                return true;
            }
            ViewDragHelper viewDragHelper = this.p;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(event);
            }
            if (actionMasked == 0) {
                this.x = -1;
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker != null) {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.recycle();
                    this.w = null;
                }
            }
            if (this.w == null) {
                this.w = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.w;
            Intrinsics.checkNotNull(velocityTracker2);
            velocityTracker2.addMovement(event);
            ViewDragHelper viewDragHelper2 = this.p;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.q && Math.abs(this.y - event.getX()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
            if (!this.q) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        child.getLeft();
        try {
            parent.onLayoutChild(child, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.po.rig2", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ay0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "parent.findViewById(Anni….id.annie_x_bottom_sheet)");
                LJFF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ann1.con.po.rig2", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            }
            AnnieX.LJII();
        }
        int width = parent.getWidth();
        this.f5274t = width;
        if (this.j) {
            this.k = (width * 9) / 16;
        } else {
            this.k = this.i;
        }
        int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, width - child.getWidth());
        this.l = iCoerceAtLeast;
        int i2 = this.f5274t;
        this.f5273m = i2 / 2;
        if (this.g) {
            this.n = Math.max(i2 - this.k, iCoerceAtLeast);
        } else {
            this.n = i2 - this.k;
        }
        if (this.p == null) {
            this.p = ViewDragHelper.create(parent, this.B);
        }
        this.u = new WeakReference<>(child);
        this.v = new WeakReference<>(findScrollingChild(child));
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00e8  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.container.popup.RightSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        int expandedOffset;
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int i2 = 3;
        if (child.getLeft() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.v;
        Intrinsics.checkNotNull(weakReference);
        if (target != weakReference.get() || !this.s) {
            return;
        }
        if (this.r > 30) {
            expandedOffset = getExpandedOffset();
        } else {
            if (this.a) {
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.computeCurrentVelocity(1000, this.h);
                    VelocityTracker velocityTracker2 = this.w;
                    Intrinsics.checkNotNull(velocityTracker2);
                    yVelocity = velocityTracker2.getYVelocity(this.x);
                }
                if (shouldHide(child, yVelocity)) {
                    setStateInternal(5);
                    return;
                }
            }
            if (this.c) {
                expandedOffset = getExpandedOffset();
            } else {
                if (this.r == 0) {
                    int top = child.getTop();
                    if (this.g) {
                        if (Math.abs(top - this.l) < Math.abs(top - this.n)) {
                            expandedOffset = this.l;
                        } else {
                            expandedOffset = this.n;
                        }
                    } else {
                        int i3 = this.f5273m;
                        if (top < i3) {
                            if (top < Math.abs(top - this.n)) {
                                expandedOffset = 0;
                            } else {
                                expandedOffset = this.f5273m;
                            }
                        } else if (Math.abs(top - i3) < Math.abs(top - this.n)) {
                            expandedOffset = this.f5273m;
                        } else {
                            expandedOffset = this.n;
                        }
                        i2 = 6;
                    }
                } else {
                    expandedOffset = this.n;
                }
                i2 = 4;
            }
        }
        ViewDragHelper viewDragHelper = this.p;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, expandedOffset, child.getTop())) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new C1ECL(this, child, i2));
        } else {
            setStateInternal(i2);
        }
        this.s = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.v;
        Intrinsics.checkNotNull(weakReference);
        if (target == weakReference.get()) {
            if (this.o != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V child, View directTargetChild, View target, int i, int i2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(directTargetChild, "directTargetChild");
        Intrinsics.checkNotNullParameter(target, "target");
        this.r = 0;
        this.s = false;
        if ((i & 1) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 != 1) {
            WeakReference<View> weakReference = this.v;
            Intrinsics.checkNotNull(weakReference);
            if (target == weakReference.get()) {
                int left = child.getLeft();
                int i4 = left - i;
                if (i > 0) {
                    if (i4 < getExpandedOffset()) {
                        int expandedOffset = left - getExpandedOffset();
                        consumed[0] = expandedOffset;
                        ViewCompat.offsetLeftAndRight(child, -expandedOffset);
                        setStateInternal(3);
                    } else {
                        consumed[0] = i;
                        ViewCompat.offsetLeftAndRight(child, -i);
                        setStateInternal(1);
                    }
                } else if (i < 0 && !target.canScrollHorizontally(-1) && !this.d.LIZIZ()) {
                    int i5 = this.n;
                    if (i4 > i5 && !this.a) {
                        int i6 = left - i5;
                        consumed[0] = i6;
                        ViewCompat.offsetLeftAndRight(child, -i6);
                        setStateInternal(4);
                    } else {
                        consumed[0] = i;
                        ViewCompat.offsetLeftAndRight(child, -i);
                        setStateInternal(1);
                    }
                }
                dispatchOnSlide(child.getLeft());
                this.r = i;
                this.s = true;
            }
        }
    }
}
