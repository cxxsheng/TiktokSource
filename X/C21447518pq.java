package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.18pq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447518pq implements C14U0 {
    public final long LIZ;
    public final byte[] LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public Exception LJ;
    public volatile int LJFF;
    public volatile ConcurrentUploadConstants$ConsumeStatus LJI;
    public final /* synthetic */ C21447418pp LJII;

    @Override // X.C14U0
    public final void execute() throws IOException {
        long length = this.LJII.LJIIIZ.length();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("currentFileSize=");
        sb.append(length);
        sb.append(" isProduceFinish=");
        sb.append(this.LJII.LJIIJJI);
        IMLog.i(StringBuilderCache.release(sb));
        if (!this.LJII.LJIIJJI) {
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
        ((ReentrantLock) this.LJII.LJFF).lock();
        this.LJI = concurrentUploadConstants$ConsumeStatus;
        this.LJII.LJI.signalAll();
        ((ReentrantLock) this.LJII.LJFF).unlock();
    }

    public final void LIZIZ(long j) throws IOException {
        long jCoerceAtMost = RangesKt___RangesKt.coerceAtMost(this.LIZLLL, j) - this.LIZ;
        long j2 = this.LJII.LIZJ;
        if (jCoerceAtMost > j2) {
            jCoerceAtMost -= jCoerceAtMost % j2;
        }
        this.LJFF = (int) jCoerceAtMost;
        try {
            RandomAccessFile randomAccessFile = this.LJII.LJIIIIZZ;
            if (randomAccessFile != null) {
                randomAccessFile.seek(this.LIZ);
            }
            RandomAccessFile randomAccessFile2 = this.LJII.LJIIIIZZ;
            if (randomAccessFile2 != null) {
                randomAccessFile2.read(this.LIZIZ, 0, this.LJFF);
            }
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_DONE);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con69", "wrd", "java/io/IOException", ProfileManager.VERSION);
            LIZ(ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
            this.LJ = e;
            IMLog.LIZJ("StreamConsumeCommand execute exception = " + e);
        }
    }

    public C21447518pq(C21447418pp c21447418pp, long j, byte[] bArr, int i, int i2) {
        this.LJII = c21447418pp;
        this.LIZ = j;
        this.LIZIZ = bArr;
        this.LIZJ = i2 + j;
        this.LIZLLL = j + i;
    }
}
