package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import okhttp3.Headers;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0ITp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471340ITp {
    public static volatile boolean LIZ;
    public static final CopyOnWriteArraySet<String> LIZIZ = new CopyOnWriteArraySet<>();
    public static final CopyOnWriteArraySet<String> LIZJ = new CopyOnWriteArraySet<>();

    public static Set<String> LIZIZ(Headers headers) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = LIZJ;
        if (!copyOnWriteArraySet.isEmpty() && headers != null && headers.size() != 0) {
            HashSet hashSet = new HashSet();
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (headers.get(next) != null) {
                    hashSet.add(next);
                }
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
        }
        return null;
    }

    public static Set<String> LIZ(List<String> list) {
        CopyOnWriteArraySet<String> copyOnWriteArraySet = LIZIZ;
        if (!copyOnWriteArraySet.isEmpty() && !list.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator<String> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                String next = it.next();
                for (String str : list) {
                    if (str != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(next);
                        sb.append("=");
                        if (str.contains(StringBuilderCache.release(sb))) {
                            hashSet.add(next);
                        }
                    }
                }
            }
            if (hashSet.size() > 0) {
                return hashSet;
            }
            return null;
        }
        return null;
    }

    public static void LIZJ(JSONArray jSONArray, CopyOnWriteArraySet<String> copyOnWriteArraySet) {
        if (jSONArray != null && copyOnWriteArraySet != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        copyOnWriteArraySet.add(string);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.con1.InsecureRequestControlConfig", "parseArraySetStringConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }
}
