package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.sdk.bridge.model.IBridgeContext;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.18LM, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18LM implements InterfaceC21308618Kj {
    public final /* synthetic */ SDKEventRecord LIZ;
    public final /* synthetic */ C18LK[] LIZIZ;
    public final /* synthetic */ boolean LIZJ;
    public final /* synthetic */ C18LL LIZLLL;

    @Override // X.InterfaceC21308618Kj
    public final void LIZ(boolean z, SDKResultCode sDKResultCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host:deleteEvent: title = [");
        sb.append(this.LIZ.LJIIL());
        sb.append("], succeed = [");
        sb.append(z);
        sb.append("], errorCode = [");
        sb.append(sDKResultCode);
        sb.append("], errorMsg = [");
        sb.append(str);
        sb.append("]");
        C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb));
        if (!z) {
            this.LIZIZ[0] = new C18LK(-10, "msg_calendar_remind_delete_failed");
        }
        if (this.LIZJ) {
            if (sDKResultCode == SDKResultCode.NoPermission) {
                this.LIZIZ[0] = new C18LK(-7, "msg_no_permission");
            }
            final C18LK c18lk = this.LIZIZ[0];
            if (c18lk == null) {
                c18lk = new C18LK(0, "");
            }
            C21311018Lh.LJIIJ("delete", true);
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "LuckyCatCalendarBridge$5$3_callback");
            transmitHandler.post(new Runnable() { // from class: X.18LN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C18LK c18lk2 = c18lk;
                    if (c18lk2 != null && c18lk2.LIZ()) {
                        C18LL c18ll = this.b.LIZLLL;
                        IBridgeContext iBridgeContext = c18ll.b;
                        C18LR c18lr = c18ll.f;
                        C18LK c18lk3 = c18lk;
                        c18lr.getClass();
                        iBridgeContext.callback(C1151830fyE.LIZ(1, C18LR.LIZ(c18lk3), "success"));
                        return;
                    }
                    C18LL c18ll2 = this.b.LIZLLL;
                    IBridgeContext iBridgeContext2 = c18ll2.b;
                    C18LR c18lr2 = c18ll2.f;
                    C18LK c18lk4 = c18lk;
                    c18lr2.getClass();
                    iBridgeContext2.callback(C1151830fyE.LIZ(0, C18LR.LIZ(c18lk4), "failed"));
                }
            });
        }
    }

    public C18LM(C18LL c18ll, SDKEventRecord sDKEventRecord, C18LK[] c18lkArr, boolean z) {
        this.LIZLLL = c18ll;
        this.LIZ = sDKEventRecord;
        this.LIZIZ = c18lkArr;
        this.LIZJ = z;
    }
}
