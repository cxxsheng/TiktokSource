package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.lighten.loader.SmartImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VJS {
    public static final int LIZ(Guideline guideline) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(guideline, "<this>");
        ViewGroup.LayoutParams layoutParams2 = guideline.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            return layoutParams.guideBegin;
        }
        return 0;
    }

    public static final int LIZIZ(Guideline guideline) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(guideline, "<this>");
        ViewGroup.LayoutParams layoutParams2 = guideline.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            return layoutParams.guideEnd;
        }
        return 0;
    }

    public static final float LIZJ(Guideline guideline) {
        ConstraintLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(guideline, "<this>");
        ViewGroup.LayoutParams layoutParams2 = guideline.getLayoutParams();
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams2) != null) {
            return layoutParams.guidePercent;
        }
        return 0.0f;
    }

    public static final boolean LIZLLL(DmtEditText dmtEditText) {
        InputMethodManager inputMethodManager;
        Intrinsics.checkNotNullParameter(dmtEditText, "<this>");
        Context context = dmtEditText.getContext();
        if (context == null || (inputMethodManager = (InputMethodManager) context.getSystemService("input_method")) == null || !inputMethodManager.isActive(dmtEditText)) {
            return false;
        }
        return true;
    }

    public static final boolean LJ(SmartImageView smartImageView, AppCompatTextView appCompatTextView) {
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        if (smartImageView.getVisibility() != 0 || appCompatTextView == null || appCompatTextView.getVisibility() != 0) {
            return false;
        }
        Rect rect = new Rect();
        smartImageView.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        appCompatTextView.getGlobalVisibleRect(rect2);
        return rect.intersect(rect2);
    }
}
