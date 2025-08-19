package X;

import android.app.Activity;
import android.os.Bundle;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419540mw1 extends C18567078w {
    public static final C1419540mw1 a = new C1419540mw1();
    public static final LinkedList<Integer> b = new LinkedList<>();
    public static int c;

    @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        b.remove(Integer.valueOf(activity.hashCode()));
    }

    @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.hashCode() == c) {
            GlobalHandler.LJFF(new Runnable() { // from class: X.0mw0
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
                    C1887107Ko.LIZ().LIZIZ(C1419540mw1.a);
                }
            });
            b.clear();
        }
    }

    @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        LinkedList<Integer> linkedList = b;
        linkedList.remove(Integer.valueOf(activity.hashCode()));
        linkedList.add(Integer.valueOf(activity.hashCode()));
    }
}
