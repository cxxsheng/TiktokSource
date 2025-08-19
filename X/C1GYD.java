package X;

import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.lynx.tasm.LynxView;
import java.util.Map;
import java.util.WeakHashMap;

/* renamed from: X.1GYD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GYD {
    public final Map<LynxView, LynxMonitorConfig> LIZ = new WeakHashMap();

    public final LynxMonitorConfig LIZ(LynxView lynxView) {
        return (LynxMonitorConfig) ((WeakHashMap) this.LIZ).get(lynxView);
    }
}
