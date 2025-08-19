package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CommandExecutor;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$GetHeaderSizeStatus;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$UploadStatus;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadException;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.io.RandomAccessFile;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18pp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447418pp {
    public final int LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final Lock LIZLLL;
    public final Condition LJ;
    public final Lock LJFF;
    public final Condition LJI;
    public final CommandExecutor LJII;
    public RandomAccessFile LJIIIIZZ;
    public final File LJIIIZ;
    public volatile int LJIIJ;
    public volatile boolean LJIIJJI;
    public volatile boolean LJIIL;
    public volatile ConcurrentUploadConstants$UploadStatus LJIILIIL;
    public final LinkedList<C21448118pw> LJIILJJIL;

    public final int LIZ() {
        if (this.LJIILIIL == ConcurrentUploadConstants$UploadStatus.UPLOAD_CANCEL) {
            return -2;
        }
        if (this.LJIILIIL == ConcurrentUploadConstants$UploadStatus.UPLOAD_STOP) {
            return -1;
        }
        return this.LIZ;
    }

    public final void LJ() {
        if (this.LJIILIIL != ConcurrentUploadConstants$UploadStatus.UPLOADING) {
            return;
        }
        this.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UPLOAD_STOP;
        try {
            CommandExecutor commandExecutor = this.LJII;
            if (commandExecutor != null) {
                commandExecutor.LIZ(new C21447718ps(this));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "stoup", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
    }

    public final int LIZJ() {
        boolean zAwait;
        int iLIZ = LIZ();
        if (iLIZ != this.LIZ) {
            return iLIZ;
        }
        if (this.LJIIJ > 0) {
            int i = this.LJIIJ % this.LIZJ;
            if (i == 0) {
                return this.LJIIJ;
            }
            return (this.LJIIJ + this.LIZJ) - i;
        }
        C21447918pu c21447918pu = new C21447918pu(this);
        ((ReentrantLock) this.LJFF).lock();
        do {
            try {
                try {
                    CommandExecutor commandExecutor = this.LJII;
                    if (commandExecutor != null) {
                        commandExecutor.LIZ(c21447918pu);
                    }
                    do {
                        zAwait = this.LJI.await(this.LIZIZ, TimeUnit.SECONDS);
                    } while (c21447918pu.LIZ == null);
                    if (zAwait) {
                        int iLIZ2 = LIZ();
                        if (iLIZ2 != this.LIZ) {
                            return iLIZ2;
                        }
                    } else {
                        throw new ConcurrentUploadException("upload timeout");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "getHeaderSize", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ConcurrentUploadException("getHeaderSize", e);
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        } while (c21447918pu.LIZ == ConcurrentUploadConstants$GetHeaderSizeStatus.GET_HEADER_SIZE_WAIT);
        ((ReentrantLock) this.LJFF).unlock();
        if (this.LJIIJ <= 0) {
            return -1;
        }
        int i2 = this.LJIIJ % this.LIZJ;
        if (i2 == 0) {
            return this.LJIIJ;
        }
        return (this.LJIIJ + this.LIZJ) - i2;
    }

    public C21447418pp(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = -1000;
        this.LIZIZ = 30L;
        this.LIZJ = 16;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZLLL = reentrantLock;
        this.LJ = reentrantLock.newCondition();
        ReentrantLock reentrantLock2 = new ReentrantLock();
        this.LJFF = reentrantLock2;
        this.LJI = reentrantLock2.newCondition();
        this.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UNKNOW;
        this.LJIILJJIL = new LinkedList<>();
        this.LJII = new CommandExecutor();
        this.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UPLOADING;
        this.LJIIIZ = new File(filePath);
    }

    public final int LIZIZ(int i, int i2, byte[] bArr) {
        boolean zAwait;
        int iLIZ = LIZ();
        if (iLIZ != this.LIZ) {
            return iLIZ;
        }
        C21447618pr c21447618pr = new C21447618pr(this, i, bArr, i2);
        ((ReentrantLock) this.LJFF).lock();
        do {
            try {
                try {
                    c21447618pr.LJFF = null;
                    CommandExecutor commandExecutor = this.LJII;
                    if (commandExecutor != null) {
                        commandExecutor.LIZ(c21447618pr);
                    }
                    if (c21447618pr.LIZLLL != null) {
                        throw new ConcurrentUploadException("consume", c21447618pr.LIZLLL);
                    }
                    do {
                        zAwait = this.LJI.await(this.LIZIZ, TimeUnit.SECONDS);
                    } while (c21447618pr.LJFF == null);
                    if (zAwait) {
                        int iLIZ2 = LIZ();
                        if (iLIZ2 != this.LIZ) {
                            return iLIZ2;
                        }
                    } else {
                        throw new ConcurrentUploadException("upload timeout");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "con15", "java/lang/Exception", ProfileManager.VERSION);
                    throw new ConcurrentUploadException("consume", e);
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        } while (c21447618pr.LJFF == ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA);
        ((ReentrantLock) this.LJFF).unlock();
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus = c21447618pr.LJFF;
        if (concurrentUploadConstants$ConsumeStatus != null) {
            int i3 = C21448018pv.LIZ[concurrentUploadConstants$ConsumeStatus.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 == 3) {
                        return -1;
                    }
                } else {
                    this.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UPLOAD_FINISH;
                    return 0;
                }
            } else {
                return -1;
            }
        }
        return c21447618pr.LJ;
    }

    public final void LIZLLL(byte[] bArr, long j, int i, boolean z) {
        if (LIZ() != this.LIZ) {
            return;
        }
        C21447818pt c21447818pt = new C21447818pt(this, bArr, j, i);
        ((ReentrantLock) this.LIZLLL).lock();
        try {
            try {
                CommandExecutor commandExecutor = this.LJII;
                if (commandExecutor != null) {
                    commandExecutor.LIZ(c21447818pt);
                }
                this.LJ.await();
                if (c21447818pt.LIZLLL == null) {
                    ((ReentrantLock) this.LIZLLL).unlock();
                    this.LJIIJJI = z;
                    ((ReentrantLock) this.LJFF).lock();
                    this.LJI.signalAll();
                    ((ReentrantLock) this.LJFF).unlock();
                    return;
                }
                throw new ConcurrentUploadException("produce", c21447818pt.LIZLLL);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "pro17", "java/lang/Exception", ProfileManager.VERSION);
                throw new ConcurrentUploadException("produce", e);
            }
        } catch (Throwable th) {
            ((ReentrantLock) this.LIZLLL).unlock();
            throw th;
        }
    }

    public final int LJFF(int i, long j, byte[] bArr, int i2) {
        boolean zAwait;
        int iLIZ = LIZ();
        if (iLIZ != this.LIZ) {
            IMLog.LIZJ("streamConsume but status STATUS_NOT_STOP_OR_CANCEL");
            return iLIZ;
        }
        C21447518pq c21447518pq = new C21447518pq(this, j, bArr, i, i2);
        ((ReentrantLock) this.LJFF).lock();
        do {
            try {
                try {
                    c21447518pq.LJI = null;
                    CommandExecutor commandExecutor = this.LJII;
                    if (commandExecutor != null) {
                        commandExecutor.LIZ(c21447518pq);
                    }
                    if (c21447518pq.LJ != null) {
                        throw new ConcurrentUploadException("streamConsume", c21447518pq.LJ);
                    }
                    do {
                        zAwait = this.LJI.await(this.LIZIZ, TimeUnit.SECONDS);
                    } while (c21447518pq.LJI == null);
                    if (zAwait) {
                        int iLIZ2 = LIZ();
                        if (iLIZ2 != this.LIZ) {
                            return iLIZ2;
                        }
                    } else {
                        throw new ConcurrentUploadException("upload timeout");
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con11", "streamConsume", "java/lang/InterruptedException", ProfileManager.VERSION);
                    throw new ConcurrentUploadException("streamConsume", e);
                }
            } finally {
                ((ReentrantLock) this.LJFF).unlock();
            }
        } while (c21447518pq.LJI == ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA);
        ((ReentrantLock) this.LJFF).unlock();
        ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus = c21447518pq.LJI;
        if (concurrentUploadConstants$ConsumeStatus != null) {
            int i3 = C21448018pv.LIZ[concurrentUploadConstants$ConsumeStatus.ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    this.LJIILIIL = ConcurrentUploadConstants$UploadStatus.UPLOAD_FINISH;
                    return 0;
                }
            } else {
                return -1;
            }
        }
        return c21447518pq.LJFF;
    }
}
