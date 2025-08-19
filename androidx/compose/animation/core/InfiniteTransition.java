package androidx.compose.animation.core;

import X.AnonymousClass0974;
import X.C0F5S;
import X.C0F5X;
import X.C1IOV;
import X.C385290Ewu;
import X.C385960Exz;
import X.C385980Ey1;
import X.C388910F6o;
import X.C392820FLp;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import kotlin.jvm.internal.ALambdaS198S0101000_8;

/* loaded from: classes54.dex */
public final class InfiniteTransition {
    public final C392820FLp<C385980Ey1<?, ?>> LIZ = new C392820FLp<>(new C385980Ey1[16]);
    public final ParcelableSnapshotMutableState LIZIZ;
    public long LIZJ;
    public final ParcelableSnapshotMutableState LIZLLL;

    public InfiniteTransition() {
        Boolean bool = Boolean.FALSE;
        C388910F6o.LJIILIIL();
        this.LIZIZ = C388910F6o.LJ(bool, C385960Exz.LIZ);
        this.LIZJ = Long.MIN_VALUE;
        Boolean bool2 = Boolean.TRUE;
        C388910F6o.LJIILIIL();
        this.LIZLLL = C388910F6o.LJ(bool2, C385960Exz.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZ(C0F5S c0f5s, int i) {
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-318043801);
        composerImplLJIJJLI.LJIILJJIL(-492369756);
        Object objLJII = composerImplLJIJJLI.LJII();
        C0F5S.LIZ.getClass();
        if (objLJII == C0F5X.LIZIZ) {
            C388910F6o.LJIILIIL();
            objLJII = C388910F6o.LJ(null, C385960Exz.LIZ);
            composerImplLJIJJLI.LJIILIIL(objLJII);
        }
        composerImplLJIJJLI.LJJJJ(false);
        AnonymousClass0974 anonymousClass0974 = (AnonymousClass0974) objLJII;
        if (((Boolean) this.LIZLLL.getValue()).booleanValue() || ((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            C385290Ewu.LIZLLL(this, new InfiniteTransition$run$1(anonymousClass0974, this, null), composerImplLJIJJLI);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS198S0101000_8(this, i, 0);
        }
    }
}
