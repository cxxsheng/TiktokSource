package X;

import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxy;
import com.bytedance.jedi.ext.adapter.internal.JediViewHolderProxyManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DWB, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DWB {
    public final JediViewHolderProxyManager LIZ;
    public final List<JediViewHolderProxy> LIZIZ;

    public final void LIZ() {
        if (((ArrayList) this.LIZIZ).size() == 0) {
            return;
        }
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            JediViewHolderProxy jediViewHolderProxy = (JediViewHolderProxy) it.next();
            if (jediViewHolderProxy != null) {
                this.LIZ.LIZ(jediViewHolderProxy);
            }
        }
        ((ArrayList) this.LIZIZ).clear();
    }

    public C0DWB(JediViewHolderProxyManager manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = new ArrayList();
    }

    public final void LIZIZ(int i, JediViewHolderProxy jediViewHolderProxy) {
        if (i >= 0 && i <= ((ArrayList) this.LIZIZ).size()) {
            if (jediViewHolderProxy != null) {
                if (i < ((ArrayList) this.LIZIZ).size()) {
                    ((ArrayList) this.LIZIZ).set(i, jediViewHolderProxy);
                    return;
                } else {
                    ((ArrayList) this.LIZIZ).add(i, jediViewHolderProxy);
                    return;
                }
            }
            ((ArrayList) this.LIZIZ).add(i, null);
        }
    }
}
