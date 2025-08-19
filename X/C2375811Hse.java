package X;

import com.adobe.xmp.XMPException;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* renamed from: X.1Hse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375811Hse implements C1A32 {
    public final C2375881Hsl a;

    public C2375811Hse() {
        this.a = new C2375881Hsl(null, null, null);
    }

    public C2375811Hse(C2375881Hsl c2375881Hsl) {
        this.a = c2375881Hsl;
    }

    public final Object LIZJ(int i, String str) throws XMPException {
        C2375831Hsg.LIZJ("http://ns.google.com/photos/1.0/camera/");
        C2375831Hsg.LIZIZ(str);
        C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ("http://ns.google.com/photos/1.0/camera/", str), false, null);
        if (c2375881HslLIZLLL == null) {
            return null;
        }
        if (i == 0 || !c2375881HslLIZLLL.LJIIIZ().LJIIJ()) {
            return LIZIZ(i, c2375881HslLIZLLL);
        }
        throw new XMPException("Property must be simple when a value type is requested", 102);
    }

    @Override // X.C1A32
    public final Long LJIILJJIL(String str) {
        return (Long) LIZJ(3, str);
    }

    @Override // X.C1A32
    public final void LJIJ(Object obj, String str, String str2) throws XMPException {
        LJJIII(str, str2, obj, null);
    }

    @Override // X.C1A32
    public final void LJIJI(int i, String str, String str2) {
        try {
            C2375831Hsg.LIZJ(str);
            C2375831Hsg.LIZ(str2);
            LJJJI(str, C2375821Hsf.LIZ(i, str2));
        } catch (XMPException unused) {
        }
    }

    @Override // X.C1A32
    public final int LJJIFFI(String str, String str2) throws XMPException {
        C2375831Hsg.LIZJ(str);
        C2375831Hsg.LIZ(str2);
        C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ(str, str2), false, null);
        if (c2375881HslLIZLLL == null) {
            return 0;
        }
        if (c2375881HslLIZLLL.LJIIIZ().LJIIIIZZ()) {
            return c2375881HslLIZLLL.LJIIIIZZ();
        }
        throw new XMPException("The named property is not an array", 102);
    }

    @Override // X.C1A32
    public final void LJJIII(String str, String str2, Object obj, C2375991Hsw c2375991Hsw) throws XMPException {
        C2375831Hsg.LIZJ(str);
        C2375831Hsg.LIZIZ(str2);
        C2375991Hsw c2375991HswLJIIIIZZ = C2375921Hsp.LJIIIIZZ(c2375991Hsw, obj);
        C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ(str, str2), true, c2375991HswLJIIIIZZ);
        if (c2375881HslLIZLLL == null) {
            throw new XMPException("Specified property does not exist", 102);
        }
        LJII(c2375881HslLIZLLL, obj, c2375991HswLJIIIIZZ);
    }

    @Override // X.C1A32
    public final void LJJIJ(int i, C2375991Hsw c2375991Hsw) throws XMPException {
        C2375831Hsg.LIZJ("http://ns.google.com/photos/1.0/container/");
        C2375831Hsg.LIZ("Container:Directory");
        C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ("http://ns.google.com/photos/1.0/container/", "Container:Directory"), false, null);
        if (c2375881HslLIZLLL == null) {
            throw new XMPException("Specified array does not exist", 102);
        }
        LIZ(c2375881HslLIZLLL, i, c2375991Hsw, false);
    }

    @Override // X.C1A32
    public final void LJJIJLIJ(int i, String str) throws XMPException {
        LJJIII("http://ns.google.com/photos/1.0/camera/", str, new Integer(i), null);
    }

    @Override // X.C1A32
    public final void LJJJI(String str, String str2) {
        try {
            C2375831Hsg.LIZJ(str);
            C2375831Hsg.LIZIZ(str2);
            C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ(str, str2), false, null);
            if (c2375881HslLIZLLL != null) {
                C2375921Hsp.LIZIZ(c2375881HslLIZLLL);
            }
        } catch (XMPException unused) {
        }
    }

    @Override // X.C1A32
    public final boolean LJJJLIIL(String str, String str2) {
        try {
            C2375831Hsg.LIZJ(str);
            C2375831Hsg.LIZIZ(str2);
            return C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ(str, str2), false, null) != null;
        } catch (XMPException unused) {
            return false;
        }
    }

    @Override // X.C1A32
    public final void LJJL(long j) throws XMPException {
        LJJIII("http://ns.google.com/photos/1.0/camera/", "MicroVideoPresentationTimestampUs", new Long(j), null);
    }

    @Override // X.C1A32
    public final Integer LJJLIIIJJIZ(String str) {
        return (Integer) LIZJ(2, str);
    }

    public final Object clone() {
        return new C2375811Hse((C2375881Hsl) this.a.clone());
    }

    @Override // X.C1A32
    public final C2375841Hsh iterator() {
        return new C2375841Hsh(this);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public final void LJFF(java.lang.String r18) throws com.adobe.xmp.XMPException {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2375811Hse.LJFF(java.lang.String):void");
    }

    @Override // X.C1A32
    public final C1A35 LJJIJIIJI(String str, String str2) throws XMPException {
        C2375831Hsg.LIZJ(str);
        C2375831Hsg.LIZIZ(str2);
        C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, C2375941Hsr.LIZ(str, str2), false, null);
        if (c2375881HslLIZLLL == null) {
            return null;
        }
        return new C1A35(LIZIZ(0, c2375881HslLIZLLL), c2375881HslLIZLLL);
    }

    @Override // X.C1A32
    public final C1A35 LJIIL(String str, String str2) throws XMPException {
        C2375831Hsg.LIZJ("http://ns.google.com/photos/1.0/container/");
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(C2375821Hsf.LIZIZ("http://ns.google.com/photos/1.0/container/item/", str2));
            return LJJIJIIJI("http://ns.google.com/photos/1.0/container/", StringBuilderCache.release(sb));
        }
        throw new XMPException("Empty array name", 4);
    }

    public static Object LIZIZ(int i, C2375881Hsl c2375881Hsl) throws XMPException, NumberFormatException {
        boolean z;
        int i2;
        long j;
        String str = c2375881Hsl.b;
        switch (i) {
            case 1:
                if (str != null && str.length() != 0) {
                    String lowerCase = str.toLowerCase();
                    try {
                    } catch (NumberFormatException unused) {
                        if ("true".equals(lowerCase) || "t".equals(lowerCase) || "on".equals(lowerCase) || "yes".equals(lowerCase)) {
                        }
                    }
                    if (Integer.parseInt(lowerCase) != 0) {
                        z = true;
                        return new Boolean(z);
                    }
                    z = false;
                    return new Boolean(z);
                }
                throw new XMPException("Empty convert-string", 5);
            case 2:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            if (str.startsWith("0x")) {
                                i2 = Integer.parseInt(str.substring(2), 16);
                            } else {
                                i2 = Integer.parseInt(str);
                            }
                            return new Integer(i2);
                        }
                    } catch (NumberFormatException unused2) {
                        throw new XMPException("Invalid integer string", 5);
                    }
                }
                throw new XMPException("Empty convert-string", 5);
            case 3:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            if (str.startsWith("0x")) {
                                j = Long.parseLong(str.substring(2), 16);
                            } else {
                                j = Long.parseLong(str);
                            }
                            return new Long(j);
                        }
                    } catch (NumberFormatException unused3) {
                        throw new XMPException("Invalid long string", 5);
                    }
                }
                throw new XMPException("Empty convert-string", 5);
            case 4:
                if (str != null) {
                    try {
                        if (str.length() != 0) {
                            return new Double(Double.parseDouble(str));
                        }
                    } catch (NumberFormatException unused4) {
                        throw new XMPException("Invalid double string", 5);
                    }
                }
                throw new XMPException("Empty convert-string", 5);
            case 5:
                return C2372661HnZ.LIZ(str);
            case 6:
                return C2372661HnZ.LIZ(str).Q1();
            case 7:
                try {
                    return C2369331HiC.LIZ(str.getBytes());
                } catch (Throwable th) {
                    throw new XMPException("Invalid base64 string", 5, th);
                }
            default:
                if (str == null && !c2375881Hsl.LJIIIZ().LJIIJ()) {
                    return "";
                }
                return str;
        }
    }

    @Override // X.C1A32
    public final void LJJJZ(String str, String str2, String str3) throws XMPException {
        C2375831Hsg.LIZJ("http://ns.google.com/photos/1.0/container/");
        if (str != null && str.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(C2375821Hsf.LIZIZ("http://ns.google.com/photos/1.0/container/item/", str2));
            LJJIII("http://ns.google.com/photos/1.0/container/", StringBuilderCache.release(sb), str3, null);
            return;
        }
        throw new XMPException("Empty array name", 4);
    }

    @Override // X.C1A32
    public final void LJJIIJZLJL(String str, C2375991Hsw c2375991Hsw, C2375991Hsw c2375991Hsw2) throws XMPException {
        boolean z;
        C2375831Hsg.LIZJ("http://ns.google.com/photos/1.0/container/");
        C2375831Hsg.LIZ(str);
        if (c2375991Hsw == null) {
            c2375991Hsw = new C2375991Hsw();
        }
        if ((c2375991Hsw.LIZ & (-7681)) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C2375991Hsw c2375991HswLJIIIIZZ = C2375921Hsp.LJIIIIZZ(c2375991Hsw, null);
            C2375851Hsi c2375851HsiLIZ = C2375941Hsr.LIZ("http://ns.google.com/photos/1.0/container/", str);
            C2375881Hsl c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, c2375851HsiLIZ, false, null);
            if (c2375881HslLIZLLL != null) {
                if (!c2375881HslLIZLLL.LJIIIZ().LJIIIIZZ()) {
                    throw new XMPException("The named property is not an array", 102);
                }
            } else if (c2375991HswLJIIIIZZ.LJIIIIZZ()) {
                c2375881HslLIZLLL = C2375921Hsp.LIZLLL(this.a, c2375851HsiLIZ, true, c2375991HswLJIIIIZZ);
                if (c2375881HslLIZLLL == null) {
                    throw new XMPException("Failure creating array node", 102);
                }
            } else {
                throw new XMPException("Explicit arrayOptions required to create new array", 103);
            }
            LIZ(c2375881HslLIZLLL, -1, c2375991Hsw2, true);
            return;
        }
        throw new XMPException("Only array form flags allowed for arrayOptions", 103);
    }

    public static void LJII(C2375881Hsl c2375881Hsl, Object obj, C2375991Hsw c2375991Hsw) throws XMPException {
        String string;
        byte[] bArr;
        C2375991Hsw c2375991HswLJIIIZ = c2375881Hsl.LJIIIZ();
        int i = c2375991Hsw.LIZ | c2375991HswLJIIIZ.LIZ;
        c2375991HswLJIIIZ.LIZIZ(i);
        c2375991HswLJIIIZ.LIZ = i;
        String string2 = null;
        if (!c2375881Hsl.LJIIIZ().LJIIJ()) {
            if (obj == null) {
                string = null;
            } else if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    string = "True";
                } else {
                    string = "False";
                }
            } else if (obj instanceof Integer) {
                string = String.valueOf(((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                string = String.valueOf(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                string = String.valueOf(((Double) obj).doubleValue());
            } else if (obj instanceof InterfaceC2372641HnX) {
                string = C2372631HnW.LIZ((InterfaceC2372641HnX) obj);
            } else if (obj instanceof GregorianCalendar) {
                string = C2372631HnW.LIZ(new C2372651HnY((Calendar) obj));
            } else if (obj instanceof byte[]) {
                byte[] bArr2 = (byte[]) obj;
                byte[] bArr3 = new byte[((bArr2.length + 2) / 3) * 4];
                int i2 = 0;
                int i3 = 0;
                while (true) {
                    int i4 = i2 + 3;
                    int length = bArr2.length;
                    bArr = C2369331HiC.LIZ;
                    if (i4 > length) {
                        break;
                    }
                    int i5 = i2 + 1;
                    int i6 = i5 + 1;
                    int i7 = ((bArr2[i2] & 255) << 16) | ((bArr2[i5] & 255) << 8);
                    i2 = i6 + 1;
                    int i8 = i7 | ((bArr2[i6] & 255) << 0);
                    int i9 = i3 + 1;
                    bArr3[i3] = bArr[(i8 & 16515072) >> 18];
                    int i10 = i9 + 1;
                    bArr3[i9] = bArr[(i8 & 258048) >> 12];
                    int i11 = i10 + 1;
                    bArr3[i10] = bArr[(i8 & 4032) >> 6];
                    i3 = i11 + 1;
                    bArr3[i11] = bArr[i8 & 63];
                }
                if (bArr2.length - i2 == 2) {
                    int i12 = ((bArr2[i2 + 1] & 255) << 8) | ((bArr2[i2] & 255) << 16);
                    int i13 = i3 + 1;
                    bArr3[i3] = bArr[(i12 & 16515072) >> 18];
                    int i14 = i13 + 1;
                    bArr3[i13] = bArr[(i12 & 258048) >> 12];
                    bArr3[i14] = bArr[(i12 & 4032) >> 6];
                    bArr3[i14 + 1] = 61;
                } else if (bArr2.length - i2 == 1) {
                    int i15 = (bArr2[i2] & 255) << 16;
                    int i16 = i3 + 1;
                    bArr3[i3] = bArr[(i15 & 16515072) >> 18];
                    int i17 = (i15 & 258048) >> 12;
                    int i18 = i16 + 1;
                    bArr3[i16] = bArr[i17];
                    bArr3[i18] = 61;
                    bArr3[i18 + 1] = 61;
                }
                string = new String(bArr3);
            } else {
                string = obj.toString();
            }
            if (string != null) {
                StringBuffer stringBuffer = new StringBuffer(string);
                for (int i19 = 0; i19 < stringBuffer.length(); i19++) {
                    if (C2372591HnS.LIZ(stringBuffer.charAt(i19))) {
                        stringBuffer.setCharAt(i19, ' ');
                    }
                }
                string2 = stringBuffer.toString();
            }
            if (c2375881Hsl.LJIIIZ().LIZLLL(32) && "xml:lang".equals(c2375881Hsl.a)) {
                c2375881Hsl.b = C2372591HnS.LJ(string2);
                return;
            } else {
                c2375881Hsl.b = string2;
                return;
            }
        }
        if (obj != null && obj.toString().length() > 0) {
            throw new XMPException("Composite nodes can't have values", 102);
        }
        c2375881Hsl.d = null;
    }

    public static void LIZ(C2375881Hsl c2375881Hsl, int i, C2375991Hsw c2375991Hsw, boolean z) throws XMPException {
        C2375881Hsl c2375881Hsl2 = new C2375881Hsl("[]", null, null);
        C2375991Hsw c2375991HswLJIIIIZZ = C2375921Hsp.LJIIIIZZ(c2375991Hsw, null);
        int iLJIIIIZZ = c2375881Hsl.LJIIIIZZ();
        if (z) {
            iLJIIIIZZ++;
        }
        if (i == -1) {
            i = iLJIIIIZZ;
        }
        if (1 <= i && i <= iLJIIIIZZ) {
            if (!z) {
                c2375881Hsl.LJII().remove(i - 1);
                if (((ArrayList) c2375881Hsl.d).isEmpty()) {
                    c2375881Hsl.d = null;
                }
            }
            c2375881Hsl.LIZIZ(i, c2375881Hsl2);
            LJII(c2375881Hsl2, null, c2375991HswLJIIIIZZ);
            return;
        }
        throw new XMPException("Array index out of bounds", 104);
    }
}
