package X;

import android.app.Activity;
import java.util.function.Consumer;

/* renamed from: X.1Dju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268471Dju extends AbstractC2267601DiV {
    public final /* synthetic */ C2268501Djx a;

    public C2268471Dju(C2268501Djx c2268501Djx) {
        this.a = c2268501Djx;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        C2215191BgA.LIZJ("HH", "onActivityDestroyed, act class name=%s, hash=%s", activity.getLocalClassName(), Integer.valueOf(activity.hashCode()));
        C2268501Djx c2268501Djx = this.a;
        c2268501Djx.LJIIIIZZ = false;
        c2268501Djx.LJFF();
    }

    @Override // X.AbstractC2267601DiV, android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        C2215191BgA.LIZJ("HH", "onActivityPaused, act class name=%s, hash=%s", activity.getLocalClassName(), Integer.valueOf(activity.hashCode()));
        C2268501Djx c2268501Djx = this.a;
        c2268501Djx.LJIIIIZZ = false;
        c2268501Djx.LIZLLL(new Consumer() { // from class: X.1Djw
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C2268501Djx.LIZ(this.LIZ.a, (InterfaceC2268431Djq) obj, false);
            }
        }, null);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        C2215191BgA.LIZJ("HH", "onActivityResumed, act class name=%s, hash=%s", activity.getLocalClassName(), Integer.valueOf(activity.hashCode()));
        C2268501Djx c2268501Djx = this.a;
        c2268501Djx.LJIIIIZZ = true;
        c2268501Djx.LIZLLL(new Consumer() { // from class: X.1Djv
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                C2268501Djx.LIZ(this.LIZ.a, (InterfaceC2268431Djq) obj, true);
            }
        }, null);
    }
}
