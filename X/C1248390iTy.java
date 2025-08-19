package X;

import com.bytedance.helios.api.consumer.EventHandler;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0iTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248390iTy {
    public static final C1248390iTy LIZIZ = new C1248390iTy();
    public final Vector<List<EventHandler>> LIZ;

    public C1248390iTy() {
        Vector<List<EventHandler>> vector = new Vector<>();
        this.LIZ = vector;
        vector.setSize(6);
    }

    public final void LIZ(int i, PrivacyEventLegacy privacyEventLegacy) {
        List<EventHandler> list = this.LIZ.get(i);
        if (list != null && list.size() > 0) {
            Iterator<EventHandler> it = list.iterator();
            while (it.hasNext()) {
                it.next().LIZ(privacyEventLegacy);
            }
        }
    }

    public final void LIZIZ(EventHandler eventHandler, boolean z) {
        synchronized (this) {
            int iStage = eventHandler.stage();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerEventHandler: ");
            sb.append(eventHandler.stage());
            sb.append("->");
            sb.append(eventHandler);
            C1247770iSy.LJ("EventHandler", StringBuilderCache.release(sb));
            List<EventHandler> copyOnWriteArrayList = this.LIZ.get(iStage);
            if (copyOnWriteArrayList == null) {
                copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            }
            if (!z) {
                copyOnWriteArrayList.add(eventHandler);
            } else {
                copyOnWriteArrayList.add(0, eventHandler);
            }
            this.LIZ.set(iStage, copyOnWriteArrayList);
        }
    }
}
