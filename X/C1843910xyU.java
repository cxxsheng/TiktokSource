package X;

import com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843910xyU extends IMMobEvent {
    public final AbstractC1843920xyV LJI;
    public final AbstractC1843950xyY LJII;

    @Override // com.ss.android.ugc.aweme.im.sdk.utils.report.IMMobEvent, X.InterfaceC1727580uwr
    public final void report() {
        LIZJ("action_type", this.LJI.LIZ);
        LIZJ("enter_position", this.LJII.LIZ);
        super.report();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1843910xyU(AbstractC1843920xyV actionType) {
        super("im_resource_slot", "message", "message_page_inspire_group");
        C1843960xyZ position = new AbstractC1843950xyY() { // from class: X.0xyZ
        };
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(position, "position");
        this.LJI = actionType;
        this.LJII = position;
    }
}
