package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cfx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323820Cfx {
    public static LifecycleOwner LIZ(View view) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(view, "view");
        Object tag = view.getTag(R.id.hah);
        if (tag instanceof LifecycleOwner) {
            lifecycleOwner = (LifecycleOwner) tag;
            if (lifecycleOwner != null) {
                return lifecycleOwner;
            }
        } else {
            lifecycleOwner = null;
        }
        Object parent = view.getParent();
        while (parent instanceof View) {
            View view2 = (View) parent;
            Object tag2 = view2.getTag(R.id.hah);
            if (tag2 instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) tag2;
            } else {
                lifecycleOwner = null;
            }
            parent = view2.getParent();
            if (lifecycleOwner != null) {
                break;
            }
        }
        return lifecycleOwner;
    }

    public static void LIZIZ(View view, LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTag(R.id.hah, lifecycleOwner);
    }
}
