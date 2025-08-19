package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gyf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437340Gyf {
    public static final SimpleDateFormat LIZ = new SimpleDateFormat("yyyy.MM.dd", Locale.getDefault());

    public static String LIZ(Long l) {
        String str;
        if (l != null) {
            l.longValue();
            SimpleDateFormat simpleDateFormat = LIZ;
            synchronized (simpleDateFormat) {
                str = simpleDateFormat.format(new Date(l.longValue()));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            }
            return str;
        }
        return "";
    }
}
