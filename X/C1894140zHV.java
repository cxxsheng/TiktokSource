package X;

import com.facebook.cache.disk.DefaultDiskStorage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0zHV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1894140zHV implements InterfaceC1894190zHa {
    public final List<InterfaceC1893970zHE> LIZ = new ArrayList();
    public final DefaultDiskStorage.FileCategory LIZIZ;
    public final /* synthetic */ DefaultDiskStorage LIZJ;

    @Override // X.InterfaceC1894190zHa
    public final void LIZ(File file) {
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZJ(File file) {
    }

    @Override // X.InterfaceC1894190zHa
    public final void LIZIZ(File file) {
        if (this.LIZIZ == DefaultDiskStorage.FileCategory.CONFIG_FILE) {
            DefaultDiskStorage defaultDiskStorage = this.LIZJ;
            defaultDiskStorage.getClass();
            C1894170zHY c1894170zHYLIZ = C1894170zHY.LIZ(file);
            if (c1894170zHYLIZ != null && new File(defaultDiskStorage.LJIILIIL(c1894170zHYLIZ.LIZIZ)).equals(file.getParentFile()) && c1894170zHYLIZ.LIZ == ".cnt") {
                ((ArrayList) this.LIZ).add(new C1894000zHH(c1894170zHYLIZ.LIZIZ, file));
                return;
            }
            return;
        }
        C1894170zHY c1894170zHYLJIILL = this.LIZJ.LJIILL(file);
        if (c1894170zHYLJIILL == null) {
            return;
        }
        String str = c1894170zHYLJIILL.LIZ;
        if (str != ".cnt" && str != ".tmp") {
            return;
        }
        ((ArrayList) this.LIZ).add(new C1894000zHH(c1894170zHYLJIILL.LIZIZ, file));
    }

    public C1894140zHV(DefaultDiskStorage defaultDiskStorage, DefaultDiskStorage.FileCategory fileCategory) {
        this.LIZJ = defaultDiskStorage;
        this.LIZIZ = fileCategory;
    }
}
