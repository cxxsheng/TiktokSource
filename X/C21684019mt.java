package X;

import android.app.Application;
import android.content.Context;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.ss.android.statistic.Configuration;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* renamed from: X.19mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21684019mt {
    public static int LJIIIZ = 50;
    public static volatile boolean LJIIJ;
    public static boolean LJIIJJI;
    public static int LJIIL;
    public final Map<String, C18GO> LIZ = new ConcurrentHashMap();
    public final List<InterfaceC21684919n2> LIZIZ = new CopyOnWriteArrayList();
    public final C19889012l3 LIZJ = new C19889012l3();
    public final AtomicBoolean LIZLLL = new AtomicBoolean(false);
    public final Queue<C1104700ekD> LJ = new LinkedList();
    public Application LJFF;
    public Configuration LJI;
    public final C21684719n0 LJII;
    public final C21684619mz LJIIIIZZ;

    public C21684019mt() {
        C21684719n0 c21684719n0 = new C21684719n0();
        this.LJII = c21684719n0;
        this.LJIIIIZZ = new C21684619mz(c21684719n0, this);
    }

    public final void LJFF() {
        LinkedList linkedList;
        synchronized (this.LJ) {
            linkedList = new LinkedList(this.LJ);
            ((LinkedList) this.LJ).clear();
        }
        while (!linkedList.isEmpty()) {
            LJ((C1104700ekD) linkedList.poll());
        }
    }

    public final void LIZIZ(Context context) {
        if (!this.LIZLLL.get()) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZJ.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21684819n1) it.next()).LIZ(context);
        }
    }

    public final void LIZ(C1104700ekD c1104700ekD) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            if (!((InterfaceC21684919n2) it.next()).LIZIZ(c1104700ekD)) {
                return;
            }
        }
        for (C18GO c18go : ((ConcurrentHashMap) this.LIZ).values()) {
            Iterator it2 = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            while (true) {
                if (it2.hasNext()) {
                    InterfaceC21684919n2 interfaceC21684919n2 = (InterfaceC21684919n2) it2.next();
                    c18go.getId();
                    if (!interfaceC21684919n2.LIZ(c1104700ekD, "applog")) {
                        break;
                    }
                } else {
                    c18go.LIZ(c1104700ekD);
                    break;
                }
            }
        }
    }

    public final void LJ(C1104700ekD c1104700ekD) {
        int i = LJIIL;
        if (i == 1) {
            LIZ(c1104700ekD);
            return;
        }
        if (i == 2 && Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            LIZ(c1104700ekD);
            return;
        }
        if (LJIIJ) {
            C21684719n0 c21684719n0 = this.LJII;
            boolean zOffer = c21684719n0.LIZIZ.offer(c1104700ekD);
            if (!c21684719n0.LIZ && c21684719n0.LIZIZ.size() > LJIIIZ) {
                c21684719n0.LIZIZ.poll();
            }
            if (zOffer) {
                C21684619mz c21684619mz = this.LJIIIIZZ;
                if (c21684619mz.LIZ && !c21684619mz.LIZIZ) {
                    c21684619mz.LIZIZ = true;
                    ThreadMethodProxy.start(new TransmitThread(new RunnableC21684119mu(c21684619mz), "async_report_log"));
                    return;
                }
                return;
            }
        }
        synchronized (this.LJ) {
            if (!this.LIZLLL.get()) {
                ((LinkedList) this.LJ).offer(c1104700ekD);
                if (((LinkedList) this.LJ).size() > LJIIIZ) {
                    ((LinkedList) this.LJ).poll();
                }
                return;
            }
            LIZ(c1104700ekD);
        }
    }

    public final void LIZJ(Context context, String str) {
        if (!this.LIZLLL.get()) {
            return;
        }
        C19889012l3 c19889012l3 = this.LIZJ;
        int iHashCode = context.hashCode();
        Iterator it = ((ArrayList) c19889012l3.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC21684819n1) it.next()).onResume(context, str, iHashCode);
        }
    }

    public final void LIZLLL(Long l, Long l2, String str, String str2, String str3, JSONObject jSONObject) {
        HashMap map = new HashMap();
        if (str != null) {
            map.put("category", str);
        }
        if (str3 != null) {
            map.put("label", str3);
        }
        if (l != null) {
            map.put("value", l);
        }
        if (l2 != null) {
            map.put("ext_value", l2);
        }
        if (jSONObject != null) {
            map.put("ext_json", jSONObject);
        }
        LJ(new C1104700ekD(str2, map, 9));
    }
}
