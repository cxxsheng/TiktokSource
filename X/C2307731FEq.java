package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1FEq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307731FEq extends C2331151G6s {
    public final File LIZJ;
    public File LIZLLL;
    public final File LJ;
    public List<C1757780vjZ> LJFF;
    public final C2331091G6m LJI;
    public final C0IH6 LJII;

    public final List<C1757780vjZ> LIZIZ() {
        if (this.LJFF == null) {
            this.LJFF = C1757770vjY.LIZ(this.LIZJ);
        }
        if (this.LJFF == null) {
            this.LJFF = new ArrayList();
        }
        return this.LJFF;
    }

    public final File LIZ() throws IOException {
        if (this.LIZLLL == null) {
            C2331091G6m c2331091G6m = this.LJI;
            File file = this.LJ;
            String strLIZIZ = this.LJII.LIZIZ();
            c2331091G6m.getClass();
            File file2 = new File(file, "c");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lib/");
            sb.append(strLIZIZ);
            this.LIZLLL = new File(file2, StringBuilderCache.release(sb));
        }
        return this.LIZLLL;
    }

    public final boolean LIZJ() throws IOException {
        if (LIZIZ().size() <= 0) {
            return false;
        }
        File fileLIZ = LIZ();
        if (fileLIZ.isFile()) {
            if (!C444720HPf.LJ(fileLIZ)) {
                return false;
            }
        } else {
            File[] fileArrListFiles = fileLIZ.listFiles();
            if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                return false;
            }
        }
        return true;
    }

    public C2307731FEq(File file, File file2, C2331091G6m c2331091G6m, C0IH6 c0ih6) {
        this.LJ = file;
        this.LIZJ = file2;
        this.LJI = c2331091G6m;
        this.LJII = c0ih6;
    }
}
