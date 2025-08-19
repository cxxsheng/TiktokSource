package X;

import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0zOr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1898700zOr implements InterfaceC1898720zOt {
    public static final C1898700zOr LIZ = new C1898700zOr();
    public static final CopyOnWriteArraySet<InterfaceC1898710zOs> LIZIZ = new CopyOnWriteArraySet<>();

    @Override // X.InterfaceC1898720zOt
    public final void LIZ(InterfaceC1898710zOs listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArraySet<InterfaceC1898710zOs> copyOnWriteArraySet = LIZIZ;
        copyOnWriteArraySet.remove(listener);
        if (copyOnWriteArraySet.isEmpty()) {
            synchronized (C1898700zOr.class) {
                if (copyOnWriteArraySet.isEmpty()) {
                    EventBusWrapper.unregister(LIZ);
                }
            }
        }
    }

    @Override // X.InterfaceC1898720zOt
    public final void LIZIZ(C1898740zOv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArraySet<InterfaceC1898710zOs> copyOnWriteArraySet = LIZIZ;
        if (copyOnWriteArraySet.isEmpty()) {
            synchronized (C1898700zOr.class) {
                if (copyOnWriteArraySet.isEmpty()) {
                    EventBusWrapper.register(LIZ);
                }
                copyOnWriteArraySet.add(listener);
            }
            return;
        }
        copyOnWriteArraySet.add(listener);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onBulletBroadcastEvent(C1225040hsJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Iterator<InterfaceC1898710zOs> it = LIZIZ.iterator();
        while (it.hasNext()) {
            InterfaceC1898710zOs next = it.next();
            if (next != null) {
                next.onBulletBroadcastEvent(event.LIZ, event.LIZIZ);
            }
        }
    }
}
