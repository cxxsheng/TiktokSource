package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FvW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409910FvW {
    public final String LIZ;
    public final List<C409900FvV> LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;

    public C409910FvW(String str, List<C409900FvV> list, int i) {
        this.LIZ = str;
        this.LIZIZ = list;
        if (list != null) {
            ArrayList arrayList = (ArrayList) list;
            if (!arrayList.isEmpty()) {
                this.LIZJ = 1.0f - ((arrayList.size() * 1.0f) / i);
                Iterator it = arrayList.iterator();
                float f = 0.0f;
                while (it.hasNext()) {
                    C409900FvV c409900FvV = (C409900FvV) it.next();
                    if (c409900FvV != null) {
                        f += c409900FvV.LIZJ;
                    }
                }
                this.LIZLLL = f / arrayList.size();
                return;
            }
        }
        this.LIZJ = 1.0f;
        this.LIZLLL = Float.MAX_VALUE;
    }
}
