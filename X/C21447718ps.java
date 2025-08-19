package X;

import android.os.HandlerThread;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.video.compile.CommandExecutor;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18ps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21447718ps implements C14U0 {
    public final /* synthetic */ C21447418pp LIZ;

    @Override // X.C14U0
    public final void execute() throws IOException {
        this.LIZ.LJIIJJI = true;
        this.LIZ.LJIIJ = 48;
        ((ReentrantLock) this.LIZ.LJFF).lock();
        this.LIZ.LJI.signalAll();
        ((ReentrantLock) this.LIZ.LJFF).unlock();
        ((ReentrantLock) this.LIZ.LIZLLL).lock();
        this.LIZ.LJ.signalAll();
        ((ReentrantLock) this.LIZ.LIZLLL).unlock();
        try {
            RandomAccessFile randomAccessFile = this.LIZ.LJIIIIZZ;
            if (randomAccessFile != null) {
                randomAccessFile.close();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.mediaselectpage.sender.vi.com27.con99", "exe", "java/io/IOException", ProfileManager.VERSION);
        }
        if (this.LIZ.LJIIIZ.exists()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZ.LJIIIZ);
        }
        CommandExecutor commandExecutor = this.LIZ.LJII;
        if (commandExecutor != null) {
            ((HandlerThread) commandExecutor.LIZ.getValue()).quitSafely();
        }
    }

    public C21447718ps(C21447418pp c21447418pp) {
        this.LIZ = c21447418pp;
    }
}
