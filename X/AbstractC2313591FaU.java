package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.IStorageManagerService;
import com.ss.android.ugc.aweme.storage.constants.StorageType;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FaU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public abstract class AbstractC2313591FaU implements InterfaceC2221041Bpb, IStorageManagerService.StorageClearScene {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public String LIZIZ = "";

    public abstract void LIZLLL();

    public abstract StorageType LJ();

    public abstract String LJFF();

    public abstract long LJII();

    public void LJIIIIZZ() {
        this.LIZ.set(true);
    }

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return LJ().toString();
    }

    @Override // X.InterfaceC2221041Bpb
    public final long LIZ() {
        long jLJII = 0;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jLJII = LJII();
            C2268221DjV.LIZ().LIZ().getMonitor().LIZ(System.currentTimeMillis() - jCurrentTimeMillis, LJFF());
            return jLJII;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto1.im.avb", "gcandelsi", "java/lang/Exception", ProfileManager.VERSION);
            C2268221DjV.LIZ().LIZ().getMonitor().LIZLLL(e, LJFF());
            return jLJII;
        }
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x005b: MOVE (r6 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) = (r5 I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]) (LINE:327771), block:B:19:0x005b */
    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() throws Throwable {
        boolean z;
        boolean z2;
        boolean z3 = false;
        try {
            if (this.LIZ.get()) {
                return false;
            }
            try {
                LJIIIIZZ();
                long jCurrentTimeMillis = System.currentTimeMillis();
                LIZLLL();
                z2 = true;
                try {
                    C2268221DjV.LIZ().LIZ().getMonitor().LJ(System.currentTimeMillis() - jCurrentTimeMillis, LJFF());
                    LJI(true);
                    return true;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto1.im.avb", "cle1saf1", "java/lang/Exception", ProfileManager.VERSION);
                    C2268221DjV.LIZ().LIZ().getMonitor().LIZLLL(e, LJFF());
                    LJI(z2);
                    return false;
                }
            } catch (Exception e2) {
                e = e2;
                z2 = false;
            } catch (Throwable th) {
                th = th;
                LJI(z3);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z3 = z;
        }
    }

    public void LJI(boolean z) {
        this.LIZ.set(false);
    }

    @Override // com.ss.android.ugc.aweme.services.IStorageManagerService.StorageClearScene
    public final void markerClearScene(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZIZ = scene;
    }
}
