package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("mp_visit_setting")
/* renamed from: X.01Id, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C352001Id {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new Function0() { // from class: X.01Ic
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            try {
                return (C358201Kn) SettingsManager.getInstance().getValue("mp_visit_setting", C358201Kn.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pro15.MPVisitSetting", "config_delegate$lambda$0", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });
}
