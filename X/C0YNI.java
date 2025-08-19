package X;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YNI, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YNI {
    public static C1189180gwT LIZ(Context context) {
        FragmentActivity fragmentActivity;
        if (!(context instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) context) == null) {
            return null;
        }
        return LIZIZ(fragmentActivity);
    }

    public static C1189180gwT LIZIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1189180gwT) ViewModelProviders.of(activity).get(C1189180gwT.class);
    }
}
