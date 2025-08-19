package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.03NR, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03NR extends C8149030e {
    public final String LIZ;

    @Override // X.C8149030e
    public final List<String> LIZ() {
        String str = this.LIZ;
        if (str == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add("series");
        arrayList.add(str);
        return arrayList;
    }

    public C03NR(String str) {
        this.LIZ = str;
    }
}
