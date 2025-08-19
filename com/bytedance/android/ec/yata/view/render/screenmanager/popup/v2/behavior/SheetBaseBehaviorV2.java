package com.bytedance.android.ec.yata.view.render.screenmanager.popup.v2.behavior;

import X.C184Z;
import X.C212662184b;
import X.InterfaceC212668184h;
import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.view.ViewCompat;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public abstract class SheetBaseBehaviorV2<V extends View> extends CoordinatorLayout.Behavior<V> {
    public static final /* synthetic */ int g = 0;
    public boolean a;
    public InterfaceC212668184h b;
    public boolean c;
    public boolean d;
    public final C184Z e;
    public final C212662184b f;

    public void setState(int i) {
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.184b] */
    public SheetBaseBehaviorV2() {
        this.a = true;
        this.e = new C184Z(this);
        this.f = new Object() { // from class: X.184b
        };
    }

    public final String LJFF(ViewGroup viewGroup) throws Resources.NotFoundException {
        Resources resources = viewGroup.getResources();
        if (viewGroup.getId() != -1 && resources != null) {
            String idStr = resources.getResourceEntryName(viewGroup.getId());
            if (!Intrinsics.areEqual("commerce_design_bottom_sheet", idStr)) {
                Intrinsics.checkExpressionValueIsNotNull(idStr, "idStr");
                return idStr;
            }
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View child = viewGroup.getChildAt(i);
            if (child instanceof ViewGroup) {
                return LJFF((ViewGroup) child);
            }
            Intrinsics.checkExpressionValueIsNotNull(child, "child");
            if (child.getId() != -1) {
                if (resources == null) {
                    Intrinsics.throwNpe();
                }
                String resourceEntryName = resources.getResourceEntryName(child.getId());
                Intrinsics.checkExpressionValueIsNotNull(resourceEntryName, "resources!!.getResourceEntryName(child.id)");
                return resourceEntryName;
            }
        }
        return "";
    }

    public final View findScrollingChild(View view) {
        View child;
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
                child = viewPager.getChildAt(i);
                Intrinsics.checkExpressionValueIsNotNull(child, "child");
                ViewGroup.LayoutParams layoutParams = child.getLayoutParams();
                if (layoutParams != null) {
                    ViewPager.LayoutParams layoutParams2 = (ViewPager.LayoutParams) layoutParams;
                    try {
                        Field positionF = layoutParams2.getClass().getDeclaredField("position");
                        Intrinsics.checkExpressionValueIsNotNull(positionF, "positionF");
                        positionF.setAccessible(true);
                        Object obj = positionF.get(layoutParams2);
                        if (!layoutParams2.LIZ && (obj instanceof Integer) && currentItem == ((Integer) obj).intValue()) {
                            break;
                        }
                        i++;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.e.y.v.ren.screenmanager.po.v2.beh.SheetBaseBehaviorV2", "gcuv", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type androidx.viewpager.widget.ViewPager.LayoutParams");
                }
            }
            child = null;
            if (child == null || (viewFindScrollingChild = findScrollingChild(child)) == null || viewFindScrollingChild.getVisibility() != 0) {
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.184b] */
    public SheetBaseBehaviorV2(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = true;
        this.e = new C184Z(this);
        this.f = new Object() { // from class: X.184b
        };
    }
}
