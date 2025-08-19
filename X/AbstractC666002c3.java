package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Request;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02c3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public abstract class AbstractC666002c3 {
    public static final /* synthetic */ int LJII = 0;
    public final int LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public final Set<String> LIZLLL = new HashSet();
    public final Set<String> LJ = new HashSet();
    public final Set<String> LJFF = new HashSet();
    public final Set<Pattern> LJI = new HashSet();

    public abstract boolean LIZ(Request request, Map<String, List<String>> map);

    public abstract void LIZLLL(JSONObject jSONObject);

    public static boolean LIZIZ(Set<?> set) {
        if (set != null && !set.isEmpty()) {
            return false;
        }
        return true;
    }

    public AbstractC666002c3(int i) {
        this.LIZ = i;
        this.LIZIZ = i;
    }

    public final void LJ(JSONObject jSONObject) {
        LJFF(jSONObject.optJSONArray("host_group"), this.LIZLLL);
        LJFF(jSONObject.optJSONArray("equal_group"), this.LJ);
        LJFF(jSONObject.optJSONArray("prefix_group"), this.LJFF);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pattern_group");
        Set<Pattern> set = this.LJI;
        if (jSONArrayOptJSONArray != null && set != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        try {
                            ((HashSet) set).add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(string, 2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.queryfilter.QueryFilterAction", "parseArraySetPatternConfig", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterAction", "parseArraySetPatternConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }

    public final boolean LIZJ(Request request) {
        if (this.LIZJ && !C666102c4.LIZJ().LIZJ.get()) {
            return false;
        }
        if (!LIZIZ(this.LIZLLL)) {
            String host = request.getHost();
            if (!TextUtils.isEmpty(host)) {
                Iterator it = ((HashSet) this.LIZLLL).iterator();
                while (it.hasNext()) {
                    if (UrlUtils.matchPattern(host, (String) it.next())) {
                    }
                }
            }
            return false;
        }
        String path = request.getPath();
        if (TextUtils.isEmpty(path)) {
            Logger.debug();
            return false;
        }
        int length = path.length();
        if (length > 1) {
            int i = length - 1;
            if (path.substring(i).equals("/")) {
                path = path.substring(0, i);
            }
        }
        if (!LIZIZ(this.LJ) && ((HashSet) this.LJ).contains(path)) {
            return true;
        }
        if (!LIZIZ(this.LJFF)) {
            Iterator it2 = ((HashSet) this.LJFF).iterator();
            while (it2.hasNext()) {
                if (path.startsWith((String) it2.next())) {
                    return true;
                }
            }
        }
        if (!LIZIZ(this.LJI)) {
            Iterator it3 = ((HashSet) this.LJI).iterator();
            while (it3.hasNext()) {
                Pattern pattern = (Pattern) it3.next();
                if (pattern != null) {
                    try {
                        if (pattern.matcher(path).matches()) {
                            return true;
                        }
                    } catch (IllegalArgumentException e) {
                        CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterAction", "isMatchUrlRules", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    }
                }
            }
        }
        return false;
    }

    public static void LJFF(JSONArray jSONArray, Set set) {
        if (jSONArray != null && set != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                    if (!TextUtils.isEmpty(string)) {
                        ((HashSet) set).add(string);
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.fr.bas.n.queryfilter.QueryFilterAction", "parseArraySetStringConfig", "org/json/JSONException", ProfileManager.VERSION);
                    return;
                }
            }
        }
    }
}
