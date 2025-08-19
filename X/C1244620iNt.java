package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.TMInjection;
import com.bytedance.timonbase.report.TMDataCollector;
import com.google.gson.JsonElement;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iNt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1244620iNt {
    public static C1244610iNs LIZ;

    public static C1244610iNs LIZ() {
        try {
            return (C1244610iNs) TMInjection.LIZ().fromJson((JsonElement) C1243460iM1.LIZ("scene_config"), C1244610iNs.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.timonbase.sce.con1.SenseConfigManager", "getSenseConfig", "java/lang/Exception", ProfileManager.VERSION);
            TMDataCollector.INSTANCE.reportException("", e, "getSenseConfig failed", MapsKt__MapsKt.emptyMap(), false);
            return null;
        }
    }
}
