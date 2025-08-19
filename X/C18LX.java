package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18LX, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18LX implements InterfaceC21308618Kj {
    public final /* synthetic */ C18LV LIZ;

    public C18LX(C18LV c18lv) {
        this.LIZ = c18lv;
    }

    @Override // X.InterfaceC21308618Kj
    public final void LIZ(boolean z, SDKResultCode sDKResultCode, String str) {
        final C18LK c18lk;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host: insertOrUpdate result:succeed = [");
        sb.append(z);
        sb.append("], errorCode = [");
        sb.append(sDKResultCode);
        sb.append("], errorMsg = [");
        sb.append(str);
        sb.append("]");
        C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb));
        if (z) {
            c18lk = new C18LK(0, "");
        } else {
            int i = C21310718Le.LIZ[sDKResultCode.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        c18lk = new C18LK(-100, str);
                    } else {
                        c18lk = new C18LK(-7, "msg_no_permission");
                    }
                } else {
                    c18lk = new C18LK(-1, "msg_param_error");
                }
            } else {
                c18lk = new C18LK(-2, "msg_calendar_account_error");
            }
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyCatCalendarBridge$1$3_callback");
        transmitHandler.post(new Runnable() { // from class: X.18LY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C18LV c18lv = this.b.LIZ;
                IBridgeContext iBridgeContext = c18lv.c;
                C18LR c18lr = c18lv.e;
                C18LK c18lk2 = c18lk;
                c18lr.getClass();
                iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk2), "success"));
            }
        });
        C21311018Lh.LJIIJ("add", true);
    }
}
