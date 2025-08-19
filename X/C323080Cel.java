package X;

import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C323080Cel implements InterfaceC323090Cem {
    public final /* synthetic */ C323060Cej LIZ;

    public final void LIZIZ() {
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.e;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZ("dutyfree_logistics_info_show", false, "", false, null);
        }
    }

    public C323080Cel(C323060Cej c323060Cej) {
        this.LIZ = c323060Cej;
    }

    @Override // X.InterfaceC323090Cem
    public final void LIZ(String receiveType) {
        Intrinsics.checkNotNullParameter(receiveType, "receiveType");
        C326810Ckm c326810Ckm = C326810Ckm.LIZ;
        AnchorV4VM anchorV4VM = this.LIZ.e;
        c326810Ckm.getClass();
        AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
        if (anchorV4TrackerImplLIZIZ != null) {
            anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("logistic_type", receiveType));
            anchorV4TrackerImplLIZIZ.LIZ("dutyfree_logistics_info_click", true, "", false, null);
        }
    }
}
