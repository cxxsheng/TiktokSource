package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.vscore_api.paid.PaidInteractEntry;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06j8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1729106j8 {
    public final DataCenter LIZ;
    public final View LIZIZ;
    public long LIZJ;
    public float LIZLLL;
    public final Lazy LJ;

    public final long LIZ() {
        Long totalTimeInContext;
        IReplayInnerProgressService iReplayInnerProgressService = (IReplayInnerProgressService) this.LJ.getValue();
        if (iReplayInnerProgressService != null && (totalTimeInContext = iReplayInnerProgressService.getTotalTimeInContext()) != null) {
            return totalTimeInContext.longValue();
        }
        return 0L;
    }

    public final void LIZIZ() {
        IReplayInnerProgressService iReplayInnerProgressService;
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
        if (interfaceC1819206xfLIZJ != null && !interfaceC1819206xfLIZJ.LJIJ(this.LIZ, PaidInteractEntry.CONTROL_ENTRY_GESTURE)) {
            return;
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.LIZ;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if ((replayDataContextLIZIZ == null || (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null || !value.LIZJ(Boolean.FALSE, Boolean.FALSE, false)) && (iReplayInnerProgressService = (IReplayInnerProgressService) this.LJ.getValue()) != null) {
            iReplayInnerProgressService.onProgressGestureEndTouch();
        }
    }

    public C1729106j8(View view, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = view;
        this.LJ = C18444074d.LIZ(new ALambdaS834S0100000_3(this, 183));
    }
}
