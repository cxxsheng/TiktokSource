package X;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ark, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class BinderC280170Ark extends Binder {
    public Object a;

    public BinderC280170Ark(Object obj) {
        this.a = obj;
    }

    public static <T> T LIZ(Bundle bundle, String str) {
        IBinder iBinderLIZ = C445490HSe.LIZ(bundle, str);
        try {
            if (iBinderLIZ instanceof BinderC280170Ark) {
                return (T) ((BinderC280170Ark) iBinderLIZ).a;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.uti1.obj4", "unwrad", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
