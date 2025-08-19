package com.bytedance.android.anniex.container.popup;

import X.C184M;
import X.C1ECJ;
import X.C1ECK;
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
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewParentCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.container.popup.BottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BottomSheetBehavior<V extends View> extends SheetBaseBehavior<V> {
    public int A;
    public boolean B;
    public boolean C;
    public Map<View, Integer> D;
    public final C1ECJ E;
    public boolean g;
    public final float h;
    public int i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5271m;
    public int n;
    public int o;
    public int p;
    public ViewDragHelper q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5272t;
    public int u;
    public WeakReference<V> v;
    public WeakReference<View> w;
    public WeakReference<ViewParent> x;
    public VelocityTracker y;
    public int z;

    public final int getExpandedOffset() {
        if (this.g) {
            return this.f5271m;
        }
        return 0;
    }

    public final boolean LJI() {
        if (this.e.LIZ() && this.e.LIZIZ()) {
            return true;
        }
        return false;
    }

    public final void dispatchOnSlide(int i) {
        C184M c184m;
        WeakReference<V> weakReference = this.v;
        Intrinsics.checkNotNull(weakReference);
        V v = weakReference.get();
        if (v != null && (c184m = this.b) != null) {
            if (i > this.o) {
                Intrinsics.checkNotNull(c184m);
                int i2 = this.o;
                c184m.LIZ(v, (i2 - i) / (this.u - i2));
            } else {
                Intrinsics.checkNotNull(c184m);
                int i3 = this.o;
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
            this.o = this.u - i;
        }
        if (this.p == 4 && (weakReference = this.v) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        C184M c184m;
        if (this.p != i) {
            this.p = i;
            if (i != 6 && i != 3) {
                if (i == 4 || i == 5) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.v;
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
        if (i != this.p) {
            WeakReference<V> weakReference = this.v;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
                    this.p = i;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1ECM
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
        WeakReference<V> weakReference = this.v;
        if (weakReference != null) {
            V v = weakReference.get();
            Intrinsics.checkNotNull(v, "null cannot be cast to non-null type android.view.View");
            ViewParent parent = v.getParent();
            if (parent instanceof CoordinatorLayout) {
                ViewGroup viewGroup = (ViewGroup) parent;
                int childCount = viewGroup.getChildCount();
                if (z) {
                    if (this.D != null) {
                        return;
                    } else {
                        this.D = new HashMap(childCount);
                    }
                }
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    Intrinsics.checkNotNullExpressionValue(childAt, "parent.getChildAt(i)");
                    WeakReference<V> weakReference2 = this.v;
                    if (weakReference2 == null || childAt != weakReference2.get()) {
                        if (!z) {
                            Map<View, Integer> map = this.D;
                            if (map != null) {
                                Intrinsics.checkNotNull(map);
                                if (map.containsKey(childAt)) {
                                    Map<View, Integer> map2 = this.D;
                                    Intrinsics.checkNotNull(map2);
                                    Integer num = map2.get(childAt);
                                    Intrinsics.checkNotNull(num);
                                    ViewCompat.setImportantForAccessibility(childAt, num.intValue());
                                }
                            }
                        } else {
                            Map<View, Integer> map3 = this.D;
                            Intrinsics.checkNotNull(map3);
                            map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                            ViewCompat.setImportantForAccessibility(childAt, 4);
                        }
                    }
                }
                if (!z) {
                    this.D = null;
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
            return new SavedState(parcelableOnSaveInstanceState, this.p);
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
            if (f2 >= -30.0f && (this.u - (child.getTop() + f2)) / child.getHeight() < 0.5f) {
                return true;
            }
            return false;
        }
        if (child.getTop() >= this.o && Math.abs((child.getTop() + (f * 0.1f)) - this.o) / this.i > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View child, int i) {
        int expandedOffset;
        int i2;
        Intrinsics.checkNotNullParameter(child, "child");
        if (i == 4) {
            expandedOffset = this.o;
        } else if (i == 6) {
            expandedOffset = this.n;
            if (this.g && expandedOffset <= (i2 = this.f5271m)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.u;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.q;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, child.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new C1ECK(this, child, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1ECJ] */
    public BottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        this.p = 4;
        this.E = new ViewDragHelper.Callback(this) { // from class: X.1ECJ
            public final /* synthetic */ BottomSheetBehavior<View> LIZ;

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
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    return bottomSheetBehavior.u;
                }
                return bottomSheetBehavior.o;
            }

            /* JADX WARN: Removed duplicated region for block: B:27:0x005f  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean tryCaptureView(android.view.View r6, int r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "child"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.android.anniex.container.popup.BottomSheetBehavior<android.view.View> r2 = r5.LIZ
                    int r1 = r2.p
                    r4 = 0
                    r0 = 1
                    if (r1 == r0) goto L1b
                    boolean r0 = r2.B
                    if (r0 != 0) goto L15
                    boolean r0 = r2.C
                    if (r0 == 0) goto L1c
                L15:
                    boolean r0 = r2.LJI()
                    if (r0 != 0) goto L1c
                L1b:
                    return r4
                L1c:
                    com.bytedance.android.anniex.container.popup.BottomSheetBehavior<android.view.View> r2 = r5.LIZ
                    int r1 = r2.p
                    r0 = 3
                    if (r1 != r0) goto L61
                    int r0 = r2.z
                    if (r0 != r7) goto L61
                    java.lang.ref.WeakReference<android.view.View> r0 = r2.w
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Object r3 = r0.get()
                    android.view.View r3 = (android.view.View) r3
                    com.bytedance.android.anniex.container.popup.BottomSheetBehavior<android.view.View> r0 = r5.LIZ
                    boolean r0 = r0.LJI()
                    r2 = -1
                    if (r0 == 0) goto L5f
                    com.bytedance.android.anniex.container.popup.BottomSheetBehavior<android.view.View> r0 = r5.LIZ
                    java.lang.ref.WeakReference<android.view.ViewParent> r0 = r0.x
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Object r1 = r0.get()
                    android.view.ViewParent r1 = (android.view.ViewParent) r1
                    if (r1 == 0) goto L5f
                    boolean r0 = r1 instanceof android.view.ViewGroup
                    if (r0 == 0) goto L5f
                    android.view.View r1 = (android.view.View) r1
                    boolean r1 = r1.canScrollVertically(r2)
                L54:
                    if (r3 == 0) goto L61
                    boolean r0 = r3.canScrollVertically(r2)
                    if (r0 != 0) goto L5e
                    if (r1 == 0) goto L61
                L5e:
                    return r4
                L5f:
                    r1 = 0
                    goto L54
                L61:
                    com.bytedance.android.anniex.container.popup.BottomSheetBehavior<android.view.View> r0 = r5.LIZ
                    java.lang.ref.WeakReference<V extends android.view.View> r0 = r0.v
                    if (r0 == 0) goto L1b
                    java.lang.Object r0 = r0.get()
                    if (r0 != r6) goto L1b
                    r4 = 1
                    return r4
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ECJ.tryCaptureView(android.view.View, int):boolean");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i3, int i4) {
                int i5;
                Intrinsics.checkNotNullParameter(child, "child");
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehavior<View> bottomSheetBehavior = this.LIZ;
                if (bottomSheetBehavior.a) {
                    i5 = bottomSheetBehavior.u;
                } else {
                    i5 = bottomSheetBehavior.o;
                }
                return MathUtils.clamp(i3, expandedOffset, i5);
            }

            /* JADX WARN: Removed duplicated region for block: B:51:0x00df  */
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onViewReleased(android.view.View r6, float r7, float r8) {
                /*
                    Method dump skipped, instructions count: 239
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ECJ.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i3, int i4, int i5, int i6) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.dispatchOnSlide(i4);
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
            if (this.v != null) {
                this.o = Math.max(this.u - this.l, this.f5271m);
            }
            if (this.g && this.p == 6) {
                i = 3;
            } else {
                i = this.p;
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
            this.p = i;
        } else {
            this.p = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (child.isShown()) {
            int actionMasked = event.getActionMasked();
            if (this.p == 1 && actionMasked == 0) {
                return true;
            }
            ViewDragHelper viewDragHelper = this.q;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(event);
            }
            if (actionMasked == 0) {
                this.z = -1;
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker != null) {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.recycle();
                    this.y = null;
                }
            }
            if (this.y == null) {
                this.y = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.y;
            Intrinsics.checkNotNull(velocityTracker2);
            velocityTracker2.addMovement(event);
            ViewDragHelper viewDragHelper2 = this.q;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.r && Math.abs(this.A - event.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
            if (!this.r) {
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
        int top = child.getTop();
        try {
            parent.onLayoutChild(child, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ann1.con.po.BottomSheetBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.ay0);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "parent.findViewById(Anni….id.annie_x_bottom_sheet)");
                LJFF((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.ann1.con.po.BottomSheetBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            }
            AnnieX.LJII();
        }
        this.u = parent.getHeight();
        if (this.j) {
            if (this.k == 0) {
                this.k = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.l = Math.max(this.k, this.u - ((parent.getWidth() * 9) / 16));
        } else {
            this.l = this.i;
        }
        int iMax = Math.max(0, this.u - child.getHeight());
        this.f5271m = iMax;
        int i2 = this.u;
        this.n = i2 / 2;
        if (this.g) {
            this.o = Math.max(i2 - this.l, iMax);
        } else {
            this.o = i2 - this.l;
        }
        int i3 = this.p;
        if (i3 == 3) {
            ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
        } else if (i3 == 6) {
            ViewCompat.offsetTopAndBottom(child, this.n);
        } else if (this.a && i3 == 5) {
            ViewCompat.offsetTopAndBottom(child, this.u);
        } else if (i3 == 4) {
            ViewCompat.offsetTopAndBottom(child, this.o);
        } else if (i3 == 1 || i3 == 2) {
            ViewCompat.offsetTopAndBottom(child, top - child.getTop());
        }
        if (this.q == null) {
            this.q = ViewDragHelper.create(parent, this.E);
        }
        this.v = new WeakReference<>(child);
        this.w = new WeakReference<>(findScrollingChild(child));
        if (LJI()) {
            WeakReference<View> weakReference = this.w;
            Intrinsics.checkNotNull(weakReference);
            View view = weakReference.get();
            ViewParent viewParent = null;
            if (view != null) {
                ViewParent parent2 = view.getParent();
                View view2 = view;
                while (true) {
                    if (parent2 == null) {
                        break;
                    }
                    Intrinsics.checkNotNull(view2);
                    Intrinsics.checkNotNull(view);
                    if (ViewParentCompat.onStartNestedScroll(parent2, view2, view, 2)) {
                        viewParent = parent2;
                        break;
                    }
                    if (parent2 instanceof View) {
                        view2 = parent2;
                    }
                    parent2 = parent2.getParent();
                }
            }
            this.x = new WeakReference<>(viewParent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x00ff  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 520
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.container.popup.BottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        int expandedOffset;
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        int i2 = 3;
        if (child.getTop() == getExpandedOffset()) {
            if (LJI()) {
                if (this.f5272t) {
                    setStateInternal(3);
                    return;
                }
                return;
            }
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.w;
        Intrinsics.checkNotNull(weakReference);
        if (target != weakReference.get() || !this.f5272t) {
            return;
        }
        if (this.s > 30) {
            expandedOffset = getExpandedOffset();
        } else {
            if (this.a) {
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.computeCurrentVelocity(1000, this.h);
                    VelocityTracker velocityTracker2 = this.y;
                    Intrinsics.checkNotNull(velocityTracker2);
                    yVelocity = velocityTracker2.getYVelocity(this.z);
                }
                if (shouldHide(child, yVelocity)) {
                    setStateInternal(5);
                    return;
                }
            }
            if (this.c) {
                expandedOffset = getExpandedOffset();
            } else {
                if (this.s == 0) {
                    int top = child.getTop();
                    if (this.g) {
                        if (Math.abs(top - this.f5271m) < Math.abs(top - this.o)) {
                            expandedOffset = this.f5271m;
                        } else {
                            expandedOffset = this.o;
                        }
                    } else {
                        int i3 = this.n;
                        if (top < i3) {
                            if (top < Math.abs(top - this.o)) {
                                expandedOffset = 0;
                            } else {
                                expandedOffset = this.n;
                            }
                        } else if (Math.abs(top - i3) < Math.abs(top - this.o)) {
                            expandedOffset = this.n;
                        } else {
                            expandedOffset = this.o;
                        }
                        i2 = 6;
                    }
                } else {
                    expandedOffset = this.o;
                }
                i2 = 4;
            }
        }
        ViewDragHelper viewDragHelper = this.q;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, child.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new C1ECK(this, child, i2));
        } else {
            setStateInternal(i2);
        }
        this.f5272t = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.w;
        Intrinsics.checkNotNull(weakReference);
        if (target == weakReference.get()) {
            if (this.p != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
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
        this.s = 0;
        this.f5272t = false;
        if ((i & 2) == 0) {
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
            WeakReference<View> weakReference = this.w;
            Intrinsics.checkNotNull(weakReference);
            if (target == weakReference.get()) {
                int top = child.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < getExpandedOffset()) {
                        int expandedOffset = top - getExpandedOffset();
                        consumed[1] = expandedOffset;
                        ViewCompat.offsetTopAndBottom(child, -expandedOffset);
                        setStateInternal(3);
                    } else {
                        consumed[1] = i2;
                        ViewCompat.offsetTopAndBottom(child, -i2);
                        setStateInternal(1);
                    }
                } else if (i2 < 0 && !target.canScrollVertically(-1) && !this.d.LIZIZ()) {
                    int i5 = this.o;
                    if (i4 > i5 && !this.a) {
                        int i6 = top - i5;
                        consumed[1] = i6;
                        ViewCompat.offsetTopAndBottom(child, -i6);
                        setStateInternal(4);
                    } else {
                        consumed[1] = i2;
                        ViewCompat.offsetTopAndBottom(child, -i2);
                        setStateInternal(1);
                    }
                }
                dispatchOnSlide(child.getTop());
                this.s = i2;
                this.f5272t = true;
                if (LJI() && this.p == 3 && i2 < 0 && consumed[1] == 0) {
                    this.f5272t = false;
                }
            }
        }
    }
}
