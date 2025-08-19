package X;

import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractTask;
import com.bytedance.android.live.liveinteract.videotalk.quickinteract.QuickInteractWidget;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class RunnableC311290C2a implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ QuickInteractWidget a;

    @Override // java.lang.Runnable
    public final void run() {
        QuickInteractWidget quickInteractWidget;
        InterfaceC311300C2b interfaceC311300C2b;
        if (this.a.a.isEmpty()) {
            return;
        }
        QuickInteractTask quickInteractTask = (QuickInteractTask) CollectionsKt___CollectionsKt.firstOrNull((List) this.a.a);
        if (quickInteractTask == null || ((interfaceC311300C2b = (quickInteractWidget = this.a).c) != null && interfaceC311300C2b.LIZJ(quickInteractTask) == 0)) {
            QuickInteractTask quickInteractTaskRemoveFirst = this.a.a.removeFirst();
            InterfaceC311300C2b interfaceC311300C2b2 = this.a.c;
            if (interfaceC311300C2b2 != null) {
                Intrinsics.checkNotNull(quickInteractTaskRemoveFirst);
                interfaceC311300C2b2.LIZ(quickInteractTaskRemoveFirst);
                return;
            }
            return;
        }
        InterfaceC311300C2b interfaceC311300C2b3 = quickInteractWidget.c;
        if (interfaceC311300C2b3 != null && interfaceC311300C2b3.LIZJ(quickInteractTask) == -1) {
            quickInteractWidget.a.clear();
        }
    }

    public RunnableC311290C2a(QuickInteractWidget quickInteractWidget) {
        this.a = quickInteractWidget;
    }
}
