package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447818pt implements C14U0 {
    public final byte[] LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public Exception LIZLLL;
    public final /* synthetic */ C21447418pp LJ;

    @Override // X.C14U0
    public final void execute() throws IOException {
        try {
            RandomAccessFile randomAccessFile = this.LJ.LJIIIIZZ;
            if (randomAccessFile != null && randomAccessFile.length() == 0) {
                int i = (int) this.LIZIZ;
                this.LJ.LJIIJ = i;
                byte[] bArr = new byte[i];
                RandomAccessFile randomAccessFile2 = this.LJ.LJIIIIZZ;
                if (randomAccessFile2 != null) {
                    randomAccessFile2.write(bArr, 0, i);
                }
            }
            RandomAccessFile randomAccessFile3 = this.LJ.LJIIIIZZ;
            if (randomAccessFile3 != null) {
                randomAccessFile3.seek(this.LIZIZ);
            }
            RandomAccessFile randomAccessFile4 = this.LJ.LJIIIIZZ;
            if (randomAccessFile4 != null) {
                randomAccessFile4.write(this.LIZ, 0, this.LIZJ);
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con96", "exe", "java/io/IOException", ProfileManager.VERSION);
            this.LIZLLL = e;
            IMLog.LIZJ("ProduceCommand execute exception = " + e);
        }
        ((ReentrantLock) this.LJ.LIZLLL).lock();
        this.LJ.LJ.signalAll();
        ((ReentrantLock) this.LJ.LIZLLL).unlock();
    }

    public C21447818pt(C21447418pp c21447418pp, byte[] bArr, long j, int i) {
        this.LJ = c21447418pp;
        this.LIZ = bArr;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
