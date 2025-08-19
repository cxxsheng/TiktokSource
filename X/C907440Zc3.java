package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0Zc3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C907440Zc3 {
    public static final long LIZ(C906450ZaS c906450ZaS) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(c906450ZaS, "<this>");
        String str = c906450ZaS.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            return longOrNull.longValue();
        }
        return 0L;
    }
}
