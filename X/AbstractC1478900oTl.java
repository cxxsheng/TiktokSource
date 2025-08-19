package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oTl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1478900oTl {
    public final String toString() {
        if (Intrinsics.areEqual(this, C1478960oTr.LIZ)) {
            return "Init";
        }
        if (this instanceof C1478940oTp) {
            return "BackendProcessing";
        }
        if (this instanceof C1478930oTo) {
            return "BackendSuccessful";
        }
        if (Intrinsics.areEqual(this, C1478950oTq.LIZ)) {
            return "BackendFailed";
        }
        if (this instanceof C1478910oTm) {
            return "Finished";
        }
        throw new NoWhenBranchMatchedException();
    }
}
