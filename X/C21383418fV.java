package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.model.InnovationData;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18fV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21383418fV implements InterfaceC21385618fr {
    public int LIZ;
    public final Context LIZIZ;
    public String LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public String LJII;
    public final InterfaceC1564270qhS LJIIIIZZ;
    public InnovationData LJIIIZ;
    public InterfaceC21383918fa LJIIJ;
    public C21383618fX LJIIJJI;
    public final InterfaceC21384318fe LJIIL;
    public C21385018fl LJIILIIL;
    public final InterfaceC21381618fD LJIILJJIL;
    public boolean LJIIZILJ;
    public JSONArray LJIILL = new JSONArray();
    public HashMap<String, C21384218fd> LJIILLIIL = new HashMap<>();
    public boolean LJIJ = false;
    public long LJIJI = 0;
    public long LJIJJ = 0;
    public long LJIJJLI = 0;
    public long LJIL = -1;

    @Override // X.InterfaceC21385618fr
    public final String getLynxUrl() {
        return this.LJII;
    }

    @Override // X.InterfaceC21385618fr
    public final String getSessionId() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC21384318fe
    public final void LJ() {
        InterfaceC21384318fe interfaceC21384318fe = this.LJIIL;
        if (interfaceC21384318fe != null) {
            interfaceC21384318fe.LJ();
        }
    }

    @Override // X.InterfaceC21384318fe
    public final void LJFF() {
        InterfaceC21384318fe interfaceC21384318fe = this.LJIIL;
        if (interfaceC21384318fe != null) {
            interfaceC21384318fe.LJFF();
        }
    }

    @Override // X.InterfaceC21385618fr
    public final void LIZIZ() {
        LJIILIIL();
        InterfaceC21383918fa interfaceC21383918fa = this.LJIIJ;
        if (interfaceC21383918fa != null) {
            interfaceC21383918fa.LIZIZ();
        }
    }

    @Override // X.InterfaceC21385618fr
    public final Set<String> LJI() {
        C21385018fl c21385018fl = this.LJIILIIL;
        if (c21385018fl != null) {
            return ((HashMap) c21385018fl.LIZLLL).keySet();
        }
        return null;
    }

    public final void LJIIIIZZ() {
        if (this.LIZ == 6) {
            return;
        }
        this.LIZ = 6;
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIJI;
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            HashMap map = (HashMap) mapLIZ;
            map.put("state", "render_first_screen");
            map.put("duration", Long.valueOf(jCurrentTimeMillis));
            c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
        }
    }

    public final void LJIIIZ() {
        if (this.LIZ == 2) {
            return;
        }
        this.LIZ = 2;
        this.LJIJJ = System.currentTimeMillis();
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            ((HashMap) mapLIZ).put("state", "load_template_start");
            c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
        }
        if (this.LJIIJ != null) {
            LJII();
            this.LJIIJ.LIZJ();
        }
    }

    public final void LJIIJ() {
        if (this.LIZ == 1) {
            return;
        }
        if (TextUtils.isEmpty(this.LIZJ)) {
            this.LIZJ = UUID.randomUUID().toString();
        }
        this.LJIIZILJ = false;
        this.LIZ = 1;
        this.LJIJI = System.currentTimeMillis();
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            ((HashMap) mapLIZ).put("state", "load_start");
            c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
        }
    }

    public final void LJIIL() {
        if (this.LIZ == 4) {
            return;
        }
        this.LIZ = 4;
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIJI;
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            HashMap map = (HashMap) mapLIZ;
            map.put("state", "load_url_success");
            map.put("duration", Long.valueOf(jCurrentTimeMillis));
            c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
        }
    }

    @Override // X.InterfaceC21385618fr
    public final JSONObject getViewSize() throws JSONException {
        InterfaceC21381618fD interfaceC21381618fD = this.LJIILJJIL;
        if (interfaceC21381618fD != null) {
            return interfaceC21381618fD.getContainerSize();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("top", this.LJ);
            jSONObject.put("left", this.LIZLLL);
            jSONObject.put("right", this.LJFF);
            jSONObject.put("bottom", this.LJI);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.co.AdInnovationManager", "getViewSize", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public final Map<String, Object> LJII() {
        HashMap map = new HashMap();
        map.put("innovation_app_info", getAppInfo());
        InnovationData innovationData = this.LJIIIZ;
        if (innovationData != null && innovationData.getComponentData() != null) {
            String data = this.LJIIIZ.getComponentData().getData();
            if (!TextUtils.isEmpty(data)) {
                try {
                    map.put("lynx_raw_data", new JSONObject(data));
                    return map;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.co.AdInnovationManager", "getGlobalProps", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return map;
    }

    public final void LJIILIIL() {
        if (this.LIZ == 400) {
            return;
        }
        this.LIZ = 400;
        LJIILJJIL(false);
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            long j = this.LJIJJLI;
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            ((HashMap) mapLIZ).put("duration", Long.valueOf(j));
            c21383618fX.LIZJ("innovation_ad_container_destroy", mapLIZ);
        }
        this.LJIIZILJ = false;
        this.LIZJ = UUID.randomUUID().toString();
        this.LJII = null;
        this.LJIJI = 0L;
        this.LJIJJ = 0L;
        this.LJIJJLI = 0L;
        this.LJIL = -1L;
        this.LIZLLL = 0;
        this.LJ = 0;
        this.LJFF = 0;
        this.LJI = 0;
        this.LJIILL = new JSONArray();
        this.LJIILLIIL.clear();
    }

    @Override // X.InterfaceC21385618fr
    public final JSONObject getAppInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC1564270qhS interfaceC1564270qhS = this.LJIIIIZZ;
            if (interfaceC1564270qhS != null) {
                jSONObject.put("aid", interfaceC1564270qhS.getAppID());
                jSONObject.put("appName", this.LJIIIIZZ.getAppName());
                jSONObject.put("appVersion", this.LJIIIIZZ.getAppVersion());
                jSONObject.put("netType", this.LJIIIIZZ.getNetType());
            }
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.co.AdInnovationManager", "gappi", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    @Override // X.InterfaceC21384318fe
    public final JSONObject LIZJ(String str) {
        InterfaceC21384318fe interfaceC21384318fe = this.LJIIL;
        if (interfaceC21384318fe != null) {
            return interfaceC21384318fe.LIZJ(str);
        }
        return new JSONObject();
    }

    @Override // X.InterfaceC21385618fr
    public final void LIZ(boolean z) {
        if (this.LJIIJJI != null && z) {
            long jCurrentTimeMillis = 0;
            if (this.LJIL > 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LJIL;
            }
            C21383618fX c21383618fX = this.LJIIJJI;
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            ((HashMap) mapLIZ).put("duration", Long.valueOf(jCurrentTimeMillis));
            c21383618fX.LIZJ("innovation_ad_container_real_display", mapLIZ);
        }
        InterfaceC21383918fa interfaceC21383918fa = this.LJIIJ;
        if (interfaceC21383918fa != null) {
            interfaceC21383918fa.LIZ(z);
        }
    }

    public C21383418fV(C21381518fC c21381518fC) {
        this.LIZ = -100;
        this.LJIIZILJ = false;
        this.LIZIZ = c21381518fC.LIZ;
        this.LJIIIIZZ = c21381518fC.LIZIZ;
        this.LJIIIZ = c21381518fC.LIZJ;
        this.LJIIJ = c21381518fC.LIZLLL;
        InterfaceC279890ArI interfaceC279890ArI = c21381518fC.LJ;
        this.LJIIL = c21381518fC.LJFF;
        this.LJIILJJIL = c21381518fC.LJI;
        this.LIZJ = UUID.randomUUID().toString();
        this.LIZ = 0;
        this.LJIIZILJ = false;
        this.LJIILIIL = new C21385018fl(this.LIZIZ, this, this.LJIIJ);
        this.LJIIJJI = new C21383618fX(this, this.LJIIJ, interfaceC279890ArI);
        InnovationData innovationData = this.LJIIIZ;
        if (innovationData != null && innovationData.getComponentData() != null) {
            this.LJII = this.LJIIIZ.getComponentData().getUrl();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:27:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(boolean r8) {
        /*
            r7 = this;
            boolean r0 = r7.LJIJ
            if (r0 != r8) goto L5
            return
        L5:
            int r1 = r7.LIZ
            r0 = 400(0x190, float:5.6E-43)
            if (r1 != r0) goto Lc
            return
        Lc:
            r7.LJIJ = r8
            if (r8 == 0) goto L58
            long r0 = java.lang.System.currentTimeMillis()
            r7.LJIL = r0
        L16:
            r2 = 0
        L18:
            X.18fX r6 = r7.LJIIJJI
            if (r6 == 0) goto L4c
            X.18fa r4 = r6.LIZ
            if (r4 == 0) goto L2c
            if (r8 == 0) goto L4d
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "viewAppeared"
            r4.sendEvent(r0, r1)
        L2c:
            java.util.Map r5 = r6.LIZ()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r8)
            r4 = r5
            java.util.HashMap r4 = (java.util.HashMap) r4
            java.lang.String r0 = "visible"
            r4.put(r0, r1)
            if (r8 != 0) goto L47
            java.lang.String r1 = "duration"
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            r4.put(r1, r0)
        L47:
            java.lang.String r0 = "innovation_ad_container_visible"
            r6.LIZJ(r0, r5)
        L4c:
            return
        L4d:
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>()
            java.lang.String r0 = "viewDisappeared"
            r4.sendEvent(r0, r1)
            goto L2c
        L58:
            long r1 = r7.LJIL
            r4 = -1
            int r0 = (r1 > r4 ? 1 : (r1 == r4 ? 0 : -1))
            if (r0 == 0) goto L16
            long r2 = java.lang.System.currentTimeMillis()
            long r0 = r7.LJIL
            long r2 = r2 - r0
            long r0 = r7.LJIJJLI
            long r0 = r0 + r2
            r7.LJIJJLI = r0
            r7.LJIL = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21383418fV.LJIILJJIL(boolean):void");
    }

    @Override // X.InterfaceC21385618fr
    public final void LIZLLL(JSONObject jSONObject) {
        HashMap map;
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            String strOptString = jSONObject.optString("label");
            if (!TextUtils.isEmpty(strOptString)) {
                String strOptString2 = jSONObject.optString("tag");
                String strOptString3 = jSONObject.optString("refer");
                Object objOpt = jSONObject.opt("extParam");
                HashMap map2 = new HashMap();
                if (objOpt instanceof JSONObject) {
                    JSONObject jSONObject2 = (JSONObject) objOpt;
                    if (jSONObject2 != null && jSONObject2.has("ad_extra_data")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("ad_extra_data");
                        map2 = new HashMap();
                        if (jSONObjectOptJSONObject != null) {
                            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                try {
                                    map2.put(next, jSONObjectOptJSONObject.get(next));
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.ut.jso11", "jtma", "org/json/JSONException", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                }
                            }
                        }
                    }
                } else if (objOpt instanceof Map) {
                    try {
                        HashMap map3 = (HashMap) objOpt;
                        if (map3 != null && map3.containsKey("ad_extra_data") && (map = (HashMap) map3.get("ad_extra_data")) != null) {
                            map2.putAll(map);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.sd.adinnovation.j.AdInnerActionDelegate", "sendJsAdLog", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    }
                }
                InterfaceC279890ArI interfaceC279890ArI = c21383618fX.LIZJ;
                if (interfaceC279890ArI != null) {
                    interfaceC279890ArI.LIZ(strOptString, strOptString2, strOptString3, map2);
                }
            }
        }
    }

    public final void LJIIJJI(int i, String str) {
        if (this.LIZ == 7) {
            return;
        }
        this.LIZ = 7;
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            Map<String, Object> mapLIZ = c21383618fX.LIZ();
            HashMap map = (HashMap) mapLIZ;
            map.put("state", "load_url_failed");
            map.put("error_code", Integer.valueOf(i));
            map.put("error_msg", str);
            c21383618fX.LIZJ("innovation_ad_container_load", mapLIZ);
        }
    }

    @Override // X.InterfaceC21385618fr
    public final JSONObject invoke(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject jSONObjectInvoke;
        if (this.LJIILIIL == null) {
            return new JSONObject();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JSB-REQ [");
        sb.append(str);
        sb.append("] ");
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = "";
        if (jSONObject == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        }
        sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilderCache.release(sb);
        C21385018fl c21385018fl = this.LJIILIIL;
        c21385018fl.getClass();
        try {
            InterfaceC21384418ff interfaceC21384418ff = (InterfaceC21384418ff) ((HashMap) c21385018fl.LIZLLL).get(str);
            if (interfaceC21384418ff == null) {
                jSONObjectInvoke = new JSONObject();
            } else {
                jSONObjectInvoke = interfaceC21384418ff.invoke(jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.adinnovation.j.AdInnovationJsBridges", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            jSONObjectInvoke = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("JSB-RSP [");
        sb2.append(str);
        sb2.append("] time:");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(" ");
        if (jSONObjectInvoke != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectInvoke);
        }
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2);
        StringBuilderCache.release(sb2);
        return jSONObjectInvoke;
    }

    @Override // X.InterfaceC21385618fr
    public void onAnchorChangeEvent(String str, int i, int i2, int i3, int i4) {
        C21383618fX c21383618fX = this.LJIIJJI;
        if (c21383618fX != null) {
            c21383618fX.LIZIZ(i, i2, i3, i4, str);
        }
        if (this.LJIIZILJ || TextUtils.isEmpty(str)) {
            return;
        }
        if (this.LJIILLIIL == null) {
            this.LJIILLIIL = new HashMap<>();
        }
        this.LJIILLIIL.put(str, new C21384218fd(str, i, i2, i3, i4));
    }
}
