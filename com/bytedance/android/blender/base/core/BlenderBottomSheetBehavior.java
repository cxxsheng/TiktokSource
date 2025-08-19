package com.bytedance.android.blender.base.core;

import X.C1EC0;
import X.C1EC1;
import X.C1EC2;
import X.C2281541EBx;
import X.RunnableC2281551EBy;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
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
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.blender.base.core.BlenderBottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BlenderBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final /* synthetic */ int E = 0;
    public boolean A;
    public C1EC2 B;
    public C1EC0 C;
    public final C2281541EBx D;
    public boolean a;
    public C1EC1 b;
    public boolean c;
    public boolean d;
    public final float e;
    public int f;
    public boolean g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5285m;
    public ViewDragHelper n;
    public boolean o;
    public int p;
    public boolean q;
    public int r;
    public WeakReference<V> s;

    /* renamed from: t, reason: collision with root package name */
    public WeakReference<View> f5286t;
    public final List<WeakReference<View>> u;
    public WeakReference<ViewParent> v;
    public VelocityTracker w;
    public int x;
    public int y;
    public boolean z;

    public final boolean LJFF() {
        return this.C.LIZIZ();
    }

    public final int getExpandedOffset() {
        if (this.d) {
            return this.j;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1EBx] */
    public BlenderBottomSheetBehavior() {
        this.d = true;
        this.f5285m = 4;
        this.u = new ArrayList();
        this.B = new C1EC2() { // from class: X.1EC4
            @Override // X.C1EC2
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C1EC2
            public final void LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.C = new C1EC0() { // from class: X.1EC3
            @Override // X.C1EC0
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1EC0
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C1EC0
            public final void inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.D = new ViewDragHelper.Callback(this) { // from class: X.1EBx
            public final /* synthetic */ BlenderBottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i) {
                if (i == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.a) {
                    return blenderBottomSheetBehavior.r;
                }
                return blenderBottomSheetBehavior.l;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                boolean zCanScrollVertically;
                WeakReference<ViewParent> weakReference;
                Object obj;
                Intrinsics.checkNotNullParameter(child, "child");
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.f5285m != 1 && ((!blenderBottomSheetBehavior.z && !blenderBottomSheetBehavior.A) || !blenderBottomSheetBehavior.LJFF())) {
                    BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior2 = this.LIZ;
                    View view = null;
                    if (blenderBottomSheetBehavior2.f5285m == 3 && blenderBottomSheetBehavior2.x == i) {
                        WeakReference<View> weakReference2 = blenderBottomSheetBehavior2.f5286t;
                        if (weakReference2 != null) {
                            view = weakReference2.get();
                        }
                        if (!this.LIZ.LJFF() && (weakReference = this.LIZ.v) != null && (obj = (ViewParent) weakReference.get()) != null && (obj instanceof ViewGroup)) {
                            zCanScrollVertically = ((View) obj).canScrollVertically(-1);
                        } else {
                            zCanScrollVertically = false;
                        }
                        if (view != null && (view.canScrollVertically(-1) || zCanScrollVertically)) {
                            return false;
                        }
                    }
                    Reference reference = this.LIZ.s;
                    if (reference != null && reference.get() == child) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                Intrinsics.checkNotNullParameter(child, "child");
                int expandedOffset = this.LIZ.getExpandedOffset();
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.a) {
                    i3 = blenderBottomSheetBehavior.r;
                } else {
                    i3 = blenderBottomSheetBehavior.l;
                }
                return MathUtils.clamp(i, expandedOffset, i3);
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
                throw new UnsupportedOperationException("Method not decompiled: X.C2281541EBx.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.dispatchOnSlide(i2);
            }
        };
    }

    public final void setStateInternal(int i) {
        V v;
        C1EC1 c1ec1;
        if (this.f5285m != i) {
            this.f5285m = i;
            WeakReference<V> weakReference = this.s;
            if (weakReference != null && (v = weakReference.get()) != null && (c1ec1 = this.b) != null) {
                c1ec1.onStateChanged(v, i);
            }
        }
    }

    public final void dispatchOnSlide(int i) {
        V v;
        C1EC1 c1ec1;
        WeakReference<V> weakReference = this.s;
        if (weakReference != null && (v = weakReference.get()) != null && (c1ec1 = this.b) != null) {
            if (i > this.l) {
                c1ec1.LIZ(v, (r2 - i) / (this.r - r2));
            } else {
                c1ec1.LIZ(v, (r2 - i) / (r2 - getExpandedOffset()));
            }
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<V> weakReference;
        V v;
        if (i == -1) {
            if (!this.g) {
                this.g = true;
            } else {
                return;
            }
        } else {
            if (!this.g && this.f == i) {
                return;
            }
            this.g = false;
            this.f = Math.max(0, i);
            this.l = this.r - i;
        }
        if (this.f5285m == 4 && (weakReference = this.s) != null && (v = weakReference.get()) != null) {
            v.requestLayout();
        }
    }

    public final String LJI(ViewGroup parent) throws Resources.NotFoundException {
        String resourceEntryName;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Resources resources = parent.getResources();
        if (parent.getId() != -1 && resources != null) {
            String resourceEntryName2 = resources.getResourceEntryName(parent.getId());
            if (!Intrinsics.areEqual("blender_design_bottom_sheet", resourceEntryName2)) {
                Intrinsics.checkNotNull(resourceEntryName2);
                return resourceEntryName2;
            }
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                return LJI((ViewGroup) childAt);
            }
            if (childAt.getId() != -1) {
                if (resources != null) {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } else {
                    resourceEntryName = null;
                }
                return String.valueOf(resourceEntryName);
            }
        }
        return "";
    }

    public final void setState(final int i) {
        if (i != this.f5285m) {
            WeakReference<V> weakReference = this.s;
            if (weakReference == null) {
                if (i == 4 || i == 3 || i == 6 || (this.a && i == 5)) {
                    this.f5285m = i;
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBz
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

    public final View findScrollingChild(View view) {
        View childAt;
        View viewFindScrollingChild;
        if (view == null) {
            return null;
        }
        if (ViewCompat.isNestedScrollingEnabled(view)) {
            return view;
        }
        int i = 0;
        if (view instanceof ViewPager) {
            ViewPager viewPager = (ViewPager) view;
            int currentItem = viewPager.getCurrentItem();
            int childCount = viewPager.getChildCount();
            while (i < childCount) {
                childAt = viewPager.getChildAt(i);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                try {
                    Field declaredField = layoutParams2.getClass().getDeclaredField("position");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(layoutParams2);
                    if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Number) obj).intValue()) {
                        break;
                    }
                    i++;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.BlenderBottomSheetBehavior", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            childAt = null;
            if (childAt == null || (viewFindScrollingChild = findScrollingChild(childAt)) == null || viewFindScrollingChild.getVisibility() != 0) {
                return null;
            }
            return viewFindScrollingChild;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount2 = viewGroup.getChildCount();
            while (i < childCount2) {
                View viewFindScrollingChild2 = findScrollingChild(viewGroup.getChildAt(i));
                if (viewFindScrollingChild2 != null) {
                    return viewFindScrollingChild2;
                }
                i++;
            }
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
            if (f2 >= -30.0f && (this.r - (child.getTop() + f2)) / child.getHeight() < 0.5f) {
                return true;
            }
            return false;
        }
        if (child.getTop() >= this.l && Math.abs((child.getTop() + (f * 0.1f)) - this.l) / this.f > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View child, int i) {
        int expandedOffset;
        int i2;
        Intrinsics.checkNotNullParameter(child, "child");
        if (i == 4) {
            expandedOffset = this.l;
        } else if (i == 6) {
            expandedOffset = this.k;
            if (this.d && expandedOffset <= (i2 = this.j)) {
                i = 3;
                expandedOffset = i2;
            }
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (this.a && i == 5) {
            expandedOffset = this.r;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Illegal state argument: ");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalArgumentException(strRelease);
        }
        ViewDragHelper viewDragHelper = this.n;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, child.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new RunnableC2281551EBy(this, child, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1EBx] */
    public BlenderBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.d = true;
        this.f5285m = 4;
        this.u = new ArrayList();
        this.B = new C1EC2() { // from class: X.1EC4
            @Override // X.C1EC2
            public final boolean LIZ() {
                return true;
            }

            @Override // X.C1EC2
            public final void LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.C = new C1EC0() { // from class: X.1EC3
            @Override // X.C1EC0
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C1EC0
            public final boolean LIZIZ() {
                return true;
            }

            @Override // X.C1EC0
            public final void inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }
        };
        this.D = new ViewDragHelper.Callback(this) { // from class: X.1EBx
            public final /* synthetic */ BlenderBottomSheetBehavior<V> LIZ;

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
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.a) {
                    return blenderBottomSheetBehavior.r;
                }
                return blenderBottomSheetBehavior.l;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i3) {
                boolean zCanScrollVertically;
                WeakReference<ViewParent> weakReference;
                Object obj;
                Intrinsics.checkNotNullParameter(child, "child");
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.f5285m != 1 && ((!blenderBottomSheetBehavior.z && !blenderBottomSheetBehavior.A) || !blenderBottomSheetBehavior.LJFF())) {
                    BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior2 = this.LIZ;
                    View view = null;
                    if (blenderBottomSheetBehavior2.f5285m == 3 && blenderBottomSheetBehavior2.x == i3) {
                        WeakReference<View> weakReference2 = blenderBottomSheetBehavior2.f5286t;
                        if (weakReference2 != null) {
                            view = weakReference2.get();
                        }
                        if (!this.LIZ.LJFF() && (weakReference = this.LIZ.v) != null && (obj = (ViewParent) weakReference.get()) != null && (obj instanceof ViewGroup)) {
                            zCanScrollVertically = ((View) obj).canScrollVertically(-1);
                        } else {
                            zCanScrollVertically = false;
                        }
                        if (view != null && (view.canScrollVertically(-1) || zCanScrollVertically)) {
                            return false;
                        }
                    }
                    Reference reference = this.LIZ.s;
                    if (reference != null && reference.get() == child) {
                        return true;
                    }
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i3, int i22) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i3, int i22) {
                int i32;
                Intrinsics.checkNotNullParameter(child, "child");
                int expandedOffset = this.LIZ.getExpandedOffset();
                BlenderBottomSheetBehavior<V> blenderBottomSheetBehavior = this.LIZ;
                if (blenderBottomSheetBehavior.a) {
                    i32 = blenderBottomSheetBehavior.r;
                } else {
                    i32 = blenderBottomSheetBehavior.l;
                }
                return MathUtils.clamp(i3, expandedOffset, i32);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View v, float v2, float v3) {
                /*
                    Method dump skipped, instructions count: 239
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2281541EBx.onViewReleased(android.view.View, float, float):void");
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View changedView, int i3, int i22, int i32, int i4) {
                Intrinsics.checkNotNullParameter(changedView, "changedView");
                this.LIZ.dispatchOnSlide(i22);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        if (typedValuePeekValue != null && (i2 = typedValuePeekValue.data) == -1) {
            setPeekHeight(i2);
        } else {
            setPeekHeight(typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1));
        }
        this.a = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (!this.d) {
            this.d = true;
            if (this.s != null) {
                this.l = Math.max(this.r - this.i, this.j);
            }
            if (this.d && this.f5285m == 6) {
                i = 3;
            } else {
                i = this.f5285m;
            }
            setStateInternal(i);
        }
        this.c = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        this.e = ViewConfiguration.get(context).getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (child.isShown()) {
            int actionMasked = event.getActionMasked();
            if (this.f5285m == 1 && actionMasked == 0) {
                return true;
            }
            ViewDragHelper viewDragHelper = this.n;
            if (viewDragHelper != null) {
                viewDragHelper.processTouchEvent(event);
            }
            if (actionMasked == 0) {
                this.x = -1;
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.w = null;
                }
            }
            if (this.w == null) {
                this.w = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.w;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            ViewDragHelper viewDragHelper2 = this.n;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.o && Math.abs(this.y - event.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
            if (!this.o) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:82:0x0136  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 439
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.blender.base.core.BlenderBottomSheetBehavior.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        View view;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (ViewCompat.getFitsSystemWindows(parent) && !ViewCompat.getFitsSystemWindows(child)) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        try {
            parent.onLayoutChild(child, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bl.ba.co.BlenderBottomSheetBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.b0x);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                LJI((ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.bl.ba.co.BlenderBottomSheetBehavior", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.r = parent.getHeight();
        if (this.g) {
            if (this.h == 0) {
                this.h = parent.getResources().getDimensionPixelSize(R.dimen.design_bottom_sheet_peek_height_min);
            }
            this.i = Math.max(this.h, this.r - ((parent.getWidth() * 9) / 16));
        } else {
            this.i = this.f;
        }
        int iMax = Math.max(0, this.r - child.getHeight());
        this.j = iMax;
        int i2 = this.r;
        this.k = i2 / 2;
        if (this.d) {
            this.l = Math.max(i2 - this.i, iMax);
        } else {
            this.l = i2 - this.i;
        }
        int i3 = this.f5285m;
        if (i3 == 3) {
            ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
        } else if (i3 == 6) {
            ViewCompat.offsetTopAndBottom(child, this.k);
        } else if (this.a && i3 == 5) {
            ViewCompat.offsetTopAndBottom(child, this.r);
        } else if (i3 == 4) {
            ViewCompat.offsetTopAndBottom(child, this.l);
        } else if (i3 == 1 || i3 == 2) {
            ViewCompat.offsetTopAndBottom(child, top - child.getTop());
        }
        if (this.n == null) {
            this.n = ViewDragHelper.create(parent, this.D);
        }
        this.s = new WeakReference<>(child);
        this.f5286t = new WeakReference<>(findScrollingChild(child));
        ((ArrayList) this.u).clear();
        if (!LJFF()) {
            WeakReference<View> weakReference = this.f5286t;
            ViewParent viewParent = null;
            if (weakReference != null && (view = weakReference.get()) != null) {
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
            this.v = new WeakReference<>(viewParent);
        }
        return true;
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
            if (!LJFF()) {
                if (this.q) {
                    setStateInternal(3);
                    return;
                }
                return;
            }
            setStateInternal(3);
            return;
        }
        WeakReference<View> weakReference = this.f5286t;
        if (weakReference == null || target != weakReference.get() || !this.q) {
            return;
        }
        if (this.p > 30) {
            expandedOffset = getExpandedOffset();
        } else {
            if (this.a) {
                VelocityTracker velocityTracker = this.w;
                if (velocityTracker == null) {
                    yVelocity = 0.0f;
                } else {
                    Intrinsics.checkNotNull(velocityTracker);
                    velocityTracker.computeCurrentVelocity(1000, this.e);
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
                if (this.p == 0) {
                    int top = child.getTop();
                    if (this.d) {
                        if (Math.abs(top - this.j) < Math.abs(top - this.l)) {
                            expandedOffset = this.j;
                        } else {
                            expandedOffset = this.l;
                        }
                    } else {
                        int i3 = this.k;
                        if (top < i3) {
                            if (top < Math.abs(top - this.l)) {
                                expandedOffset = 0;
                            } else {
                                expandedOffset = this.k;
                            }
                        } else if (Math.abs(top - i3) < Math.abs(top - this.l)) {
                            expandedOffset = this.k;
                        } else {
                            expandedOffset = this.l;
                        }
                        i2 = 6;
                    }
                } else {
                    expandedOffset = this.l;
                }
                i2 = 4;
            }
        }
        ViewDragHelper viewDragHelper = this.n;
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(child, child.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(child, new RunnableC2281551EBy(this, child, i2));
        } else {
            setStateInternal(i2);
        }
        this.q = false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        WeakReference<View> weakReference = this.f5286t;
        if (weakReference != null && target == weakReference.get()) {
            if (this.f5285m != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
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
        this.p = 0;
        this.q = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        WeakReference<View> weakReference;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 != 1 && (weakReference = this.f5286t) != null && target == weakReference.get()) {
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
            } else if (i2 < 0 && !target.canScrollVertically(-1) && this.B.LIZ()) {
                int i5 = this.l;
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
            this.p = i2;
            this.q = true;
            if (!LJFF() && this.f5285m == 3 && i2 < 0 && consumed[1] == 0) {
                this.q = false;
            }
        }
    }
}
