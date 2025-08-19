package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0xNj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1821120xNj {
    @JvmStatic
    public final synchronized C1821130xNk LIZ() {
        C1821130xNk c1821130xNk;
        try {
            c1821130xNk = (C1821130xNk) SettingsManager.getInstance().getValue("rtv_interaction_config", C1821130xNk.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.x.im.set1.xrt7", "g", "java/lang/Throwable", ProfileManager.VERSION);
            c1821130xNk = null;
        }
        return c1821130xNk;
    }
}
