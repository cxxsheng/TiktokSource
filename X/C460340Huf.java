package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import javax.security.auth.x500.X500Principal;

/* renamed from: X.0Huf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460340Huf {
    public final String LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public char[] LJI;

    public final char LIZIZ() {
        int i;
        int i2 = this.LIZJ + 1;
        this.LIZJ = i2;
        if (i2 != this.LIZIZ) {
            char c = this.LJI[i2];
            if (c != ' ' && c != '%' && c != '\\' && c != '_' && c != '\"' && c != '#') {
                switch (c) {
                    default:
                        switch (c) {
                            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                            case '<':
                            case '=':
                            case BaseNotice.CREATOR /* 62 */:
                                break;
                            default:
                                int iLIZ = LIZ(i2);
                                this.LIZJ++;
                                if (iLIZ >= 128) {
                                    if (iLIZ >= 192 && iLIZ <= 247) {
                                        if (iLIZ <= 223) {
                                            iLIZ &= 31;
                                            i = 1;
                                        } else if (iLIZ <= 239) {
                                            iLIZ &= 15;
                                            i = 2;
                                        } else {
                                            iLIZ &= 7;
                                            i = 3;
                                        }
                                        int i3 = 0;
                                        do {
                                            int i4 = this.LIZJ + 1;
                                            this.LIZJ = i4;
                                            if (i4 != this.LIZIZ && this.LJI[i4] == '\\') {
                                                int i5 = i4 + 1;
                                                this.LIZJ = i5;
                                                int iLIZ2 = LIZ(i5);
                                                this.LIZJ++;
                                                if ((iLIZ2 & 192) == 128) {
                                                    iLIZ = (iLIZ << 6) + (iLIZ2 & 63);
                                                    i3++;
                                                } else {
                                                    return '?';
                                                }
                                            } else {
                                                return '?';
                                            }
                                        } while (i3 < i);
                                    } else {
                                        return '?';
                                    }
                                }
                                return (char) iLIZ;
                        }
                    case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                    case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                    case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                        return c;
                }
            }
            return c;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected end of DN: ");
        sb.append(this.LIZ);
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public final String LIZJ() {
        int i;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        int i6;
        char c2;
        char c3;
        while (true) {
            i = this.LIZJ;
            i2 = this.LIZIZ;
            if (i >= i2 || this.LJI[i] != ' ') {
                break;
            }
            this.LIZJ = i + 1;
        }
        if (i == i2) {
            return null;
        }
        this.LIZLLL = i;
        this.LIZJ = i + 1;
        while (true) {
            i3 = this.LIZJ;
            i4 = this.LIZIZ;
            if (i3 >= i4 || (c3 = this.LJI[i3]) == '=' || c3 == ' ') {
                break;
            }
            this.LIZJ = i3 + 1;
        }
        if (i3 < i4) {
            this.LJ = i3;
            if (this.LJI[i3] == ' ') {
                while (true) {
                    i5 = this.LIZJ;
                    i6 = this.LIZIZ;
                    if (i5 >= i6 || (c2 = this.LJI[i5]) == '=' || c2 != ' ') {
                        break;
                    }
                    this.LIZJ = i5 + 1;
                }
                if (this.LJI[i5] != '=' || i5 == i6) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unexpected end of DN: ");
                    sb.append(this.LIZ);
                    throw new IllegalStateException(StringBuilderCache.release(sb));
                }
            }
            this.LIZJ++;
            while (true) {
                int i7 = this.LIZJ;
                if (i7 >= this.LIZIZ || this.LJI[i7] != ' ') {
                    break;
                }
                this.LIZJ = i7 + 1;
            }
            int i8 = this.LJ;
            int i9 = this.LIZLLL;
            if (i8 - i9 > 4) {
                char[] cArr = this.LJI;
                if (cArr[i9 + 3] == '.' && (((c = cArr[i9]) == 'O' || c == 'o') && ((cArr[i9 + 1] == 'I' || cArr[i9 + 1] == 'i') && (cArr[i9 + 2] == 'D' || cArr[i9 + 2] == 'd')))) {
                    this.LIZLLL = i9 + 4;
                }
            }
            char[] cArr2 = this.LJI;
            int i10 = this.LIZLLL;
            return new String(cArr2, i10, i8 - i10);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unexpected end of DN: ");
        sb2.append(this.LIZ);
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }

    public C460340Huf(X500Principal x500Principal) {
        String name = x500Principal.getName("RFC2253");
        this.LIZ = name;
        this.LIZIZ = name.length();
    }

    public final int LIZ(int i) {
        int i2;
        int i3;
        int i4 = i + 1;
        if (i4 < this.LIZIZ) {
            char[] cArr = this.LJI;
            char c = cArr[i];
            if (c >= '0') {
                if (c <= '9') {
                    i2 = c - '0';
                } else if (c >= 'a') {
                    if (c <= 'f') {
                        i2 = c - 'W';
                    }
                } else if (c >= 'A' && c <= 'F') {
                    i2 = c - '7';
                }
                char c2 = cArr[i4];
                if (c2 >= '0') {
                    if (c2 <= '9') {
                        i3 = c2 - '0';
                    } else if (c2 >= 'a') {
                        if (c2 <= 'f') {
                            i3 = c2 - 'W';
                        }
                    } else if (c2 >= 'A' && c2 <= 'F') {
                        i3 = c2 - '7';
                    }
                    return (i2 << 4) + i3;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Malformed DN: ");
                sb.append(this.LIZ);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Malformed DN: ");
            sb2.append(this.LIZ);
            throw new IllegalStateException(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Malformed DN: ");
        sb3.append(this.LIZ);
        throw new IllegalStateException(StringBuilderCache.release(sb3));
    }
}
