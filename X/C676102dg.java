package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;

@SettingsKey("enable_stack_leak_checker")
/* renamed from: X.02dg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C676102dg {
    public static final C1277990jFi LIZ;

    static {
        try {
            LIZ = (C1277990jFi) SettingsManager.getInstance().getValue("enable_stack_leak_checker", C1277990jFi.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.le.ta.SysOptimizerTask$StackLeakCheckerParamSettings", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
