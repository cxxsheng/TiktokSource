package X;

import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.preview.inter.BroadcastLiveStreamPool;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C672430QJa extends AbstractC1444980nb3 {
    public InterfaceC1447920nfn LIZ;

    @Override // X.AbstractC1444980nb3
    public final String LIZJ() {
        return "AnchorResolutionMonitorWidget";
    }

    @Override // X.C0QKM
    public final C0QKL LIZIZ() {
        return new C0QKL() { // from class: X.0QJZ
            @Override // X.C0QKL
            public final boolean LIZIZ() {
                return C0PM4.LIZ.getValue().getLive_anchor_clarity_open();
            }

            @Override // X.C0QKL
            public final <T extends InterfaceC1445080nbD> Widget LIZ(T t2) {
                InterfaceC639450Ovs liveStream = BroadcastLiveStreamPool.LJ().getLiveStream();
                InterfaceC1447920nfn interfaceC1447920nfn = this.LIZ.LIZ;
                if (interfaceC1447920nfn == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("broadcastRoomCoreService");
                    interfaceC1447920nfn = null;
                }
                Intrinsics.checkNotNull(liveStream);
                C647720PLz c647720PLzLJII = interfaceC1447920nfn.LJII(liveStream);
                if (t2 != null) {
                    c647720PLzLJII.Kg(t2);
                }
                return c647720PLzLJII;
            }
        };
    }

    public C672430QJa() {
        BroadcastService.Companion.getClass();
        InterfaceC1447920nfn interfaceC1447920nfn = ((C1454900nr3) BroadcastService.diComponent).LIZ().LIZ.LJ.get();
        Intrinsics.checkNotNullParameter(interfaceC1447920nfn, "<set-?>");
        this.LIZ = interfaceC1447920nfn;
    }
}
