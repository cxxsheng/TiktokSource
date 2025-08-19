package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.tnc.TNCManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177581A4b {
    public final Context LIZ;
    public final boolean LIZJ;
    public String LIZLLL = "";
    public C1A4T LIZIZ = new C1A4T();

    public static String LIZIZ() {
        if (TextUtils.isEmpty(TNCManager.LJJII)) {
            return null;
        }
        try {
            String string = JSONObjectProtectorUtils.getString(new JSONObject(TNCManager.LJJII), "data");
            Logger.debug();
            return string;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ttn.tnc.TNCConfigHandler", "loadGetDomainDefaultJson", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZJ(long j) {
        JSONObject jSONObjectOptJSONObject;
        String string;
        try {
            boolean z = Boolean.parseBoolean(C2177631A4g.LIZ(7, this.LIZ));
            String strLIZ = C2177631A4g.LIZ(4, this.LIZ);
            if (TextUtils.isEmpty(strLIZ)) {
                strLIZ = LIZIZ();
                if (TextUtils.isEmpty(strLIZ)) {
                    Logger.debug();
                    return;
                }
                z = false;
            }
            JSONObject jSONObject = new JSONObject(strLIZ);
            if (!z || (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) == null) {
                jSONObjectOptJSONObject = jSONObject;
            }
            C1A4T c1a4tLJ = LJ(jSONObjectOptJSONObject);
            C1894690zIO.LJI().LJII(j, C2177631A4g.LIZ(5, this.LIZ), C2177631A4g.LIZ(6, this.LIZ), jSONObjectOptJSONObject, TNCManager.TNCUpdateSource.TTCACHE.mValue);
            LIZLLL(jSONObjectOptJSONObject);
            if (Logger.debug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadLocalConfigForOtherProcess, config: ");
                if (c1a4tLJ != null) {
                    string = c1a4tLJ.toString();
                } else {
                    string = "null";
                }
                sb.append(string);
                Logger.d("TNCConfigHandler", StringBuilderCache.release(sb));
            }
            if (c1a4tLJ != null) {
                this.LIZIZ = c1a4tLJ;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.tnc.TNCConfigHandler", "loadLocalConfigForOtherProcess", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.debug();
        }
    }

    public static C1A4T LJ(JSONObject jSONObject) {
        boolean z;
        try {
            ((ConcurrentHashMap) C1894690zIO.LJI().LJIIIZ).clear();
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("tnc_config");
            C1A4T c1a4t = new C1A4T();
            if (jSONObjectOptJSONObject == null) {
                return c1a4t;
            }
            boolean z2 = true;
            if (jSONObjectOptJSONObject.has("local_enable")) {
                if (JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "local_enable") == 0) {
                    z = false;
                } else {
                    z = true;
                }
                c1a4t.LIZ = z;
            }
            if (jSONObjectOptJSONObject.has("probe_enable")) {
                if (JSONObjectProtectorUtils.getInt(jSONObjectOptJSONObject, "probe_enable") == 0) {
                    z2 = false;
                }
                c1a4t.LIZIZ = z2;
            }
            if (jSONObjectOptJSONObject.has("local_host_filter")) {
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, "local_host_filter");
                HashMap map = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                        if (!TextUtils.isEmpty(string)) {
                            map.put(string, 0);
                        }
                    }
                }
                c1a4t.LIZJ = map;
            } else {
                c1a4t.LIZJ = null;
            }
            if (jSONObjectOptJSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObjectOptJSONObject, "host_replace_map");
                if (jSONObject2.length() > 0) {
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string2 = JSONObjectProtectorUtils.getString(jSONObject2, next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            ((ConcurrentHashMap) C1894690zIO.LJI().LJIIIZ).put(next, string2);
                        }
                    }
                }
            }
            c1a4t.LIZLLL = jSONObjectOptJSONObject.optInt("req_to_cnt", c1a4t.LIZLLL);
            c1a4t.LJ = jSONObjectOptJSONObject.optInt("req_to_api_cnt", c1a4t.LJ);
            c1a4t.LJFF = jSONObjectOptJSONObject.optInt("req_to_ip_cnt", c1a4t.LJFF);
            c1a4t.LJI = jSONObjectOptJSONObject.optInt("req_err_cnt", c1a4t.LJI);
            c1a4t.LJII = jSONObjectOptJSONObject.optInt("req_err_api_cnt", c1a4t.LJII);
            c1a4t.LJIIIIZZ = jSONObjectOptJSONObject.optInt("req_err_ip_cnt", c1a4t.LJIIIIZZ);
            c1a4t.LJIIIZ = jSONObjectOptJSONObject.optInt("update_interval", c1a4t.LJIIIZ);
            c1a4t.LJIIJ = jSONObjectOptJSONObject.optInt("update_random_range", c1a4t.LJIIJ);
            c1a4t.LJIIJJI = jSONObjectOptJSONObject.optString("http_code_black", c1a4t.LJIIJJI);
            return c1a4t;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ttn.tnc.TNCConfigHandler", "parseConfigFromJson", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x04db  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x04ef  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0506  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0538  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x054e  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x0559  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0564  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x056f  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x0573  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0575  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x0577  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0579  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x057b  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x057d  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0595 A[Catch: all -> 0x061d, TryCatch #5 {all -> 0x061d, blocks: (B:267:0x057f, B:269:0x0595, B:270:0x059c, B:272:0x05a2, B:274:0x05aa), top: B:317:0x057f }] */
    /* JADX WARN: Removed duplicated region for block: B:274:0x05aa A[Catch: all -> 0x061d, TRY_LEAVE, TryCatch #5 {all -> 0x061d, blocks: (B:267:0x057f, B:269:0x0595, B:270:0x059c, B:272:0x05a2, B:274:0x05aa), top: B:317:0x057f }] */
    /* JADX WARN: Removed duplicated region for block: B:278:0x05ce A[Catch: all -> 0x0612, TryCatch #1 {all -> 0x0612, blocks: (B:276:0x05b8, B:278:0x05ce, B:279:0x05d5, B:281:0x05db, B:283:0x05e3), top: B:309:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05e3 A[Catch: all -> 0x0612, TRY_LEAVE, TryCatch #1 {all -> 0x0612, blocks: (B:276:0x05b8, B:278:0x05ce, B:279:0x05d5, B:281:0x05db, B:283:0x05e3), top: B:309:0x05b8 }] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x05f5  */
    /* JADX WARN: Type inference failed for: r0v70, types: [X.0zPt, X.1A5f] */
    /* JADX WARN: Type inference failed for: r0v80, types: [X.0zPt, X.1A5h] */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(org.json.JSONObject r19) {
        /*
            Method dump skipped, instructions count: 1583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177581A4b.LIZLLL(org.json.JSONObject):void");
    }

    public C2177581A4b(Context context, boolean z) {
        this.LIZ = context;
        this.LIZJ = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x01bc A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01d1 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(java.lang.Object r28, com.bytedance.ttnet.tnc.TNCManager.TNCUpdateSource r29, java.lang.String r30, long r31) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2177581A4b.LIZ(java.lang.Object, com.bytedance.ttnet.tnc.TNCManager$TNCUpdateSource, java.lang.String, long):boolean");
    }
}
