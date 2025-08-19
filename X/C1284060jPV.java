package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.CommonEventDelivererLancet;
import java.util.Set;
import org.json.JSONObject;

/* renamed from: X.0jPV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1284060jPV {
    public static boolean LIZ;
    public static volatile C432701fW LIZIZ;
    public static volatile boolean LIZJ;
    public static final C1284070jPW<InterfaceC1283950jPK> LIZLLL;
    public static boolean LJ;
    public static InterfaceC1284100jPZ LJFF;

    public static synchronized void LJIIIIZZ(C432701fW c432701fW) {
        LIZ(c432701fW);
    }

    static {
        C1284070jPW<InterfaceC1283950jPK> c1284070jPW = new C1284070jPW<>(1000);
        LIZLLL = c1284070jPW;
        LJ = true;
        c1284070jPW.LIZJ = new InterfaceC1284090jPY<InterfaceC1283950jPK>() { // from class: X.0jPX
        };
    }

    public static synchronized void LIZIZ() {
        InterfaceC1267570iyu interfaceC1267570iyu;
        if (!LIZJ && (interfaceC1267570iyu = (InterfaceC1267570iyu) C1283360jON.LIZ(InterfaceC1267570iyu.class)) != null) {
            LJIIIIZZ(interfaceC1267570iyu.getConfig());
            LIZJ = true;
        }
    }

    public static void LJI(C1284110jPa c1284110jPa) {
        if (C1284350jPy.LIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trace_data:");
            sb.append(c1284110jPa.toJsonObject());
            C1284320jPv.LIZ("APM-CommonEvent", StringBuilderCache.release(sb));
        }
        C1283930jPI.LIZ(c1284110jPa);
    }

    public static void LIZ(C432701fW c432701fW) {
        CommonEventDelivererLancet.theConfig = c432701fW;
        synchronized (C1284060jPV.class) {
            if (c432701fW != null) {
                if (LIZIZ != c432701fW) {
                    if (C1284350jPy.LIZ()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("updateConfig ");
                        sb.append(c432701fW);
                        C1284320jPv.LIZ("APM-CommonEvent", StringBuilderCache.release(sb));
                    }
                    LIZIZ = c432701fW;
                    while (true) {
                        C1284070jPW<InterfaceC1283950jPK> c1284070jPW = LIZLLL;
                        if (!c1284070jPW.LIZ()) {
                            InterfaceC1283950jPK interfaceC1283950jPKLIZIZ = c1284070jPW.LIZIZ();
                            if (interfaceC1283950jPKLIZIZ instanceof C1284030jPS) {
                                LJ((C1284030jPS) interfaceC1283950jPKLIZIZ);
                            } else if (interfaceC1283950jPKLIZIZ instanceof C1284050jPU) {
                                LIZLLL((C1284050jPU) interfaceC1283950jPKLIZIZ);
                            }
                        } else {
                            return;
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(X.C1284050jPU r5) {
        /*
            if (r5 != 0) goto L3
            return
        L3:
            X.01fW r0 = X.C1284060jPV.LIZIZ
            java.lang.String r3 = "APM-CommonEvent"
            if (r0 != 0) goto L2b
            X.0jPW<X.0jPK> r0 = X.C1284060jPV.LIZLLL
            r0.LIZJ(r5)
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L27
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Cached CommonLog: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r3, r0)
        L27:
            LIZIZ()
            return
        L2b:
            X.0jPZ r1 = X.C1284060jPV.LJFF
            r4 = 0
            if (r1 == 0) goto L68
            org.json.JSONObject r0 = r5.LIZIZ
            X.0jPb r1 = (X.C1284120jPb) r1
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L68
            X.0jPZ r1 = X.C1284060jPV.LJFF
            org.json.JSONObject r0 = r5.LIZIZ
            X.0jPb r1 = (X.C1284120jPb) r1
            r1.LIZIZ(r0)
        L43:
            org.json.JSONObject r0 = r5.LIZIZ
            org.json.JSONObject r0 = X.C1267400iyd.LJII(r0)
            r5.LIZIZ = r0
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L64
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Sampled CommonLog:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r3, r0)
        L64:
            X.C1283930jPI.LIZ(r5)
        L67:
            return
        L68:
            X.01fW r2 = X.C1284060jPV.LIZIZ
            java.lang.String r1 = r5.LIZ
            org.json.JSONObject r0 = r5.LIZIZ
            boolean r0 = r2.LIZ(r1, r0)
            if (r0 != 0) goto L43
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L67
            org.json.JSONObject r0 = r5.LIZIZ
            org.json.JSONObject r0 = X.C1267400iyd.LJII(r0)
            r5.LIZIZ = r0
            java.lang.String r1 = r5.LIZ
            org.json.JSONObject r0 = r5.toJsonObject()
            X.C1284380jQ1.onReceivedEvent(r1, r0, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "UnSampled CommonLog:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r3, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284060jPV.LIZLLL(X.0jPU):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C1284030jPS r4) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            X.01fW r0 = X.C1284060jPV.LIZIZ
            java.lang.String r2 = "APM-CommonEvent"
            if (r0 != 0) goto L2b
            X.0jPW<X.0jPK> r0 = X.C1284060jPV.LIZLLL
            r0.LIZJ(r4)
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L27
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "cached CommonEvent:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r2, r0)
        L27:
            LIZIZ()
            return
        L2b:
            X.0jPZ r1 = X.C1284060jPV.LJFF
            r3 = 0
            if (r1 == 0) goto L63
            org.json.JSONObject r0 = r4.LJFF
            X.0jPb r1 = (X.C1284120jPb) r1
            boolean r0 = r1.LIZ(r0)
            if (r0 == 0) goto L63
            X.0jPZ r1 = X.C1284060jPV.LJFF
            org.json.JSONObject r0 = r4.LJFF
            X.0jPb r1 = (X.C1284120jPb) r1
            r1.LIZIZ(r0)
        L43:
            r4.LIZ()
            X.C1283930jPI.LIZ(r4)
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L62
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Sampled CommonEvent:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r2, r0)
        L62:
            return
        L63:
            X.01fW r0 = X.C1284060jPV.LIZIZ
            java.lang.String r1 = r4.LIZ
            java.util.Set<java.lang.String> r0 = r0.LIZ
            if (r0 == 0) goto L72
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L72
            goto L43
        L72:
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L8b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "UnSampled CommonEvent:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1284320jPv.LIZ(r2, r0)
        L8b:
            boolean r0 = X.C1284350jPy.LIZ()
            if (r0 == 0) goto L62
            r4.LIZ()
            java.lang.String r1 = "service_monitor"
            org.json.JSONObject r0 = r4.toJsonObject()
            X.C1284380jQ1.onReceivedEvent(r1, r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1284060jPV.LJ(X.0jPS):void");
    }

    public static void LIZJ(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str)) {
            if (C1284350jPy.LIZ()) {
                C1284320jPv.LIZ("APM-CommonEvent", "logType must be not empty");
                return;
            }
            return;
        }
        LIZLLL(new C1284050jPU(str, jSONObject));
    }

    public static boolean LJII(String str, Boolean bool, JSONObject jSONObject) {
        if (!LIZ || LIZIZ == null || TextUtils.isEmpty(str)) {
            return false;
        }
        InterfaceC1284100jPZ interfaceC1284100jPZ = LJFF;
        if (interfaceC1284100jPZ != null && ((C1284120jPb) interfaceC1284100jPZ).LIZ(jSONObject)) {
            ((C1284120jPb) LJFF).LIZIZ(jSONObject);
            return false;
        }
        if (bool.booleanValue()) {
            Set<String> set = LIZIZ.LIZ;
            if (set != null && set.contains(str)) {
                return false;
            }
        } else if (LIZIZ.LIZ(str, jSONObject)) {
            return false;
        }
        return true;
    }

    public static void LJFF(String str, int i, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        LJ(new C1284030jPS(str, i, null, jSONObject, jSONObject2, jSONObject3));
    }
}
