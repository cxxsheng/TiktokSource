package com.bytedance.android.ec.window.base.shop;

import X.C0O90;
import X.C0O91;
import X.C0O93;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.AbsSavedState;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.window.base.common.uiext.ExtensionsKt;
import com.bytedance.android.ec.window.base.shop.WindowTabKitBottomSheetBehavior;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class WindowTabKitBottomSheetBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public final Set<C0O93> A;
    public boolean B;
    public final C0O90 C;
    public int a;
    public boolean b;
    public int c;
    public boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public boolean h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f5336m;
    public int n;
    public WeakReference<View> o;
    public ViewDragHelper p;
    public int q;
    public int r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public int f5337t;
    public int u;
    public boolean v;
    public final int w;
    public final int x;
    public VelocityTracker y;
    public boolean z;

    public static final class Companion {
    }

    public final int getExpandedOffset() {
        if (this.b) {
            return this.l;
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0O90] */
    public WindowTabKitBottomSheetBehavior() {
        this.a = 4;
        this.b = true;
        this.e = true;
        this.f = true;
        this.u = -1;
        this.v = true;
        this.A = new LinkedHashSet();
        this.C = new ViewDragHelper.Callback(this) { // from class: X.0O90
            public final /* synthetic */ WindowTabKitBottomSheetBehavior<V> LIZ;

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
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.d) {
                    return windowTabKitBottomSheetBehavior.k;
                }
                return windowTabKitBottomSheetBehavior.n;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i) {
                Intrinsics.checkNotNullParameter(child, "child");
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = windowTabKitBottomSheetBehavior.p;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                this.LIZ.getClass();
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior2 = this.LIZ;
                int i2 = windowTabKitBottomSheetBehavior2.r;
                int i3 = i2 - windowTabKitBottomSheetBehavior2.s;
                int i4 = windowTabKitBottomSheetBehavior2.q;
                if (i3 == 0) {
                    return false;
                }
                if ((windowTabKitBottomSheetBehavior2.a != 4 || (!windowTabKitBottomSheetBehavior2.d && i3 >= 0)) && LIZ(i4, i2, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJI(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i, int i2) {
                int i3;
                int expandedOffset;
                Intrinsics.checkNotNullParameter(child, "child");
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.d) {
                    i3 = windowTabKitBottomSheetBehavior.k;
                } else {
                    i3 = windowTabKitBottomSheetBehavior.n;
                }
                if (windowTabKitBottomSheetBehavior.e) {
                    expandedOffset = windowTabKitBottomSheetBehavior.getExpandedOffset();
                } else {
                    expandedOffset = windowTabKitBottomSheetBehavior.n;
                }
                return RangesKt___RangesKt.coerceIn(i, expandedOffset, i3);
            }

            public final View LIZ(int i, int i2, int i3, View view) {
                View childAt;
                View viewLIZ;
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.p;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i, i2) || (view.getParent() instanceof ViewPager)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            if (view instanceof ViewPager) {
                                ViewPager viewPager = (ViewPager) view;
                                int currentItem = viewPager.getCurrentItem();
                                int childCount = viewPager.getChildCount();
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    childAt = viewPager.getChildAt(i4);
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
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.sho1.WindowTabKitBottomSheetBehavior$dragCallback$1", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                childAt = null;
                                if (childAt != null && (viewLIZ = LIZ(i, i2, i3, childAt)) != null) {
                                    return viewLIZ;
                                }
                            } else {
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int childCount2 = viewGroup.getChildCount() - 1; -1 < childCount2; childCount2--) {
                                    View childAt2 = viewGroup.getChildAt(childCount2);
                                    Intrinsics.checkNotNull(childAt2);
                                    View viewLIZ2 = LIZ(i - childAt2.getLeft(), i2 - childAt2.getTop(), i3, childAt2);
                                    if (viewLIZ2 != null) {
                                        return viewLIZ2;
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.LJFF(i2, i4);
            }
        };
    }

    public static final class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new Parcelable.ClassLoaderCreator<SavedState>() { // from class: X.0O95
            @Override // android.os.Parcelable.Creator
            public final Object[] newArray(int i) {
                return new WindowTabKitBottomSheetBehavior.SavedState[i];
            }

            @Override // android.os.Parcelable.Creator
            public final Object createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new WindowTabKitBottomSheetBehavior.SavedState(source);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            public final WindowTabKitBottomSheetBehavior.SavedState createFromParcel(Parcel source, ClassLoader loader) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(loader, "loader");
                return new WindowTabKitBottomSheetBehavior.SavedState(source);
            }
        };
        public final int a;
        public final int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcel source) {
            super(source);
            Intrinsics.checkNotNullParameter(source, "source");
            this.a = source.readInt();
            this.b = source.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            super.writeToParcel(dest, i);
            dest.writeInt(this.a);
            dest.writeInt(this.b);
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SavedState(Parcelable superState, int i, int i2) {
            super(superState);
            Intrinsics.checkNotNullParameter(superState, "superState");
            this.a = i;
            this.b = i2;
        }
    }

    public final void setPeekHeight(int i) {
        WeakReference<View> weakReference;
        View view;
        if (i == -1) {
            if (!this.h) {
                this.h = true;
            } else {
                return;
            }
        } else {
            if (!this.h && this.c == i) {
                return;
            }
            this.h = false;
            this.c = Math.max(0, i);
            this.n = this.k - i;
        }
        int i2 = this.a;
        if ((i2 == 4 || i2 == 5) && (weakReference = this.o) != null && (view = weakReference.get()) != null) {
            view.requestLayout();
        }
    }

    public final void setStateInternal(int i) {
        if (this.a != i) {
            this.a = i;
            WeakReference<View> weakReference = this.o;
            if (weakReference != null && weakReference.get() != null) {
                Iterator<C0O93> it = this.A.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
    }

    public final void LJFF(int i, int i2) {
        int expandedOffset;
        WeakReference<View> weakReference = this.o;
        if (weakReference != null && weakReference.get() != null) {
            int i3 = this.n;
            if (i > i3) {
                expandedOffset = this.k - i3;
            } else {
                expandedOffset = i3 - getExpandedOffset();
            }
            for (C0O93 c0o93 : this.A) {
                if (expandedOffset == 0) {
                    c0o93.onSlide();
                    c0o93.LIZIZ();
                } else {
                    c0o93.onSlide();
                    c0o93.LIZIZ();
                }
            }
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final Parcelable onSaveInstanceState(CoordinatorLayout parent, V child) {
        int i;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Parcelable parcelableOnSaveInstanceState = super.onSaveInstanceState(parent, child);
        if (parcelableOnSaveInstanceState == null) {
            parcelableOnSaveInstanceState = Bundle.EMPTY;
        }
        Intrinsics.checkNotNull(parcelableOnSaveInstanceState);
        int i2 = this.a;
        if (this.h) {
            i = -1;
        } else {
            i = this.c;
        }
        return new SavedState(parcelableOnSaveInstanceState, i2, i);
    }

    public final void startSettlingAnimation(View view, int i) {
        int expandedOffset;
        if (i == 4) {
            expandedOffset = this.n;
        } else if (i == 3) {
            expandedOffset = getExpandedOffset();
        } else if (i == 6) {
            int i2 = this.f5336m;
            if (this.b && i2 <= (expandedOffset = this.l)) {
                i = 3;
            } else {
                expandedOffset = i2;
            }
        } else if (i == 5 && this.d) {
            expandedOffset = this.k;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Invalid state: ");
            sb.append(i);
            throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        ViewDragHelper viewDragHelper = this.p;
        if (viewDragHelper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
            viewDragHelper = null;
        }
        if (viewDragHelper.smoothSlideViewTo(view, view.getLeft(), expandedOffset)) {
            setStateInternal(2);
            ViewCompat.postOnAnimation(view, new C0O91(this, view, i));
        } else {
            setStateInternal(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0O90] */
    public WindowTabKitBottomSheetBehavior(Context context, AttributeSet attributeSet) {
        int iMax;
        int i;
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = true;
        this.e = true;
        this.f = true;
        this.u = -1;
        this.v = true;
        this.A = new LinkedHashSet();
        this.C = new ViewDragHelper.Callback(this) { // from class: X.0O90
            public final /* synthetic */ WindowTabKitBottomSheetBehavior<V> LIZ;

            {
                this.LIZ = this;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewDragStateChanged(int i2) {
                if (i2 == 1) {
                    this.LIZ.setStateInternal(1);
                }
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int getViewVerticalDragRange(View child) {
                Intrinsics.checkNotNullParameter(child, "child");
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.d) {
                    return windowTabKitBottomSheetBehavior.k;
                }
                return windowTabKitBottomSheetBehavior.n;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final boolean tryCaptureView(View child, int i2) {
                Intrinsics.checkNotNullParameter(child, "child");
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.a == 1) {
                    return false;
                }
                ViewDragHelper viewDragHelper = windowTabKitBottomSheetBehavior.p;
                if (viewDragHelper == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                    viewDragHelper = null;
                }
                if (viewDragHelper.getViewDragState() == 2) {
                    return true;
                }
                this.LIZ.getClass();
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior2 = this.LIZ;
                int i22 = windowTabKitBottomSheetBehavior2.r;
                int i3 = i22 - windowTabKitBottomSheetBehavior2.s;
                int i4 = windowTabKitBottomSheetBehavior2.q;
                if (i3 == 0) {
                    return false;
                }
                if ((windowTabKitBottomSheetBehavior2.a != 4 || (!windowTabKitBottomSheetBehavior2.d && i3 >= 0)) && LIZ(i4, i22, -i3, child) != null) {
                    return false;
                }
                return true;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionHorizontal(View child, int i2, int i22) {
                Intrinsics.checkNotNullParameter(child, "child");
                return child.getLeft();
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewReleased(View releasedChild, float f, float f2) {
                Intrinsics.checkNotNullParameter(releasedChild, "releasedChild");
                this.LIZ.LJI(f2, releasedChild, false);
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final int clampViewPositionVertical(View child, int i2, int i22) {
                int i3;
                int expandedOffset;
                Intrinsics.checkNotNullParameter(child, "child");
                WindowTabKitBottomSheetBehavior<V> windowTabKitBottomSheetBehavior = this.LIZ;
                if (windowTabKitBottomSheetBehavior.d) {
                    i3 = windowTabKitBottomSheetBehavior.k;
                } else {
                    i3 = windowTabKitBottomSheetBehavior.n;
                }
                if (windowTabKitBottomSheetBehavior.e) {
                    expandedOffset = windowTabKitBottomSheetBehavior.getExpandedOffset();
                } else {
                    expandedOffset = windowTabKitBottomSheetBehavior.n;
                }
                return RangesKt___RangesKt.coerceIn(i2, expandedOffset, i3);
            }

            public final View LIZ(int i2, int i22, int i3, View view) {
                View childAt;
                View viewLIZ;
                if (view.getVisibility() == 0) {
                    ViewDragHelper viewDragHelper = this.LIZ.p;
                    if (viewDragHelper == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                        viewDragHelper = null;
                    }
                    if (viewDragHelper.isViewUnder(view, i2, i22) || (view.getParent() instanceof ViewPager)) {
                        if (view.canScrollVertically(i3)) {
                            return view;
                        }
                        if (view instanceof ViewGroup) {
                            if (view instanceof ViewPager) {
                                ViewPager viewPager = (ViewPager) view;
                                int currentItem = viewPager.getCurrentItem();
                                int childCount = viewPager.getChildCount();
                                for (int i4 = 0; i4 < childCount; i4++) {
                                    childAt = viewPager.getChildAt(i4);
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
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.sho1.WindowTabKitBottomSheetBehavior$dragCallback$1", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                                    }
                                }
                                childAt = null;
                                if (childAt != null && (viewLIZ = LIZ(i2, i22, i3, childAt)) != null) {
                                    return viewLIZ;
                                }
                            } else {
                                ViewGroup viewGroup = (ViewGroup) view;
                                for (int childCount2 = viewGroup.getChildCount() - 1; -1 < childCount2; childCount2--) {
                                    View childAt2 = viewGroup.getChildAt(childCount2);
                                    Intrinsics.checkNotNull(childAt2);
                                    View viewLIZ2 = LIZ(i2 - childAt2.getLeft(), i22 - childAt2.getTop(), i3, childAt2);
                                    if (viewLIZ2 != null) {
                                        return viewLIZ2;
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }

            @Override // androidx.customview.widget.ViewDragHelper.Callback
            public final void onViewPositionChanged(View child, int i2, int i22, int i3, int i4) {
                Intrinsics.checkNotNullParameter(child, "child");
                this.LIZ.LJFF(i22, i4);
            }
        };
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.behavior_hideable, R.attr.behavior_peekHeight, R.attr.__res_0x7f040138, R.attr.__res_0x7f040196});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        TypedValue typedValuePeekValue = typedArrayObtainStyledAttributes.peekValue(1);
        setPeekHeight((typedValuePeekValue == null || (i = typedValuePeekValue.data) != -1) ? typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1) : i);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(0, false);
        if (this.d != z) {
            this.d = z;
            if (!z && this.a == 5) {
                WeakReference<View> weakReference = this.o;
                if (weakReference == null) {
                    this.B = true;
                    this.a = 4;
                } else {
                    this.B = false;
                    final View view = weakReference.get();
                    if (view != null) {
                        if (view.getParent() != null && view.getParent().isLayoutRequested() && ViewCompat.isAttachedToWindow(view)) {
                            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0O92
                                public CallbackRunnable _d_p;
                                public final /* synthetic */ int c = 4;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.startSettlingAnimation(view, this.c);
                                }
                            });
                        } else {
                            startSettlingAnimation(view, 4);
                        }
                    }
                }
            }
        }
        boolean z2 = typedArrayObtainStyledAttributes.getBoolean(3, true);
        if (this.b != z2) {
            this.b = z2;
            if (this.o != null) {
                if (z2) {
                    iMax = Math.max(this.k - this.j, this.l);
                } else {
                    iMax = this.k - this.j;
                }
                this.n = iMax;
            }
            setStateInternal((this.b && this.a == 6) ? 3 : this.a);
        }
        this.g = typedArrayObtainStyledAttributes.getBoolean(2, false);
        typedArrayObtainStyledAttributes.recycle();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.w = viewConfiguration.getScaledMinimumFlingVelocity();
        this.x = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onRestoreInstanceState(CoordinatorLayout parent, V child, Parcelable state) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(state, "state");
        SavedState savedState = (SavedState) state;
        Parcelable superState = savedState.getSuperState();
        if (superState == null) {
            superState = Bundle.EMPTY;
        }
        super.onRestoreInstanceState(parent, child, superState);
        setPeekHeight(savedState.b);
        int i = savedState.a;
        if (i == 1 || i == 2) {
            i = 4;
        }
        this.a = i;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onInterceptTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        ViewDragHelper viewDragHelper;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f && child.isShown()) {
            int actionMasked = event.getActionMasked();
            this.q = (int) event.getX();
            this.r = (int) event.getY();
            ViewDragHelper viewDragHelper2 = null;
            if (actionMasked == 0) {
                this.u = -1;
                VelocityTracker velocityTracker = this.y;
                if (velocityTracker != null) {
                    velocityTracker.recycle();
                }
                this.y = null;
            }
            if (this.y == null) {
                this.y = VelocityTracker.obtain();
            }
            VelocityTracker velocityTracker2 = this.y;
            if (velocityTracker2 != null) {
                velocityTracker2.addMovement(event);
            }
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    this.u = -1;
                    if (!this.v) {
                        this.v = true;
                        return false;
                    }
                }
            } else {
                this.u = event.getPointerId(event.getActionIndex());
                this.s = (int) event.getY();
                this.f5337t = (int) event.getX();
                ViewDragHelper viewDragHelper3 = this.p;
                if (viewDragHelper3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper2 = viewDragHelper3;
                }
                viewDragHelper2.abort();
                this.z = false;
                if (!parent.isPointInChildBounds(child, this.q, this.s)) {
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Not touching the sheet. parent=");
                    sb.append(parent);
                    sb.append("\nchild=");
                    sb.append(child);
                    sb.append("\n,lastTouchX=");
                    sb.append(this.q);
                    sb.append("\n,initialTouchY=");
                    sb.append(this.s);
                    eCLoggerTag.d(StringBuilderCache.release(sb));
                    this.v = false;
                }
            }
            if (!this.v || (viewDragHelper = this.p) == null || !viewDragHelper.shouldInterceptTouchEvent(event)) {
                return false;
            }
            return true;
        }
        this.v = false;
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onLayoutChild(CoordinatorLayout parent, V child, int i) {
        int iMax;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (parent.getFitsSystemWindows() && !child.getFitsSystemWindows()) {
            child.setFitsSystemWindows(true);
        }
        int top = child.getTop();
        parent.onLayoutChild(child, i);
        this.k = parent.getHeight();
        if (this.h) {
            if (this.i == 0) {
                this.i = ExtensionsKt.LIZ(64);
            }
            this.j = Math.max(this.i, this.k - ((parent.getWidth() * 9) / 16));
        } else {
            this.j = this.c;
        }
        int iMax2 = Math.max(0, this.k - child.getHeight());
        this.l = iMax2;
        int i2 = this.k;
        this.f5336m = i2 / 2;
        if (this.b) {
            iMax = Math.max(i2 - this.j, iMax2);
        } else {
            iMax = i2 - this.j;
        }
        this.n = iMax;
        switch (this.a) {
            case 1:
            case 2:
                ViewCompat.offsetTopAndBottom(child, top - child.getTop());
                break;
            case 3:
                ViewCompat.offsetTopAndBottom(child, getExpandedOffset());
                break;
            case 4:
                ViewCompat.offsetTopAndBottom(child, iMax);
                break;
            case 5:
                ViewCompat.offsetTopAndBottom(child, this.k);
                break;
            case 6:
                ViewCompat.offsetTopAndBottom(child, this.f5336m);
                break;
        }
        this.o = new WeakReference<>(child);
        if (this.p == null) {
            ViewDragHelper viewDragHelperCreate = ViewDragHelper.create(parent, this.C);
            Intrinsics.checkNotNullExpressionValue(viewDragHelperCreate, "create(...)");
            this.p = viewDragHelperCreate;
        }
        child.getTop();
        if (this.B) {
            this.B = false;
            WeakReference<View> weakReference = this.o;
            if (weakReference != null && weakReference.get() != null) {
                Iterator<C0O93> it = this.A.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }
        }
        return true;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onTouchEvent(CoordinatorLayout parent, V child, MotionEvent event) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.f || !child.isShown()) {
            return false;
        }
        ECLogService.INSTANCE.tag("shop_bottom_sheet").d("onTouchEvent lastTouchY=" + this.r + ", initialTouchY=" + this.s + ", currentY=" + event.getY() + ",child.top=" + child.getTop() + ",state=" + this.a);
        int actionMasked = event.getActionMasked();
        if (actionMasked == 0 && this.a == 1) {
            return true;
        }
        this.q = (int) event.getX();
        this.r = (int) event.getY();
        ViewDragHelper viewDragHelper = null;
        if (actionMasked == 0) {
            this.u = -1;
            VelocityTracker velocityTracker = this.y;
            if (velocityTracker != null) {
                velocityTracker.recycle();
            }
            this.y = null;
        }
        if (this.y == null) {
            this.y = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker2 = this.y;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(event);
        }
        ViewDragHelper viewDragHelper2 = this.p;
        if (viewDragHelper2 != null) {
            try {
                viewDragHelper2.processTouchEvent(event);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.sho1.WindowTabKitBottomSheetBehavior", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        if (this.v && actionMasked == 2) {
            int iAbs = Math.abs(this.s - this.r);
            ViewDragHelper viewDragHelper3 = this.p;
            if (viewDragHelper3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                viewDragHelper3 = null;
            }
            if (iAbs >= viewDragHelper3.getTouchSlop()) {
                ViewDragHelper viewDragHelper4 = this.p;
                if (viewDragHelper4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("dragHelper");
                } else {
                    viewDragHelper = viewDragHelper4;
                }
                viewDragHelper.captureChildView(child, event.getPointerId(event.getActionIndex()));
            }
        }
        return this.v;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(float r9, android.view.View r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.window.base.shop.WindowTabKitBottomSheetBehavior.LJI(float, android.view.View, boolean):void");
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onStopNestedScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i) {
        float yVelocity;
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (child.getTop() == getExpandedOffset()) {
            setStateInternal(3);
            return;
        }
        if (Intrinsics.areEqual(target, (Object) null) && this.z) {
            VelocityTracker velocityTracker = this.y;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.x);
                yVelocity = velocityTracker.getYVelocity(this.u);
            } else {
                yVelocity = 0.0f;
            }
            LJI(yVelocity, child, true);
            this.z = false;
        }
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final boolean onNestedPreFling(CoordinatorLayout coordinatorLayout, V child, View target, float f, float f2) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        if (this.f && Intrinsics.areEqual(target, (Object) null)) {
            if (this.a != 3 || super.onNestedPreFling(coordinatorLayout, child, target, f, f2)) {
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
        this.z = false;
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartNestedScroll ,child.top=");
        sb.append(child.getTop());
        sb.append(",state=");
        sb.append(this.a);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        return false;
    }

    @Override // androidx.coordinatorlayout.widget.CoordinatorLayout.Behavior
    public final void onNestedPreScroll(CoordinatorLayout coordinatorLayout, V child, View target, int i, int i2, int[] consumed, int i3) {
        Intrinsics.checkNotNullParameter(coordinatorLayout, "coordinatorLayout");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(consumed, "consumed");
        if (i3 == 1 || !Intrinsics.areEqual(target, (Object) null)) {
            return;
        }
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("shop_bottom_sheet");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNestedPreScroll ,child.top=");
        sb.append(child.getTop());
        sb.append(",state=");
        sb.append(this.a);
        sb.append(", dy=");
        sb.append(i2);
        eCLoggerTag.d(StringBuilderCache.release(sb));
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
        } else if (i2 < 0 && !target.canScrollVertically(-1)) {
            int i5 = this.n;
            if (i4 > i5 && !this.d) {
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
        LJFF(child.getTop(), i2);
        this.z = true;
    }
}
