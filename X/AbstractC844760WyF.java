package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0WyF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public abstract class AbstractC844760WyF extends AbstractC844770WyG {
    public final Map<String, C844780WyH> LJIIIIZZ;
    public String LJIIIZ;
    public long LJIIJ;
    public String LJIIJJI;

    public AbstractC844760WyF() {
        super("ep_classroom_note_create");
        this.LJIIIIZZ = new LinkedHashMap();
    }

    @Override // X.AbstractC844770WyG
    public final void LIZIZ() throws JSONException {
        String str = this.LJIIIZ;
        this.LJIIJJI = str;
        int i = this.LJ;
        if (str != null) {
            this.LJIIIIZZ.put(str, new C844780WyH(i, System.currentTimeMillis() - this.LJIIJ));
        }
        this.LJIIIZ = null;
        super.LIZIZ();
    }

    public final void LJI() {
        ((LinkedHashMap) this.LJIIIIZZ).clear();
        this.LJIIIZ = null;
        this.LJIIJJI = null;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = 0;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJI = jCurrentTimeMillis;
        this.LJII = jCurrentTimeMillis;
    }

    public final void LJII(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        if (!this.LIZIZ && !this.LIZJ) {
            super.LIZLLL();
            LJFF(step);
        }
    }

    public final void LJFF(String step) {
        Intrinsics.checkNotNullParameter(step, "step");
        String str = this.LJIIIZ;
        if (str != null) {
            this.LJIIIIZZ.put(str, new C844780WyH(0, System.currentTimeMillis() - this.LJIIJ));
        }
        this.LJIIIZ = step;
        this.LJIIJ = System.currentTimeMillis();
    }
}
