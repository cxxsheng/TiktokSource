package X;

import com.bytedance.android.ec.model.order.ILogClickBuyButtonCallback;
import com.bytedance.android.shopping.anchorv4.bottom.AppointmentMeta;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ctb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C332280Ctb {
    public final AppointmentMeta LIZ;
    public final AnchorV4VM LIZIZ;
    public final ILogClickBuyButtonCallback LIZJ;

    public C332280Ctb(AppointmentMeta appointmentMeta, AnchorV4VM anchorV4VM, ILogClickBuyButtonCallback iLogClickBuyButtonCallback) {
        Intrinsics.checkNotNullParameter(appointmentMeta, "appointmentMeta");
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.LIZ = appointmentMeta;
        this.LIZIZ = anchorV4VM;
        this.LIZJ = iLogClickBuyButtonCallback;
    }
}
