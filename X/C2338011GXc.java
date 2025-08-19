package X;

import com.coremedia.iso.boxes.PerformerBox;
import java.util.HashSet;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338011GXc extends AbstractC2338001GXb {
    public final C2338021GXd LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public final JSONObject LJIIZILJ;
    public final Set<String> LJIJ;
    public C1549040qIt LJIJI;

    @Override // X.AbstractC2338001GXb
    /* renamed from: LIZJ */
    public final AbstractC2338291GYe getNativeInfo() {
        return this.LJII;
    }

    @Override // X.C1GY6
    public final InterfaceC2338381GYn getContainerInfo() {
        return this.LJIJI;
    }

    @Override // X.AbstractC2338001GXb, X.C1GY6
    public final C1GYK getNativeInfo() {
        return this.LJII;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1GXd] */
    public C2338011GXc(C2338051GXg c2338051GXg) {
        super(c2338051GXg, PerformerBox.TYPE, c2338051GXg.LIZJ);
        this.LJII = new AbstractC2338291GYe() { // from class: X.1GXd
            @Override // X.AbstractC2338291GYe
            public final void LIZIZ() {
                this.LIZIZ = false;
            }

            {
                super("performance");
                this.LIZIZ = true;
            }

            @Override // X.C1GYV
            public final void LIZ(JSONObject jSONObject) throws JSONException {
                C1GVX.LJI(jSONObject, "page_start", this.LIZJ.LJIIIIZZ);
                C1GVX.LJI(jSONObject, "page_finish", this.LIZJ.LJIIIZ);
                C1GVX.LJI(jSONObject, "page_progress_100", this.LIZJ.LJIIJ);
                C1GVX.LJI(jSONObject, "show_start", this.LIZJ.LJIILIIL);
                C1GVX.LJI(jSONObject, "show_end", this.LIZJ.LJIILJJIL);
                C2338011GXc c2338011GXc = this.LIZJ;
                if (c2338011GXc.LJIILLIIL) {
                    C1GVX.LJI(jSONObject, "init_time", c2338011GXc.LJIILL);
                }
                C1GVX.LJI(jSONObject, "inject_js_time", this.LIZJ.LJIIL);
                C1GVX.LJII(jSONObject, "event_counts", this.LIZJ.LJIIZILJ);
                C1GVX.LJI(jSONObject, "load_start", this.LIZJ.LIZ.LJIIJJI);
            }
        };
        this.LJIIZILJ = new JSONObject();
        this.LJIJ = new HashSet();
    }
}
