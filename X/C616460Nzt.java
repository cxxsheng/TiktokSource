package X;

import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Nzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616460Nzt {
    public static View LIZ(View view, String str) {
        View viewLIZ;
        if (!(view instanceof ViewGroup)) {
            if (!Intrinsics.areEqual(view.getTag(R.id.haz), str)) {
                return null;
            }
            return view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt != null && Intrinsics.areEqual(childAt.getTag(R.id.haz), str)) {
                return childAt;
            }
        }
        if (Intrinsics.areEqual(view.getTag(R.id.haz), str)) {
            return view;
        }
        int childCount2 = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = viewGroup.getChildAt(i2);
            if (childAt2 != null && (childAt2 instanceof ViewGroup) && (viewLIZ = LIZ(childAt2, str)) != null) {
                return viewLIZ;
            }
        }
        return null;
    }
}
