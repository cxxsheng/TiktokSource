package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jdl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292900jdl implements Cloneable {
    public List a = new ArrayList(16);

    public final Object clone() {
        C1292900jdl c1292900jdl = (C1292900jdl) super.clone();
        c1292900jdl.a = new ArrayList(this.a);
        return c1292900jdl;
    }

    public final C1A6Y[] LIZIZ() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            C1A6Y c1a6y = (C1A6Y) ((ArrayList) this.a).get(i);
            if (c1a6y.getName().equalsIgnoreCase("X-TT-LOGID")) {
                arrayList.add(c1a6y);
            }
        }
        return (C1A6Y[]) arrayList.toArray(new C1A6Y[arrayList.size()]);
    }

    public final C1A6Y LIZ(String str) {
        for (int i = 0; i < ((ArrayList) this.a).size(); i++) {
            C1A6Y c1a6y = (C1A6Y) ((ArrayList) this.a).get(i);
            if (c1a6y.getName().equalsIgnoreCase(str)) {
                return c1a6y;
            }
        }
        return null;
    }
}
