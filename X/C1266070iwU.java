package X;

import java.io.File;

/* renamed from: X.0iwU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1266070iwU {
    public final int LIZ;
    public final int LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final int LJFF;
    public File LJI;

    public String toString() {
        throw null;
    }

    public final String LIZ() {
        String str;
        if (this.LIZLLL == null) {
            switch (this.LJFF) {
                case 0:
                    str = "npth_xasan";
                    break;
                case 1:
                    str = "npth_heap_tracker";
                    break;
                case 2:
                    str = "npth_fd_tracker";
                    break;
                case 3:
                    str = "npth_vm_monitor";
                    break;
                case 4:
                    str = "npth_tls_monitor";
                    break;
                case 5:
                    str = "npth_ref_monitor";
                    break;
                case 6:
                    str = "npth_setpriority";
                    break;
                default:
                    str = "unknown";
                    break;
            }
            this.LIZLLL = str;
        }
        return this.LIZLLL;
    }

    public final File LIZIZ() {
        File file;
        if (this.LJI == null) {
            switch (this.LJFF) {
                case 0:
                    file = C1265900iwD.LJII.LIZ;
                    break;
                case 1:
                    file = C1265900iwD.LJII.LIZIZ;
                    break;
                case 2:
                    file = C1265900iwD.LJII.LIZLLL;
                    break;
                case 3:
                    file = C1265900iwD.LJII.LIZJ;
                    break;
                case 4:
                    file = C1265900iwD.LJII.LJFF;
                    break;
                case 5:
                    file = C1265900iwD.LJII.LJ;
                    break;
                case 6:
                    file = C1265900iwD.LJII.LJI;
                    break;
                default:
                    file = null;
                    break;
            }
            this.LJI = file;
        }
        return this.LJI;
    }

    public C1266070iwU(int i, int i2, int i3) {
        this.LIZIZ = i2;
        this.LIZ = i;
        this.LJFF = i3;
    }
}
