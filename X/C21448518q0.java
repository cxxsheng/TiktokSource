package X;

import com.ss.android.ugc.aweme.shortvideo.upload.ConcurrentUploadConstants$GetHeaderSizeStatus;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18q0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21448518q0 implements C14U2 {
    public volatile ConcurrentUploadConstants$GetHeaderSizeStatus LIZ;
    public final /* synthetic */ C21448618q1 LIZIZ;

    @Override // X.C14U2
    public final void execute() {
        if (this.LIZIZ.LJI > 0) {
            ConcurrentUploadConstants$GetHeaderSizeStatus concurrentUploadConstants$GetHeaderSizeStatus = ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_DONE;
            ((ReentrantLock) this.LIZIZ.LIZJ).lock();
            this.LIZ = concurrentUploadConstants$GetHeaderSizeStatus;
            this.LIZIZ.LIZLLL.signalAll();
            ((ReentrantLock) this.LIZIZ.LIZJ).unlock();
            return;
        }
        this.LIZ = ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_WAIT;
    }

    public C21448518q0(C21448618q1 c21448618q1) {
        this.LIZIZ = c21448618q1;
    }
}
