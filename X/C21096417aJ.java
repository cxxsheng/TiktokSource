package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17aJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21096417aJ {
    public static final String LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String message = th.getMessage();
        if (message != null && message.length() > 0) {
            return message;
        }
        return th.toString();
    }
}
