package com.alipay.sdk.m.l0;

/* loaded from: classes41.dex */
public class e {

    public static class b {
        public int[] a;
        public int b;
        public int c;

        public b() {
            this.a = new int[256];
        }
    }

    public static byte[] a(byte[] bArr) {
        b bVarA;
        if (bArr != null && (bVarA = a("QrMgt8GGYI6T52ZY5AnhtxkLzb8egpFn3j5JELI8H6wtACbUnZ5cc3aYTsTRbmkAkRJeYbtx92LPBWm7nBO9UIl7y5i5MQNmUZNf5QENurR5tGyo7yJ2G0MBjWvy6iAtlAbacKP0SwOUeUWx5dsBdyhxa7Id1APtybSdDgicBDuNjI0mlZFUzZSS9dmN8lBD0WTVOMz0pRZbR3cysomRXOO1ghqjJdTcyDIxzpNAEszN8RMGjrzyU7Hjbmwi6YNK")) != null) {
            return a(bArr, bVarA);
        }
        return null;
    }

    public static b a(String str) {
        if (str == null) {
            return null;
        }
        b bVar = new b();
        int i = 0;
        int i2 = 0;
        do {
            bVar.a[i2] = i2;
            i2++;
        } while (i2 < 256);
        bVar.b = 0;
        bVar.c = 0;
        int length = 0;
        int i3 = 0;
        do {
            try {
                char cCharAt = str.charAt(length);
                int[] iArr = bVar.a;
                int i4 = iArr[i];
                i3 = ((cCharAt + i4) + i3) % 256;
                iArr[i] = iArr[i3];
                iArr[i3] = i4;
                length = (length + 1) % str.length();
                i++;
            } catch (Exception unused) {
                return null;
            }
        } while (i < 256);
        return bVar;
    }

    public static byte[] a(byte[] bArr, b bVar) {
        if (bArr != null && bVar != null) {
            int i = bVar.b;
            int i2 = bVar.c;
            for (int i3 = 0; i3 < bArr.length; i3++) {
                i = (i + 1) % 256;
                int[] iArr = bVar.a;
                int i4 = iArr[i];
                i2 = (i2 + i4) % 256;
                iArr[i] = iArr[i2];
                iArr[i2] = i4;
                int i5 = (iArr[i] + i4) % 256;
                bArr[i3] = (byte) (iArr[i5] ^ bArr[i3]);
            }
            bVar.b = i;
            bVar.c = i2;
            return bArr;
        }
        return null;
    }
}
