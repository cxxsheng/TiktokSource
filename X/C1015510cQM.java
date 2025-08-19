package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cQM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1015510cQM {
    public static final Object LIZ(AbstractC1015550cQQ abstractC1015550cQQ) {
        Intrinsics.checkNotNullParameter(abstractC1015550cQQ, "<this>");
        if (abstractC1015550cQQ instanceof C1015520cQN) {
            return Integer.valueOf(((C1015520cQN) abstractC1015550cQQ).LIZIZ);
        }
        if (abstractC1015550cQQ instanceof C1015540cQP) {
            return ((C1015540cQP) abstractC1015550cQQ).LIZIZ;
        }
        throw new NoWhenBranchMatchedException();
    }
}
