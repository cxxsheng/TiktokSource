package X;

import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0skE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1642870skE {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String eventName, JSONObject category, JSONObject extra) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C946760adT.LIZIZ(category, "status", 0);
        C1640980shB c1640980shB = new C1640980shB();
        c1640980shB.LIZLLL.LIZ(EventModule.RECHARGE);
        C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
        Iterator<String> itKeys = extra.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNull(next);
            Object obj = extra.get(next);
            Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
            c406200FpX.LIZ(next, obj);
        }
        InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
        C1641780siT c1641780siT = c1640980shB.LIZLLL;
        interfaceC1639920sfT.vi(eventName, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
    }
}
