package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;

/* renamed from: X.1Hox, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2373521Hox extends AbstractC2373411Hom {
    public final C2373071HoE LJ;

    @Override // X.AbstractC2373351Hog
    public final String LIZ() {
        C2373071HoE c2373071HoE = this.LJ;
        if (c2373071HoE == null) {
            return "????";
        }
        return c2373071HoE.LJFF();
    }

    public final int LJIILIIL() {
        return this.LJ.LJ() - LJ();
    }

    public final boolean LJIILJJIL() {
        if (this.LIZ >= 0 && this.LJ.LIZ >= 0) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIIZ(C2373421Hon c2373421Hon) {
        return new C2373521Hox(c2373421Hon, this.LIZJ, this.LIZLLL, this.LJ);
    }

    @Override // X.AbstractC2373351Hog
    public final AbstractC2373351Hog LJIIJJI(C2373401Hol c2373401Hol) {
        return new C2373521Hox(this.LIZIZ, this.LIZJ, c2373401Hol, this.LJ);
    }

    public final C2373521Hox LJIILL(C2373071HoE c2373071HoE) {
        C2373421Hon c2373421Hon;
        C2373421Hon c2373421Hon2 = this.LIZIZ;
        switch (c2373421Hon2.LIZ) {
            case 50:
                c2373421Hon = C2374431HqQ.LJJJIL;
                break;
            case 51:
                c2373421Hon = C2374431HqQ.LJJJI;
                break;
            case 52:
                c2373421Hon = C2374431HqQ.LJJJJI;
                break;
            case 53:
                c2373421Hon = C2374431HqQ.LJJJJ;
                break;
            case 54:
                c2373421Hon = C2374431HqQ.LJJJJJ;
                break;
            case 55:
                c2373421Hon = C2374431HqQ.LJJJJIZL;
                break;
            case 56:
                c2373421Hon = C2374431HqQ.LJJJJL;
                break;
            case 57:
                c2373421Hon = C2374431HqQ.LJJJJJL;
                break;
            case 58:
                c2373421Hon = C2374431HqQ.LJJJJLL;
                break;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                c2373421Hon = C2374431HqQ.LJJJJLI;
                break;
            case 60:
                c2373421Hon = C2374431HqQ.LJJJJZI;
                break;
            case 61:
                c2373421Hon = C2374431HqQ.LJJJJZ;
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bogus opcode: ");
                sb.append(c2373421Hon2);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
        return new C2373521Hox(c2373421Hon, this.LIZJ, this.LIZLLL, c2373071HoE);
    }

    public C2373521Hox(C2373421Hon c2373421Hon, C2373121HoJ c2373121HoJ, C2373401Hol c2373401Hol, C2373071HoE c2373071HoE) {
        super(c2373421Hon, c2373121HoJ, c2373401Hol);
        if (c2373071HoE != null) {
            this.LJ = c2373071HoE;
            return;
        }
        throw new NullPointerException("target == null");
    }
}
