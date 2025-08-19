package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14vX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public abstract class AbstractC20463614vX {
    public final HashSet<String> LIZ;
    public final HashMap<String, HashSet<String>> LIZIZ;

    public abstract boolean LIZIZ(String str);

    public abstract boolean LIZJ(HashSet<String> hashSet, String str);

    public static final AbstractC20463614vX LIZLLL(Context context) {
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_filter_name", 0);
            HashSet hashSet = new HashSet();
            HashMap map = new HashMap();
            try {
                Map<String, ?> all = sharedPreferences.getAll();
                if (all != null && all.size() > 0) {
                    int i = 0;
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        if (entry != null) {
                            String key = entry.getKey();
                            if ("is_block".equals(key)) {
                                i = sharedPreferences.getInt("is_block", 0);
                            } else if ("events".equals(key)) {
                                try {
                                    Set set = (Set) entry.getValue();
                                    if (set != null && set.size() > 0) {
                                        hashSet.addAll(set);
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.com.app1.fi.AbstractEventFilter", "parseFilterFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                            } else if (!TextUtils.isEmpty(key)) {
                                HashSet hashSet2 = new HashSet();
                                try {
                                    Set set2 = (Set) entry.getValue();
                                    if (set2 != null && set2.size() > 0) {
                                        hashSet2.addAll(set2);
                                    }
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.com.app1.fi.AbstractEventFilter", "parseFilterFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                if (hashSet2.size() > 0) {
                                    map.put(key, hashSet2);
                                }
                            }
                        }
                    }
                    if (i > 0) {
                        return new C20463714vY(map, hashSet);
                    }
                    return new C20463814vZ(map, hashSet);
                }
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.com.app1.fi.AbstractEventFilter", "parseFilterFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return null;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.s.a.com.app1.fi.AbstractEventFilter", "parseFilterFromLocal", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public AbstractC20463614vX(HashMap map, HashSet hashSet) {
        this.LIZ = hashSet;
        this.LIZIZ = map;
    }

    public boolean LIZ(String str, JSONObject jSONObject) {
        HashMap<String, HashSet<String>> map;
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HashSet<String> hashSet2 = this.LIZ;
        if (hashSet2 != null && hashSet2.size() > 0) {
            if (LIZIZ(str)) {
                return false;
            }
            if (jSONObject != null && (map = this.LIZIZ) != null && map.size() > 0 && this.LIZIZ.containsKey(str) && (hashSet = this.LIZIZ.get(str)) != null && hashSet.size() > 0) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    if (LIZJ(hashSet, itKeys.next())) {
                        try {
                            itKeys.remove();
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.fi.AbstractEventFilter", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
        return true;
    }

    public static final AbstractC20463614vX LJ(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "sp_filter_name", 0).edit();
            editorEdit.clear().commit();
            if (jSONObject == null || !jSONObject.has("event_list") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_list")) == null) {
                return null;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("is_block", 0);
            editorEdit.putInt("is_block", iOptInt);
            HashSet hashSet = new HashSet();
            JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("events");
            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        hashSet.add(strOptString);
                    }
                }
            }
            if (hashSet.size() > 0) {
                editorEdit.putStringSet("events", hashSet);
            }
            HashMap map = new HashMap();
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("params");
            if (jSONObjectOptJSONObject2 != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    if (!TextUtils.isEmpty(next)) {
                        HashSet hashSet2 = new HashSet();
                        JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject2.optJSONArray(next);
                        if (jSONArrayOptJSONArray2 != null && jSONArrayOptJSONArray2.length() > 0) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                String strOptString2 = jSONArrayOptJSONArray2.optString(i2);
                                if (!TextUtils.isEmpty(strOptString2)) {
                                    hashSet2.add(strOptString2);
                                }
                            }
                        }
                        if (hashSet2.size() > 0) {
                            map.put(next, hashSet2);
                        }
                    }
                }
            }
            if (map.size() > 0) {
                for (Map.Entry entry : map.entrySet()) {
                    editorEdit.putStringSet((String) entry.getKey(), (Set) entry.getValue());
                }
            }
            editorEdit.commit();
            if (iOptInt > 0) {
                return new C20463714vY(map, hashSet);
            }
            return new C20463814vZ(map, hashSet);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.com.app1.fi.AbstractEventFilter", "parseFilterFromServer", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
