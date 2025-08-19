package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_illegal_activity_monitor")
/* renamed from: X.01Bt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C335401Bt {

    @Group
    public static final C1315990kF0 LIZ = new C1315990kF0(true, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, false, null, null);

    @JvmStatic
    public static final C1315990kF0 LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1315990kF0 c1315990kF0 = LIZ;
            C1315990kF0 c1315990kF02 = (C1315990kF0) settingsManager.getValueSafely("teen_illegal_activity_monitor", C1315990kF0.class, c1315990kF0);
            if (c1315990kF02 != null) {
                return c1315990kF02;
            }
            return c1315990kF0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com58.tee9.set1.tee34", "g", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
