package X;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.vscore_api.paidlive.IPaidOuterService;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1409490mfo extends AbstractC1409480mfn<C1409860mgP, Object> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C1409860mgP params = (C1409860mgP) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        IPaidOuterService iPaidOuterService = (IPaidOuterService) ServiceManager.getService(IPaidOuterService.class);
        if (iPaidOuterService != null) {
            iPaidOuterService.openPanelInRoom(params.LIZ());
        }
    }
}
