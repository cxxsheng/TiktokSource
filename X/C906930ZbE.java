package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906930ZbE {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("HH:mm:ss:SSS");

    public static String LIZ() {
        String str = LIZ.format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
