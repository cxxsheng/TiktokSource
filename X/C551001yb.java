package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01yb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C551001yb {
    public static String LIZ(double d) {
        double d2 = 10;
        double dFloor = Math.floor(d * d2);
        int i = (int) (dFloor % d2);
        StringBuilder sb = new StringBuilder();
        sb.append((long) (dFloor / d2));
        if (i != 0) {
            sb.append('.');
            sb.append(Math.abs(i));
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
