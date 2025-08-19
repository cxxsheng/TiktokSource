package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H2U, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H2U {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ() {
        String str = new SimpleDateFormat("yyyyMMdd：HHmmss").format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }
}
