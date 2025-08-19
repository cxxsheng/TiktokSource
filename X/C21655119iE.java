package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import org.json.JSONObject;

/* renamed from: X.19iE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21655119iE implements InterfaceC21655219iF {
    public InterfaceC1137080faR LIZ;
    public final ConcurrentLinkedQueue<InterfaceC21655219iF> LIZIZ = new ConcurrentLinkedQueue<>();
    public volatile boolean LIZJ = false;

    public final void LIZJ() {
        if (!this.LIZJ && this.LIZ != null) {
            synchronized (this.LIZIZ) {
                if (this.LIZJ) {
                    return;
                }
                List<InterfaceC21655219iF> listLIZ = this.LIZ.LIZ();
                if (listLIZ != null) {
                    this.LIZIZ.addAll(listLIZ);
                }
                this.LIZJ = true;
            }
        }
    }

    @Override // X.InterfaceC21655219iF
    public final void LIZIZ(long j) {
        LIZJ();
        Iterator<InterfaceC21655219iF> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(j);
        }
    }

    @Override // X.InterfaceC21655219iF
    public final void LIZ(long j, String str, JSONObject jSONObject) {
        LIZJ();
        Iterator<InterfaceC21655219iF> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().LIZ(j, str, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.LogSessionHookNotifier", "onLogSessionTerminate", "java/lang/Exception", ProfileManager.VERSION);
                C21657319ia.LIZ.LJIIJJI("onLogSessionTerminate exception", e, true);
            }
        }
    }

    @Override // X.InterfaceC21655219iF
    public void onLogSessionBatchEvent(long j, String str, JSONObject jSONObject) {
        LIZJ();
        Iterator<InterfaceC21655219iF> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            try {
                it.next().onLogSessionBatchEvent(j, str, jSONObject);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.com.app1.LogSessionHookNotifier", "onLogSessionBatchEvent", "java/lang/Exception", ProfileManager.VERSION);
                C21657319ia.LIZ.LJIIJJI("onLogSessionBatchEvent exception", e, true);
            }
        }
    }
}
