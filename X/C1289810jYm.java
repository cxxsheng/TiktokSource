package X;

import com.bytedance.apm.agent.instrumentation.io.StreamCompleteEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0jYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1289810jYm {
    public boolean LIZ;
    public final ArrayList<InterfaceC1289820jYn> LIZIZ = new ArrayList<>();

    public final boolean LIZIZ() {
        boolean z;
        synchronized (this) {
            z = this.LIZ;
        }
        return z;
    }

    public final List<InterfaceC1289820jYn> LIZ() {
        ArrayList arrayList;
        synchronized (this.LIZIZ) {
            arrayList = new ArrayList(this.LIZIZ);
            this.LIZIZ.clear();
        }
        return arrayList;
    }

    public final void LIZJ(StreamCompleteEvent streamCompleteEvent) {
        boolean zLIZIZ;
        synchronized (this) {
            zLIZIZ = LIZIZ();
            if (!zLIZIZ) {
                this.LIZ = true;
            }
        }
        if (!zLIZIZ) {
            Iterator it = ((ArrayList) LIZ()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1289820jYn) it.next()).LIZ(streamCompleteEvent);
            }
        }
    }

    public final void LIZLLL(StreamCompleteEvent streamCompleteEvent) {
        boolean zLIZIZ;
        synchronized (this) {
            zLIZIZ = LIZIZ();
            if (!zLIZIZ) {
                this.LIZ = true;
            }
        }
        if (!zLIZIZ) {
            Iterator it = ((ArrayList) LIZ()).iterator();
            while (it.hasNext()) {
                ((InterfaceC1289820jYn) it.next()).LIZIZ(streamCompleteEvent);
            }
        }
    }
}
