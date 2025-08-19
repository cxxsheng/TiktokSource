package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0J4N, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J4N {
    public static final C0J4N LIZLLL = new C0J4N();
    public final List<AbstractC490240J4h> LIZ;
    public String LIZIZ;
    public int LIZJ;

    public C0J4N() {
        ArrayList arrayList = new ArrayList(2);
        this.LIZ = arrayList;
        arrayList.add(0, new C0J4S());
        arrayList.add(1, new C0J4Q());
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC490240J4h) it.next()).LIZIZ = jCurrentTimeMillis;
        }
    }

    public final C0J4Q LIZ() throws Exception {
        try {
            if (((C0J4Q) ((ArrayList) this.LIZ).get(1)) != null) {
                return (C0J4Q) ((ArrayList) this.LIZ).get(1);
            }
            throw new Exception("goldData not initialized");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.com.ent1.mgg", "ggold", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new C0J4Q();
        }
    }

    public final C0J4S LIZIZ() {
        try {
            if (((ArrayList) this.LIZ).get(0) != null) {
                return (C0J4S) ((ArrayList) this.LIZ).get(0);
            }
            throw new Exception("guideData not initialized");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.com.ent1.mgg", "ggud", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return new C0J4S();
        }
    }

    public final String toString() {
        C477550IhK c477550IhK = new C477550IhK();
        c477550IhK.LIZIZ(Integer.valueOf(this.LIZJ), "red_dot");
        c477550IhK.LIZIZ(this.LIZIZ, "slogan");
        C477550IhK c477550IhK2 = new C477550IhK();
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            AbstractC490240J4h abstractC490240J4h = (AbstractC490240J4h) it.next();
            c477550IhK2.LIZIZ(abstractC490240J4h.LIZLLL(), String.valueOf(1 << abstractC490240J4h.LIZ()));
        }
        c477550IhK.LIZIZ(c477550IhK2.LIZ(), "red_dot_infos");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(c477550IhK.LIZ());
    }

    public static C0J4N LIZLLL(BdpAppContext bdpAppContext, String str) throws JSONException {
        boolean z;
        boolean z2;
        if (TextUtils.isEmpty(str)) {
            return LIZLLL;
        }
        JSONObject jSONObjectLIZ = new C477550IhK(str).LIZ();
        C0J4N c0j4n = new C0J4N();
        int iOptInt = jSONObjectLIZ.optInt("red_dot", 0);
        c0j4n.LIZJ = iOptInt;
        c0j4n.LIZIZ = jSONObjectLIZ.optString("slogan", "");
        JSONObject jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("red_dot_infos");
        if (jSONObjectOptJSONObject != null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(String.valueOf(1));
            if (jSONObjectOptJSONObject2 != null) {
                C0J4S c0j4s = new C0J4S();
                if ((iOptInt & 1) != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c0j4s.LIZ = z2;
                c0j4s.LJI = jSONObjectOptJSONObject2.optString("target_appId");
                c0j4s.LJII = jSONObjectOptJSONObject2.optString("target_address");
                c0j4s.LJFF = jSONObjectOptJSONObject2.optString("banner_picture_address");
                c0j4s.LIZLLL = jSONObjectOptJSONObject2.optString("slogan", "");
                c0j4s.LJIIIIZZ = jSONObjectOptJSONObject2.optInt("duration", 0);
                c0j4s.LIZIZ = jSONObjectOptJSONObject2.optLong("__TS__", System.currentTimeMillis());
                c0j4s.LIZJ = true;
                if (TextUtils.isEmpty(c0j4s.LJI) && TextUtils.isEmpty(c0j4s.LIZLLL)) {
                    c0j4s.LIZ = false;
                }
                ((ArrayList) c0j4n.LIZ).set(0, c0j4s);
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject(String.valueOf(2));
            if (jSONObjectOptJSONObject3 != null) {
                C0J4Q c0j4q = new C0J4Q();
                if ((iOptInt & 2) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                c0j4q.LIZ = z;
                String strOptString = jSONObjectOptJSONObject3.optString("slogan");
                c0j4q.LIZLLL = strOptString;
                if (TextUtils.isEmpty(strOptString)) {
                    c0j4q.LIZ = false;
                }
                c0j4q.LIZJ = true;
                c0j4q.LJ = jSONObjectOptJSONObject3.optString("target_address");
                c0j4q.LIZIZ = jSONObjectOptJSONObject3.optLong("__TS__", System.currentTimeMillis());
                ((ArrayList) c0j4n.LIZ).set(1, c0j4q);
            }
        }
        Iterator it = ((ArrayList) c0j4n.LIZ).iterator();
        while (it.hasNext()) {
            AbstractC490240J4h abstractC490240J4h = (AbstractC490240J4h) it.next();
            if (!abstractC490240J4h.LIZIZ(bdpAppContext)) {
                abstractC490240J4h.LIZ = false;
            }
        }
        return c0j4n;
    }

    public static void LIZJ(C0J4N c0j4n, C0J4N c0j4n2, int i) {
        int i2 = 0;
        if (c0j4n == null || c0j4n2 == null || ((ArrayList) c0j4n2.LIZ).size() != 2 || ((ArrayList) c0j4n.LIZ).size() != 2) {
            AppBrandLogger.e("MGGuideEntity", "oldEntity or newEntity is null");
            return;
        }
        do {
            if (((1 << i2) & i) == 0) {
                ((ArrayList) c0j4n2.LIZ).set(i2, ((ArrayList) c0j4n.LIZ).get(i2));
            }
            i2++;
        } while (i2 < 2);
        c0j4n2.LIZJ = (c0j4n.LIZJ & (~i)) | (i & c0j4n2.LIZJ);
    }
}
