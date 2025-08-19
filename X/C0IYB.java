package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IYB, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IYB {
    public static final C0IYB LIZ = new C0IYB();
    public static boolean LIZIZ;

    public final synchronized boolean LIZ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        boolean z = true;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.uc.bas1.nat18", "injsrun", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("NativeJsRuntime", "init fail", e);
            z = false;
        }
        if (LIZIZ) {
            return true;
        }
        ((JsRuntimeService) appContext.getService(JsRuntimeService.class)).loadJsRuntime().getOrThrow().prepareEnv(appContext).getOrNull();
        LIZIZ = z;
        return z;
    }
}
