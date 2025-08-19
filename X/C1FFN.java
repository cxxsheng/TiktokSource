package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.reparo.core.WandTrick;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1FFN, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FFN extends C1FFO {
    public final File LIZIZ;
    public File LIZJ;
    public final File LIZLLL;
    public List<C1757800vjb> LJ;
    public final C1G7Q LJFF;
    public final InterfaceC459770Htk LJI;

    public final List<C1757800vjb> LIZIZ() {
        if (this.LJ == null) {
            this.LJ = C1757790vja.LIZ(this.LIZIZ);
        }
        if (this.LJ == null) {
            this.LJ = new ArrayList();
        }
        return this.LJ;
    }

    public final boolean LIZJ() {
        Iterator<C1757800vjb> it = LIZIZ().iterator();
        while (it.hasNext()) {
            if (WandTrick.LJII(it.next().LIZ)) {
                return true;
            }
        }
        return false;
    }

    public final File LIZ() {
        if (this.LIZJ == null) {
            C1G7Q c1g7q = this.LJFF;
            File file = this.LIZLLL;
            String hostAbi = this.LJI.getHostAbi();
            c1g7q.getClass();
            File file2 = new File(file, "c");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lib/");
            sb.append(hostAbi);
            this.LIZJ = new File(file2, StringBuilderCache.release(sb));
        }
        return this.LIZJ;
    }

    public C1FFN(File file, File file2, C1G7Q c1g7q, InterfaceC459770Htk interfaceC459770Htk) {
        this.LIZLLL = file;
        this.LIZIZ = file2;
        this.LJFF = c1g7q;
        this.LJI = interfaceC459770Htk;
    }
}
