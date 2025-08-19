package X;

import com.ss.android.ugc.aweme.legoImp.task.memory.rapheal.BaseManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0ire, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263070ire {
    public final List<BaseManager> LIZ = new ArrayList();

    public final synchronized void LIZ(String str) {
        boolean zEquals;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            BaseManager baseManager = (BaseManager) it.next();
            baseManager.getClass();
            if (BaseManager.LJIIJ() && baseManager.LIZJ) {
                if (str == null) {
                    zEquals = false;
                } else {
                    zEquals = str.equals("AppRaphaelReceiver Force Dump");
                }
                baseManager.LJ(zEquals);
            }
        }
    }
}
