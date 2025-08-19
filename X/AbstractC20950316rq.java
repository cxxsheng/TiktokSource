package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16rq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC20950316rq {
    public final String toString() {
        if (Intrinsics.areEqual(this, C20950716ru.LIZ)) {
            return "None";
        }
        if (this instanceof C20950816rv) {
            return "Inviting";
        }
        if (this instanceof C20950416rr) {
            return "BeInvited";
        }
        throw new NoWhenBranchMatchedException();
    }
}
