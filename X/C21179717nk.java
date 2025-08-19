package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17nk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21179717nk {
    public static final C21174217mr LIZIZ(C17O8 c17o8) {
        Intrinsics.checkNotNullParameter(c17o8, "<this>");
        if (c17o8 instanceof C21174217mr) {
            return (C21174217mr) c17o8;
        }
        return null;
    }

    public static final Long LIZ(C21174217mr c21174217mr) {
        Intrinsics.checkNotNullParameter(c21174217mr, "<this>");
        Long lValueOf = Long.valueOf(c21174217mr.LIZ.getCashBalance());
        if (lValueOf.longValue() < 0) {
            return null;
        }
        return lValueOf;
    }

    public static final Long LIZJ(C21174217mr c21174217mr) {
        Intrinsics.checkNotNullParameter(c21174217mr, "<this>");
        Long lValueOf = Long.valueOf(c21174217mr.LIZ.getGoldBalance());
        if (lValueOf.longValue() < 0) {
            return null;
        }
        return lValueOf;
    }
}
