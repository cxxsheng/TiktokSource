package X;

/* renamed from: X.1HnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372591HnS {
    public static boolean[] LIZIZ = new boolean[256];
    public static boolean[] LIZ = new boolean[256];

    public static boolean LIZ(char c) {
        return c > 31 ? c == 127 : (c == '\t' || c == '\n' || c == '\r') ? false : true;
    }

    public static boolean LIZIZ(char c) {
        if ((c <= 255 && LIZIZ[c]) || LIZJ(c)) {
            return true;
        }
        if (c < 768) {
            return false;
        }
        if (c > 879) {
            return c >= 8255 && c <= 8256;
        }
        return true;
    }

    public static boolean LIZJ(char c) {
        if (c <= 255) {
            return LIZ[c];
        }
        if (c <= 767) {
            return true;
        }
        if (c < 880) {
            return false;
        }
        if (c <= 893) {
            return true;
        }
        if (c < 895) {
            return false;
        }
        if (c <= 8191) {
            return true;
        }
        if (c < 8204) {
            return false;
        }
        if (c <= 8205) {
            return true;
        }
        if (c < 8304) {
            return false;
        }
        if (c <= 8591) {
            return true;
        }
        if (c < 11264) {
            return false;
        }
        if (c <= 12271) {
            return true;
        }
        if (c < 12289) {
            return false;
        }
        if (c <= 55295) {
            return true;
        }
        if (c < 63744) {
            return false;
        }
        if (c <= 64975) {
            return true;
        }
        if (c < 65008) {
            return false;
        }
        if (c > 65533) {
            return c >= 0 && c <= 65535;
        }
        return true;
    }

    public static boolean LIZLLL(String str) {
        if (str.length() > 0 && (!LIZJ(str.charAt(0)) || str.charAt(0) == ':')) {
            return false;
        }
        for (int i = 1; i < str.length(); i++) {
            if (!LIZIZ(str.charAt(i)) || str.charAt(i) == ':') {
                return false;
            }
        }
        return true;
    }

    public static String LJ(String str) {
        if ("x-default".equals(str)) {
            return str;
        }
        StringBuffer stringBuffer = new StringBuffer();
        int i = 1;
        for (int i2 = 0; i2 < str.length(); i2++) {
            char cCharAt = str.charAt(i2);
            if (cCharAt != ' ') {
                if (cCharAt == '-' || cCharAt == '_') {
                    stringBuffer.append('-');
                    i++;
                } else {
                    stringBuffer.append(i != 2 ? Character.toLowerCase(str.charAt(i2)) : Character.toUpperCase(str.charAt(i2)));
                }
            }
        }
        return stringBuffer.toString();
    }

    public static String[] LJFF(String str) {
        int iIndexOf = str.indexOf(61);
        String strSubstring = str.substring(str.charAt(1) == '?' ? 2 : 1, iIndexOf);
        int i = iIndexOf + 1;
        char cCharAt = str.charAt(i);
        int i2 = i + 1;
        int length = str.length() - 2;
        StringBuffer stringBuffer = new StringBuffer(length - iIndexOf);
        while (i2 < length) {
            stringBuffer.append(str.charAt(i2));
            i2++;
            if (str.charAt(i2) == cCharAt) {
                i2++;
            }
        }
        return new String[]{strSubstring, stringBuffer.toString()};
    }

    static {
        boolean z;
        char c = 0;
        while (true) {
            boolean[] zArr = LIZIZ;
            if (c < zArr.length) {
                boolean[] zArr2 = LIZ;
                boolean z2 = true;
                if (c == ':' || ('A' <= c && (c <= 'Z' || c == '_' || ('a' <= c && (c <= 'z' || (192 <= c && (c <= 214 || (216 <= c && (c <= 246 || (248 <= c && c <= 255)))))))))) {
                    z = true;
                } else {
                    z = false;
                }
                zArr2[c] = z;
                if (!z && c != '-' && c != '.' && ('0' > c || (c > '9' && c != 183))) {
                    z2 = false;
                }
                zArr[c] = z2;
                c = (char) (c + 1);
            } else {
                return;
            }
        }
    }
}
