package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.RouteMonitorManager;
import com.ss.android.ugc.route_monitor.impl.biz_event.BizEventDataRecorder;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ic9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1253460ic9 implements InterfaceC1253410ic4 {
    public static final C1253460ic9 b = new C1253460ic9();
    public static final HashMap<String, C1253470icA> a = new HashMap<>();

    public static String LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(RouteMonitorManager.LJIIJJI.LJFF());
        sb.append("_");
        sb.append("route_out_combine_biz_event_data");
        return StringBuilderCache.release(sb);
    }

    public static void LJ() throws JSONException {
        InterfaceC1253430ic6 interfaceC1253430ic6LJIIIZ = C1250900iY1.LIZ().LJIIIZ();
        if (interfaceC1253430ic6LJIIIZ != null) {
            String strLIZLLL = LIZLLL();
            HashMap<String, C1253470icA> map = a;
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, C1253470icA> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue().LIZIZ());
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "routeOutCombineBizEventD…toJSONObject().toString()");
            interfaceC1253430ic6LJIIIZ.LIZ(strLIZLLL, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            return;
        }
        final C1253330ibw c1253330ibw = C1253330ibw.LJ;
        c1253330ibw.LIZLLL.execute(new Runnable() { // from class: X.0icG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                synchronized (c1253330ibw) {
                    c1253330ibw.LIZ = new JSONObject();
                }
            }
        });
        for (Map.Entry<String, C1253470icA> entry2 : a.entrySet()) {
            final String key = entry2.getKey();
            final JSONObject jSONObjectLIZIZ = entry2.getValue().LIZIZ();
            final C1253330ibw c1253330ibw2 = C1253330ibw.LJ;
            c1253330ibw2.getClass();
            if (!TextUtils.isEmpty(key)) {
                c1253330ibw2.LIZLLL.execute(new Runnable() { // from class: X.0icH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        synchronized (c1253330ibw2) {
                            c1253330ibw2.LIZ.put(key, jSONObjectLIZIZ);
                        }
                    }
                });
            }
        }
        final C1253330ibw c1253330ibw3 = C1253330ibw.LJ;
        c1253330ibw3.getClass();
        final Throwable th = new Throwable();
        c1253330ibw3.LIZLLL.execute(new Runnable() { // from class: X.0icI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1253330ibw3.LJIIJ(th);
            }
        });
    }

    @Override // X.InterfaceC1253410ic4
    public final void LJIILIIL(final C1253500icD c1253500icD) {
        C1253330ibw c1253330ibw = C1253330ibw.LJ;
        c1253330ibw.LIZLLL.execute(new Runnable() { // from class: X.0icB
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean z;
                loop0: while (true) {
                    z = false;
                    for (C1253470icA c1253470icA : C1253460ic9.a.values()) {
                        C1253500icD c1253500icD2 = c1253500icD;
                        synchronized (c1253470icA.LIZIZ) {
                            if (c1253470icA.LIZIZ.contains(c1253500icD2)) {
                                if (z) {
                                }
                            } else {
                                c1253470icA.LIZIZ.add(c1253500icD2);
                            }
                        }
                        z = true;
                    }
                }
                if (z) {
                    C1253460ic9.LJ();
                }
            }
        });
    }

    public static void LJIIZILJ(C1253680icV c1253680icV) {
        BizEventDataRecorder bizEventDataRecorder = BizEventDataRecorder.LJ;
        if (!bizEventDataRecorder.LIZLLL().LIZ) {
            return;
        }
        final C1253470icA c1253470icA = new C1253470icA(c1253680icV.LIZ);
        C1253330ibw c1253330ibw = C1253330ibw.LJ;
        c1253330ibw.LIZLLL.execute(new Runnable() { // from class: X.0icF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                HashMap<String, C1253470icA> map = C1253460ic9.a;
                C1253470icA c1253470icA2 = c1253470icA;
                map.put(c1253470icA2.LIZLLL, c1253470icA2);
                C1253460ic9.LJ();
            }
        });
        TransmitHandler transmitHandler = C305600Brf.LIZ;
        C305600Brf.LIZ(new Runnable() { // from class: X.0icE
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C1253470icA c1253470icA2 = c1253470icA;
                C1253330ibw c1253330ibw2 = C1253330ibw.LJ;
                c1253330ibw2.LIZLLL.execute(new Runnable() { // from class: X.0icC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException {
                        C1253470icA c1253470icA3 = c1253470icA2;
                        c1253470icA3.LIZJ = 1;
                        C1250900iY1.LIZ().LJJIII("route_out_monitor_combine_biz_result", c1253470icA3.LIZIZ());
                        C1253460ic9.a.remove(c1253470icA2.LIZLLL);
                        C1253460ic9.LJ();
                    }
                });
            }
        }, bizEventDataRecorder.LIZLLL().LIZLLL);
    }
}
