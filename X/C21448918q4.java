package X;

import Y.AObjectS110S0000000_16;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.initializer.StorageManagerService;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.utils.RuntimeBehaviorManager;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18q4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21448918q4 implements C14U2 {
    public final byte[] LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public volatile Exception LIZLLL;
    public final /* synthetic */ C21448618q1 LJ;

    @Override // X.C14U2
    public final void execute() throws IOException {
        int i;
        try {
            int i2 = (int) this.LIZIZ;
            if (this.LIZ == null) {
                this.LJ.LJIIJJI("File write by CompileFileCache", new Object[0]);
                C21448618q1 c21448618q1 = this.LJ;
                int i3 = i2 % 16;
                if (i3 != 0) {
                    i2 += 16 - i3;
                }
                c21448618q1.LJI = i2;
            } else {
                if (this.LJ.LJFF.length() == 0) {
                    C21448618q1 c21448618q12 = this.LJ;
                    int i4 = i2 % 16;
                    if (i4 == 0) {
                        i = i2;
                    } else {
                        i = (16 - i4) + i2;
                    }
                    c21448618q12.LJI = i;
                    C21448618q1 c21448618q13 = this.LJ;
                    c21448618q13.LJIIJJI("Produce on empty file, mMp4HeaderSize:%d", Integer.valueOf(c21448618q13.LJI));
                    if (i2 == 0) {
                        RuntimeBehaviorManager.LJIILIIL(100102, this.LJ.LJIILLIIL, "");
                    }
                    CreativeMonitorExperiment.LJIIIIZZ(i2, "parallel_upload_ve_compile_first_offset", new AObjectS110S0000000_16(0));
                    this.LJ.LJFF.write(new byte[i2], 0, i2);
                }
                this.LJ.LJFF.seek(this.LIZIZ);
                this.LJ.LJFF.write(this.LIZ, 0, this.LIZJ);
                this.LJ.LJIJJLI("write offset:%d size:%d", Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ));
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con96", "exe", "java/io/IOException", ProfileManager.VERSION);
            StorageManagerService.LIZ().showStorageFullDialog();
            this.LIZLLL = e;
        }
        ((ReentrantLock) this.LJ.LIZ).lock();
        this.LJ.LIZIZ.signalAll();
        ((ReentrantLock) this.LJ.LIZ).unlock();
    }

    public C21448918q4(C21448618q1 c21448618q1, byte[] bArr, long j, int i) {
        this.LJ = c21448618q1;
        this.LIZ = bArr;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
