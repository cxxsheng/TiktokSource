package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.14R9, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14R9 {
    public final Class<?> LIZ;
    public final Class<?> LIZIZ;
    public final Map<Integer, C14RA> LIZJ = new HashMap();
    public final Map<Integer, String> LIZLLL = new HashMap();

    public C14R9(Class cls, Class cls2) {
        this.LIZ = cls;
        this.LIZIZ = cls2;
    }

    public final void LIZ(String str, int[] iArr) {
        if (iArr.length > 0) {
            if (((HashMap) this.LIZJ).containsKey(Integer.valueOf(iArr[0]))) {
                C14RA c14ra = (C14RA) ((HashMap) this.LIZJ).get(Integer.valueOf(iArr[0]));
                if (c14ra != null) {
                    ((ArrayList) c14ra.LIZIZ).add(new C14RB(str, iArr));
                    return;
                }
                return;
            }
            C14RA c14ra2 = new C14RA(str);
            ((ArrayList) c14ra2.LIZIZ).add(new C14RB(str, iArr));
            ((HashMap) this.LIZJ).put(Integer.valueOf(iArr[0]), c14ra2);
        }
    }
}
