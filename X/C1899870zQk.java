package X;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899870zQk {
    @JvmStatic
    public static Lifecycle.State LIZ(Lifecycle.State state1, Lifecycle.State state) {
        Intrinsics.checkNotNullParameter(state1, "state1");
        if (state != null && state.compareTo(state1) < 0) {
            return state;
        }
        return state1;
    }
}
