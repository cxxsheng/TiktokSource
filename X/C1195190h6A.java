package X;

import android.R;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.visualsearch.experiment.VisualSearchScrollPanelHeightExp;

/* renamed from: X.0h6A, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1195190h6A {
    public static int LIZ(float f) {
        if (f == 0.6f) {
            return 4;
        }
        if (f == 0.2f) {
            return 5;
        }
        return f == 0.9f ? 3 : 4;
    }

    public static int LIZIZ(FragmentActivity fragmentActivity) {
        int windowContentHeight;
        Integer numValueOf;
        if (VisualSearchScrollPanelHeightExp.LIZ() && fragmentActivity != null) {
            View viewFindViewById = fragmentActivity.findViewById(R.id.content);
            if (viewFindViewById != null && (numValueOf = Integer.valueOf(viewFindViewById.getHeight())) != null && numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
            if (fragmentActivity != null && (windowContentHeight = ScreenUtils.getWindowContentHeight(fragmentActivity)) > 0) {
                return windowContentHeight;
            }
        }
        return C14HI.LJ(fragmentActivity) - ScreenUtils.getStatusBarHeight();
    }
}
