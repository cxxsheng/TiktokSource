package X;

import com.bytedance.applog.ILaunchObserver;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19ka, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21669719ka implements ILaunchObserver {
    public final C21664919jo LIZ;
    public final CopyOnWriteArraySet<ILaunchObserver> LIZIZ = new CopyOnWriteArraySet<>();

    public C21669719ka(C21664919jo c21664919jo) {
        this.LIZ = c21664919jo;
    }

    @Override // com.bytedance.applog.ILaunchObserver
    public final void onLaunch(long j, String str, boolean z) {
        Iterator<ILaunchObserver> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLaunch(j, str, z);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.app1.hol.LaunchObserverHolder", "onLaunch", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZ.LJJLIL.LJIILLIIL(Collections.singletonList("LaunchObserverHolder"), "invoke onLaunch callback failed", th, new Object[0]);
            }
        }
    }
}
