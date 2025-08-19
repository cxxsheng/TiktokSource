package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.bytedance.ug.sdk.luckycat.container.jsb.xbridge.calendar.model.CalendarErrorCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18KN, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18KN implements InterfaceC21308618Kj {
    public final /* synthetic */ C18KO LIZ;

    public C18KN(C18KO c18ko) {
        this.LIZ = c18ko;
    }

    @Override // X.InterfaceC21308618Kj
    public final void LIZ(final boolean z, final SDKResultCode sDKResultCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host:insertOrUpdate result: succeed = ");
        sb.append(z);
        sb.append(", errorCode = ");
        sb.append(sDKResultCode);
        sb.append(", errorMsg = ");
        sb.append(str);
        C1160410gC4.LIZJ("LuckyCatAddCalendarEventMethod", StringBuilderCache.release(sb));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCatAddCalendarEventXBridge$handle$1$2_callback");
        transmitHandler.post(new Runnable() { // from class: X.18KM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    C18KG c18kg = this.a.LIZ.b;
                    new C19917312pc();
                    c18kg.onSuccess("create calendar success!");
                    return;
                }
                int i = C18L3.LIZ[sDKResultCode.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            this.a.LIZ.b.onFailure(CalendarErrorCode.Failed.getValue(), "create calendar failed!");
                            return;
                        } else {
                            this.a.LIZ.b.onFailure(CalendarErrorCode.InvalidParameter.getValue(), "create calendar failed!");
                            return;
                        }
                    }
                    this.a.LIZ.b.onFailure(CalendarErrorCode.NoAccount.getValue(), "create calendar failed!");
                    return;
                }
                this.a.LIZ.b.onFailure(CalendarErrorCode.UnauthorizedAccess.getValue(), "no permissions");
            }
        });
    }
}
