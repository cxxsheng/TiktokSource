package com.bytedance.android.anniex.container.popup;

import X.C184M;
import X.C184N;
import X.C184S;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class SheetBaseBehavior<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public C184M b;
    public boolean c;
    public C184N d;
    public C184S e;

    public void setPeekHeight(int i) {
    }

    public void setState(int i) {
    }

    public SheetBaseBehavior() {
        this.d = new C184N() { // from class: X.184V
            @Override // X.C184N
            public final boolean LIZ(int i) {
                return true;
            }

            @Override // X.C184N
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184N
            public final boolean LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
        this.e = new C184S() { // from class: X.184U
            @Override // X.C184S
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C184S
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184S
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184S
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
    }

    public final String LJFF(ViewGroup parent) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Resources resources = parent.getResources();
        if (parent.getId() != -1 && resources != null) {
            String idStr = resources.getResourceEntryName(parent.getId());
            if (!Intrinsics.areEqual("annie_x_bottom_sheet", idStr)) {
                Intrinsics.checkNotNullExpressionValue(idStr, "idStr");
                return idStr;
            }
        }
        int childCount = parent.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = parent.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                return LJFF((ViewGroup) childAt);
            }
            if (childAt.getId() != -1) {
                Intrinsics.checkNotNull(resources);
                String resourceEntryName = resources.getResourceEntryName(childAt.getId());
                Intrinsics.checkNotNullExpressionValue(resourceEntryName, "resources!!.getResourceEntryName(child.id)");
                return resourceEntryName;
            }
        }
        return "";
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
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.con.po.she7", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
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

    public SheetBaseBehavior(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new C184N() { // from class: X.184V
            @Override // X.C184N
            public final boolean LIZ(int i) {
                return true;
            }

            @Override // X.C184N
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184N
            public final boolean LIZJ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
        this.e = new C184S() { // from class: X.184U
            @Override // X.C184S
            public final boolean LIZ() {
                return false;
            }

            @Override // X.C184S
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.C184S
            public final boolean LIZJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C184S
            public final boolean LJ() {
                return true;
            }

            @Override // X.C184S
            public final boolean inIgnoreArea(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }
        };
    }
}
