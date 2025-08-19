package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.extension.BrowserPreInitExecutor;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0jL3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public /* synthetic */ class C1281300jL3 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[BrowserPreInitExecutor.TaskThreadType.values().length];
        try {
            iArr[BrowserPreInitExecutor.TaskThreadType.UIThread.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ttw.BrowserAsyncInitManager$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BrowserPreInitExecutor.TaskThreadType.AnyThread.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ttw.BrowserAsyncInitManager$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[BrowserPreInitExecutor.TaskThreadType.PreInitFinish.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ttw.BrowserAsyncInitManager$start$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
