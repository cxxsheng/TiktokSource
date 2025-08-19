package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.ABToolsCompileSingleVideoFile;
import com.ss.android.ugc.aweme.shortvideo.upload.PublishResultState;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18q3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21448818q3 implements C14U2 {
    public final PublishResultState LIZ;
    public final boolean LIZIZ;
    public final /* synthetic */ C21448618q1 LIZJ;

    @Override // X.C14U2
    public final void execute() {
        ((ReentrantLock) this.LIZJ.LIZJ).lock();
        this.LIZJ.LIZLLL.signalAll();
        ((ReentrantLock) this.LIZJ.LIZJ).unlock();
        C21448618q1 c21448618q1 = this.LIZJ;
        if (c21448618q1.LJIIIZ != null) {
            c21448618q1.LJIIJJI("lifeCycleCallback.onEndCommandExecute resultState:" + this.LIZ, new Object[0]);
            this.LIZJ.LJIIIZ.LIZ(this.LIZ);
        }
        ((ReentrantLock) this.LIZJ.LIZ).lock();
        this.LIZJ.LIZIZ.signalAll();
        ((ReentrantLock) this.LIZJ.LIZ).unlock();
        try {
            this.LIZJ.LJFF.close();
            this.LIZJ.LJIIJJI("raf.close();", new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.con99", "exe", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZJ.LJIIJJI("raf.close() " + th.getMessage(), new Object[0]);
        }
        if (this.LIZJ.LJIILIIL.exists()) {
            if (ABToolsCompileSingleVideoFile.LIZ()) {
                if (this.LIZ != PublishResultState.SUCCESS) {
                    if (!this.LIZIZ || !this.LIZJ.LJII) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZJ.LJIILIIL);
                    }
                    C545560LLb.LIZJ.LJIIJJI("ConcurrentUploadByFile", "EndCommand delete file=" + this.LIZJ.LJIILIIL.getPath());
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(this.LIZJ.LJIILIIL);
                C545560LLb.LIZJ.LJIIJJI("ConcurrentUploadByFile", "EndCommand delete file=" + this.LIZJ.LJIILIIL.getPath());
            }
        }
        this.LIZJ.LJ.LIZ.quit();
    }

    public C21448818q3(C21448618q1 c21448618q1, PublishResultState publishResultState) {
        this.LIZJ = c21448618q1;
        this.LIZ = publishResultState;
    }

    public C21448818q3(C21448618q1 c21448618q1, PublishResultState publishResultState, boolean z) {
        this.LIZJ = c21448618q1;
        this.LIZ = publishResultState;
        this.LIZIZ = z;
    }
}
