package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.01VY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01VY {
    public static final /* synthetic */ int LIZ = 0;

    static {
        try {
            Result.m1866constructorimpl(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ies.sve_debug.SVEDebugInstance"));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.sve_core.deb.SvePluginHook", "initDebugger", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
