package com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior;

import X.C1EBO;
import X.C1EBP;
import X.C836600Wl5;
import X.InterfaceC212668184h;
import android.content.Context;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.math.MathUtils;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.BottomSheetBehaviorV2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class BottomSheetBehaviorV2<V extends View> extends SheetBaseBehaviorV2<V> {
    public boolean A;
    public Map<View, Integer> B;
    public final C1EBO C;
    public boolean h;
    public final float i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5339m;
    public int n;
    public int o;
    public int p;
    public ViewDragHelper q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5340t;
    public int u;
    public WeakReference<V> v;
    public WeakReference<View> w;
    public VelocityTracker x;
    public int y;
    public int z;

    public final boolean LJI() {
        getClass();
        return false;
    }

    public final int getExpandedOffset() {
        if (this.h) {
            return this.f5339m;
        }
        return 0;
    }

    public final void dispatchOnSlide(int i) {
        WeakReference<V> weakReference = this.v;
        V v = null;
        if (weakReference != null) {
            v = weakReference.get();
        }
        if ((v instanceof View) && v != null) {
            if (i > this.o) {
                InterfaceC212668184h interfaceC212668184h = this.b;
                if (interfaceC212668184h != null) {
                    interfaceC212668184h.onSlide();
                    return;
                }
                return;
            }
            InterfaceC212668184h interfaceC212668184h2 = this.b;
            if (interfaceC212668184h2 == null) {
                return;
            }
            interfaceC212668184h2.onSlide();
        }
    }

    public final void setStateInternal(int i) {
        InterfaceC212668184h interfaceC212668184h;
        if (this.p != i) {
            this.p = i;
            if (i != 6 && i != 3) {
                if (i == 5 || i == 4) {
                    updateImportantForAccessibility(false);
                }
            } else {
                updateImportantForAccessibility(true);
            }
            WeakReference<V> weakReference = this.v;
            if (weakReference == null) {
                Intrinsics.throwNpe();
            }
            if (weakReference.get() != null && (interfaceC212668184h = this.b) != null) {
                interfaceC212668184h.onStateChanged(i);
            }
        }
    }

    @Override // com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.SheetBaseBehaviorV2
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
                TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.1EBQ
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
        Map<View, Integer> map;
        Integer num;
        WeakReference<V> weakReference = this.v;
        if (weakReference != null) {
            V v = weakReference.get();
            if (v != null) {
                ViewParent parent = v.getParent();
                if (parent instanceof CoordinatorLayout) {
                    ViewGroup viewGroup = (ViewGroup) parent;
                    int childCount = viewGroup.getChildCount();
                    if (z) {
                        if (this.B != null) {
                            return;
                        } else {
                            this.B = new HashMap(childCount);
                        }
                    }
                    for (int i = 0; i < childCount; i++) {
                        View childAt = viewGroup.getChildAt(i);
                        Intrinsics.checkExpressionValueIsNotNull(childAt, "parent.getChildAt(i)");
                        WeakReference<V> weakReference2 = this.v;
                        if (weakReference2 == null || childAt != weakReference2.get()) {
                            if (!z) {
                                Map<View, Integer> map2 = this.B;
                                if (map2 != null && map2.containsKey(childAt) && (map = this.B) != null && (num = map.get(childAt)) != null) {
                                    ViewCompat.setImportantForAccessibility(childAt, num.intValue());
                                }
                            } else {
                                Map<View, Integer> map3 = this.B;
                                if (map3 != null) {
                                    map3.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                                }
                                ViewCompat.setImportantForAccessibility(childAt, 4);
                            }
                        }
                    }
                    if (!z) {
                        this.B = null;
                        return;
                    }
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type android.view.View");
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout coordinatorLayout, V v) {
        return new SavedStateV2(super.onSaveInstanceState(coordinatorLayout, v), this.p);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1EBO] */
    public BottomSheetBehaviorV2(Context context, AttributeSet attributeSet) {
        int i;
        WeakReference<V> weakReference;
        V v;
        super(context, attributeSet);
        this.h = true;
        this.p = 4;
        this.C = new ViewDragHelper.Callback() { // from class: X.1EBO
            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View view) {
                BottomSheetBehaviorV2 bottomSheetBehaviorV2 = this.LIZ;
                if (bottomSheetBehaviorV2.a) {
                    return bottomSheetBehaviorV2.u;
                }
                return bottomSheetBehaviorV2.o;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View view, int i2) {
                BottomSheetBehaviorV2 bottomSheetBehaviorV2 = this.LIZ;
                if (bottomSheetBehaviorV2.p != 1) {
                    if (!bottomSheetBehaviorV2.A) {
                        bottomSheetBehaviorV2.getClass();
                        BottomSheetBehaviorV2 bottomSheetBehaviorV22 = this.LIZ;
                        View view2 = null;
                        if (bottomSheetBehaviorV22.p == 3 && bottomSheetBehaviorV22.y == i2) {
                            WeakReference<View> weakReference2 = bottomSheetBehaviorV22.w;
                            if (weakReference2 != null) {
                                view2 = weakReference2.get();
                            }
                            this.LIZ.getClass();
                            this.LIZ.LJI();
                            if (view2 != null && view2.canScrollVertically(-1)) {
                                return false;
                            }
                        }
                        Reference reference = this.LIZ.v;
                        if (reference != null && reference.get() == view) {
                            return true;
                        }
                    } else {
                        bottomSheetBehaviorV2.LJI();
                    }
                }
                return false;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View view, int i2, int i3) {
                return view.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View view, int i2, int i3) {
                int i4;
                int expandedOffset = this.LIZ.getExpandedOffset();
                BottomSheetBehaviorV2 bottomSheetBehaviorV2 = this.LIZ;
                if (bottomSheetBehaviorV2.a) {
                    i4 = bottomSheetBehaviorV2.u;
                } else {
                    i4 = bottomSheetBehaviorV2.o;
                }
                return MathUtils.clamp(i2, expandedOffset, i4);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View view, float f, float f2) {
                byte b;
                BottomSheetBehaviorV2 bottomSheetBehaviorV2 = this.LIZ;
                int i2 = 0;
                if (bottomSheetBehaviorV2.c) {
                    if (bottomSheetBehaviorV2.shouldHide(view, f2)) {
                        i2 = this.LIZ.u;
                        b = (byte) 5;
                    } else {
                        BottomSheetBehaviorV2 bottomSheetBehaviorV22 = this.LIZ;
                        if (bottomSheetBehaviorV22.h) {
                            i2 = bottomSheetBehaviorV22.f5339m;
                        }
                        b = (byte) 3;
                    }
                } else if (f2 < 0.0f) {
                    if (bottomSheetBehaviorV2.h) {
                        i2 = bottomSheetBehaviorV2.f5339m;
                        b = (byte) 3;
                    } else {
                        int top = view.getTop();
                        int i3 = this.LIZ.n;
                        if (top > i3) {
                            b = (byte) 6;
                            i2 = i3;
                        } else {
                            b = (byte) 3;
                        }
                    }
                } else if (!bottomSheetBehaviorV2.a || !bottomSheetBehaviorV2.shouldHide(view, f2) || (view.getTop() <= this.LIZ.o && Math.abs(f) >= Math.abs(f2))) {
                    if (f2 != 0.0f && Math.abs(f) <= Math.abs(f2)) {
                        i2 = this.LIZ.o;
                        b = (byte) 4;
                    } else {
                        int top2 = view.getTop();
                        BottomSheetBehaviorV2 bottomSheetBehaviorV23 = this.LIZ;
                        if (bottomSheetBehaviorV23.h) {
                            if (Math.abs(top2 - bottomSheetBehaviorV23.f5339m) < Math.abs(top2 - this.LIZ.o)) {
                                i2 = this.LIZ.f5339m;
                                b = (byte) 3;
                            } else {
                                i2 = this.LIZ.o;
                                b = (byte) 4;
                            }
                        } else {
                            int i4 = bottomSheetBehaviorV23.n;
                            if (top2 < i4) {
                                if (top2 >= Math.abs(top2 - bottomSheetBehaviorV23.o)) {
                                    i2 = this.LIZ.n;
                                }
                                b = (byte) 3;
                            } else if (Math.abs(top2 - i4) < Math.abs(top2 - this.LIZ.o)) {
                                i2 = this.LIZ.n;
                            } else {
                                i2 = this.LIZ.o;
                                b = (byte) 4;
                            }
                            b = (byte) 6;
                        }
                    }
                } else {
                    i2 = this.LIZ.u;
                    b = (byte) 5;
                }
                ViewDragHelper viewDragHelper = this.LIZ.q;
                if (viewDragHelper != null && viewDragHelper.settleCapturedViewAt(view.getLeft(), i2)) {
                    this.LIZ.setStateInternal(2);
                    ViewCompat.postOnAnimation(view, new C1EBP(this.LIZ, view, b));
                } else {
                    this.LIZ.setStateInternal(b);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View view, int i2, int i3, int i4, int i5) {
                this.LIZ.dispatchOnSlide(i3);
            }
        };
        if (!this.j) {
            this.j = true;
            if (this.p == 4 && (weakReference = this.v) != null && (v = weakReference.get()) != null) {
                v.requestLayout();
            }
        }
        this.a = false;
        if (!this.h) {
            this.h = true;
            if (this.v != null) {
                this.o = Math.max(this.u - this.l, this.f5339m);
            }
            if (this.h && this.p == 6) {
                i = 3;
            } else {
                i = this.p;
            }
            setStateInternal(i);
        }
        this.c = false;
        ViewConfiguration configuration = ViewConfiguration.get(context);
        Intrinsics.checkExpressionValueIsNotNull(configuration, "configuration");
        this.i = configuration.getScaledMaximumFlingVelocity();
    }

    public final boolean shouldHide(View view, float f) {
        if (this.c) {
            float f2 = f * 0.1f;
            if (f2 > LivePhotoEditExperiments.DEFAULT) {
                return true;
            }
            if (f2 >= -30 && (this.u - (view.getTop() + f2)) / view.getHeight() < 0.5f) {
                return true;
            }
            return false;
        }
        if (view.getTop() >= this.o && Math.abs((view.getTop() + (f * 0.1f)) - this.o) / 0 > 0.5f) {
            return true;
        }
        return false;
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        int i2;
        if (i == 4) {
            expandedOffset = this.o;
        } else if (i == 6) {
            expandedOffset = this.n;
            if (this.h && expandedOffset <= (i2 = this.f5339m)) {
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
        if (viewDragHelper != null && viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C1EBP(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout coordinatorLayout, V v, Parcelable parcelable) {
        SavedStateV2 savedStateV2 = (SavedStateV2) parcelable;
        if (savedStateV2.getSuperState() != null) {
            Parcelable superState = savedStateV2.getSuperState();
            if (superState == null) {
                Intrinsics.throwNpe();
            }
            super.onRestoreInstanceState(coordinatorLayout, v, superState);
        }
        int i = savedStateV2.a;
        if (i != 1 && i != 2) {
            this.p = i;
        } else {
            this.p = 4;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout coordinatorLayout, V v, MotionEvent motionEvent) {
        Unit unit;
        if (v.isShown()) {
            int actionMasked = motionEvent.getActionMasked();
            if (this.p == 1 && actionMasked == 0) {
                return true;
            }
            try {
                ViewDragHelper viewDragHelper = this.q;
                if (viewDragHelper != null) {
                    viewDragHelper.processTouchEvent(motionEvent);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.v2.beh.BottomSheetBehaviorV2", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            if (actionMasked == 0) {
                this.y = -1;
                VelocityTracker velocityTracker = this.x;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                    this.x = null;
                }
            }
            if (this.x == null) {
                this.x = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.x;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(motionEvent);
            }
            ViewDragHelper viewDragHelper2 = this.q;
            if (viewDragHelper2 != null && actionMasked == 2 && !this.r && Math.abs(this.z - motionEvent.getY()) > viewDragHelper2.getTouchSlop()) {
                viewDragHelper2.captureChildView(v, motionEvent.getPointerId(motionEvent.getActionIndex()));
            }
            if (!this.r) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout r10, V r11, android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.BottomSheetBehaviorV2.onInterceptTouchEvent(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.MotionEvent):boolean");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout coordinatorLayout, V v, int i) {
        if (ViewCompat.getFitsSystemWindows(coordinatorLayout) && !ViewCompat.getFitsSystemWindows(v)) {
            v.setFitsSystemWindows(true);
        }
        int top = v.getTop();
        try {
            coordinatorLayout.onLayoutChild(v, i);
            this.u = coordinatorLayout.getHeight();
            if (this.j) {
                if (this.k == 0) {
                    this.k = (int) C836600Wl5.LIZ(64);
                }
                this.l = RangesKt___RangesKt.coerceAtLeast(this.k, this.u - ((coordinatorLayout.getWidth() * 9) / 16));
            } else {
                this.l = 0;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(0, this.u - v.getHeight());
            this.f5339m = iCoerceAtLeast;
            int i2 = this.u;
            this.n = i2 / 2;
            if (this.h) {
                this.o = Math.max(i2 - this.l, iCoerceAtLeast);
            } else {
                this.o = i2 - this.l;
            }
            int i3 = this.p;
            if (i3 == 3) {
                ViewCompat.offsetTopAndBottom(v, getExpandedOffset());
            } else if (i3 == 6) {
                ViewCompat.offsetTopAndBottom(v, this.n);
            } else if (this.a && i3 == 5) {
                ViewCompat.offsetTopAndBottom(v, this.u);
            } else if (i3 == 4) {
                ViewCompat.offsetTopAndBottom(v, this.o);
            } else if (i3 == 1 || i3 == 2) {
                ViewCompat.offsetTopAndBottom(v, top - v.getTop());
            }
            if (this.q == null) {
                this.q = ViewDragHelper.create(coordinatorLayout, this.C);
            }
            this.v = new WeakReference<>(v);
            this.w = new WeakReference<>(findScrollingChild(v));
            LJI();
            return true;
        } catch (Exception e) {
            String strLJFF = "java/lang/Exception";
            CatcherTrace.reportThrowable(e, "c.b.a.e.y.v.ren.screenmanager.po.v2.beh.BottomSheetBehaviorV2", "olaychi1", "java/lang/Exception", ProfileManager.VERSION);
            try {
                ViewGroup contentViewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(coordinatorLayout, R.id.efx);
                Intrinsics.checkExpressionValueIsNotNull(contentViewGroup, "contentViewGroup");
                strLJFF = LJFF(contentViewGroup);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.y.v.ren.screenmanager.po.v2.beh.BottomSheetBehaviorV2", "olaychi1", strLJFF, ProfileManager.VERSION);
                strLJFF = "";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalid state in BottomSheetBehavior: ");
            sb.append(strLJFF);
            sb.append(" Real exception: ");
            sb.append(e);
            throw new RuntimeException(StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00b8  */
    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout r9, V r10, android.view.View r11, int r12) {
        /*
            Method dump skipped, instructions count: 218
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior.BottomSheetBehaviorV2.onStopNestedScroll(androidx.coordinatorlayout.widget.CoordinatorLayout, android.view.View, android.view.View, int):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V v, View view, float f, float f2) {
        WeakReference<View> weakReference = this.w;
        if (weakReference == null) {
            Intrinsics.throwNpe();
        }
        if (view == weakReference.get()) {
            if (this.p != 3 || super.onNestedPreFling(coordinatorLayout, v, view, f, f2)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onStartNestedScroll(CoordinatorLayout coordinatorLayout, V v, View view, View view2, int i, int i2) {
        this.s = 0;
        this.f5340t = false;
        if ((i & 2) == 0) {
            return false;
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V v, View view, int i, int i2, int[] iArr, int i3) {
        if (i3 != 1) {
            WeakReference<View> weakReference = this.w;
            if (weakReference == null) {
                Intrinsics.throwNpe();
            }
            if (view == weakReference.get()) {
                int top = v.getTop();
                int i4 = top - i2;
                if (i2 > 0) {
                    if (i4 < getExpandedOffset()) {
                        int expandedOffset = top - getExpandedOffset();
                        iArr[1] = expandedOffset;
                        ViewCompat.offsetTopAndBottom(v, -expandedOffset);
                        setStateInternal(3);
                    } else {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        setStateInternal(1);
                    }
                } else if (i2 < 0 && !view.canScrollVertically(-1) && !this.e.LIZ.d) {
                    int i5 = this.o;
                    if (i4 > i5 && !this.a) {
                        int i6 = top - i5;
                        iArr[1] = i6;
                        ViewCompat.offsetTopAndBottom(v, -i6);
                        setStateInternal(4);
                    } else {
                        iArr[1] = i2;
                        ViewCompat.offsetTopAndBottom(v, -i2);
                        setStateInternal(1);
                    }
                }
                dispatchOnSlide(v.getTop());
                this.s = i2;
                this.f5340t = true;
                LJI();
            }
        }
    }
}
