package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.0iKD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1242340iKD {
    public final Map<String, C1242340iKD> LIZ;
    public boolean LIZIZ;

    public C1242340iKD() {
        this(false, 3);
    }

    public C1242340iKD(boolean z, int i) {
        LinkedHashMap linkedHashMap;
        if ((i & 1) != 0) {
            linkedHashMap = new LinkedHashMap();
        } else {
            linkedHashMap = null;
        }
        z = (i & 2) != 0 ? false : z;
        this.LIZ = linkedHashMap;
        this.LIZIZ = z;
    }
}
