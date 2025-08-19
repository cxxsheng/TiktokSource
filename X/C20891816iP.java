package X;

import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* renamed from: X.16iP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20891816iP {
    public final InterfaceC20901816k1 LIZ;
    public long LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public final CompositeDisposable LJIIJ = new CompositeDisposable();
    public Function0<Unit> LJIIJJI;

    public final boolean LIZ() {
        if (this.LJIIIZ != 0 && this.LJIIIIZZ != 0) {
            C20888216hp c20888216hp = C20888216hp.LIZ;
            c20888216hp.getClass();
            long jLongValue = ((Number) C20888216hp.LJ.getValue(c20888216hp, C20888216hp.LIZIZ[2])).longValue();
            if (Math.abs(this.LJIIIIZZ - this.LJII) <= jLongValue || Math.abs(this.LJIIIZ - this.LJII) <= jLongValue) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void LIZJ() {
        C20892416iV c20892416iV = C20892416iV.LIZ;
        c20892416iV.getClass();
        if (((Boolean) C20892416iV.LJIIJ.getValue(c20892416iV, C20892416iV.LIZIZ[8])).booleanValue() && this.LJIIIIZZ != 0 && this.LJIIIZ != 0 && this.LJII != 0 && LIZ()) {
            C21223317um.LIZJ(4, "link_preload", "start tryWRDSBackup for pk", null);
            Function0<Unit> function0 = this.LJIIJJI;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    public final void LIZIZ() {
        boolean z;
        int i;
        InterfaceC20901816k1 interfaceC20901816k1;
        C20939316q4 c20939316q4X1;
        if (this.LIZJ && this.LJ && this.LJI && this.LJIIIZ != 0) {
            long j = this.LIZIZ;
            long j2 = this.LIZLLL;
            boolean z2 = true;
            if (j != j2) {
                z = true;
            } else {
                z = false;
            }
            if (this.LJFF == j2) {
                z2 = false;
            }
            if (z) {
                i = 2;
            } else {
                i = 0;
            }
            if (z2) {
                i |= 4;
            }
            if (i > 0 && LIZ()) {
                i |= 1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_code", String.valueOf(i));
            linkedHashMap.put("preload_battle_id", String.valueOf(this.LIZIZ));
            linkedHashMap.put("p1_battle_id", String.valueOf(this.LIZLLL));
            linkedHashMap.put("backup_battle_id", String.valueOf(this.LJFF));
            linkedHashMap.put("near_mode_change", String.valueOf(LIZ()));
            if (i > 0) {
                C20892416iV c20892416iV = C20892416iV.LIZ;
                c20892416iV.getClass();
                if (!((Boolean) C20892416iV.LJIILIIL.getValue(c20892416iV, C20892416iV.LIZIZ[11])).booleanValue() && (interfaceC20901816k1 = this.LIZ) != null && (c20939316q4X1 = interfaceC20901816k1.x1()) != null) {
                    JSONObject jSONObject = new JSONObject(linkedHashMap);
                    c20939316q4X1.LIZJ(jSONObject);
                    c20939316q4X1.LJJJJJ("multi_pk_enter_diff_check", jSONObject, false);
                }
            }
            C21223317um.LIZJ(4, "link_preload", linkedHashMap.toString(), null);
        }
    }

    public C20891816iP(InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20901816k1;
    }
}
