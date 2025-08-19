package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M3V, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M3V {
    @JvmStatic
    public static C0LNS LIZ(Activity activity) {
        if (activity instanceof FragmentActivity) {
            return (C0LNS) ViewModelProviders.of((FragmentActivity) activity).get(C0LNS.class);
        }
        return null;
    }

    @JvmStatic
    public static boolean LIZIZ(Activity activity) {
        C0LNS c0lnsLIZ = LIZ(activity);
        if (c0lnsLIZ != null) {
            Intrinsics.checkNotNull(activity);
            Intrinsics.checkNotNullParameter(activity, "activity");
            C566400M3f c566400M3f = c0lnsLIZ.a;
            if (c566400M3f == null) {
                if (C912980Zkz.LIZ(activity) != null) {
                    return true;
                }
                return false;
            }
            return c566400M3f.LIZ();
        }
        return false;
    }
}
