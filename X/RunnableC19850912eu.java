package X;

import com.ixigua.downloader.pojo.BlockItem;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.RandomAccessFile;

/* renamed from: X.12eu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class RunnableC19850912eu extends AbstractC19851812f3 implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean a;
    public final BlockItem b;
    public long c;
    public long d;
    public final boolean e;
    public volatile boolean f;
    public final long g;
    public volatile RandomAccessFile h;
    public final /* synthetic */ RunnableC19850812et i;

    @Override // X.AbstractC19851812f3
    public final Task LIZIZ() {
        return this.i.a;
    }

    public final void LIZJ() {
        RandomAccessFile randomAccessFile = this.h;
        if (randomAccessFile == null) {
            return;
        }
        try {
            randomAccessFile.getFD().sync();
            if (this.i.h == 3 || this.i.h == 6) {
                C445660HSv.LIZ(this.i.a.getMetaPath(), this.i.LJI());
            }
        } catch (Throwable unused) {
        }
        try {
            randomAccessFile.close();
        } catch (Throwable unused2) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:120:0x01f0, code lost:
    
        com.bytedance.common.utility.io.IOUtils.close(r3);
        LIZJ();
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0175, code lost:
    
        r21.d = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x017b, code lost:
    
        if (r11 != (-1)) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x017d, code lost:
    
        r21.f = true;
        r21.i.LJIIJJI();
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC19850912eu.run():void");
    }

    public RunnableC19850912eu(RunnableC19850812et runnableC19850812et, BlockItem blockItem, boolean z) {
        this.i = runnableC19850812et;
        this.b = blockItem;
        this.e = z;
        this.g = blockItem.getDownloadedSize();
    }
}
