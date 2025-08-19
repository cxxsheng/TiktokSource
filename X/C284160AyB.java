package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284160AyB {
    public static final String LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            return th.getMessage();
        }
        return th.toString();
    }
}
