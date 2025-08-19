package X;

import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404290FmS implements InterfaceC404220FmL, InterfaceC404310FmU {
    public final InterfaceC404220FmL LIZ;
    public final InterfaceC404310FmU LIZIZ;

    @Override // X.InterfaceC404310FmU
    public final Boolean LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // X.InterfaceC404320FmV
    public final String LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // X.InterfaceC404310FmU
    public final List<C1886420z53> LIZJ() {
        return this.LIZIZ.LIZJ();
    }

    @Override // X.InterfaceC404300FmT
    public final HashMap<String, Object> LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // X.InterfaceC404310FmU
    public final String LJ() {
        return this.LIZIZ.LJ();
    }

    @Override // X.InterfaceC404300FmT
    public final List<String> getCustomParams() {
        return this.LIZ.getCustomParams();
    }

    public C404290FmS(C404180FmH tmplModel, C404270FmQ mather) {
        Intrinsics.checkNotNullParameter(tmplModel, "tmplModel");
        Intrinsics.checkNotNullParameter(mather, "mather");
        this.LIZ = tmplModel;
        this.LIZIZ = mather;
    }
}
