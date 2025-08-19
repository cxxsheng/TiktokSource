package X;

import android.content.Context;
import android.os.Bundle;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0Uzp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC794780Uzp extends AbstractC794700Uzh implements InterfaceC794820Uzt {
    public String LIZIZ;
    public String LIZJ;
    public C794790Uzq LIZLLL;
    public String LJ;
    public int LJFF;
    public String LJI;
    public final C0V0G LJII;

    @Override // X.C0V0Y
    public final void LIZIZ() {
    }

    @Override // X.C0VIV
    public final void LJ(C0V1C c0v1c) throws NumberFormatException {
        AbstractC794700Uzh.LJI(c0v1c);
        LIZJ(c0v1c);
    }

    public AbstractC794780Uzp(Context context) {
        context.getApplicationContext();
        this.LJII = C798630VEk.LIZ();
        this.LJ = "";
        this.LJFF = 0;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Uzq] */
    @Override // X.C0VIV
    public final void LIZ(Bundle bundle) {
        this.LIZIZ = bundle.getString("access_token");
        this.LIZJ = bundle.getString("carrier_from");
        this.LJI = bundle.getString("carrier_app_id");
        this.LIZLLL = new AbstractC794830Uzu() { // from class: X.0Uzq
            @Override // X.AbstractC794050Uye
            /* renamed from: LJII */
            public final void LJFF(C0V19<C794860Uzx> c0v19) {
                this.c.LIZLLL(c0v19);
            }

            @Override // X.AbstractC794050Uye
            /* renamed from: LJI */
            public final void LIZLLL(C0V19<C794860Uzx> c0v19, int i) {
                AbstractC794780Uzp abstractC794780Uzp = this.c;
                C794710Uzi c794710Uzi = new C794710Uzi();
                c794710Uzi.LJIIIZ = c0v19;
                c794710Uzi.LJIIIIZZ = 4;
                c794710Uzi.LIZJ = String.valueOf(c0v19.error);
                c794710Uzi.LIZLLL = c0v19.errorMsg;
                T t2 = c0v19.LIZ;
                if (t2 != 0) {
                    JSONObject jSONObject = t2.LIZLLL;
                    if (jSONObject != null) {
                        c794710Uzi.LJI = jSONObject.optJSONObject("data");
                    }
                    if (c0v19.error == 1057) {
                    }
                }
                abstractC794780Uzp.LIZJ(c794710Uzi);
            }
        };
        if (this.LIZ == null) {
            this.LIZ = new HashMap();
        }
        this.LIZ.put("provider_app_id", this.LJI);
        this.LJII.LJI(this.LIZIZ, this.LIZJ, this.LJ, this.LJFF, this.LIZ, this.LIZLLL);
    }
}
