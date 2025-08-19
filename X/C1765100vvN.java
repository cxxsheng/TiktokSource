package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;

/* renamed from: X.0vvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1765100vvN implements InterfaceC1764770vuq {
    public final File LIZ;
    public final File LIZIZ;
    public final File LIZJ;
    public final File LIZLLL;

    @Override // X.InterfaceC1764770vuq
    public final File LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764770vuq
    public final File LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1764770vuq
    public final File LIZJ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1764770vuq
    public final File getWorkspace() {
        return this.LIZ;
    }

    public C1765100vvN() {
        File workspace = C1764640vud.LIZ().getWorkspace();
        this.LIZ = workspace;
        File file = new File(C1764640vud.LIZ().getWorkspace(), "segs");
        this.LIZIZ = file;
        this.LIZJ = new File(file, UGCMonitor.TYPE_VIDEO);
        this.LIZLLL = new File(file, "audio");
        new File(workspace, UGCMonitor.TYPE_PHOTO);
    }
}
