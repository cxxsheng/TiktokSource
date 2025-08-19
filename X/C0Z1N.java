package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z1N, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z1N {
    public static C0Z1O LIZ(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (C0Z1O) new ViewModelProvider(context).get(C0Z1O.class);
    }
}
