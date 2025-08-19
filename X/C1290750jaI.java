package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.jsonopt.JsonToken;
import com.bytedance.android.jsonopt.MalformedJsonException;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.PrintStream;
import java.io.Reader;

/* renamed from: X.0jaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1290750jaI implements Closeable {

    /* renamed from: t, reason: collision with root package name */
    public static final char[] f3131t = ")]}'\n".toCharArray();
    public final Reader a;
    public boolean b;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public String j;

    /* renamed from: m, reason: collision with root package name */
    public int f3132m;
    public long n;
    public int o;
    public int[] p;
    public int q;
    public String[] r;
    public int[] s;
    public final char[] c = new char[1024];
    public boolean i = true;
    public int k = -1;
    public int l = -1;

    public final void LIZ() throws MalformedJsonException {
        if (this.b) {
            return;
        }
        LJIJJ("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        this.h = 0;
        this.p[0] = 8;
        this.q = 1;
        this.a.close();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1290750jaI.class.getSimpleName());
        sb.append(LJ());
        return StringBuilderCache.release(sb);
    }

    public final void LJIJ() {
        char c;
        do {
            if (this.d < this.e || LIZJ(1)) {
                char[] cArr = this.c;
                int i = this.d;
                int i2 = i + 1;
                this.d = i2;
                c = cArr[i];
                if (c == '\n') {
                    this.f++;
                    this.g = i2;
                    return;
                }
            } else {
                return;
            }
        } while (c != '\r');
    }

    public final String LJ() {
        int i = this.f + 1;
        int i2 = (this.d - this.g) + 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" at line ");
        sb.append(i);
        sb.append(" column ");
        sb.append(i2);
        sb.append(" path ");
        StringBuilder sb2 = new StringBuilder("$");
        int i3 = this.q;
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = this.p[i4];
            if (i5 != 1 && i5 != 2) {
                if (i5 == 3 || i5 == 4 || i5 == 5) {
                    sb2.append('.');
                    String str = this.r[i4];
                    if (str != null) {
                        sb2.append(str);
                    }
                }
            } else {
                sb2.append('[');
                sb2.append(this.s[i4]);
                sb2.append(']');
            }
        }
        sb.append(sb2.toString());
        return StringBuilderCache.release(sb);
    }

    public final JsonToken LJIILIIL() throws IOException {
        int iLIZIZ = this.h;
        if (iLIZIZ == 0) {
            iLIZIZ = LIZIZ();
        }
        switch (iLIZIZ) {
            case 1:
                return JsonToken.BEGIN_OBJECT;
            case 2:
                return JsonToken.END_OBJECT;
            case 3:
                return JsonToken.BEGIN_ARRAY;
            case 4:
                return JsonToken.END_ARRAY;
            case 5:
            case 6:
                return JsonToken.BOOLEAN;
            case 7:
                return JsonToken.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return JsonToken.STRING;
            case 12:
            case 13:
            case 14:
                return JsonToken.NAME;
            case 15:
            case 16:
                return JsonToken.NUMBER;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return JsonToken.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0058, code lost:
    
        LIZ();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:32:0x0044. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIL() throws com.bytedance.android.jsonopt.MalformedJsonException {
        /*
            r6 = this;
            r2 = 0
            r3 = 0
        L2:
            r4 = 0
        L3:
            int r5 = r6.d
            int r1 = r5 + r4
            int r0 = r6.e
            if (r1 >= r0) goto L4a
            char[] r0 = r6.c
            int r5 = r5 + r4
            char r1 = r0[r5]
            r0 = 9
            if (r1 == r0) goto L5b
            r0 = 10
            if (r1 == r0) goto L5b
            r0 = 12
            if (r1 == r0) goto L5b
            r0 = 13
            if (r1 == r0) goto L5b
            r0 = 32
            if (r1 == r0) goto L5b
            r0 = 35
            if (r1 == r0) goto L58
            r0 = 44
            if (r1 == r0) goto L5b
            r0 = 47
            if (r1 == r0) goto L58
            r0 = 61
            if (r1 == r0) goto L58
            r0 = 123(0x7b, float:1.72E-43)
            if (r1 == r0) goto L5b
            r0 = 125(0x7d, float:1.75E-43)
            if (r1 == r0) goto L5b
            r0 = 58
            if (r1 == r0) goto L5b
            r0 = 59
            if (r1 == r0) goto L58
            switch(r1) {
                case 91: goto L5b;
                case 92: goto L58;
                case 93: goto L5b;
                default: goto L47;
            }
        L47:
            int r4 = r4 + 1
            goto L3
        L4a:
            char[] r0 = r6.c
            int r0 = r0.length
            if (r4 >= r0) goto L68
            int r0 = r4 + 1
            boolean r0 = r6.LIZJ(r0)
            if (r0 == 0) goto L5b
            goto L3
        L58:
            r6.LIZ()
        L5b:
            r3 = r4
            if (r2 != 0) goto L88
            java.lang.String r2 = new java.lang.String
            char[] r1 = r6.c
            int r0 = r6.d
            r2.<init>(r1, r0, r3)
            goto L93
        L68:
            if (r2 != 0) goto L75
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r0 = 16
            int r0 = java.lang.Math.max(r4, r0)
            r2.<init>(r0)
        L75:
            char[] r1 = r6.c
            int r0 = r6.d
            r2.append(r1, r0, r4)
            int r0 = r6.d
            int r0 = r0 + r4
            r6.d = r0
            r0 = 1
            boolean r0 = r6.LIZJ(r0)
            if (r0 != 0) goto L2
        L88:
            char[] r1 = r6.c
            int r0 = r6.d
            r2.append(r1, r0, r3)
            java.lang.String r2 = r2.toString()
        L93:
            int r0 = r6.d
            int r0 = r0 + r3
            r6.d = r0
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1290750jaI.LJIIL():java.lang.String");
    }

    public final char LJIILL() throws MalformedJsonException {
        int i;
        int i2;
        if (this.d == this.e && !LIZJ(1)) {
            LJIJJ("Unterminated escape sequence");
            throw null;
        }
        char[] cArr = this.c;
        int i3 = this.d;
        int i4 = i3 + 1;
        this.d = i4;
        char c = cArr[i3];
        if (c != '\n') {
            if (c != '\"' && c != '\'' && c != '/' && c != '\\') {
                if (c != 'b') {
                    if (c != 'f') {
                        if (c == 'n') {
                            return '\n';
                        }
                        if (c != 'r') {
                            if (c != 't') {
                                if (c == 'u') {
                                    if (i4 + 4 > this.e && !LIZJ(4)) {
                                        LJIJJ("Unterminated escape sequence");
                                        throw null;
                                    }
                                    int i5 = this.d;
                                    int i6 = i5 + 4;
                                    char c2 = 0;
                                    while (i5 < i6) {
                                        char c3 = this.c[i5];
                                        char c4 = (char) (c2 << 4);
                                        if (c3 >= '0') {
                                            if (c3 <= '9') {
                                                i2 = c3 - '0';
                                            } else if (c3 >= 'a') {
                                                if (c3 <= 'f') {
                                                    i = c3 - 'a';
                                                    i2 = i + 10;
                                                }
                                            } else if (c3 >= 'A' && c3 <= 'F') {
                                                i = c3 - 'A';
                                                i2 = i + 10;
                                            }
                                            c2 = (char) (c4 + i2);
                                            i5++;
                                        }
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("\\u");
                                        sb.append(new String(this.c, this.d, 4));
                                        throw new NumberFormatException(StringBuilderCache.release(sb));
                                    }
                                    this.d += 4;
                                    return c2;
                                }
                                LJIJJ("Invalid escape sequence");
                                throw null;
                            }
                            return '\t';
                        }
                        return '\r';
                    }
                    return '\f';
                }
                return '\b';
            }
        } else {
            this.f++;
            this.g = i4;
        }
        return c;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00bd, code lost:
    
        LIZ();
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:62:0x00ad. Please report as an issue. */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJI() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 210
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1290750jaI.LJIJI():void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:157:0x0203, code lost:
    
        if (LIZLLL(r1) != false) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x0205, code lost:
    
        if (r3 != 2) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x0207, code lost:
    
        if (r16 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x020d, code lost:
    
        if (r8 != Long.MIN_VALUE) goto L163;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x020f, code lost:
    
        if (r15 == false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0213, code lost:
    
        if (r8 != 0) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0215, code lost:
    
        if (r15 != false) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0217, code lost:
    
        r8 = -r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x0218, code lost:
    
        r19.n = r8;
        r19.d += r6;
        r19.h = 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0223, code lost:
    
        return 15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0224, code lost:
    
        if (r15 == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0227, code lost:
    
        if (r3 == 2) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x022a, code lost:
    
        if (r3 == 4) goto L176;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x022d, code lost:
    
        if (r3 != 7) goto L178;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x022f, code lost:
    
        r19.o = r6;
        r19.h = 16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0235, code lost:
    
        return 16;
     */
    /* JADX WARN: Removed duplicated region for block: B:45:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 754
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1290750jaI.LIZIZ():int");
    }

    public final void LJIJJ(String str) throws MalformedJsonException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(LJ());
        throw new MalformedJsonException(StringBuilderCache.release(sb));
    }

    public C1290750jaI(Reader reader) {
        int[] iArr = new int[32];
        this.p = iArr;
        int i = this.q;
        this.q = i + 1;
        iArr[i] = 6;
        this.r = new String[32];
        this.s = new int[32];
        this.a = reader;
    }

    public final void LJIILJJIL(int i) {
        int i2 = this.q;
        int[] iArr = this.p;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[i2 * 2];
            int[] iArr3 = new int[i2 * 2];
            String[] strArr = new String[i2 * 2];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            System.arraycopy(this.s, 0, iArr3, 0, this.q);
            System.arraycopy(this.r, 0, strArr, 0, this.q);
            this.p = iArr2;
            this.s = iArr3;
            this.r = strArr;
        }
        int[] iArr4 = this.p;
        int i3 = this.q;
        this.q = i3 + 1;
        iArr4[i3] = i;
    }

    public final void LJIILLIIL(char c) throws MalformedJsonException {
        char[] cArr = this.c;
        do {
            int i = this.d;
            int i2 = this.e;
            while (i < i2) {
                int i3 = i + 1;
                char c2 = cArr[i];
                if (c2 == c) {
                    this.d = i3;
                    return;
                }
                if (c2 == '\\') {
                    this.d = i3;
                    LJIILL();
                    i = this.d;
                    i2 = this.e;
                } else {
                    if (c2 == '\n') {
                        this.f++;
                        this.g = i3;
                    }
                    i = i3;
                }
            }
            this.d = i;
        } while (LIZJ(1));
        LJIJJ("Unterminated string");
        throw null;
    }

    public final boolean LIZJ(int i) throws IOException {
        int i2;
        char[] cArr = this.c;
        int i3 = this.g;
        int i4 = this.d;
        this.g = i3 - i4;
        int i5 = this.e;
        if (i5 != i4) {
            int i6 = i5 - i4;
            this.e = i6;
            System.arraycopy(cArr, i4, cArr, 0, i6);
        } else {
            this.e = 0;
        }
        this.f3132m += this.d;
        this.d = 0;
        do {
            Reader reader = this.a;
            int i7 = this.e;
            int i8 = reader.read(cArr, i7, cArr.length - i7);
            if (i8 == -1) {
                return false;
            }
            i2 = this.e + i8;
            this.e = i2;
            if (this.f == 0 && this.g == 0 && i2 > 0 && cArr[0] == 65279) {
                this.d++;
                this.g = 1;
                i++;
            }
        } while (i2 < i);
        return true;
    }

    public final boolean LIZLLL(char c) throws MalformedJsonException {
        if (c != '\t' && c != '\n' && c != '\f' && c != '\r' && c != ' ') {
            if (c != '#') {
                if (c != ',') {
                    if (c != '/' && c != '=') {
                        if (c != '{' && c != '}' && c != ':') {
                            if (c != ';') {
                                switch (c) {
                                    case '[':
                                    case ']':
                                        return false;
                                    case '\\':
                                        break;
                                    default:
                                        return true;
                                }
                            }
                        } else {
                            return false;
                        }
                    }
                } else {
                    return false;
                }
            }
            LIZ();
            return false;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0056, code lost:
    
        r1 = new java.lang.StringBuilder(java.lang.Math.max((r4 - r3) * 2, 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0063, code lost:
    
        r1.append(r2, r3, r4 - r3);
        r10.d = r4;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJ(char r11) throws com.bytedance.android.jsonopt.MalformedJsonException {
        /*
            r10 = this;
            char[] r2 = r10.c
            r9 = 0
            r1 = r9
        L4:
            int r3 = r10.d
            int r8 = r10.e
        L8:
            r4 = r3
        L9:
            r7 = 1
            r6 = 16
            if (r4 >= r8) goto L54
            int r5 = r4 + 1
            char r4 = r2[r4]
            if (r4 != r11) goto L20
            r10.d = r5
            int r5 = r5 - r3
            int r5 = r5 - r7
            if (r1 != 0) goto L76
            java.lang.String r0 = new java.lang.String
            r0.<init>(r2, r3, r5)
            return r0
        L20:
            r0 = 92
            if (r4 != r0) goto L46
            r10.d = r5
            int r5 = r5 - r3
            int r5 = r5 - r7
            if (r1 != 0) goto L37
            int r0 = r5 + 1
            int r0 = r0 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = java.lang.Math.max(r0, r6)
            r1.<init>(r0)
        L37:
            r1.append(r2, r3, r5)
            char r0 = r10.LJIILL()
            r1.append(r0)
            int r3 = r10.d
            int r8 = r10.e
            goto L8
        L46:
            r0 = 10
            if (r4 != r0) goto L52
            int r0 = r10.f
            int r0 = r0 + 1
            r10.f = r0
            r10.g = r5
        L52:
            r4 = r5
            goto L9
        L54:
            if (r1 != 0) goto L63
            int r0 = r4 - r3
            int r0 = r0 * 2
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            int r0 = java.lang.Math.max(r0, r6)
            r1.<init>(r0)
        L63:
            int r0 = r4 - r3
            r1.append(r2, r3, r0)
            r10.d = r4
            boolean r0 = r10.LIZJ(r7)
            if (r0 != 0) goto L4
            java.lang.String r0 = "Unterminated string"
            r10.LJIJJ(r0)
            throw r9
        L76:
            r1.append(r2, r3, r5)
            java.lang.String r0 = r1.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1290750jaI.LJIIJ(char):java.lang.String");
    }

    public final int LJI(boolean z) throws IOException {
        char[] cArr = this.c;
        int i = this.d;
        int i2 = this.e;
        while (true) {
            if (i == i2) {
                this.d = i;
                if (!LIZJ(1)) {
                    if (!z) {
                        return -1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("End of input");
                    sb.append(LJ());
                    throw new EOFException(StringBuilderCache.release(sb));
                }
                i = this.d;
                i2 = this.e;
            }
            int i3 = i + 1;
            char c = cArr[i];
            if (c == '\n') {
                this.f++;
                this.g = i3;
            } else if (c != ' ' && c != '\r' && c != '\t') {
                if (c == '/') {
                    this.d = i3;
                    if (i3 == i2) {
                        this.d = i3 - 1;
                        boolean zLIZJ = LIZJ(2);
                        this.d++;
                        if (!zLIZJ) {
                            return c;
                        }
                    }
                    LIZ();
                    int i4 = this.d;
                    char c2 = cArr[i4];
                    if (c2 != '*') {
                        if (c2 != '/') {
                            return c;
                        }
                        this.d = i4 + 1;
                        LJIJ();
                        i = this.d;
                        i2 = this.e;
                    } else {
                        this.d = i4 + 1;
                        while (true) {
                            int i5 = 0;
                            if (this.d + 2 > this.e && !LIZJ(2)) {
                                LJIJJ("Unterminated comment");
                                throw null;
                            }
                            char[] cArr2 = this.c;
                            int i6 = this.d;
                            if (cArr2[i6] == '\n') {
                                this.f++;
                                this.g = i6 + 1;
                            } else {
                                while (this.c[this.d + i5] == "*/".charAt(i5)) {
                                    i5++;
                                    if (i5 >= 2) {
                                        i = this.d + 2;
                                        i2 = this.e;
                                        break;
                                    }
                                }
                            }
                            this.d++;
                        }
                    }
                } else if (c == '#') {
                    this.d = i3;
                    LIZ();
                    LJIJ();
                    i = this.d;
                    i2 = this.e;
                } else {
                    this.d = i3;
                    return c;
                }
            }
            i = i3;
        }
    }

    public final void LJFF(int i, String[] strArr) throws IOException {
        boolean z;
        String strLJIIJ;
        switch (C1290760jaJ.LIZ[LJIILIIL().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                LJIJI();
                return;
            case 6:
                int iLIZIZ = this.h;
                if (iLIZIZ == 0) {
                    iLIZIZ = LIZIZ();
                }
                boolean z2 = true;
                if (iLIZIZ == 1) {
                    LJIILJJIL(3);
                    this.h = 0;
                    while (true) {
                        int iLIZIZ2 = this.h;
                        if (iLIZIZ2 == 0) {
                            iLIZIZ2 = LIZIZ();
                        }
                        if (iLIZIZ2 != 2 && iLIZIZ2 != 4) {
                            z = true;
                        } else {
                            z = false;
                        }
                        String str = null;
                        if (z) {
                            int iLIZIZ3 = this.h;
                            if (iLIZIZ3 == 0) {
                                iLIZIZ3 = LIZIZ();
                            }
                            if (iLIZIZ3 == 14) {
                                strLJIIJ = LJIIL();
                            } else if (iLIZIZ3 == 12) {
                                strLJIIJ = LJIIJ('\'');
                            } else if (iLIZIZ3 == 13) {
                                strLJIIJ = LJIIJ('\"');
                            } else {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Expected a name but was ");
                                sb.append(LJIILIIL());
                                sb.append(LJ());
                                throw new IllegalStateException(StringBuilderCache.release(sb));
                            }
                            this.h = 0;
                            this.r[this.q - 1] = strLJIIJ;
                            if (!strLJIIJ.equals(strArr[i])) {
                                LJIJI();
                            } else {
                                if (i == strArr.length - 1) {
                                    int i2 = C1290760jaJ.LIZ[LJIILIIL().ordinal()];
                                    if (i2 != 1 && i2 != 2) {
                                        if (i2 != 3) {
                                            if (i2 != 4) {
                                                this.i = false;
                                                this.k = (this.d + this.f3132m) - 1;
                                                LJIJI();
                                                this.l = this.d + this.f3132m;
                                                return;
                                            }
                                            int iLIZIZ4 = this.h;
                                            if (iLIZIZ4 == 0) {
                                                iLIZIZ4 = LIZIZ();
                                            }
                                            if (iLIZIZ4 == 7) {
                                                this.h = 0;
                                                int[] iArr = this.s;
                                                int i3 = this.q - 1;
                                                iArr[i3] = iArr[i3] + 1;
                                                this.j = null;
                                                return;
                                            }
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("Expected null but was ");
                                            sb2.append(LJIILIIL());
                                            sb2.append(LJ());
                                            throw new IllegalStateException(StringBuilderCache.release(sb2));
                                        }
                                        int iLIZIZ5 = this.h;
                                        if (iLIZIZ5 == 0) {
                                            iLIZIZ5 = LIZIZ();
                                        }
                                        if (iLIZIZ5 == 5) {
                                            this.h = 0;
                                            int[] iArr2 = this.s;
                                            int i4 = this.q - 1;
                                            iArr2[i4] = iArr2[i4] + 1;
                                        } else if (iLIZIZ5 == 6) {
                                            this.h = 0;
                                            int[] iArr3 = this.s;
                                            int i5 = this.q - 1;
                                            iArr3[i5] = iArr3[i5] + 1;
                                            z2 = false;
                                        } else {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("Expected a boolean but was ");
                                            sb3.append(LJIILIIL());
                                            sb3.append(LJ());
                                            throw new IllegalStateException(StringBuilderCache.release(sb3));
                                        }
                                        this.j = Boolean.toString(z2);
                                        return;
                                    }
                                    int iLIZIZ6 = this.h;
                                    if (iLIZIZ6 == 0) {
                                        iLIZIZ6 = LIZIZ();
                                    }
                                    if (iLIZIZ6 == 10) {
                                        str = LJIIL();
                                    } else if (iLIZIZ6 == 8) {
                                        str = LJIIJ('\'');
                                    } else if (iLIZIZ6 == 9) {
                                        str = LJIIJ('\"');
                                    } else if (iLIZIZ6 != 11) {
                                        if (iLIZIZ6 == 15) {
                                            str = Long.toString(this.n);
                                        } else if (iLIZIZ6 == 16) {
                                            str = new String(this.c, this.d, this.o);
                                            this.d += this.o;
                                        } else {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("Expected a string but was ");
                                            sb4.append(LJIILIIL());
                                            sb4.append(LJ());
                                            throw new IllegalStateException(StringBuilderCache.release(sb4));
                                        }
                                    }
                                    this.h = 0;
                                    int[] iArr4 = this.s;
                                    int i6 = this.q - 1;
                                    iArr4[i6] = iArr4[i6] + 1;
                                    this.j = str;
                                    return;
                                }
                                LJFF(i + 1, strArr);
                                return;
                            }
                        } else {
                            PrintStream printStream = System.err;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("there is no key of ");
                            sb5.append(strArr[i]);
                            printStream.println(StringBuilderCache.release(sb5));
                            int iLIZIZ7 = this.h;
                            if (iLIZIZ7 == 0) {
                                iLIZIZ7 = LIZIZ();
                            }
                            if (iLIZIZ7 == 2) {
                                int i7 = this.q - 1;
                                this.q = i7;
                                this.r[i7] = null;
                                int[] iArr5 = this.s;
                                int i8 = i7 - 1;
                                iArr5[i8] = iArr5[i8] + 1;
                                this.h = 0;
                                return;
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("Expected END_OBJECT but was ");
                            sb6.append(LJIILIIL());
                            sb6.append(LJ());
                            throw new IllegalStateException(StringBuilderCache.release(sb6));
                        }
                    }
                } else {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Expected BEGIN_OBJECT but was ");
                    sb7.append(LJIILIIL());
                    sb7.append(LJ());
                    throw new IllegalStateException(StringBuilderCache.release(sb7));
                }
            default:
                throw new IllegalArgumentException();
        }
    }
}
