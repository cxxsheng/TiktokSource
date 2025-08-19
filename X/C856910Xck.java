package X;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xck, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856910Xck extends ThreadLocal<SimpleDateFormat> {
    public final String LIZ = "yyyy-MM-dd HH-mm-ss-SSS";

    @Override // java.lang.ThreadLocal
    public final SimpleDateFormat initialValue() {
        return new SimpleDateFormat(this.LIZ, Locale.getDefault());
    }

    public final String LIZ(long j) {
        SimpleDateFormat simpleDateFormat = get();
        if (simpleDateFormat == null) {
            Intrinsics.throwNpe();
        }
        String str = simpleDateFormat.format(new Date(j));
        Intrinsics.checkExpressionValueIsNotNull(str, "fetch().format(Date(time))");
        return str;
    }
}
