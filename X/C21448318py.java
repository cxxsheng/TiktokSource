package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$ConsumeStatus;
import java.io.IOException;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18py, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21448318py implements C14U2 {
    public final long LIZ;
    public final byte[] LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public volatile int LJ;
    public Exception LJFF;
    public volatile ConcurrentUploadConstants$ConsumeStatus LJI;
    public final /* synthetic */ C21448618q1 LJII;

    @Override // X.C14U2
    public final void execute() throws IOException {
        long length = this.LJII.LJIILIIL.length();
        if (!this.LJII.LJII) {
            if (this.LIZJ > length) {
                this.LJI = ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA;
                return;
            } else {
                LIZIZ(length);
                return;
            }
        }
        if (this.LIZ < length) {
            LIZIZ(length);
        } else {
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_END);
        }
    }

    public final void LIZ(ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus) {
        ((ReentrantLock) this.LJII.LIZJ).lock();
        this.LJI = concurrentUploadConstants$ConsumeStatus;
        this.LJII.LIZLLL.signalAll();
        ((ReentrantLock) this.LJII.LIZJ).unlock();
    }

    public final void LIZIZ(long j) throws IOException {
        long jMin = Math.min(this.LIZLLL, j) - this.LIZ;
        if (jMin > 16) {
            jMin -= jMin % 16;
        }
        this.LJ = (int) jMin;
        try {
            this.LJII.LJFF.seek(this.LIZ);
            this.LJII.LJFF.read(this.LIZIZ, 0, this.LJ);
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_DONE);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.con69", "wrd", "java/io/IOException", ProfileManager.VERSION);
            this.LJFF = e;
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
        }
    }

    public C21448318py(C21448618q1 c21448618q1, long j, byte[] bArr, int i, int i2) {
        this.LJII = c21448618q1;
        this.LIZ = j;
        this.LIZIZ = bArr;
        this.LIZLLL = i + j;
        this.LIZJ = j + i2;
    }
}
