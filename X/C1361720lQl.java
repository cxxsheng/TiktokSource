package X;

import android.view.View;
import com.bytedance.locallife.dito.core.DitoFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lQl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361720lQl {
    public static final void LIZ(DitoFragment ditoFragment) {
        Intrinsics.checkNotNullParameter(ditoFragment, "<this>");
        View view = ditoFragment.getView();
        if (view != null) {
            view.setAlpha(1.0f);
        }
        View view2 = ditoFragment.getView();
        if (view2 != null) {
            view2.setVisibility(0);
        }
    }
}
