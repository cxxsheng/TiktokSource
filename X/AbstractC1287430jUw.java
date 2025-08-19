package X;

import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.ActivityLifeObserver;
import com.bytedance.apm.entity.BatteryLogEntity;
import com.bytedance.apm.thread.AsyncEventManager;

/* renamed from: X.0jUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1287430jUw implements C0H5V {
    public final String LIZIZ;
    public final boolean LIZJ = ApmContext.isMainProcess();
    public boolean LIZ = ActivityLifeObserver.getInstance().isForeground();

    @Override // X.C0H5V
    public void LIZ() {
        this.LIZ = true;
    }

    public abstract void LIZIZ(boolean z);

    @Override // X.C0H5V
    public void onBack() {
        this.LIZ = false;
    }

    @Override // X.C0H5V
    public final void LIZLLL() {
        AsyncEventManager.getInstance().post(new RunnableC1287460jUz(this, this.LIZ));
    }

    public AbstractC1287430jUw(String str) {
        this.LIZIZ = str;
    }

    public final void LJ(long j, boolean z) {
        C0H5R.LIZ.LIZLLL(new BatteryLogEntity(z, System.currentTimeMillis(), this.LIZIZ, j));
    }
}
