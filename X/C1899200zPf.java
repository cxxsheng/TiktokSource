package X;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zPf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1899200zPf implements InterfaceC1894190zHa {
    public final List<C1899210zPg> LIZ = new ArrayList();

    @Override // X.InterfaceC1894190zHa
    public final void LIZ(File file) {
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZJ(File file) {
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZIZ(File file) {
        C1899210zPg c1899210zPg = new C1899210zPg();
        c1899210zPg.LIZ = file.lastModified();
        c1899210zPg.LIZIZ = file.length();
        c1899210zPg.LIZJ = file.getAbsolutePath();
        ((ArrayList) this.LIZ).add(c1899210zPg);
    }
}
