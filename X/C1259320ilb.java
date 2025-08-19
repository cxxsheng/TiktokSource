package X;

import Y.AComparatorS80S0000000_27;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ilb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1259320ilb {
    public static final AComparatorS80S0000000_27 LJ = new AComparatorS80S0000000_27(29);
    public static final C1259340ild LJFF = new AbstractC938810aQe<C1259320ilb>() { // from class: X.0ild
        @Override // X.AbstractC938810aQe
        public final C1259320ilb LIZ() {
            return new C1259320ilb();
        }
    };
    public final SharedPreferences LIZ;
    public final List<C1259330ilc> LIZIZ;
    public final long LIZJ;
    public long LIZLLL;

    public C1259320ilb() {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ = arrayList;
        this.LIZJ = 604800000L;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(ApplicationHolder.getApplication(), "app_push_info", 0);
        this.LIZ = sharedPreferences;
        String string = sharedPreferences.getString("push_list", "[]");
        arrayList.clear();
        try {
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        C1259330ilc c1259330ilcLIZ = C1259330ilc.LIZ(jSONObjectOptJSONObject);
                        if (!this.LIZIZ.contains(c1259330ilcLIZ)) {
                            this.LIZIZ.add(c1259330ilcLIZ);
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ded.vid52", "<i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.ded.vid52", "<i", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public final boolean LIZIZ() throws JSONException {
        C1259330ilc c1259330ilc;
        long jCurrentTimeMillis = System.currentTimeMillis();
        boolean z = false;
        if (jCurrentTimeMillis - this.LIZLLL <= 5000) {
            return false;
        }
        this.LIZLLL = jCurrentTimeMillis;
        Collections.sort(this.LIZIZ, LJ);
        int size = ((ArrayList) this.LIZIZ).size() - 1;
        while (size >= 0) {
            do {
                c1259330ilc = (C1259330ilc) ((ArrayList) this.LIZIZ).get(size);
            } while (c1259330ilc == null);
            if (jCurrentTimeMillis <= this.LIZJ + c1259330ilc.LIZIZ) {
                break;
            }
            ((ArrayList) this.LIZIZ).remove(size);
            size--;
            z = true;
        }
        if (z) {
            LIZJ();
        }
        return z;
    }

    public final void LIZJ() throws JSONException {
        JSONArray jSONArray = new JSONArray();
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1259330ilc c1259330ilc = (C1259330ilc) it.next();
            c1259330ilc.getClass();
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("aid", c1259330ilc.LIZ);
                jSONObject.put("time", c1259330ilc.LIZIZ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ded.vid193", "tj", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            jSONArray.put(jSONObject);
        }
        this.LIZ.edit().putString("push_list", jSONArray.toString()).apply();
    }

    public final void LIZ(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!StringUtils.isEmpty(str)) {
            C1259330ilc c1259330ilc = new C1259330ilc();
            c1259330ilc.LIZIZ = jCurrentTimeMillis;
            c1259330ilc.LIZ = str;
            synchronized (this) {
                if (!((ArrayList) this.LIZIZ).contains(c1259330ilc)) {
                    ((ArrayList) this.LIZIZ).add(c1259330ilc);
                }
                if (!LIZIZ()) {
                    LIZJ();
                }
            }
        }
    }
}
