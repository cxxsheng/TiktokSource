package X;

import com.bytedance.applog.monitor.v3.EventStage;
import com.bytedance.applog.monitor.v3.StatsCountKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* renamed from: X.19kA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21667119kA {
    public static final List<String> LJ = Collections.singletonList("AppLogCache");
    public final LinkedList<AbstractC21665319js> LIZ = new LinkedList<>();
    public final LinkedList<String> LIZIZ = new LinkedList<>();
    public volatile int LIZJ = 1000;
    public final C21664919jo LIZLLL;

    public C21667119kA(C21664919jo c21664919jo) {
        this.LIZLLL = c21664919jo;
    }

    public final int LIZIZ(ArrayList<AbstractC21665319js> arrayList) {
        int size;
        synchronized (this.LIZ) {
            size = this.LIZ.size();
            arrayList.addAll(this.LIZ);
            Iterator<AbstractC21665319js> it = this.LIZ.iterator();
            while (it.hasNext()) {
                AbstractC21665319js next = it.next();
                if (next.s > 0) {
                    C21667419kD.LIZIZ(this.LIZLLL.LJJJJL, EventStage.DATA_LIST_ADDED, next);
                }
            }
            this.LIZ.clear();
        }
        return size;
    }

    public final void LIZ(AbstractC21665319js abstractC21665319js) {
        AbstractC21665319js abstractC21665319jsPoll;
        synchronized (this.LIZ) {
            if (this.LIZ.size() > this.LIZJ && (abstractC21665319jsPoll = this.LIZ.poll()) != null) {
                if (abstractC21665319jsPoll.s > 0) {
                    C21667419kD.LIZIZ(this.LIZLLL.LJJJJL, EventStage.CACHE_DROP_BEFORE_HANDLE, abstractC21665319js);
                }
                this.LIZLLL.LJJJJL.LJ(StatsCountKeys.CACHE_DROP_EVENT_COUNT, 1);
                String string = abstractC21665319jsPoll.toString();
                this.LIZLLL.LJJJJL.LJIIJJI("cache drop event", new Throwable(string), false);
                this.LIZLLL.LJJLIL.LJIIJ(0, LJ, "AppLogCache overflow remove data: {}", abstractC21665319jsPoll);
                C20469814wX.LIZJ.LIZ(string);
            }
            this.LIZ.add(abstractC21665319js);
        }
    }
}
