package X;

import com.bytedance.android.live.recharge.utils.RechargeMonitorService;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0siS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1641770siS {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(boolean z, long j, Throwable th) throws JSONException {
        String serviceName = RechargeMonitorService.TTLIVE_CHARGE_CHARGE_PACKAGE_API.getServiceName();
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        int i = !z ? 1 : 0;
        c1641780siT.LIZIZ.put("status_code", String.valueOf(i));
        c1641780siT.LIZ.put("status_code", String.valueOf(i));
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        c406200FpX.LIZ("duration", Long.valueOf(j));
        if (th != null) {
            c406200FpX.LIZ("error_code", Integer.valueOf(C21236917wy.LIZ(th)));
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            c406200FpX.LIZ("error_msg", message);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(serviceName, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }

    public static void LIZIZ(boolean z, RechargeMonitorService service, Map extra, Throwable th) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(extra, "extra");
        if (th != null) {
            extra.put("error_code", Integer.valueOf(C21236917wy.LIZ(th)));
            String message = th.getMessage();
            if (message == null) {
                message = th.toString();
            }
            extra.put("error_msg", message);
        }
        String serviceName = service.getServiceName();
        C1640980shB c1640980shB = new C1640980shB();
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        int i = !z ? 1 : 0;
        c1641780siT.LIZIZ.put("status_code", String.valueOf(i));
        c1641780siT.LIZ.put("status_code", String.valueOf(i));
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        for (Map.Entry entry : extra.entrySet()) {
            c406200FpX.LIZ((String) entry.getKey(), entry.getValue().toString());
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT2 = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(serviceName, c1641780siT2.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT2.LIZJ);
    }
}
