package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildForceFrameLayoutOpt;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchDrawChildOpt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BIq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290130BIq {
    @JvmStatic
    public static boolean LIZ(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (((Boolean) SearchDrawChildOpt.LIZ.getValue()).booleanValue() && (child instanceof ViewGroup)) {
            ViewGroup viewGroup = (ViewGroup) child;
            if (viewGroup.getChildCount() == 0 && viewGroup.getBackground() == null && viewGroup.getForeground() == null && !viewGroup.isFocused()) {
                if (((Boolean) SearchDrawChildForceFrameLayoutOpt.LIZ.getValue()).booleanValue() && child.getClass() != FrameLayout.class) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }
}
