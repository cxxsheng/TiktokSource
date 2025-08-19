package X;

import O.O;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.xplay.XplayMessage;
import com.bytedance.android.live.broadcast.xplay.XplayMessageType;
import com.bytedance.android.live.broadcastgame.xplay.XplayLog;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0oRs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477730oRs implements IXplayMessageInterface.ReceiveMsgListener {
    public IXplayMessageInterface a;
    public final HashMap<XplayMessageType, InterfaceC1477990oSI> b = new HashMap<>();

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface.ReceiveMsgListener
    public final void onReceiveExitGameRequest() {
        XplayLog.LIZ("XplayMessageManager", "onReceiveExitGameRequest");
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface.ReceiveMsgListener
    public final void onReceiveCustomMsg(String str) {
        Object objCreateFailure;
        XplayLog.LIZJ("XplayMessageManager", O.C("onReceiveCustomMsg: ", str));
        try {
            objCreateFailure = (XplayMessage) GsonHelper.get().fromJson(str, XplayMessage.class);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.xpl.mes.XplayMessageManager", "orec1cusms", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            XplayLog.LIZIZ("XplayMessageManager", thM1869exceptionOrNullimpl.toString());
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        XplayMessage xplayMessage = (XplayMessage) objCreateFailure;
        if (xplayMessage == null) {
            XplayLog.LIZIZ("XplayMessageManager", "message receive null!");
            return;
        }
        InterfaceC1477990oSI interfaceC1477990oSI = this.b.get(XplayMessageType.Companion.findType(xplayMessage.getAction()));
        if (interfaceC1477990oSI == null) {
            XplayLog.LIZJ("XplayMessageManager", O.C("no listener, message: ", xplayMessage.getAction()));
        } else {
            interfaceC1477990oSI.LIZ(xplayMessage);
        }
    }
}
