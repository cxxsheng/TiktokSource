package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OQZ, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQZ {
    public static String LIZ(C0OP6 c0op6) {
        Intrinsics.checkNotNullParameter(c0op6, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(c0op6.getProductId());
        sb.append('_');
        if (!c0op6.isOnTopExplaining()) {
            sb.append('0');
        } else {
            sb.append('1');
        }
        sb.append('_');
        if (c0op6.isRelatedInfo()) {
            sb.append('1');
        } else {
            sb.append('0');
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
