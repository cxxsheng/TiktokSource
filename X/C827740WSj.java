package X;

import android.content.Context;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C827740WSj {
    public static final WindowManager LIZ(Context context) {
        try {
            Object systemService = context.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            return (WindowManager) systemService;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.os.com.ut.ap.ContextExtensionsKt", "getWindowManagerFrom", "java/lang/RuntimeException", ProfileManager.VERSION);
            return null;
        }
    }
}
