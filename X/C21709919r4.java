package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.extension.BrowserPreInitExecutor;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.19r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public /* synthetic */ class C21709919r4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BrowserPreInitExecutor.PreInitAction.values().length];
        LIZ = iArr;
        try {
            iArr[BrowserPreInitExecutor.PreInitAction.START.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.ENSURE_FACTORY_PROVIDER_CREATE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.CREATE_BROWSER_UI_EXECUTOR.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.INIT_BROWSER_DEPENDENCIES.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.PRE_INIT_BROWSER_PROCESS.ordinal()] = 5;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.FAILED_FINISH.ordinal()] = 6;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            LIZ[BrowserPreInitExecutor.PreInitAction.SUCCESS_FINISH.ordinal()] = 7;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.ly.we.ext1.BrowserPreInitExecutor$6", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
    }
}
