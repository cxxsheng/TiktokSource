package X;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$GetHeaderSizeStatus;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447918pu implements C14U0 {
    public volatile ConcurrentUploadConstants$GetHeaderSizeStatus LIZ;
    public final /* synthetic */ C21447418pp LIZIZ;

    @Override // X.C14U0
    public final void execute() {
        if (this.LIZIZ.LJIIJ > 0) {
            ConcurrentUploadConstants$GetHeaderSizeStatus concurrentUploadConstants$GetHeaderSizeStatus = ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_DONE;
            ((ReentrantLock) this.LIZIZ.LJFF).lock();
            this.LIZ = concurrentUploadConstants$GetHeaderSizeStatus;
            this.LIZIZ.LJI.signalAll();
            ((ReentrantLock) this.LIZIZ.LJFF).unlock();
            return;
        }
        this.LIZ = ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_WAIT;
    }

    public C21447918pu(C21447418pp c21447418pp) {
        this.LIZIZ = c21447418pp;
    }
}
