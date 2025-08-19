package X;

import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07do, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1950907do implements C07VH, InterfaceC1644100smD {
    public final InterfaceC1936107bQ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1644100smD
    public final boolean ch() {
        DataCenter dataCenter = (DataCenter) this.a.LIZ().LIZJ(C1936007bP.LIZLLL);
        if (dataCenter != null) {
            return C07NN.LIZLLL(dataCenter).ch();
        }
        return false;
    }

    @Override // X.InterfaceC1644100smD
    public final boolean fq() {
        DataCenter dataCenter = (DataCenter) this.a.LIZ().LIZJ(C1936007bP.LIZLLL);
        if (dataCenter != null) {
            return C07NN.LIZLLL(dataCenter).Dg(PaidSceneEnum.PAID_ROOM, null);
        }
        return false;
    }

    public C1950907do(InterfaceC1936107bQ inst) {
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.a = inst;
    }

    @Override // X.InterfaceC1644100smD
    public final boolean oU0(PaidInteractEntry entry) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        return C07NN.LIZLLL((DataCenter) this.a.LIZ().LIZJ(C1936007bP.LIZLLL)).hg(entry);
    }
}
