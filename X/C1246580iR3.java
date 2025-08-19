package X;

import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.ruler.base.interfaces.Func;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iR3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246580iR3 implements InterfaceC1248060iTR {
    public static final C1246580iR3 LIZ = new C1246580iR3();

    @Override // X.InterfaceC1248060iTR
    public final String type() {
        return "rule_engine";
    }

    @Override // X.InterfaceC1248070iTS
    public final void onNewSettings(C1248410iU0 c1248410iU0) {
        HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
        InterfaceC1246620iR7 interfaceC1246620iR7 = heliosEnvImpl.LJIJJLI;
        if (interfaceC1246620iR7 != null) {
            interfaceC1246620iR7.LIZJ(new Func() { // from class: X.0i8B
                @Override // com.bytedance.ruler.base.interfaces.Func
                public final Object execute(List<? extends Object> list) {
                    int iIntValue;
                    Integer num;
                    boolean z = false;
                    if (list != null && !list.isEmpty() && (num = (Integer) list.get(0)) != null) {
                        iIntValue = num.intValue();
                    } else {
                        iIntValue = 1;
                    }
                    int i = iIntValue * 1000;
                    C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                    Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                    Long l = c1247950iTG.LJIIIIZZ;
                    if (l != null && System.currentTimeMillis() - l.longValue() > i) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
            });
        }
        HeliosEnvImpl heliosEnvImpl2 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl2, "HeliosEnvImpl.get()");
        InterfaceC1246620iR7 interfaceC1246620iR72 = heliosEnvImpl2.LJIJJLI;
        if (interfaceC1246620iR72 != null) {
            interfaceC1246620iR72.LIZJ(new Func() { // from class: X.0iR5
                @Override // com.bytedance.ruler.base.interfaces.Func
                public final Object execute(List<? extends Object> list) {
                    boolean zLIZLLL = false;
                    if (list != null && !list.isEmpty()) {
                        zLIZLLL = C1246790iRO.LIZLLL(String.valueOf(list.get(0)));
                    }
                    return Boolean.valueOf(zLIZLLL);
                }
            });
        }
        HeliosEnvImpl heliosEnvImpl3 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl3, "HeliosEnvImpl.get()");
        InterfaceC1246620iR7 interfaceC1246620iR73 = heliosEnvImpl3.LJIJJLI;
        if (interfaceC1246620iR73 != null) {
            interfaceC1246620iR73.LJ(new C025X<String>() { // from class: X.0iRH
                @Override // X.C025X
                public final String name() {
                    return "user_region";
                }

                @Override // X.C025X
                public final String getValue() {
                    HeliosEnvImpl heliosEnvImpl4 = HeliosEnvImpl.get();
                    Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl4, "HeliosEnvImpl.get()");
                    String strLJIILLIIL = heliosEnvImpl4.LJIILLIIL();
                    if (strLJIILLIIL == null) {
                        return "";
                    }
                    return strLJIILLIIL;
                }
            });
        }
        HeliosEnvImpl heliosEnvImpl4 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl4, "HeliosEnvImpl.get()");
        InterfaceC1246620iR7 interfaceC1246620iR74 = heliosEnvImpl4.LJIJJLI;
        if (interfaceC1246620iR74 != null) {
            interfaceC1246620iR74.LJ(new C025X<String>() { // from class: X.0iRL
                @Override // X.C025X
                public final String name() {
                    return "top_page";
                }

                @Override // X.C025X
                public final String getValue() {
                    C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                    Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                    String str = c1247950iTG.LIZLLL;
                    Intrinsics.checkExpressionValueIsNotNull(str, "LifecycleMonitor.get().topActivityName");
                    return str;
                }
            });
        }
        HeliosEnvImpl heliosEnvImpl5 = HeliosEnvImpl.get();
        Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl5, "HeliosEnvImpl.get()");
        InterfaceC1246620iR7 interfaceC1246620iR75 = heliosEnvImpl5.LJIJJLI;
        if (interfaceC1246620iR75 != null) {
            interfaceC1246620iR75.LJ(new C025X<String>() { // from class: X.0iRJ
                @Override // X.C025X
                public final String name() {
                    return "last_page";
                }

                @Override // X.C025X
                public final String getValue() {
                    C1247950iTG c1247950iTG = C1247950iTG.LJIILIIL;
                    Intrinsics.checkExpressionValueIsNotNull(c1247950iTG, "LifecycleMonitor.get()");
                    String strLIZLLL = c1247950iTG.LIZLLL();
                    Intrinsics.checkExpressionValueIsNotNull(strLIZLLL, "LifecycleMonitor.get().lastActivityName");
                    return strLIZLLL;
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:168:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0535  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0559 A[LOOP:3: B:53:0x0184->B:241:0x0559, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0568 A[EDGE_INSN: B:262:0x0568->B:245:0x0568 BREAK  A[LOOP:3: B:53:0x0184->B:241:0x0559], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0448 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:271:0x021f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0261  */
    @Override // X.InterfaceC1248060iTR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy r29, final boolean r30) {
        /*
            Method dump skipped, instructions count: 1413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1246580iR3.LIZIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy, boolean):boolean");
    }
}
