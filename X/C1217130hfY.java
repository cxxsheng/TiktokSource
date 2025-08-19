package X;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217130hfY {
    public static FragmentActivity LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (context != null) {
            if (context instanceof FragmentActivity) {
                return (FragmentActivity) context;
            }
            if (context instanceof ContextWrapper) {
                context = ((ContextWrapper) context).getBaseContext();
            } else {
                throw new IllegalStateException("The Context is not an FragmentActivity");
            }
        }
        throw new IllegalStateException("The Context is not an FragmentActivity");
    }
}
