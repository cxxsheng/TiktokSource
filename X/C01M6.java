package X;

import O.O;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01M6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01M6 {
    public C01M6() {
        throw null;
    }

    public final int hashCode() {
        return 0;
    }

    public final String toString() {
        new StringBuilder();
        String strC = O.C(C01M6.class.getSimpleName(), "(0x", Integer.toHexString(0), ")");
        Intrinsics.checkNotNullExpressionValue(strC, "sb.toString()");
        return strC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof C01M6) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }
}
