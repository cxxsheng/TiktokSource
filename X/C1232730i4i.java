package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232730i4i {
    public static C1232760i4l LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1232760i4l) ViewModelProviders.of(activity).get(C1232760i4l.class);
    }
}
