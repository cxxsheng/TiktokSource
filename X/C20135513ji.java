package X;

import Y.AContinuationS685S0100000_40;
import android.content.Context;
import bolts.Task;
import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.13ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20135513ji implements InterfaceC20135413jh {
    public static volatile C20135513ji LIZJ;
    public static final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public static int LJ = 0;
    public Context LIZ;
    public final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public final void LIZJ() {
        BaseDownloader.setGlobalThrottleSpeed(this.LIZ, 0, 4);
        LIZLLL.set(false);
    }

    public static C20135513ji LIZIZ() {
        if (LIZJ == null) {
            synchronized (SettingsManager.class) {
                if (LIZJ == null) {
                    LIZJ = new C20135513ji();
                }
            }
        }
        return LIZJ;
    }

    public final void LIZ(boolean z) {
        if (LIZLLL.compareAndSet(false, true)) {
            if (z) {
                if (C19576411bj.LIZ == 3) {
                    BaseDownloader.setGlobalThrottleSpeed(this.LIZ, -1, 4);
                    Task.delay(PageSessionHandleDelay.DEFAULT).continueWithTask(new AContinuationS685S0100000_40(this, 15), Task.UI_THREAD_EXECUTOR);
                    return;
                }
                return;
            }
            BaseDownloader.setGlobalThrottleSpeed(this.LIZ, 512000, 4);
        }
    }
}
