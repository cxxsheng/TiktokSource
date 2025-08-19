package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("teen_only_time_lock")
/* renamed from: X.0kDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1314890kDE {

    @Group
    public static final C1314880kDD LIZ = new C1314880kDD(30, true, false, false, true, 120, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"TeenTimeLockActivity", "PermissionActivity", "PluginDialogBlankActivity", "SDKWebActivity", "FaceLiveSDKActivity"}), true, true, false, true);

    @JvmStatic
    public static final C1314880kDD LIZ() {
        try {
            SettingsManager settingsManager = SettingsManager.getInstance();
            C1314880kDD c1314880kDD = LIZ;
            C1314880kDD c1314880kDD2 = (C1314880kDD) settingsManager.getValueSafely("teen_only_time_lock", C1314880kDD.class, c1314880kDD);
            if (c1314880kDD2 != null) {
                return c1314880kDD2;
            }
            return c1314880kDD;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.set1.tee88", "gcon", "java/lang/Exception", ProfileManager.VERSION);
            return LIZ;
        }
    }
}
