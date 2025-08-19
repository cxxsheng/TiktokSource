package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FvR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2326581FvR implements InterfaceC2326071Fuc {
    public final List<InterfaceC2326691Fvc> LIZ;
    public String LIZIZ;
    public final List<InterfaceC2326691Fvc> LIZJ;

    public abstract AbstractC2326581FvR LJ();

    @Override // X.InterfaceC2326071Fuc
    public final List<InterfaceC2326691Fvc> LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2326071Fuc
    public final String LIZJ() {
        return this.LIZIZ;
    }

    public AbstractC2326581FvR() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        this.LIZIZ = "";
        this.LIZJ = arrayList;
    }

    @Override // X.InterfaceC2326071Fuc
    public final AbstractC2326581FvR LIZ(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        AbstractC2326581FvR abstractC2326581FvRLJ = LJ();
        abstractC2326581FvRLJ.getClass();
        abstractC2326581FvRLJ.LIZIZ = value;
        return abstractC2326581FvRLJ;
    }

    public final AbstractC2326581FvR LIZLLL(InterfaceC2326691Fvc... inLine) {
        Intrinsics.checkNotNullParameter(inLine, "inLine");
        AbstractC2326581FvR abstractC2326581FvRLJ = LJ();
        for (InterfaceC2326691Fvc inLine2 : inLine) {
            abstractC2326581FvRLJ.getClass();
            Intrinsics.checkNotNullParameter(inLine2, "inLine");
            ((ArrayList) abstractC2326581FvRLJ.LIZ).add(inLine2);
        }
        return abstractC2326581FvRLJ;
    }

    public final void LJFF(List<? extends InterfaceC2326691Fvc> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        ((ArrayList) this.LIZ).clear();
        ((ArrayList) this.LIZ).addAll(list);
    }
}
