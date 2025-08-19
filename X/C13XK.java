package X;

import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.ttvideoengine.TTVideoEngine;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13XK, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13XK {
    public final List<WeakReference<C13XJ>> LIZ = new CopyOnWriteArrayList();

    public final void LIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference.get() == null || ((TTVideoEngine) reference.get()).isReleased()) {
                arrayList.add(reference);
            }
        }
        if (arrayList.size() > 0) {
            ((CopyOnWriteArrayList) this.LIZ).removeAll(arrayList);
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EngineInstanceWatcher:");
        sb.append(((CopyOnWriteArrayList) this.LIZ).size());
        sb.append("[");
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            C13XJ c13xj = (C13XJ) ((Reference) it.next()).get();
            if (c13xj != null) {
                sb.append(c13xj);
                sb.append('#');
                sb.append(c13xj.f.LIZLLL);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(c13xj.getStateStr());
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(c13xj.getPlaybackStateStr());
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        sb.append(']');
        return sb.toString();
    }

    public final void LIZIZ(C13XJ c13xj) {
        LIZ();
        Iterator it = ((CopyOnWriteArrayList) this.LIZ).iterator();
        Reference reference = null;
        while (it.hasNext()) {
            Reference reference2 = (Reference) it.next();
            if (reference2.get() == c13xj) {
                reference = reference2;
            }
        }
        if (reference != null) {
            ((CopyOnWriteArrayList) this.LIZ).remove(reference);
            SimRadar.keyScan("EngineInstanceWatcher", toString(), new Object[0]);
        }
    }
}
