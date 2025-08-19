package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0VZU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VZU {
    public static final boolean LIZ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        return !z;
    }

    public static final String LIZIZ(Object obj) {
        if (obj != null && !Intrinsics.areEqual(obj, "")) {
            int i = 0;
            if (obj instanceof byte[]) {
                byte[] bArr = (byte[]) obj;
                char[] cArr = C811580Vlp.LIZ;
                char[] cArr2 = new char[bArr.length * 2];
                int length = bArr.length;
                int i2 = 0;
                while (i < length) {
                    int i3 = bArr[i] & 255;
                    int i4 = i2 + 1;
                    char[] cArr3 = C811580Vlp.LIZ;
                    cArr2[i2] = cArr3[i3 >> 4];
                    i2 = i4 + 1;
                    cArr2[i4] = cArr3[i3 & 15];
                    i++;
                }
                return LIZIZ(new String(cArr2));
            }
            String string = obj.toString();
            int length2 = string.length();
            if (length2 <= 4) {
                return StringsKt__StringsJVMKt.repeat("*", length2);
            }
            int iMin = Math.min(4, length2 / 3);
            int iMax = Math.max(length2 - 4, (length2 * 2) / 3);
            StringBuilder sb = new StringBuilder(length2);
            int length3 = string.length();
            while (i < length3) {
                if (i < iMin) {
                    sb.append(string.charAt(i));
                } else if (i < iMax) {
                    sb.append('*');
                } else {
                    sb.append(string.charAt(i));
                }
                i++;
            }
            String string2 = sb.toString();
            Intrinsics.checkExpressionValueIsNotNull(string2, "sb.toString()");
            return string2;
        }
        return String.valueOf(obj);
    }
}
