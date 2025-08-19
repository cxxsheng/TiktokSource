package X;

import java.text.DateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317810kHw {
    public static final String LIZ(Date date, DateFormat formatter) {
        Intrinsics.checkNotNullParameter(date, "<this>");
        Intrinsics.checkNotNullParameter(formatter, "formatter");
        String str = formatter.format(date);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
