package X;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Checkable;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.Spinner;
import android.widget.TextView;

/* renamed from: X.0LwW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C563410LwW {
    public static boolean LIZIZ(View view) {
        if (view == null) {
            return false;
        }
        Object parentForAccessibility = view.getParentForAccessibility();
        if (!(parentForAccessibility instanceof View)) {
            return false;
        }
        View view2 = (View) parentForAccessibility;
        if (LIZLLL(view2)) {
            return true;
        }
        return LIZIZ(view2);
    }

    public static boolean LIZ(ViewGroup viewGroup) {
        boolean zIsImportantForAccessibility;
        if (viewGroup == null) {
            return false;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt == null) {
                zIsImportantForAccessibility = false;
            } else {
                zIsImportantForAccessibility = childAt.isImportantForAccessibility();
            }
            if (zIsImportantForAccessibility) {
                return true;
            }
            if ((childAt instanceof ViewGroup) && LIZ((ViewGroup) childAt)) {
                return true;
            }
        }
        return false;
    }

    public static boolean LIZJ(View view) {
        if (!TextUtils.isEmpty(view.getContentDescription())) {
            return true;
        }
        if (!(view instanceof TextView)) {
            return false;
        }
        TextView textView = (TextView) view;
        if (!TextUtils.isEmpty(textView.getText()) || !TextUtils.isEmpty(textView.getHint())) {
            return true;
        }
        return false;
    }

    public static boolean LJ(View view) {
        if (LIZJ(view) || (view instanceof Checkable)) {
            return true;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt != null && childAt.getVisibility() == 0 && !LIZLLL(childAt) && childAt.isImportantForAccessibility() && LJ(childAt)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean LIZLLL(View view) {
        if (view == null || view.getVisibility() != 0 || !view.isImportantForAccessibility()) {
            return false;
        }
        if (view.isClickable() || view.isLongClickable() || view.isFocusable()) {
            return true;
        }
        Object parentForAccessibility = view.getParentForAccessibility();
        if (parentForAccessibility == null || !(parentForAccessibility instanceof View)) {
            return false;
        }
        View view2 = (View) parentForAccessibility;
        if ((!view2.isScrollContainer() && ((!(view2 instanceof AdapterView) && !(view2 instanceof ScrollView) && !(view2 instanceof HorizontalScrollView)) || (view2 instanceof Spinner))) || !LJ(view)) {
            return false;
        }
        return true;
    }
}
