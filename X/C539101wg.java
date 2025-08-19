package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.jarvis.core.Jarvis;
import com.bytedance.keva.Keva;
import java.util.concurrent.atomic.AtomicBoolean;

@ABKey("enable_jarvis_monitor")
/* renamed from: X.01wg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C539101wg {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        AtomicBoolean atomicBoolean = Jarvis.LIZ;
        Keva.getRepo("ab_repo_cold_boot").storeBoolean("jarvis_enable_ab", ABManager.getInstance().getBooleanValue(true, "enable_jarvis_monitor", 31744, false));
    }
}
