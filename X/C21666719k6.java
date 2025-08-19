package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19k6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21666719k6 {
    public static final List<String> LIZ = Collections.singletonList("EventPriorityLoader");

    public static void LIZ(C21664919jo c21664919jo, C21665019jp c21665019jp, C21667219kB c21667219kB, JSONArray jSONArray) {
        JSONArray jSONArrayOptJSONArray;
        Object objOpt;
        JSONArray jSONArrayOptJSONArray2;
        HashMap map = new HashMap();
        c21667219kB.LJFF = new HashMap();
        if (jSONArray != null && jSONArray.length() > 0) {
            c21667219kB.LJI = jSONArray;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject != null) {
                        C21670419kh c21670419kh = new C21670419kh();
                        int iOptInt = jSONObjectOptJSONObject.optInt("priority");
                        c21670419kh.LIZ = iOptInt;
                        if (iOptInt > c21667219kB.LIZJ) {
                            c21667219kB.LIZJ = iOptInt;
                        }
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("interval_multiple");
                        c21670419kh.LIZJ = iOptInt2;
                        if (iOptInt2 <= 0) {
                            c21670419kh.LIZJ = 1;
                        }
                        long j = c21667219kB.LIZIZ * c21670419kh.LIZJ * 1000;
                        c21670419kh.LIZLLL = j;
                        c21670419kh.LJIIJ = new C21663919je(c21664919jo, c21665019jp, j);
                        c21670419kh.LJI = jSONObjectOptJSONObject.optString("report_host");
                        c21670419kh.LJII = jSONObjectOptJSONObject.optString("report_path");
                        JSONArray jSONArrayOptJSONArray3 = jSONObjectOptJSONObject.optJSONArray("events");
                        if (jSONArrayOptJSONArray3 != null && jSONArrayOptJSONArray3.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray3.length(); i2++) {
                                String strOptString = jSONArrayOptJSONArray3.optString(i2);
                                if (!TextUtils.isEmpty(strOptString)) {
                                    ((HashMap) c21667219kB.LJFF).put(strOptString, Integer.valueOf(c21670419kh.LIZ));
                                }
                            }
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("param_keys");
                        if (jSONObjectOptJSONObject2 != null) {
                            c21670419kh.LJ = new HashMap();
                            Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!TextUtils.isEmpty(next) && (jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(next)) != null && jSONArrayOptJSONArray2.length() > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (int i3 = 0; i3 < jSONArrayOptJSONArray2.length(); i3++) {
                                        JSONArray jSONArrayOptJSONArray4 = jSONArrayOptJSONArray2.optJSONArray(i3);
                                        if (jSONArrayOptJSONArray4 != null && jSONArrayOptJSONArray4.length() > 0) {
                                            HashSet hashSet = new HashSet();
                                            for (int i4 = 0; i4 < jSONArrayOptJSONArray4.length(); i4++) {
                                                String strOptString2 = jSONArrayOptJSONArray4.optString(i4);
                                                if (!TextUtils.isEmpty(strOptString2)) {
                                                    hashSet.add(strOptString2);
                                                }
                                            }
                                            arrayList.add(hashSet);
                                        }
                                    }
                                    ((HashMap) c21670419kh.LJ).put(next, arrayList);
                                }
                            }
                        }
                        JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("param_key_values");
                        if (jSONObjectOptJSONObject3 != null) {
                            c21670419kh.LJFF = new HashMap();
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                if (!TextUtils.isEmpty(next2) && (jSONArrayOptJSONArray = jSONObjectOptJSONObject3.optJSONArray(next2)) != null && jSONArrayOptJSONArray.length() > 0) {
                                    ArrayList arrayList2 = new ArrayList();
                                    for (int i5 = 0; i5 < jSONArrayOptJSONArray.length(); i5++) {
                                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(i5);
                                        if (jSONObjectOptJSONObject4 != null) {
                                            HashMap map2 = new HashMap();
                                            Iterator<String> itKeys3 = jSONObjectOptJSONObject4.keys();
                                            while (itKeys3.hasNext()) {
                                                String next3 = itKeys3.next();
                                                if (!TextUtils.isEmpty(next3) && (objOpt = jSONObjectOptJSONObject4.opt(next3)) != null) {
                                                    map2.put(next3, objOpt);
                                                }
                                            }
                                            arrayList2.add(map2);
                                        }
                                    }
                                    ((HashMap) c21670419kh.LJFF).put(next2, arrayList2);
                                }
                            }
                        }
                        map.put(Integer.valueOf(c21670419kh.LIZ), c21670419kh);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.app1.pri7.EventPriorityLoader", "parsePriorityMapFromJsonArray", "java/lang/Throwable", ProfileManager.VERSION);
                    c21664919jo.LJJLIL.LJIILLIIL(LIZ, "parsePriorityMapFromJsonArray failed", th, new Object[0]);
                    return;
                }
            }
            Iterator it = map.values().iterator();
            while (it.hasNext()) {
                ((C21670419kh) it.next()).LIZIZ = c21667219kB.LIZJ;
            }
            c21667219kB.LIZIZ(map);
        }
    }
}
