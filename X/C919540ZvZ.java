package X;

import com.bytedance.android.livesdkapi.model.BackendGeneratedData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZvZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919540ZvZ extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;

    public final void LIZIZ() {
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        C921380ZyX c921380ZyX = new C921380ZyX(abstractC904960ZVj.LJIIL, abstractC904960ZVj.LJFF);
        c921380ZyX.a = new InterfaceC919580Zvd() { // from class: X.0Zvb
            @Override // X.InterfaceC919580Zvd
            public final void LIZ(BackendGeneratedData result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.LIZ.b.LJIIJ(result);
            }
        };
        abstractC904960ZVj.LJIJI = c921380ZyX;
        AbstractC919550Zva abstractC919550Zva = this.b.LJIJI;
        if (abstractC919550Zva != null) {
            abstractC919550Zva.LIZLLL();
        }
    }

    public C919540ZvZ(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
    }

    @Override // X.AbstractC919760Zvv
    public final void LIZ(Map<String, ? extends Object> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        AbstractC919550Zva abstractC919550Zva = this.b.LJIJI;
        if (abstractC919550Zva != null) {
            abstractC919550Zva.LJ();
        }
        AbstractC904960ZVj abstractC904960ZVj = this.b;
        abstractC904960ZVj.LJIJI = null;
        AbstractC919550Zva abstractC919550Zva2 = abstractC904960ZVj.LJIJJ;
        if (abstractC919550Zva2 != null && abstractC919550Zva2.LIZIZ() == this.b.LJIIL) {
            AbstractC919550Zva abstractC919550Zva3 = this.b.LJIJJ;
            if (abstractC919550Zva3 != null) {
                BackendGeneratedData backendGeneratedDataLIZ = abstractC919550Zva3.LIZ();
                this.b.LJIJI = abstractC919550Zva3;
                if (!abstractC919550Zva3.LIZJ() && backendGeneratedDataLIZ != null) {
                    this.b.LJIIJ(backendGeneratedDataLIZ);
                    return;
                } else if (abstractC919550Zva3.LIZJ()) {
                    abstractC919550Zva3.a = new InterfaceC919580Zvd() { // from class: X.0Zvc
                        @Override // X.InterfaceC919580Zvd
                        public final void LIZ(BackendGeneratedData result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            this.LIZ.b.LJIIJ(result);
                        }
                    };
                    return;
                } else {
                    LIZIZ();
                    return;
                }
            }
            return;
        }
        LIZIZ();
    }
}
