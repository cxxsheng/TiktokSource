package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt__CharKt;

/* renamed from: X.0U1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769870U1u {
    public static final int LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int i = 0;
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (CharsKt__CharKt.isSurrogate(str.charAt(i2))) {
                i++;
            }
        }
        int i3 = i / 2;
        int i4 = 0;
        for (int i5 = 0; i5 < str.length(); i5++) {
            if (!CharsKt__CharKt.isSurrogate(str.charAt(i5))) {
                i4++;
            }
        }
        return i3 + i4;
    }
}
