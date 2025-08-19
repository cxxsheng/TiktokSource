package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1284860jQn {
    public final int LIZ;
    public int LIZIZ;
    public C1284820jQj LIZJ;
    public final List<C1284820jQj> LIZLLL = new ArrayList();

    public final C1284820jQj LIZIZ() {
        int i = this.LIZIZ;
        if (i <= 0) {
            return null;
        }
        return (C1284820jQj) ((ArrayList) this.LIZLLL).get(i - 1);
    }

    public final List<C1284820jQj> LIZ() {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (((ArrayList) this.LIZLLL).size() == this.LIZ) {
            for (int i2 = this.LIZIZ - 1; i2 < ((ArrayList) this.LIZLLL).size(); i2++) {
                arrayList.add(((ArrayList) this.LIZLLL).get(i2));
            }
            while (i < this.LIZIZ - 1) {
                arrayList.add(((ArrayList) this.LIZLLL).get(i));
                i++;
            }
        } else {
            while (i < ((ArrayList) this.LIZLLL).size()) {
                arrayList.add(((ArrayList) this.LIZLLL).get(i));
                i++;
            }
        }
        return arrayList;
    }

    public C1284860jQn(int i) {
        this.LIZ = i;
    }
}
