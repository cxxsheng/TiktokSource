package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.block.trace.MainThreadMonitor;
import com.bytedance.apm.logging.Logger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.IActivityLifeObserver;

/* renamed from: X.0jQP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284620jQP extends AbstractC1275190jBC implements IActivityLifeObserver, InterfaceC1284510jQE {
    public boolean a;
    public boolean b;
    public final C1284640jQR c = C1284640jQR.LIZJ();

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityCreated(Activity activity, Bundle bundle) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityPause(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityResume(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onActivityStarted(Activity activity) {
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onChange(Activity activity, Fragment fragment) {
    }

    public final void LIZIZ() {
        if (this.a && !this.b) {
            this.b = true;
            if (ApmContext.isDebugMode()) {
                Logger.d("BlockDetector", "BlockDetector start: ");
            }
        }
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onFront(Activity activity) {
        LIZIZ();
    }

    @Override // com.bytedance.services.apm.api.IActivityLifeObserver
    public final void onBackground(Activity activity) {
        if (this.b) {
            this.b = false;
            this.c.LJ(false);
            if (ApmContext.isDebugMode()) {
                Logger.d("BlockDetector", "BlockDetector stop: ");
            }
        }
    }

    @Override // X.InterfaceC1284510jQE
    public final void LIZ(C1284430jQ6 c1284430jQ6) {
        long j = c1284430jQ6.LJIIJJI;
        long j2 = c1284430jQ6.LJII;
        this.c.LJIIIZ = c1284430jQ6.LJ;
        C1284640jQR c1284640jQR = this.c;
        c1284640jQR.getClass();
        if (j < 70) {
            j = 2500;
        }
        c1284640jQR.LIZJ = j;
        if (c1284640jQR.LIZLLL < j) {
            c1284640jQR.LIZLLL = j + 50;
        }
        C1284640jQR c1284640jQR2 = this.c;
        long j3 = c1284640jQR2.LIZJ;
        if (j2 < j3) {
            j2 = 5000;
        }
        c1284640jQR2.LIZLLL = j2;
        if (j2 < j3) {
            c1284640jQR2.LIZLLL = j3 + 50;
        }
        c1284640jQR2.getClass();
        this.c.LJIIJ = c1284430jQ6.LJIILIIL;
        ApmContext.isNeedSalvage();
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchBegin(String str) {
        super.dispatchBegin(str);
        if (this.b) {
            C1284640jQR c1284640jQR = this.c;
            c1284640jQR.getClass();
            try {
                if (c1284640jQR.LIZ.isReady()) {
                    if (c1284640jQR.LJII != null && MainThreadMonitor.LJJII.LIZIZ.LIZIZ()) {
                        c1284640jQR.LJII.LJ = true;
                    }
                    C1284850jQm c1284850jQm = c1284640jQR.LJI;
                    if (c1284850jQm == null) {
                        c1284640jQR.LJI = new C1284850jQm(AbstractC1285950jSY.LIZIZ, str);
                        return;
                    }
                    c1284850jQm.LJI = AbstractC1285950jSY.LIZIZ;
                    c1284850jQm.LIZIZ = str;
                    c1284850jQm.LJII = -1L;
                    c1284850jQm.LIZ = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.apm.blo.StackThread", "printStart", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.AbstractC1275190jBC
    public final void dispatchEnd(long j, long j2, long j3, long j4, boolean z) {
        super.dispatchEnd(j, j2, j3, j4, z);
        if (this.b) {
            this.c.LJ(z);
        }
    }
}
