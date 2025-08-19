package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.0Xcc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856830Xcc implements InterfaceC856850Xce {
    public static final C856830Xcc LIZIZ = new C856830Xcc();
    public static final Set<InterfaceC856850Xce> LIZ = new CopyOnWriteArraySet();

    @Override // X.InterfaceC856850Xce
    public final void onScreenOff() {
        Iterator<InterfaceC856850Xce> it = LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onScreenOff();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.scr1.ScreenStatusListener", "onScreenOff", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // X.InterfaceC856850Xce
    public final void onScreenOn() {
        Iterator<InterfaceC856850Xce> it = LIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onScreenOn();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.os.com.scr1.ScreenStatusListener", "onScreenOn", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
