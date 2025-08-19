package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0csA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032750csA implements InterfaceC1728880uyx {
    public final Function1<Integer, String> LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public int LJFF;
    public long LJII;
    public int LJIIIIZZ;
    public long LJIIIZ;
    public String LJI = "";
    public String LJIIJ = "";

    public final void LIZLLL() {
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0;
        this.LJII = 0L;
        this.LJIIIIZZ = 0;
        this.LJIIIZ = 0L;
        this.LJI = "";
        this.LJIIJ = "";
    }

    public final JSONObject LIZJ() throws JSONException {
        boolean z;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("create_view_holder_total_number", Integer.valueOf(this.LIZIZ));
            long j = 1000000;
            jSONObject.putOpt("create_view_holder_average_time", Long.valueOf(this.LIZLLL / j));
            jSONObject.putOpt("bind_view_holder_total_number", Integer.valueOf(this.LIZJ));
            jSONObject.putOpt("bind_view_holder_average_time", Long.valueOf(this.LJ / j));
            jSONObject.putOpt("use_max_time_create_time", Long.valueOf(this.LJII / j));
            jSONObject.putOpt("use_max_time_create_type", Integer.valueOf(this.LJFF));
            jSONObject.putOpt("use_max_time_bind_time", Long.valueOf(this.LJIIIZ / j));
            jSONObject.putOpt("use_max_time_bind_type", Integer.valueOf(this.LJIIIIZZ));
            boolean z2 = true;
            if (this.LJI.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                jSONObject.putOpt("use_max_time_create_data_class", this.LJI);
            }
            if (this.LJIIJ.length() <= 0) {
                z2 = false;
            }
            if (z2) {
                jSONObject.putOpt("use_max_time_bind_data_class", this.LJIIJ);
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.fp.vie37", "buvhol3m", "org/json/JSONException", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        return jSONObject;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1032750csA(Function1<? super Integer, String> function1) {
        this.LIZ = function1;
    }

    @Override // X.InterfaceC1728880uyx
    public final void LIZ(int i, long j) {
        String strInvoke;
        long j2 = this.LIZLLL;
        int i2 = this.LIZIZ;
        int i3 = i2 + 1;
        this.LIZIZ = i3;
        this.LIZLLL = ((j2 * i2) + j) / i3;
        if (j > this.LJII) {
            this.LJII = j;
            this.LJFF = i;
            Function1<Integer, String> function1 = this.LIZ;
            if (function1 == null || (strInvoke = function1.invoke(Integer.valueOf(i))) == null) {
                strInvoke = "";
            }
            this.LJI = strInvoke;
        }
    }

    @Override // X.InterfaceC1728880uyx
    public final void LIZIZ(int i, long j) {
        String strInvoke;
        long j2 = this.LJ;
        int i2 = this.LIZJ;
        int i3 = i2 + 1;
        this.LIZJ = i3;
        this.LJ = ((j2 * i2) + j) / i3;
        if (j > this.LJIIIZ) {
            this.LJIIIZ = j;
            this.LJIIIIZZ = i;
            Function1<Integer, String> function1 = this.LIZ;
            if (function1 == null || (strInvoke = function1.invoke(Integer.valueOf(i))) == null) {
                strInvoke = "";
            }
            this.LJIIJ = strInvoke;
        }
    }
}
