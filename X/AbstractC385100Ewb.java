package X;

import androidx.compose.material.ripple.Ripple$rememberUpdatedInstance$1;
import androidx.compose.material.ripple.RippleThemeKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ewb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public abstract class AbstractC385100Ewb implements InterfaceC385180Ewj {
    public final boolean LIZ;
    public final float LIZIZ;
    public final C0EV9<C0FBA> LIZJ;

    public AbstractC385100Ewb() {
        throw null;
    }

    public abstract AbstractC370900EZh LIZIZ(C0EYV c0eyv, boolean z, float f, AnonymousClass0974 anonymousClass0974, AnonymousClass0974 anonymousClass09742, C0F5S c0f5s);

    public final int hashCode() {
        int i;
        if (this.LIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return (((i * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC385100Ewb)) {
            return false;
        }
        AbstractC385100Ewb abstractC385100Ewb = (AbstractC385100Ewb) obj;
        if (this.LIZ == abstractC385100Ewb.LIZ && C386750EzG.LIZIZ(this.LIZIZ, abstractC385100Ewb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, abstractC385100Ewb.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC385180Ewj
    public final InterfaceC386920EzX LIZ(C0EYV c0eyv, C0F5S c0f5s) {
        long jLIZ;
        c0f5s.LJIILJJIL(988743187);
        InterfaceC385140Ewf interfaceC385140Ewf = (InterfaceC385140Ewf) c0f5s.LJIILLIIL(RippleThemeKt.LIZ);
        c0f5s.LJIILJJIL(-1524341038);
        if (this.LIZJ.getValue().LIZ != C0FBA.LJII) {
            jLIZ = this.LIZJ.getValue().LIZ;
        } else {
            jLIZ = interfaceC385140Ewf.LIZ(c0f5s);
        }
        c0f5s.LJJIJIIJI();
        AbstractC370900EZh abstractC370900EZhLIZIZ = LIZIZ(c0eyv, this.LIZ, this.LIZIZ, C388910F6o.LJIIJJI(new C0FBA(jLIZ), c0f5s), C388910F6o.LJIIJJI(interfaceC385140Ewf.LIZIZ(c0f5s), c0f5s), c0f5s);
        C385290Ewu.LIZJ(abstractC370900EZhLIZIZ, c0eyv, new Ripple$rememberUpdatedInstance$1(c0eyv, abstractC370900EZhLIZIZ, null), c0f5s);
        c0f5s.LJJIJIIJI();
        return abstractC370900EZhLIZIZ;
    }

    public AbstractC385100Ewb(boolean z, float f, AnonymousClass0974 anonymousClass0974) {
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = anonymousClass0974;
    }
}
