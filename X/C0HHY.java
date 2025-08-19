package X;

import java.text.SimpleDateFormat;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HHY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HHY {
    public static String LIZ(long j) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(Long.valueOf(j * 1000));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
