package X;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.136P, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C136P {
    public C136N LIZ;
    public final Map<String, Object> LIZIZ = new HashMap();
    public final C136Q LIZJ = new C137J() { // from class: X.136Q
        @Override // X.C137J
        public final void onEvent(C19958512wG c19958512wG) {
            this.LIZ.LJ(c19958512wG);
        }
    };

    public abstract String LIZIZ();

    public List<String> LIZJ() {
        return null;
    }

    public void LIZLLL(C501140JeH c501140JeH) {
    }

    public void LJ(C19958512wG c19958512wG) {
    }

    public final void LIZ() {
        this.LIZ.LIZ(LIZIZ(), this.LIZIZ);
    }

    public final void LJFF(Object obj, String str) {
        ((HashMap) this.LIZIZ).put(str, obj);
    }
}
