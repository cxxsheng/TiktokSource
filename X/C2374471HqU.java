package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.1HqU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2374471HqU {
    public final int LIZ;
    public final C2372761Hnj LIZIZ;
    public final InterfaceC2373251HoW LIZJ;
    public final InterfaceC2373251HoW LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final String LJI;

    public final int hashCode() {
        return (((((((this.LIZ * 31) + this.LJ) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode();
    }

    public final String toString() {
        String strRelease;
        StringBuilder sb = new StringBuilder(40);
        sb.append("Rop{");
        int i = this.LIZ;
        switch (i) {
            case 1:
                strRelease = "nop";
                break;
            case 2:
                strRelease = "move";
                break;
            case 3:
                strRelease = "move-param";
                break;
            case 4:
                strRelease = "move-exception";
                break;
            case 5:
                strRelease = "const";
                break;
            case 6:
                strRelease = "goto";
                break;
            case 7:
                strRelease = "if-eq";
                break;
            case 8:
                strRelease = "if-ne";
                break;
            case 9:
                strRelease = "if-lt";
                break;
            case 10:
                strRelease = "if-ge";
                break;
            case 11:
                strRelease = "if-le";
                break;
            case 12:
                strRelease = "if-gt";
                break;
            case 13:
                strRelease = "switch";
                break;
            case 14:
                strRelease = "add";
                break;
            case 15:
                strRelease = "sub";
                break;
            case 16:
                strRelease = "mul";
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                strRelease = "div";
                break;
            case 18:
                strRelease = "rem";
                break;
            case 19:
                strRelease = "neg";
                break;
            case 20:
                strRelease = "and";
                break;
            case 21:
                strRelease = "or";
                break;
            case MotionEventCompat.AXIS_GAS /* 22 */:
                strRelease = "xor";
                break;
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                strRelease = "shl";
                break;
            case 24:
                strRelease = "shr";
                break;
            case MotionEventCompat.AXIS_TILT /* 25 */:
                strRelease = "ushr";
                break;
            case 26:
                strRelease = "not";
                break;
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                strRelease = "cmpl";
                break;
            case 28:
                strRelease = "cmpg";
                break;
            case 29:
                strRelease = "conv";
                break;
            case 30:
                strRelease = "to-byte";
                break;
            case 31:
                strRelease = "to-char";
                break;
            case 32:
                strRelease = "to-short";
                break;
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                strRelease = "return";
                break;
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                strRelease = "array-length";
                break;
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                strRelease = "throw";
                break;
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                strRelease = "monitor-enter";
                break;
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                strRelease = "monitor-exit";
                break;
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                strRelease = "aget";
                break;
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                strRelease = "aput";
                break;
            case 40:
                strRelease = "new-instance";
                break;
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                strRelease = "new-array";
                break;
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                strRelease = "filled-new-array";
                break;
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                strRelease = "check-cast";
                break;
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                strRelease = "instance-of";
                break;
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                strRelease = "get-field";
                break;
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                strRelease = "get-static";
                break;
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                strRelease = "put-field";
                break;
            case 48:
                strRelease = "put-static";
                break;
            case 49:
                strRelease = "invoke-static";
                break;
            case 50:
                strRelease = "invoke-virtual";
                break;
            case 51:
                strRelease = "invoke-super";
                break;
            case 52:
                strRelease = "invoke-direct";
                break;
            case 53:
                strRelease = "invoke-interface";
                break;
            case 54:
            default:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("unknown-");
                sb2.append(C2374501HqX.LIZIZ(i));
                strRelease = StringBuilderCache.release(sb2);
                break;
            case 55:
                strRelease = "move-result";
                break;
            case 56:
                strRelease = "move-result-pseudo";
                break;
            case 57:
                strRelease = "fill-array-data";
                break;
            case 58:
                strRelease = "invoke-polymorphic";
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                strRelease = "invoke-custom";
                break;
        }
        sb.append(strRelease);
        if (this.LIZIZ != C2372761Hnj.o) {
            sb.append(" ");
            sb.append(this.LIZIZ);
        } else {
            sb.append(" .");
        }
        sb.append(" <-");
        int length = ((C2372961Ho3) this.LIZJ).b.length;
        int i2 = 0;
        if (length == 0) {
            sb.append(" .");
        } else {
            int i3 = 0;
            do {
                sb.append(' ');
                sb.append(this.LIZJ.getType(i3));
                i3++;
            } while (i3 < length);
        }
        if (this.LJFF) {
            sb.append(" call");
        }
        int length2 = ((C2372961Ho3) this.LIZLLL).b.length;
        if (length2 != 0) {
            sb.append(" throws");
            do {
                sb.append(' ');
                if (this.LIZLLL.getType(i2) == C2372761Hnj.x) {
                    sb.append("<any>");
                } else {
                    sb.append(this.LIZLLL.getType(i2));
                }
                i2++;
            } while (i2 < length2);
        } else {
            int i4 = this.LJ;
            if (i4 != 1) {
                if (i4 != 2) {
                    if (i4 != 3) {
                        if (i4 != 4) {
                            if (i4 != 5) {
                                sb.append(" ".concat(C2374501HqX.LIZIZ(i4)));
                            } else {
                                sb.append(" switches");
                            }
                        } else {
                            sb.append(" ifs");
                        }
                    } else {
                        sb.append(" gotos");
                    }
                } else {
                    sb.append(" returns");
                }
            } else {
                sb.append(" flows");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2374471HqU)) {
            return false;
        }
        C2374471HqU c2374471HqU = (C2374471HqU) obj;
        if (this.LIZ == c2374471HqU.LIZ && this.LJ == c2374471HqU.LJ && this.LIZIZ == c2374471HqU.LIZIZ && this.LIZJ.equals(c2374471HqU.LIZJ) && this.LIZLLL.equals(c2374471HqU.LIZLLL)) {
            return true;
        }
        return false;
    }

    public C2374471HqU(int i, C2374481HqV c2374481HqV, C2374481HqV c2374481HqV2) {
        this(i, C2372761Hnj.o, c2374481HqV, c2374481HqV2, 6, true, null);
    }

    public C2374471HqU(int i, C2372761Hnj c2372761Hnj, C2374481HqV c2374481HqV, String str) {
        this(i, c2372761Hnj, c2374481HqV, C2374481HqV.c, 1, false, str);
    }

    public C2374471HqU(int i, C2372761Hnj c2372761Hnj, C2374481HqV c2374481HqV, C2374481HqV c2374481HqV2, String str) {
        this(i, c2372761Hnj, c2374481HqV, c2374481HqV2, 6, false, str);
    }

    public C2374471HqU(int i, C2372761Hnj c2372761Hnj, C2374481HqV c2374481HqV, int i2, String str) {
        this(i, c2372761Hnj, c2374481HqV, C2374481HqV.c, i2, false, str);
    }

    public C2374471HqU(int i, C2372761Hnj c2372761Hnj, C2374481HqV c2374481HqV, C2374481HqV c2374481HqV2, int i2, boolean z, String str) {
        if (c2372761Hnj != null) {
            if (c2374481HqV != null) {
                if (c2374481HqV2 != null) {
                    if (i2 >= 1 && i2 <= 6) {
                        if (c2374481HqV2.b.length != 0 && i2 != 6) {
                            throw new IllegalArgumentException("exceptions / branchingness mismatch");
                        }
                        this.LIZ = i;
                        this.LIZIZ = c2372761Hnj;
                        this.LIZJ = c2374481HqV;
                        this.LIZLLL = c2374481HqV2;
                        this.LJ = i2;
                        this.LJFF = z;
                        this.LJI = str;
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("invalid branchingness: ");
                    sb.append(i2);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                throw new NullPointerException("exceptions == null");
            }
            throw new NullPointerException("sources == null");
        }
        throw new NullPointerException("result == null");
    }
}
