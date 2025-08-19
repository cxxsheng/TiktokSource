package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C718910S1u {
    public static C715950Rvy LIZ(FragmentActivity activity, View view) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (view != null) {
            return (C715950Rvy) C0R63.LIZ(view, activity, null).get(C715950Rvy.class);
        }
        return (C715950Rvy) ViewModelProviders.of(activity).get(C715950Rvy.class);
    }
}
