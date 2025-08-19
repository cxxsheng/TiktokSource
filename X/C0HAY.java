package X;

import android.app.Application;
import com.bytedance.common.push.ActivityLifecycleObserver;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0HAY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HAY {
    public static volatile Application LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static void LIZ(Application application) {
        if (application == null) {
            C0HZA.LJFF("AppProvider", "AppProvider.initApp: application is null！！", new Throwable());
        } else {
            if (LIZIZ.getAndSet(true)) {
                return;
            }
            LIZ = application;
            LIZ.registerActivityLifecycleCallbacks(ActivityLifecycleObserver.getIns());
        }
    }
}
