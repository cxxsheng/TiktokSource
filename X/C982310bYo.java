package X;

import com.ss.android.ugc.aweme.bizmodule.c2feed.NearbyDualAbManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0bYo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982310bYo implements InterfaceC972570bJ6 {
    public final int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public final List<Function0<Unit>> LIZLLL;

    @Override // X.InterfaceC972570bJ6
    public final void LIZ() {
    }

    @Override // X.InterfaceC972570bJ6
    public final boolean LIZIZ() {
        if (!this.LIZJ && this.LIZIZ < this.LIZ) {
            return false;
        }
        return true;
    }

    public C982310bYo() {
        Integer numValueOf;
        NearbyDualAbManager nearbyDualAbManagerLIZ = NearbyDualAbManager.LJIIL.LIZ(NearbyPageType.TAB_NEARBY, true);
        if (nearbyDualAbManagerLIZ != null) {
            numValueOf = Integer.valueOf(((Number) nearbyDualAbManagerLIZ.LJ.getValue()).intValue());
        } else {
            numValueOf = null;
        }
        int iLIZIZ = C547560LSt.LIZIZ(0, numValueOf);
        this.LIZ = iLIZIZ > 0 ? iLIZIZ : 0;
        this.LIZLLL = new ArrayList();
    }

    public final void LIZJ() {
        if (this.LIZJ) {
            return;
        }
        int i = this.LIZIZ + 1;
        this.LIZIZ = i;
        if (i >= this.LIZ) {
            this.LIZJ = true;
            Iterator<Function0<Unit>> it = this.LIZLLL.iterator();
            while (it.hasNext()) {
                it.next().invoke();
            }
        }
    }
}
