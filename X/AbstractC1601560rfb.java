package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0rfb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1601560rfb extends AbstractC1601570rfc {
    public final List<AbstractC1601570rfc> LIZLLL;
    public boolean LJ;
    public final Function0<Unit> LJFF;
    public final Function0<Unit> LJI;

    @Override // X.AbstractC1601570rfc
    public final void LJ() {
        this.LJ = true;
    }

    @Override // X.AbstractC1601570rfc
    public final boolean LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1601570rfc
    public final void LIZJ() {
        Function0<Unit> function0 = this.LJFF;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public AbstractC1601560rfb(long j, Function0 function0) {
        super(j);
        this.LJFF = function0;
        this.LJI = null;
        this.LIZLLL = new ArrayList();
    }
}
