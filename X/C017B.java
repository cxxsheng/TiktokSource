package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;

@SettingsKey("search_widget_perf_mob_enable")
/* renamed from: X.017B, reason: invalid class name */
/* loaded from: classes.dex */
public final class C017B {
    @JvmStatic
    public static final boolean LIZ() {
        Object objCreateFailure;
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("search_widget_perf_mob_enable", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.api.abs1.sea349", "ena", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool == null) {
            return true;
        }
        return bool.booleanValue();
    }
}
