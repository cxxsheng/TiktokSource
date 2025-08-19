package X;

import Y.ARunnableS363S0100000_27;
import android.content.Context;
import com.bytedance.jarvis.base.monitor.MonitorConfig;

/* renamed from: X.0ins, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1260730ins<T extends MonitorConfig> extends AbstractC1260740int<T> {
    public final boolean shouldAsyncStart;

    public void onAsyncStart() {
    }

    public void onMonitorConfigUpdated(T t2) {
    }

    public abstract void start();

    public abstract void stop();

    @Override // X.AbstractC1260740int
    public final void updateMonitorConfig(T t2) {
        if (isOpen()) {
            if (t2 == null || !t2.isOpen() || !t2.isValid()) {
                super.updateMonitorConfig(t2);
                onMonitorConfigUpdated(getMonitorConfig());
                stop();
                return;
            }
            return;
        }
        if (t2 == null || !t2.isOpen() || !t2.isValid()) {
            return;
        }
        super.updateMonitorConfig(t2);
        onMonitorConfigUpdated(getMonitorConfig());
        start();
        if (!this.shouldAsyncStart) {
            return;
        }
        C440470H8w.LIZ.execute(new ARunnableS363S0100000_27(this, 7));
    }

    public AbstractC1260730ins(Context context, boolean z) {
        super(context);
        this.shouldAsyncStart = z;
    }
}
