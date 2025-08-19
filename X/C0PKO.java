package X;

import android.os.SystemClock;
import com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService;
import com.bytedance.android.live.browser.jsbridge.base.GameGetExplainCardEnterDataResultModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS97S0100100_15;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PKO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PKO extends C0Q0F<C0PKR, GameGetExplainCardEnterDataResultModel> {
    public final void LJIIIIZZ(long j, String str) {
        List<String> pendingIntroduceCardMessage;
        GameGetExplainCardEnterDataResultModel gameGetExplainCardEnterDataResultModel = new GameGetExplainCardEnterDataResultModel();
        gameGetExplainCardEnterDataResultModel.LIZ(GameGetExplainCardEnterDataResultModel.Code.Success);
        C0PKP c0pkp = new C0PKP();
        c0pkp.LIZIZ(Boolean.FALSE);
        IGameCpLiveOuterService iGameCpLiveOuterService = (IGameCpLiveOuterService) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (iGameCpLiveOuterService != null) {
            pendingIntroduceCardMessage = iGameCpLiveOuterService.getPendingIntroduceCardMessage();
        } else {
            pendingIntroduceCardMessage = null;
        }
        c0pkp.LIZ(pendingIntroduceCardMessage);
        gameGetExplainCardEnterDataResultModel.LIZIZ(c0pkp);
        gameGetExplainCardEnterDataResultModel.LIZJ(str);
        finishWithResult(gameGetExplainCardEnterDataResultModel);
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("jsbName", "game.getExplainCardEnterData"), TuplesKt.to("status", "fail"), TuplesKt.to(MiPushCommandMessage.KEY_REASON, str), TuplesKt.to("jsbDuration", String.valueOf(SystemClock.elapsedRealtime() - j))));
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C0PKR params = (C0PKR) obj;
        String str = "";
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            interfaceC19606011gV.reportJsbInvokeEvent(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("jsbName", "game.getExplainCardEnterData"), TuplesKt.to("status", "start")));
        }
        try {
            String strLIZ = params.LIZ();
            if (strLIZ == null) {
                strLIZ = "";
            }
            InterfaceC19606011gV interfaceC19606011gV2 = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
            if (interfaceC19606011gV2 != null) {
                interfaceC19606011gV2.getIntroduceCardEnterData(strLIZ, new ALambdaS97S0100100_15(this, jElapsedRealtime, 0));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.GameGetExplainCardEnterDataMethod", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            LJIIIIZZ(jElapsedRealtime, str);
        }
    }
}
