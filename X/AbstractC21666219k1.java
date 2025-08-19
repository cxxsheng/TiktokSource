package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.applog.monitor.MonitorKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19k1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21666219k1 implements InterfaceC21673419lB {
    public static final C21671919kw LIZJ = new C0H2N<Keva>() { // from class: X.19kw
        @Override // X.C0H2N
        public final Keva LIZ(Object[] objArr) {
            return Keva.getRepo("applog_server_filter.keva");
        }
    };
    public final HashSet<String> LIZ;
    public final HashMap<String, HashSet<String>> LIZIZ;

    public abstract boolean LIZLLL(String str);

    public abstract boolean LJ(HashSet<String> hashSet, String str);

    public AbstractC21666219k1(HashSet hashSet, HashMap map) {
        this.LIZ = hashSet;
        this.LIZIZ = map;
    }

    public boolean LIZJ(String str, String str2) {
        HashMap<String, HashSet<String>> map;
        HashSet<String> hashSet;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        HashSet<String> hashSet2 = this.LIZ;
        if (hashSet2 != null && !hashSet2.isEmpty()) {
            if (LIZLLL(str)) {
                return false;
            }
            if (!TextUtils.isEmpty(str2) && (map = this.LIZIZ) != null && !map.isEmpty() && this.LIZIZ.containsKey(str) && (hashSet = this.LIZIZ.get(str)) != null && !hashSet.isEmpty()) {
                try {
                    Iterator<String> itKeys = new JSONObject(str2).keys();
                    while (itKeys.hasNext()) {
                        if (LJ(hashSet, itKeys.next())) {
                            try {
                                itKeys.remove();
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.app1.fi.AbstractEventFilter", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.app1.fi.AbstractEventFilter", "fil", "java/lang/Throwable", ProfileManager.VERSION);
                    return true;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC21673419lB
    public final boolean LIZIZ(MonitorKey monitorKey, String str, String str2) {
        if (!MonitorKey.event_v3.equals(monitorKey)) {
            return false;
        }
        return !LIZJ(str, str2);
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x014e: IGET (r2 I:X.19kO) = (r7 I:X.19jo) (LINE:50790734) X.19jo.LJJLIL X.19kO, block:B:76:0x0143 */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.19jo] */
    public static AbstractC21666219k1 LJFF(C21664919jo c21664919jo, String str, JSONObject jSONObject) {
        ?? r7;
        SharedPreferences.Editor editorEdit;
        JSONObject jSONObjectOptJSONObject;
        try {
            boolean z = c21664919jo.LJJLIIIJLLLLLLLZ;
            C21671919kw c21671919kw = LIZJ;
            if (z) {
                c21671919kw.LIZIZ(new Object[0]).clear();
                editorEdit = null;
            } else {
                editorEdit = KevaSpAopHook.getSharedPreferences(c21664919jo.LJIIIZ, str, 0).edit();
                editorEdit.clear().apply();
            }
            if (jSONObject == null || !jSONObject.has("event_list") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("event_list")) == null) {
                return null;
            }
            int iOptInt = jSONObjectOptJSONObject.optInt("is_block", 0);
            if (z) {
                c21671919kw.LIZIZ(new Object[0]).storeInt("is_block", iOptInt);
            } else {
                editorEdit.putInt("is_block", iOptInt);
            }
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
                if (z) {
                    c21671919kw.LIZIZ(new Object[0]).storeStringSetJustDisk("events", hashSet);
                } else {
                    editorEdit.putStringSet("events", hashSet);
                }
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
                    if (z) {
                        c21671919kw.LIZIZ(new Object[0]).storeStringSetJustDisk((String) entry.getKey(), (Set) entry.getValue());
                    } else {
                        editorEdit.putStringSet((String) entry.getKey(), (Set) entry.getValue());
                    }
                }
            }
            if (editorEdit != null) {
                editorEdit.apply();
            }
            if (iOptInt > 0) {
                return new C21671419kr(hashSet, map);
            }
            return new C21671619kt(hashSet, map);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.app1.fi.AbstractEventFilter", "parseFilterFromServer", "java/lang/Throwable", ProfileManager.VERSION);
            r7.LJJLIL.LJIILLIIL(null, "parseFilterFromServer error: ", th, new Object[0]);
            return null;
        }
    }
}
