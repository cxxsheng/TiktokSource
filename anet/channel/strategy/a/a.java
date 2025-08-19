package anet.channel.strategy.a;

import android.text.TextUtils;

/* loaded from: classes3.dex */
public class a {
    public static boolean a(String str) {
        int i;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char[] charArray = str.toCharArray();
        if (charArray.length < 2) {
            return false;
        }
        if (charArray[0] == ':') {
            if (charArray[1] != ':') {
                return false;
            }
            z = false;
            i3 = 0;
            i = 1;
            i2 = 1;
            z2 = true;
        } else {
            i = 0;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = true;
        }
        while (i < charArray.length) {
            char c = charArray[i];
            int iDigit = Character.digit(c, 16);
            if (iDigit != -1) {
                i3 = (i3 << 4) + iDigit;
                if (i3 > 65535) {
                    return false;
                }
                z2 = false;
            } else {
                if (c != ':' || (i2 = i2 + 1) > 7) {
                    return false;
                }
                if (z2) {
                    if (z) {
                        return false;
                    }
                    z = true;
                } else {
                    i3 = 0;
                    z2 = true;
                }
            }
            i++;
        }
        if (!z && i2 < 7) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean b(java.lang.String r6) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            r5 = 0
            if (r0 == 0) goto L8
            return r5
        L8:
            char[] r4 = r6.toCharArray()
            int r0 = r4.length
            if (r0 <= 0) goto L47
            int r1 = r4.length
            r0 = 255(0xff, float:3.57E-43)
            if (r1 > r0) goto L47
            r3 = 0
            r2 = 0
        L16:
            int r0 = r4.length
            if (r3 >= r0) goto L46
            char r1 = r4[r3]
            r0 = 65
            if (r1 < r0) goto L2c
            r0 = 90
            if (r1 <= r0) goto L42
            r0 = 97
            if (r1 < r0) goto L2c
            r0 = 122(0x7a, float:1.71E-43)
            if (r1 <= r0) goto L42
            return r5
        L2c:
            r0 = 42
            if (r1 == r0) goto L42
            r0 = 48
            if (r1 < r0) goto L39
            r0 = 57
            if (r1 <= r0) goto L43
            return r5
        L39:
            r0 = 46
            if (r1 == r0) goto L43
            r0 = 45
            if (r1 == r0) goto L43
            return r5
        L42:
            r2 = 1
        L43:
            int r3 = r3 + 1
            goto L16
        L46:
            return r2
        L47:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: anet.channel.strategy.a.a.b(java.lang.String):boolean");
    }
}
