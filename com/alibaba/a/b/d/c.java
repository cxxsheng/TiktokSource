package com.alibaba.a.b.d;

import java.io.UnsupportedEncodingException;

/* loaded from: classes41.dex */
public class c {
    public static final /* synthetic */ boolean a = true;

    public static abstract class a {
        public byte[] a;
        public int b;
    }

    public static class b extends a {
        public static final int[] c = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, -1, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public static final int[] d = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, -1, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -2, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1};
        public int e;
        public int f;
        public final int[] g;

        public b(int i, byte[] bArr) {
            this.a = bArr;
            this.g = (i & 8) == 0 ? c : d;
            this.e = 0;
            this.f = 0;
        }

        public boolean a(byte[] bArr, int i, int i2, boolean z) {
            int i3 = i;
            int i4 = this.e;
            if (i4 == 6) {
                return false;
            }
            int i5 = i2 + i3;
            int i6 = this.f;
            byte[] bArr2 = this.a;
            int[] iArr = this.g;
            int i7 = 0;
            while (i3 < i5) {
                if (i4 == 0) {
                    while (true) {
                        int i8 = i3 + 4;
                        if (i8 > i5 || (i6 = (iArr[bArr[i3] & 255] << 18) | (iArr[bArr[i3 + 1] & 255] << 12) | (iArr[bArr[i3 + 2] & 255] << 6) | iArr[bArr[i3 + 3] & 255]) < 0) {
                            break;
                        }
                        bArr2[i7 + 2] = (byte) i6;
                        bArr2[i7 + 1] = (byte) (i6 >> 8);
                        bArr2[i7] = (byte) (i6 >> 16);
                        i7 += 3;
                        i3 = i8;
                    }
                    if (i3 >= i5) {
                        break;
                    }
                }
                int i9 = i3 + 1;
                int i10 = iArr[bArr[i3] & 255];
                if (i4 != 0) {
                    if (i4 == 1) {
                        if (i10 < 0) {
                            if (i10 != -1) {
                                this.e = 6;
                                return false;
                            }
                        }
                        i10 |= i6 << 6;
                    } else if (i4 == 2) {
                        if (i10 < 0) {
                            if (i10 == -2) {
                                bArr2[i7] = (byte) (i6 >> 4);
                                i7++;
                                i4 = 4;
                            } else if (i10 != -1) {
                                this.e = 6;
                                return false;
                            }
                        }
                        i10 |= i6 << 6;
                    } else if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 == 5 && i10 != -1) {
                                this.e = 6;
                                return false;
                            }
                        } else if (i10 == -2) {
                            i4 = 5;
                        } else if (i10 != -1) {
                            this.e = 6;
                            return false;
                        }
                    } else if (i10 >= 0) {
                        int i11 = i10 | (i6 << 6);
                        bArr2[i7 + 2] = (byte) i11;
                        bArr2[i7 + 1] = (byte) (i11 >> 8);
                        bArr2[i7] = (byte) (i11 >> 16);
                        i7 += 3;
                        i6 = i11;
                        i4 = 0;
                    } else if (i10 == -2) {
                        bArr2[i7 + 1] = (byte) (i6 >> 2);
                        bArr2[i7] = (byte) (i6 >> 10);
                        i7 += 2;
                        i4 = 5;
                    } else if (i10 != -1) {
                        this.e = 6;
                        return false;
                    }
                    i4++;
                    i6 = i10;
                } else if (i10 >= 0) {
                    i4++;
                    i6 = i10;
                } else if (i10 != -1) {
                    this.e = 6;
                    return false;
                }
                i3 = i9;
            }
            if (!z) {
                this.e = i4;
                this.f = i6;
            } else {
                if (i4 == 1) {
                    this.e = 6;
                    return false;
                }
                if (i4 == 2) {
                    bArr2[i7] = (byte) (i6 >> 4);
                    i7++;
                } else if (i4 == 3) {
                    int i12 = i7 + 1;
                    bArr2[i7] = (byte) (i6 >> 10);
                    i7 = i12 + 1;
                    bArr2[i12] = (byte) (i6 >> 2);
                } else if (i4 == 4) {
                    this.e = 6;
                    return false;
                }
                this.e = i4;
            }
            this.b = i7;
            return true;
        }
    }

    /* renamed from: com.alibaba.a.b.d.c$c, reason: collision with other inner class name */
    public static class C0014c extends a {
        public static final /* synthetic */ boolean g = true;
        public static final byte[] h = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        public static final byte[] i = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        public int c;
        public final boolean d;
        public final boolean e;
        public final boolean f;
        public final byte[] j;
        public int k;
        public final byte[] l;

        public C0014c(int i2, byte[] bArr) {
            this.a = bArr;
            this.d = (i2 & 1) == 0;
            boolean z = (i2 & 2) == 0;
            this.e = z;
            this.f = (i2 & 4) != 0;
            this.l = (i2 & 8) == 0 ? h : i;
            this.j = new byte[2];
            this.c = 0;
            this.k = z ? 19 : -1;
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:19:0x006e  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00e6  */
        /* JADX WARN: Removed duplicated region for block: B:93:0x00e9 A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public boolean a(byte[] r19, int r20, int r21, boolean r22) {
            /*
                Method dump skipped, instructions count: 508
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.a.b.d.c.C0014c.a(byte[], int, int, boolean):boolean");
        }
    }

    public static byte[] a(byte[] bArr, int i) {
        return a(bArr, 0, bArr.length, i);
    }

    public static byte[] a(byte[] bArr, int i, int i2, int i3) {
        b bVar = new b(i3, new byte[(i2 * 3) / 4]);
        if (!bVar.a(bArr, i, i2, true)) {
            throw new IllegalArgumentException("bad base-64");
        }
        int i4 = bVar.b;
        byte[] bArr2 = bVar.a;
        if (i4 == bArr2.length) {
            return bArr2;
        }
        byte[] bArr3 = new byte[i4];
        System.arraycopy(bArr2, 0, bArr3, 0, i4);
        return bArr3;
    }

    public static String b(byte[] bArr, int i) {
        try {
            return new String(c(bArr, i), "US-ASCII");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    public static byte[] b(byte[] bArr, int i, int i2, int i3) {
        C0014c c0014c = new C0014c(i3, null);
        int i4 = (i2 / 3) * 4;
        if (!c0014c.d) {
            int i5 = i2 % 3;
            if (i5 == 1) {
                i4 += 2;
            } else if (i5 == 2) {
                i4 += 3;
            }
        } else if (i2 % 3 > 0) {
            i4 += 4;
        }
        if (c0014c.e && i2 > 0) {
            i4 += (((i2 - 1) / 57) + 1) * (c0014c.f ? 2 : 1);
        }
        c0014c.a = new byte[i4];
        c0014c.a(bArr, i, i2, true);
        if (a || c0014c.b == i4) {
            return c0014c.a;
        }
        throw new AssertionError();
    }

    public static byte[] c(byte[] bArr, int i) {
        return b(bArr, 0, bArr.length, i);
    }
}
