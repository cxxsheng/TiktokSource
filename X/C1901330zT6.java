package X;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0zT6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901330zT6 {
    public static Activity LIZ(Context context) {
        while (context instanceof ContextWrapper) {
            try {
                if (context instanceof Activity) {
                    return (Activity) context;
                }
                context = ((ContextWrapper) context).getBaseContext();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.uti.act52", "getActivityByContext", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
                return null;
            }
        }
        return null;
    }
}
