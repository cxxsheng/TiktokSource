package X;

import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* renamed from: X.14xf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20476814xf implements InterfaceC1222280hnr {
    public final ConcurrentLinkedQueue<InterfaceC20476514xc> LIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<InterfaceC20478314xu> LIZIZ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<InterfaceC20479214y3> LIZJ = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<InterfaceC20478414xv> LIZLLL = new ConcurrentLinkedQueue<>();
    public final ConcurrentLinkedQueue<InterfaceC20479314y4> LJ = new ConcurrentLinkedQueue<>();
    public final C20473914xC LJFF;
    public final JSONObject LJI;

    @Override // X.InterfaceC1222280hnr
    public final C20473914xC getData() {
        return this.LJFF;
    }

    public final synchronized boolean LIZ(InterfaceC20476514xc interfaceC20476514xc) {
        if (!this.LIZ.contains(interfaceC20476514xc)) {
            this.LIZ.add(interfaceC20476514xc);
            return true;
        }
        return false;
    }

    public final synchronized void LIZIZ(InterfaceC20478414xv interfaceC20478414xv) {
        if (!this.LIZLLL.contains(interfaceC20478414xv)) {
            this.LIZLLL.add(interfaceC20478414xv);
        }
    }

    public final void LIZJ(LuckyCounterTimerStatus luckyCounterTimerStatus) {
        Iterator<InterfaceC20478414xv> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(luckyCounterTimerStatus);
        }
    }

    public C20476814xf(C20473914xC c20473914xC, JSONObject jSONObject) {
        this.LJFF = c20473914xC;
        this.LJI = jSONObject;
    }
}
