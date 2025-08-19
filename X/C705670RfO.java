package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import java.io.File;

/* renamed from: X.0RfO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705670RfO implements InterfaceC1764530vuS {
    public final File LIZ;
    public final File LIZIZ;

    @Override // X.InterfaceC1764530vuS
    public final File LIZ() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1764530vuS
    public final File getWorkspace() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1764530vuS
    public final File LIZIZ() {
        return new File(this.LIZIZ, "audio");
    }

    @Override // X.InterfaceC1764530vuS
    public final File LIZJ() {
        return new File(this.LIZIZ, UGCMonitor.TYPE_VIDEO);
    }

    public C705670RfO() {
        File file = ((C1766030vws) C704300RdB.LIZJ()).LJIIIZ;
        this.LIZ = file;
        this.LIZIZ = new File(((C1766030vws) C704300RdB.LIZJ()).LJIIIZ, "segs");
        new File(file, UGCMonitor.TYPE_PHOTO);
    }
}
