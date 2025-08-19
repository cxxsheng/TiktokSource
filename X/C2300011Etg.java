package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Etg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2300011Etg implements InterfaceC2299501Esr {
    public boolean LIZJ;
    public final List<AbstractC2328191Fy2> LIZ = new ArrayList(3);
    public final List<InterfaceC2328361FyJ> LIZIZ = new ArrayList(3);
    public boolean LIZLLL = false;

    public final C2300011Etg LIZ(AbstractC2328191Fy2 abstractC2328191Fy2) {
        ((ArrayList) this.LIZ).add(abstractC2328191Fy2);
        return this;
    }

    public final C2300011Etg LIZIZ(Class cls) {
        int size = ((ArrayList) this.LIZ).size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            if (cls.equals(((ArrayList) this.LIZ).get(i).getClass())) {
                ((ArrayList) this.LIZ).remove(i);
                break;
            }
            i++;
        }
        return this;
    }
}
