package X;

import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0REh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696680REh {
    public static C696680REh LJ;
    public final List<C696670REg> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public static C696680REh LIZIZ() {
        if (LJ == null) {
            synchronized (C696680REh.class) {
                if (LJ == null) {
                    LJ = new C696680REh();
                }
            }
        }
        return LJ;
    }

    public final C696670REg LIZ() {
        if (this.LIZIZ == ((ArrayList) this.LIZ).size()) {
            this.LIZIZ = 0;
        }
        return (C696670REg) ((ArrayList) this.LIZ).get(this.LIZIZ);
    }

    public C696680REh() {
        ArrayList arrayList = new ArrayList();
        this.LIZ = arrayList;
        arrayList.add(new C696670REg(new int[]{-16716612, -16745761}, -1, -1056964609));
        arrayList.add(new C696670REg(new int[]{-20071, -55717}, -1, -1056964609));
        arrayList.add(new C696670REg(new int[]{-14625300, -5938690, -119723}, -1, -1056964609));
        arrayList.add(new C696670REg(new int[]{-468142, -42147}, -1, -1056964609));
        arrayList.add(new C696670REg(new int[]{-16352892, -15726275}, -1, -1056964609));
        arrayList.add(new C696670REg(new int[]{-1773591, -7100977}, ViewCompat.MEASURED_STATE_MASK, 1442840576));
        arrayList.add(new C696670REg(new int[]{-12369085, ViewCompat.MEASURED_STATE_MASK}, -1, -1056964609));
    }
}
