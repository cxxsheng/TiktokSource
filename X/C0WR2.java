package X;

import androidx.activity.ComponentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WR2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WR2 {
    public static C0WR8 LIZ(ComponentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C0WR8) new ViewModelProvider(activity).get(C0WR8.class);
    }
}
