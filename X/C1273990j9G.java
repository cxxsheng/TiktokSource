package X;

import Y.ARunnableS41S1000000_27;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("scalpel_probe_perf_config")
/* renamed from: X.0j9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1273990j9G {
    @JvmStatic
    public static final void LIZ() {
        try {
            String jsonStr = SettingsManager.getInstance().getStringValue("scalpel_probe_perf_config", "{}");
            if (!Intrinsics.areEqual(jsonStr, "{}")) {
                Intrinsics.checkNotNull(jsonStr);
                Intrinsics.checkNotNullParameter(jsonStr, "jsonStr");
                Lazy lazy = ScalpelPerfConfigManager.LIZ;
                C0ITO.LIZ.LIZ().post(new ARunnableS41S1000000_27(jsonStr, 3));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set1.sca58", "u", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
