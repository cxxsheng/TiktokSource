package X;

import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233140i5N {
    public static final String LIZ(Throwable th) {
        String strStackTraceToString;
        if (th != null && (strStackTraceToString = ExceptionsKt__ExceptionsKt.stackTraceToString(th)) != null) {
            if (strStackTraceToString.length() > 1024) {
                String strSubstring = strStackTraceToString.substring(0, 1024);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                return strSubstring;
            }
            return strStackTraceToString;
        }
        return "";
    }
}
