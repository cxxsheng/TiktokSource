package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKEventRecord;
import com.bytedance.ug.sdk.luckycat.api.depend.SDKResultCode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Ref;

/* renamed from: X.18LG, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18LG implements InterfaceC21308618Kj {
    public final /* synthetic */ C18L4 LIZ;
    public final /* synthetic */ Ref.ObjectRef LIZIZ;
    public final /* synthetic */ List LIZJ;
    public final /* synthetic */ SDKEventRecord LIZLLL;

    /* JADX WARN: Type inference failed for: r1v5, types: [T, X.18LK] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, X.18LK] */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, X.18LK] */
    @Override // X.InterfaceC21308618Kj
    public final void LIZ(boolean z, SDKResultCode sDKResultCode, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host:deleteEvent: succeed = ");
        sb.append(z);
        sb.append(", errorCode = ");
        sb.append(sDKResultCode);
        sb.append(", errorMsg = ");
        sb.append(str);
        C1160410gC4.LIZJ("LuckyCatBridge3", StringBuilderCache.release(sb));
        if (!z) {
            this.LIZIZ.element = new C18LK(-10, "msg_calendar_remind_delete_failed");
        }
        if (this.LIZJ.indexOf(this.LIZLLL) == this.LIZJ.size() - 1) {
            if (sDKResultCode == SDKResultCode.NoPermission) {
                this.LIZIZ.element = new C18LK(-6, "msg_permission_denied");
                C21311018Lh.LJIIJ("delete", false);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LuckyCatDeleteCalendarEventMethod$handle$2$3_callback");
                transmitHandler.post(new Runnable() { // from class: X.18LF
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        C18LG c18lg = this.a;
                        c18lg.LIZ.b.LIZ(0, C18LJ.LIZ((C18LK) c18lg.LIZIZ.element), "failed");
                    }
                });
                return;
            }
            Ref.ObjectRef objectRef = this.LIZIZ;
            if (objectRef.element == 0) {
                objectRef.element = new C18LK(0, "");
            }
            C21311018Lh.LJIIJ("delete", true);
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LuckyCatDeleteCalendarEventMethod$handle$2$3_callback");
            transmitHandler2.post(new Runnable() { // from class: X.18LH
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    C18LG c18lg = this.a;
                    c18lg.LIZ.b.LIZ(1, C18LJ.LIZ((C18LK) c18lg.LIZIZ.element), "success");
                }
            });
        }
    }

    public C18LG(C18L4 c18l4, Ref.ObjectRef objectRef, List list, SDKEventRecord sDKEventRecord) {
        this.LIZ = c18l4;
        this.LIZIZ = objectRef;
        this.LIZJ = list;
        this.LIZLLL = sDKEventRecord;
    }
}
