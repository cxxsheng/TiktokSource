package X;

import android.view.View;
import com.bytedance.android.monitor.lynx.LynxMonitor;
import com.bytedance.android.monitor.lynx.config.LynxMonitorConfig;
import com.lynx.tasm.LynxView;
import java.util.WeakHashMap;

/* renamed from: X.1GXh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338061GXh extends C1GYB<C2338211GXw> {
    public final synchronized C2338211GXw LIZJ(LynxView lynxView) {
        return LIZ(lynxView);
    }

    public final synchronized C2338211GXw LIZIZ(LynxView lynxView) {
        C1GYV c1gyvLIZLLL;
        c1gyvLIZLLL = LIZLLL(lynxView);
        ((WeakHashMap) this.LIZ).put(lynxView, c1gyvLIZLLL);
        return (C2338211GXw) c1gyvLIZLLL;
    }

    public final C1GYV LIZLLL(View view) {
        String virtualAID;
        LynxMonitorConfig lynxMonitorConfigLIZ = LynxMonitor.LJIIIIZZ.LIZ.LIZ((LynxView) view);
        C2338211GXw c2338211GXw = new C2338211GXw();
        if (lynxMonitorConfigLIZ == null || (virtualAID = lynxMonitorConfigLIZ.getVirtualAID()) == null) {
            virtualAID = "";
        }
        c2338211GXw.LJFF = virtualAID;
        c2338211GXw.LJIIIZ = 999;
        return c2338211GXw;
    }
}
