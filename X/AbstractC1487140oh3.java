package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oh3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1487140oh3<T> {
    public abstract T LJIIIZ();

    public final int hashCode() {
        return LJIIIZ().hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof AbstractC1487140oh3) && Intrinsics.areEqual(LJIIIZ(), ((AbstractC1487140oh3) obj).LJIIIZ())) {
            return true;
        }
        return false;
    }
}
