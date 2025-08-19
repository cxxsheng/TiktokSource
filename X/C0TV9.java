package X;

import com.google.common.base.Throwables;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TV9, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TV9 {
    public static final String LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String stackTraceAsString = Throwables.getStackTraceAsString(th);
        Intrinsics.checkNotNullExpressionValue(stackTraceAsString, "getStackTraceAsString(...)");
        return stackTraceAsString;
    }
}
