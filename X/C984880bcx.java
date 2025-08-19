package X;

import java.util.Iterator;

/* renamed from: X.0bcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984880bcx implements InterfaceC985210bdU {
    public final /* synthetic */ C984580bcT a;

    public C984880bcx(C984580bcT c984580bcT) {
        this.a = c984580bcT;
    }

    @Override // X.InterfaceC985210bdU
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        Iterator<InterfaceC984800bcp> it = this.a.b.iterator();
        while (it.hasNext()) {
            InterfaceC985210bdU interfaceC985210bdULJIJI = it.next().LJIJI();
            if (interfaceC985210bdULJIJI != null) {
                interfaceC985210bdULJIJI.handlePauseP(c1690660tzJ);
            }
        }
    }

    @Override // X.InterfaceC985210bdU
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        Iterator<InterfaceC984800bcp> it = this.a.b.iterator();
        while (it.hasNext()) {
            InterfaceC985210bdU interfaceC985210bdULJIJI = it.next().LJIJI();
            if (interfaceC985210bdULJIJI != null) {
                interfaceC985210bdULJIJI.handleResumeP(c1690660tzJ);
            }
        }
    }
}
