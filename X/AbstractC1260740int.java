package X;

import android.content.Context;
import com.bytedance.jarvis.base.monitor.MonitorConfig;

/* renamed from: X.0int, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1260740int<T extends MonitorConfig> {
    public final Context context;
    public T monitorConfig;

    public abstract String getName();

    public Context getContext() {
        return this.context;
    }

    public T getMonitorConfig() {
        return this.monitorConfig;
    }

    public boolean isOpen() {
        T t2 = this.monitorConfig;
        if (t2 != null && t2.isOpen() && t2.isValid()) {
            return true;
        }
        return false;
    }

    public void updateMonitorConfig(T t2) {
        this.monitorConfig = t2;
    }

    public AbstractC1260740int(Context context) {
        if (getName() != null) {
            Context applicationContext = context.getApplicationContext();
            this.context = applicationContext != null ? applicationContext : context;
            return;
        }
        throw new IllegalArgumentException("monitor name must not be null!");
    }
}
