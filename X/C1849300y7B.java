package X;

import java.util.List;

/* renamed from: X.0y7B, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849300y7B {
    public static char LIZ(char c) {
        if ('a' <= c) {
            if (c <= 'z') {
                return Character.toString(c).toUpperCase().charAt(0);
            }
            if (c == 9312) {
                return '1';
            }
            if (c == 9313) {
                return '2';
            }
            if (c == 9314) {
                return '3';
            }
            if (c == 9315) {
                return '4';
            }
            if (c == 65292) {
                return ',';
            }
            return c;
        }
        return c;
    }

    public static int LIZJ(CharSequence charSequence, int i, List<String> list) {
        int length = charSequence.length();
        int size = list.size();
        int size2 = list.size();
        int[] iArr = new int[size2];
        int i2 = 0;
        iArr[0] = -1;
        int i3 = 0;
        int i4 = -1;
        while (i3 < size2 - 1) {
            if (i4 != -1 && !list.get(i3).equals(list.get(i4))) {
                i4 = iArr[i4];
            } else {
                i4++;
                i3++;
                iArr[i3] = i4;
            }
        }
        while (i < length && i2 < size) {
            if (i2 != -1 && !C194978119x.LJ(String.valueOf(charSequence.charAt(i))).toLowerCase().startsWith(list.get(i2))) {
                i2 = iArr[i2];
            } else {
                i++;
                i2++;
            }
        }
        if (i2 != size) {
            return -1;
        }
        return i - i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0034, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0034, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0034, code lost:
    
        continue;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002e A[LOOP:1: B:5:0x000b->B:15:0x002e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x002d A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZIZ(java.lang.CharSequence r6, java.lang.CharSequence r7, int r8, boolean r9) {
        /*
            int r5 = r6.length()
            int r4 = r7.length()
        L8:
            if (r8 >= r5) goto L37
            r3 = 0
        Lb:
            if (r3 >= r4) goto L34
            int r0 = r8 + r3
            if (r0 >= r5) goto L34
            char r1 = r6.charAt(r0)
            char r0 = r7.charAt(r3)
            r2 = 1
            if (r9 == 0) goto L31
            char r1 = LIZ(r1)
            char r0 = LIZ(r0)
            if (r1 != r0) goto L34
        L26:
            int r0 = r7.length()
            int r0 = r0 - r2
            if (r3 != r0) goto L2e
            return r8
        L2e:
            int r3 = r3 + 1
            goto Lb
        L31:
            if (r1 != r0) goto L34
            goto L26
        L34:
            int r8 = r8 + 1
            goto L8
        L37:
            r0 = -1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849300y7B.LIZIZ(java.lang.CharSequence, java.lang.CharSequence, int, boolean):int");
    }
}
