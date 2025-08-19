package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Hsi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2375851Hsi {
    public final List LIZ = new ArrayList(5);

    public final void LIZ(C2376041Ht1 c2376041Ht1) {
        ((ArrayList) this.LIZ).add(c2376041Ht1);
    }

    public final C2376041Ht1 LIZIZ(int i) {
        return (C2376041Ht1) ((ArrayList) this.LIZ).get(i);
    }

    public final int LIZJ() {
        return ((ArrayList) this.LIZ).size();
    }

    public final String toString() {
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 1; i2 < LIZJ(); i2++) {
            stringBuffer.append(LIZIZ(i2));
            if (i2 < LIZJ() - 1 && ((i = LIZIZ(i2 + 1).LIZIZ) == 1 || i == 2)) {
                stringBuffer.append('/');
            }
        }
        return stringBuffer.toString();
    }
}
