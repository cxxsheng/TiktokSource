package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.17oa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21184917oa {
    public static final String LIZ(Object obj) {
        int iHashCode;
        if (obj != null) {
            iHashCode = obj.hashCode();
        } else {
            iHashCode = 0;
        }
        CharsKt.checkRadix(16);
        String string = Integer.toString(iHashCode, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
