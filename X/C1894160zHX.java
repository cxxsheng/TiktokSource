package X;

import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zHX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1894160zHX implements InterfaceC1894190zHa {
    public final List<InterfaceC1893970zHE> LIZ = new ArrayList();
    public final /* synthetic */ DefaultDiskStorage LIZIZ;

    @Override // X.InterfaceC1894190zHa
    public final void LIZ(File file) {
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZJ(File file) {
    }

    public C1894160zHX(DefaultDiskStorage defaultDiskStorage) {
        this.LIZIZ = defaultDiskStorage;
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZIZ(File file) {
        C1894170zHY c1894170zHYLJIILL = this.LIZIZ.LJIILL(file);
        if (c1894170zHYLJIILL != null && c1894170zHYLJIILL.LIZ == ".cnt") {
            ((ArrayList) this.LIZ).add(new C1894000zHH(c1894170zHYLJIILL.LIZIZ, file));
        }
    }
}
