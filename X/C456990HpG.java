package X;

import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HpG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C456990HpG {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Context context) {
        if (Build.VERSION.SDK_INT >= 26 && context != null) {
            try {
                return context.getPackageManager().canRequestPackageInstalls();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.uti.InstPermConfUtil", "canRequestPackageInstalls", "java/lang/Exception", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }
}
