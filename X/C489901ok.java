package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.01ok, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C489901ok {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZLLL(JSONArray jSONArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONArray, "<this>");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            Object objLJ = jSONArray.get(i);
            if (objLJ instanceof JSONArray) {
                objLJ = LIZLLL((JSONArray) objLJ);
            } else if (objLJ instanceof JSONObject) {
                objLJ = LJ((JSONObject) objLJ);
            }
            Intrinsics.checkNotNull(objLJ);
            arrayList.add(objLJ);
        }
        return arrayList;
    }

    public static Map LJ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objLJ = jSONObject.get(next);
            if (objLJ instanceof JSONArray) {
                objLJ = LIZLLL((JSONArray) objLJ);
            } else if (objLJ instanceof JSONObject) {
                objLJ = LJ((JSONObject) objLJ);
            }
            map.put(next, objLJ);
        }
        return map;
    }

    public static List LIZIZ(String str, String str2) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        boolean z2 = true;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (str2.length() != 0) {
                z2 = false;
            }
            if (!z2) {
                try {
                    C490001ol c490001ol = (C490001ol) GsonProvider.CC.get().getGson().fromJson(str, C490001ol.class);
                    c490001ol.getClass();
                    return arrayList;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud22.fee83", "gjudstr", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        return arrayList;
    }

    public static void LIZJ(Map outputMap, Map map) {
        HashMap map2;
        Intrinsics.checkNotNullParameter(outputMap, "outputMap");
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() instanceof HashMap) {
                    Object value = entry.getValue();
                    if (value instanceof HashMap) {
                        map2 = (HashMap) value;
                    } else {
                        map2 = null;
                    }
                    LIZJ(outputMap, map2);
                } else {
                    ((HashMap) outputMap).put(entry.getKey(), entry.getValue());
                }
            }
        }
    }

    public static int LIZ(String str, List list) {
        int iIntValue;
        int iIntValue2;
        Integer num;
        int i = 0;
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((HashMap) LJ(new JSONObject(str))).entrySet()) {
                String str2 = (String) entry.getKey();
                Locale ROOT = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                String lowerCase = str2.toLowerCase(ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                Object value = entry.getValue();
                if ((value instanceof Integer) && (num = (Integer) value) != null) {
                    iIntValue2 = num.intValue();
                } else {
                    iIntValue2 = 0;
                }
                linkedHashMap.put(lowerCase, Integer.valueOf(iIntValue2));
            }
            Iterator it = list.iterator();
            i = 0;
            while (it.hasNext()) {
                try {
                    String str3 = (String) it.next();
                    Locale ROOT2 = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                    String lowerCase2 = str3.toLowerCase(ROOT2);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    Integer num2 = (Integer) linkedHashMap.get(lowerCase2);
                    if (num2 != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    i += iIntValue;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.aud22.fee83", "con1tbit2massta", "java/lang/Exception", ProfileManager.VERSION);
                    return i;
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return i;
    }
}
