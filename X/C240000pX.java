package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("miniapp_activity_stack_remove")
/* renamed from: X.00pX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C240000pX {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.00pW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            boolean booleanValue = true;
            try {
                booleanValue = SettingsManager.getInstance().getBooleanValue("miniapp_activity_stack_remove", true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.MiniAppActivityStackRemoveSettings", "isEnable_delegate$lambda$1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(booleanValue);
        }
    });
}
