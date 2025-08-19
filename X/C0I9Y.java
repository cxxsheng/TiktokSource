package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Api;
import com.bytedance.bdinstall.BaseWorker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I9Y, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I9Y extends BaseWorker {
    public static final long[] LJIILIIL = {ImSdkSlowDbOpCostLimitSettings.DEFAULT, 30000, 60000, 120000, 120000, 120000, 180000, 180000};
    public static final long[] LJIILJJIL = {180000, 360000, 540000, 540000, 900000, 1800000};
    public static final long[] LJIILL = {100, 15000, 20000, 20000, 60000, 60000, 180000, 180000, 540000, 540000};
    public final InterfaceC466560IBf LJII;
    public final C0IBU LJIIIIZZ;
    public final C0I9B LJIIIZ;
    public final C0I99 LJIIJ;
    public final C0I9B LJIIJJI;
    public final C466050I9g LJIIL;

    @Override // com.bytedance.bdinstall.BaseWorker
    public String LIZJ() {
        return "r";
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJ() {
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public final void LJFF() {
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public long LJI() {
        if (((C466290IAe) this.LJII).b) {
            return 21600000L;
        }
        return 43200000L;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public long[] LIZLLL() {
        int iLJ = this.LJIIJJI.LJ();
        if (iLJ != 0) {
            long[] jArr = LJIILJJIL;
            if (iLJ != 1) {
                if (iLJ != 2) {
                    C0I9Q.LJ(null);
                } else {
                    return LJIILIIL;
                }
            }
            return jArr;
        }
        return LJIILL;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public void LIZ() {
        C466130I9o c466130I9oLIZLLL = C466080I9j.LIZIZ().LIZLLL(this.LJIIL.LIZ);
        C466050I9g c466050I9g = this.LJIIL;
        SharedPreferences sharedPreferencesLIZ = C466460IAv.LIZ(c466050I9g.LIZJ, c466050I9g);
        SharedPreferences.Editor editorEdit = sharedPreferencesLIZ.edit();
        if (!sharedPreferencesLIZ.getBoolean("is_first_register_for_app", false) && editorEdit != null) {
            editorEdit.putBoolean("is_first_register_for_app", true);
            editorEdit.apply();
            c466130I9oLIZLLL.LJ = true;
        }
        C466050I9g c466050I9g2 = this.LJIIL;
        C466080I9j.LIZIZ().LIZLLL(c466050I9g2.LIZ).onEvent(c466050I9g2, "dr_register_result");
    }

    public final C0HNE LJIIJ() throws JSONException {
        boolean z;
        boolean z2;
        List<Pair<String, String>> arrayList;
        String str = "";
        JSONObject jSONObject = this.LJIIJJI.LJIIIIZZ;
        JSONObject jSONObject2 = new JSONObject();
        C440250H8a.LJ(jSONObject2, jSONObject);
        C0I9B c0i9b = this.LJIIJJI;
        C0IBU c0ibu = this.LJIIIIZZ;
        c0i9b.getClass();
        try {
            c0i9b.LJI.LIZIZ(jSONObject2, c0ibu);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.bdinstall.loa.DeviceManager", "updateDrSpecialHeader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("header", jSONObject2);
        jSONObject3.put("magic_tag", "ss_app_log");
        jSONObject3.put("_gen_time", System.currentTimeMillis());
        String string = Uri.parse(this.LJIIIIZZ.b.a).buildUpon().appendQueryParameter("req_id", C0IB9.LIZ()).build().toString();
        this.LJ.LIZLLL.LIZIZ(true);
        if (!TextUtils.isEmpty(jSONObject2.optString("device_id")) && !TextUtils.isEmpty(jSONObject2.optString("install_id"))) {
            z = true;
        } else {
            z = false;
        }
        C0HNE c0hneLJ = null;
        try {
            C466130I9o c466130I9oLIZLLL = C466080I9j.LIZIZ().LIZLLL(this.LJIIL.LIZ);
            if (c466130I9oLIZLLL.LIZ <= 0) {
                c466130I9oLIZLLL.LIZ = System.currentTimeMillis();
            }
            C466050I9g c466050I9g = this.LJIIL;
            InterfaceC444260HNl interfaceC444260HNl = c466050I9g.LIZIZ;
            C0HNG c0hng = C0IAF.LIZIZ.LJI.LIZ;
            if (c466050I9g.LJIIZILJ) {
                z2 = c466050I9g.LJJII;
            } else {
                z2 = true;
            }
            InterfaceC444250HNk interfaceC444250HNk = c466050I9g.LJIJ;
            C0I9K c0i9k = this.LJIIJJI.LJIILLIIL;
            if (c0i9k.LIZ != null) {
                c0i9k.LIZJ = UUID.randomUUID().toString();
                arrayList = c0i9k.LIZ.providerTicketHeader(string, true, true, c0i9k.LIZJ);
            } else {
                arrayList = new ArrayList<>();
            }
            c0hneLJ = Api.LJ(interfaceC444260HNl, c0hng, string, jSONObject3, z2, interfaceC444250HNk, z, arrayList);
            if (c466130I9oLIZLLL.LIZIZ <= 0) {
                c466130I9oLIZLLL.LIZIZ = System.currentTimeMillis();
            }
            return c0hneLJ;
        } finally {
            this.LJ.LIZLLL.LIZIZ(false);
            C466050I9g c466050I9g2 = this.LJIIL;
            if (c0hneLJ != null) {
                str = c0hneLJ.LIZLLL;
            }
            C466080I9j.LJFF(c466050I9g2, jSONObject2, new JSONObject(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:147:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.bdinstall.BaseWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LIZIZ() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 834
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0I9Y.LIZIZ():boolean");
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public void LJII(boolean z) {
        C466080I9j.LIZIZ().LIZLLL(this.LJIIL.LIZ).LJII = z;
    }

    @Override // com.bytedance.bdinstall.BaseWorker
    public void LJIIIIZZ(int i) {
        C466080I9j.LIZIZ().LIZLLL(this.LIZIZ.LIZ).LIZJ = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0I9Y(C0IBU c0ibu, C466050I9g c466050I9g, InterfaceC466560IBf interfaceC466560IBf, C0I9B c0i9b) {
        SharedPreferences sharedPreferencesLIZ;
        Context context = c466050I9g.LIZJ;
        long j = 0;
        if (c0ibu != null && (sharedPreferencesLIZ = c0ibu.LIZ(c466050I9g)) != null) {
            long j2 = sharedPreferencesLIZ.getLong("register_time", 0L);
            C466030I9e c466030I9eLIZLLL = c0i9b.LIZLLL();
            if ((!C440250H8a.LIZIZ(c466030I9eLIZLLL.a) || !C440250H8a.LIZIZ(c466030I9eLIZLLL.b)) && j2 != 0) {
                sharedPreferencesLIZ.edit().putLong("register_time", 0L).apply();
            } else {
                j = j2;
            }
        }
        super(context, c466050I9g, j);
        this.LJIIJJI = c0i9b;
        this.LJIIL = c466050I9g;
        this.LJII = interfaceC466560IBf;
        this.LJIIIIZZ = c0ibu;
        this.LJIIIZ = c0i9b;
        this.LJIIJ = (C0I99) C465940I8v.LIZ(C0I99.class, String.valueOf(c466050I9g.LIZ));
    }
}
