package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oFz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1470360oFz {
    public final String toString() {
        if (Intrinsics.areEqual(this, C1470410oG4.LIZ)) {
            return "Start";
        }
        if (this instanceof C1470380oG1) {
            return "BackendSuccess";
        }
        if (Intrinsics.areEqual(this, C1470400oG3.LIZ)) {
            return "BackendFail";
        }
        if (this instanceof C1470390oG2) {
            return "ReceiveToolbarData";
        }
        throw new NoWhenBranchMatchedException();
    }
}
