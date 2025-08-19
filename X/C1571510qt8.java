package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0qt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571510qt8 {
    public static C1557320qWF LIZ(String str) {
        JSONObject jSONObjectOptJSONObject;
        C1557320qWF c1557320qWF = new C1557320qWF();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("config");
            boolean z = true;
            if (jSONObjectOptJSONObject2 != null) {
                try {
                    C1571620qtJ c1571620qtJ = new C1571620qtJ();
                    jSONObjectOptJSONObject2.optLong("period", 8600L);
                    c1571620qtJ.LIZ = jSONObjectOptJSONObject2.optBoolean("use_cache", true);
                    c1571620qtJ.LIZIZ = jSONObjectOptJSONObject2.optString("seclink_settings_version", "");
                    c1571620qtJ.LIZJ = jSONObjectOptJSONObject2.optInt("error_overwhelming_count", 50);
                    c1571620qtJ.LIZLLL = jSONObjectOptJSONObject2.optLong("error_overwhelming_duration", 1800L);
                    c1571620qtJ.LJ = jSONObjectOptJSONObject2.optLong("safe_duration_after_overwhelming", 1800L);
                    c1571620qtJ.LJI = jSONObjectOptJSONObject2.optDouble("sync_check_time_limit", 1.0d);
                    c1571620qtJ.LJFF = jSONObjectOptJSONObject2.optBoolean("custom_settings_biz_first", true);
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("settings_url_array");
                    if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                        ArrayList arrayList = new ArrayList();
                        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                            arrayList.add(jSONArrayOptJSONArray.optString(i));
                        }
                        c1571620qtJ.LJII = arrayList;
                    }
                    JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray("verify_host_array");
                    if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                        ArrayList arrayList2 = new ArrayList();
                        for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                            arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
                        }
                        c1571620qtJ.LJIIIIZZ = arrayList2;
                    }
                    c1557320qWF.LIZ = c1571620qtJ;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.webx.sec1.uti.JsonParsUtil", "paset1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("global");
            if (jSONObjectOptJSONObject3 != null) {
                try {
                    C1571630qtK c1571630qtK = new C1571630qtK();
                    c1571630qtK.LIZ = jSONObjectOptJSONObject3.optBoolean("enable", true);
                    c1571630qtK.LIZIZ = jSONObjectOptJSONObject3.optBoolean("async_mode", true);
                    c1571630qtK.LIZJ = jSONObjectOptJSONObject3.optBoolean("use_verify_mode_v2", true);
                    JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject3.optJSONArray("scheme");
                    if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                        HashSet hashSet = new HashSet();
                        for (int i3 = 0; i3 < jSONArrayOptJSONArray3.length(); i3++) {
                            hashSet.add(jSONArrayOptJSONArray3.optString(i3));
                        }
                        c1571630qtK.LIZLLL = hashSet;
                    }
                    c1557320qWF.LIZJ = c1571630qtK;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.webx.sec1.uti.JsonParsUtil", "paset1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
            JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("scenes");
            if (jSONObjectOptJSONObject4 != null) {
                try {
                    Iterator<String> itKeys = jSONObjectOptJSONObject4.keys();
                    HashMap map = new HashMap();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && (jSONObjectOptJSONObject = jSONObjectOptJSONObject4.optJSONObject(next)) != null) {
                            C1571600qtH c1571600qtH = new C1571600qtH();
                            c1571600qtH.LIZ = next;
                            c1571600qtH.LIZLLL = jSONObjectOptJSONObject.optBoolean("use_verify_mode_v2", z);
                            c1571600qtH.LIZIZ = jSONObjectOptJSONObject.optBoolean("enable", z);
                            c1571600qtH.LIZJ = jSONObjectOptJSONObject.optBoolean("async_mode", z);
                            JSONArray jSONArrayOptJSONArray4 = jSONObjectOptJSONObject.optJSONArray("scheme");
                            if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                                HashSet hashSet2 = new HashSet();
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                    hashSet2.add(jSONArrayOptJSONArray4.optString(i4));
                                }
                                c1571600qtH.LJ = hashSet2;
                            }
                            map.put(next, c1571600qtH);
                        }
                        z = true;
                    }
                    c1557320qWF.LIZIZ = map;
                    return c1557320qWF;
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.webx.sec1.uti.JsonParsUtil", "paset1", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                    return c1557320qWF;
                }
            }
        } catch (Exception e4) {
            CatcherTrace.reportThrowable(e4, "c.b.webx.sec1.uti.JsonParsUtil", "paset1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
        }
        return c1557320qWF;
    }
}
