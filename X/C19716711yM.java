package X;

import com.bytedance.android.livesdkapi.service.gamecp.IGamecpDependService;
import com.bytedance.android.livesdkapi.service.gamecp.IHybridService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11yM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19716711yM implements C18BO {
    public final /* synthetic */ InterfaceC19716911yO LIZ;

    public C19716711yM(C19716311yI c19716311yI) {
        this.LIZ = c19716311yI;
    }

    @Override // X.C18BO
    public final void onRawSuccess(JSONObject result) {
        Intrinsics.checkNotNullParameter(result, "result");
        InterfaceC19716911yO interfaceC19716911yO = this.LIZ;
        if (interfaceC19716911yO != null) {
            interfaceC19716911yO.onRawSuccess(result);
        }
    }

    @Override // X.C18BO
    public final void sendEvent(JSONObject eventData) {
        IHybridService hybridService;
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        IGamecpDependService iGamecpDependServiceGamecpDependService = LiveOuterService.LLLLLLIL().getLive().gamecpDependService();
        if (iGamecpDependServiceGamecpDependService != null && (hybridService = iGamecpDependServiceGamecpDependService.getHybridService()) != null) {
            hybridService.sendEventToAllJsBridges("notification", eventData);
        }
    }
}
