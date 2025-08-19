package X;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04Xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1156804Xr {
    public static final HashMap<String, Integer> LIZ = new HashMap<>();
    public static final HashMap<String, Integer> LIZIZ = new HashMap<>();

    public static String LIZ(String str) {
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        boolean z = false;
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                if (!z) {
                    sb.append('*');
                    z = true;
                }
            } else {
                sb.append(cCharAt);
                z = false;
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
