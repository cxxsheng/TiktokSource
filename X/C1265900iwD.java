package X;

import java.io.File;

/* renamed from: X.0iwD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265900iwD {
    public static final C1265900iwD LJII = new C1265900iwD();
    public File LIZ;
    public File LIZIZ;
    public File LIZJ;
    public File LIZLLL;
    public File LJ;
    public File LJFF;
    public File LJI;

    public C1265900iwD() {
        File file = C1264470itu.LIZLLL.LIZ;
        this.LIZ = new File(file, "xasanReport");
        this.LIZIZ = new File(file, "NativeHeapReport");
        this.LIZJ = new File(file, "VmMonitor");
        this.LIZLLL = new File(file, "FdTrack");
        this.LJ = new File(file, "RefMonitor");
        this.LJFF = new File(file, "TLSMonitor");
        this.LJI = new File(file, "PriorityMonitor");
    }
}
