package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0GiF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427160GiF {
    public static final String LIZ(C426880Ghn c426880Ghn) {
        Intrinsics.checkNotNullParameter(c426880Ghn, "<this>");
        StringBuilder sb = new StringBuilder(StringsKt__StringsKt.padEnd("enter", 10, ' '));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" | ");
        sb2.append(StringsKt__StringsKt.padEnd(c426880Ghn.LIZIZ.getTag(), 36, ' '));
        sb.append(StringBuilderCache.release(sb2));
        if (c426880Ghn.LIZJ != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(" | count=");
            sb3.append(StringsKt__StringsKt.padEnd(String.valueOf(c426880Ghn.LIZJ), 15, ' '));
            sb.append(StringBuilderCache.release(sb3));
        }
        String str = c426880Ghn.LIZLLL;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(" | extra=");
            sb4.append(c426880Ghn.LIZLLL);
            sb.append(StringBuilderCache.release(sb4));
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(" | ");
        sb5.append(c426880Ghn.LIZ);
        sb.append(StringBuilderCache.release(sb5));
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "run(...)");
        return string;
    }
}
