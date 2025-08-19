package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* renamed from: X.18Kv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21309818Kv implements InterfaceC21308618Kj {
    public final /* synthetic */ RunnableC21309718Ku LIZ;
    public final /* synthetic */ SDKEventRecord LIZIZ;
    public final /* synthetic */ List LIZJ;

    public C21309818Kv(RunnableC21309718Ku runnableC21309718Ku, SDKEventRecord sDKEventRecord, List list) {
        this.LIZ = runnableC21309718Ku;
        this.LIZIZ = sDKEventRecord;
        this.LIZJ = list;
    }

    @Override // X.InterfaceC21308618Kj
    public final void LIZ(boolean z, final SDKResultCode sDKResultCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host:delete result:title = ");
        sb.append(this.LIZIZ.LJIIL());
        sb.append(",  succeed = ");
        sb.append(z);
        sb.append(", errorCode = ");
        sb.append(sDKResultCode);
        sb.append(", errorMsg = ");
        sb.append(str);
        C1160410gC4.LIZJ("LuckyCatDeleteCalendarEventMethod", StringBuilderCache.release(sb));
        if (this.LIZJ.indexOf(this.LIZIZ) == this.LIZJ.size() - 1) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyCatRemoveCalendarEventXBridge$handle$1$1_callback");
            transmitHandler.post(new Runnable() { // from class: X.18Kw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    if (sDKResultCode == SDKResultCode.NoPermission) {
                        this.a.LIZ.b.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
                        return;
                    }
                    C21311018Lh.LJIIJ("delete", true);
                    InterfaceC21309418Kr interfaceC21309418Kr = this.a.LIZ.b;
                    new C19917712pg();
                    interfaceC21309418Kr.onSuccess();
                }
            });
        }
    }
}
