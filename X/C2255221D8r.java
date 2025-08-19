package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255221D8r {
    public static final boolean LIZ(C2255211D8q c2255211D8q) {
        Lifecycle lifecycle;
        Lifecycle.State currentState;
        Intrinsics.checkNotNullParameter(c2255211D8q, "<this>");
        LifecycleOwner lifecycleOwner = c2255211D8q.LIZLLL;
        boolean z = false;
        if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && !currentState.isAtLeast(Lifecycle.State.STARTED)) {
            z = true;
        }
        return !z;
    }
}
