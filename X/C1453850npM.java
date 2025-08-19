package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.scope.ServiceTransformer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453850npM implements C07VH, ServiceTransformer, InterfaceC1454030npe {
    public final List<InterfaceC1454030npe> a = new ArrayList();

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        ((ArrayList) this.a).clear();
    }

    @Override // X.InterfaceC1454030npe
    public final void LIZLLL() {
        Iterator<InterfaceC1454030npe> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.InterfaceC1454030npe
    public final void LLLLLLLZIL(InterfaceC639050OvE liveStreamCtr) {
        Intrinsics.checkNotNullParameter(liveStreamCtr, "liveStreamCtr");
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            ((InterfaceC1454030npe) it.next()).LLLLLLLZIL(liveStreamCtr);
        }
    }

    @Override // X.InterfaceC1454030npe
    public final void LIZ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ALogger.i("BroadcastInLiveInstanceScope", "BroadcastShellStateDispatcher onRoomReady");
        Iterator<InterfaceC1454030npe> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LIZ(room);
        }
    }

    @Override // com.bytedance.android.scope.MetaService
    public final boolean isInheritable(InterfaceC1530005s7 interfaceC1530005s7, InterfaceC1530005s7 interfaceC1530005s72) {
        return ServiceTransformer.DefaultImpls.isInheritable(this, interfaceC1530005s7, interfaceC1530005s72);
    }

    @Override // com.bytedance.android.scope.ServiceTransformer
    public final <T extends C07VH> T LIZJ(T serviceInst, Class<? extends T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        if (serviceInst instanceof InterfaceC1454030npe) {
            ALogger.i("BroadcastInLiveInstanceScope", "BroadcastShellStateDispatcher transformService");
            ((ArrayList) this.a).add(serviceInst);
        }
        return serviceInst;
    }
}
