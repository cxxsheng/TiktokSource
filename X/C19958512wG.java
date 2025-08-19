package X;

import java.util.HashMap;
import java.util.Map;

/* renamed from: X.12wG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19958512wG {
    public final long LIZ;
    public final String LIZIZ;
    public Map<String, Object> LIZJ;
    public final Object LIZLLL;

    public C19958512wG() {
        throw null;
    }

    public C19958512wG(String str, Object obj) {
        this.LIZ = System.currentTimeMillis();
        this.LIZIZ = str;
        this.LIZLLL = obj;
    }

    public final void LIZ(String str, Object obj) {
        if (this.LIZJ == null) {
            this.LIZJ = new HashMap();
        }
        ((HashMap) this.LIZJ).put(str, obj);
    }
}
