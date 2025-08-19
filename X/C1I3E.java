package X;

import com.bytedance.android.live.core.utils.NetworkUtils;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1I3E, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3E implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C1I3B a;

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        if (this.a.e == null || !NetworkUtils.LJ(C442650HHg.LIZ())) {
            return;
        }
        C1I38 c1i38 = this.a.c;
        c1i38.LJFF = false;
        Iterator it = ((LinkedHashMap) c1i38.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            C1I3A c1i3a = (C1I3A) ((Map.Entry) it.next()).getValue();
            if (c1i3a != null && ((i = c1i3a.e) == 7 || i == 6)) {
                C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
                Task task = c1i3a.f;
                if (task != null) {
                    RunnableC19850812et runnableC19850812etLIZLLL = c19849712eiLIZLLL.LIZLLL.LIZLLL(task);
                    if (runnableC19850812etLIZLLL != null) {
                        runnableC19850812etLIZLLL.LJIILIIL(3, null);
                    }
                } else {
                    c19849712eiLIZLLL.getClass();
                }
                c1i3a.LIZJ(3);
                C1I35 c1i35 = c1i38.LJ;
                if (c1i35 != null) {
                    ((C1I33) c1i35).LJ(c1i3a.LIZ());
                }
                c1i38.LIZJ.clear();
                Iterator it2 = ((LinkedHashMap) c1i38.LIZIZ).entrySet().iterator();
                while (it2.hasNext()) {
                    C1I3A c1i3a2 = (C1I3A) ((Map.Entry) it2.next()).getValue();
                    if (c1i3a2 != null && c1i3a2.e == 3) {
                        c1i38.LIZJ.add(c1i3a2);
                    }
                }
            }
        }
        c1i38.LIZIZ();
    }

    public C1I3E(C1I3B c1i3b) {
        this.a = c1i3b;
    }
}
