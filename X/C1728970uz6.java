package X;

import java.util.Iterator;

/* renamed from: X.0uz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728970uz6 implements InterfaceC1731420v33<Boolean> {
    public final /* synthetic */ C1728990uz8 LIZ;
    public final /* synthetic */ InterfaceC1728980uz7 LIZIZ;

    @Override // X.InterfaceC1731420v33
    public final void onResult(Boolean bool) {
        bool.booleanValue();
        Iterator<InterfaceC1728980uz7> it = this.LIZ.LIZJ.iterator();
        while (it.hasNext() && !it.next().isRunning()) {
        }
        C1728990uz8 c1728990uz8 = this.LIZ;
        InterfaceC1728980uz7 interfaceC1728980uz7 = this.LIZIZ;
        c1728990uz8.getClass();
        interfaceC1728980uz7.LJ(false);
    }

    public C1728970uz6(C1728990uz8 c1728990uz8, InterfaceC1728980uz7 interfaceC1728980uz7) {
        this.LIZ = c1728990uz8;
        this.LIZIZ = interfaceC1728980uz7;
    }
}
