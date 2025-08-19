package X;

import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18pr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447618pr implements C14U0 {
    public final int LIZ;
    public final byte[] LIZIZ;
    public volatile int LIZJ;
    public Exception LIZLLL;
    public volatile int LJ;
    public volatile ConcurrentUploadConstants$ConsumeStatus LJFF;
    public final /* synthetic */ C21447418pp LJI;

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0085, code lost:
    
        com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ("ConsumeCommand sliceModel.getEnd() = " + (r3.LIZIZ + r3.LIZJ) + " mOutputFile.length() = " + r9.LJI.LJIIIZ.length());
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00be, code lost:
    
        if ((r3.LIZIZ + r3.LIZJ) <= r9.LJI.LJIIIZ.length()) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c4, code lost:
    
        if (r9.LJI.LJIIJJI != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c6, code lost:
    
        r9.LJFF = com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus.CONSUME_WAIT_DATA;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00ca, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00cb, code lost:
    
        r3.LIZJ = ((int) r9.LJI.LJIIIZ.length()) - r3.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d9, code lost:
    
        r9.LJ = r3.LIZJ;
        r2 = r9.LJI.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00e1, code lost:
    
        if (r2 == null) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00e3, code lost:
    
        r2.seek(r3.LIZIZ);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e9, code lost:
    
        r2 = r3.LIZJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00eb, code lost:
    
        if (r2 >= 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00ed, code lost:
    
        LIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00f2, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00f3, code lost:
    
        r1 = new java.lang.StringBuilder();
        r1.append("ConsumeCommand sliceModel = ");
        r1.append(r3);
        r1.append(" mData = ");
        r0 = r9.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0107, code lost:
    
        if (r0 == null) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0109, code lost:
    
        r5 = java.lang.Integer.valueOf(r0.length);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x010e, code lost:
    
        r1.append(r5);
        com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZ(r1.toString());
        r1 = r9.LIZIZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x011a, code lost:
    
        if (r1 == null) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x011c, code lost:
    
        r0 = r1.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x011e, code lost:
    
        r0 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x011f, code lost:
    
        if (r0 >= r2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0121, code lost:
    
        if (r1 == null) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0124, code lost:
    
        r2 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0126, code lost:
    
        r2 = r1.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0127, code lost:
    
        r0 = r9.LJI.LJIIIIZZ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x012b, code lost:
    
        if (r0 == null) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x012d, code lost:
    
        r0.read(r1, 0, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0130, code lost:
    
        r9.LJI.LJIILJJIL.add(r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0139, code lost:
    
        if (r3.LIZIZ != 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x013d, code lost:
    
        if (r3.LIZJ != 0) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x013f, code lost:
    
        LIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus.CONSUME_END);
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0144, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0145, code lost:
    
        LIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus.CONSUME_DONE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x014a, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x014b, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x014c, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con30", "exe", "java/io/IOException", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        LIZ(com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.ConcurrentUploadConstants$ConsumeStatus.CONSUME_FAIL);
        r9.LIZLLL = r4;
        com.ss.android.ugc.aweme.im.service.utils.IMLog.LIZJ("ConsumeCommand execute exception = " + r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x016f, code lost:
    
        return;
     */
    @Override // X.C14U0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void execute() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21447618pr.execute():void");
    }

    public final void LIZ(ConcurrentUploadConstants$ConsumeStatus concurrentUploadConstants$ConsumeStatus) {
        ((ReentrantLock) this.LJI.LJFF).lock();
        this.LJFF = concurrentUploadConstants$ConsumeStatus;
        this.LJI.LJI.signalAll();
        ((ReentrantLock) this.LJI.LJFF).unlock();
    }

    public C21447618pr(C21447418pp c21447418pp, int i, byte[] bArr, int i2) {
        this.LJI = c21447418pp;
        this.LIZ = i;
        this.LIZIZ = bArr;
        this.LIZJ = i2;
    }
}
