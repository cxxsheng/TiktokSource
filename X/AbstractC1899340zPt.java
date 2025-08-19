package X;

import X.C2177931A5k;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0zPt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1899340zPt<T extends C2177931A5k> {
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final List<Pair<C1899350zPu, T>> LIZIZ = new CopyOnWriteArrayList();
    public T LIZJ;

    public abstract String LIZ();

    public abstract T LIZJ(Object obj);

    public static Set LIZLLL(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() != 0) {
            HashSet hashSet = new HashSet();
            for (int i = 0; i < jSONArray.length(); i++) {
                String strOptString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(strOptString)) {
                    hashSet.add(strOptString);
                }
            }
            return hashSet;
        }
        return null;
    }

    public final T LIZIZ(String str) {
        Uri uri;
        C1899350zPu c1899350zPu;
        if (TextUtils.isEmpty(str) || !this.LIZ.get() || (uri = Uri.parse(str)) == null) {
            return null;
        }
        String host = uri.getHost();
        String path = uri.getPath();
        if (!TextUtils.isEmpty(host) && !TextUtils.isEmpty(path)) {
            Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
            loop0: while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                if (pair != null && (c1899350zPu = (C1899350zPu) pair.first) != null) {
                    Set<String> set = c1899350zPu.LIZ;
                    boolean z = false;
                    if (set != null && ((HashSet) set).contains(host)) {
                        Logger.debug();
                    } else {
                        boolean z2 = false;
                        Set<String> set2 = c1899350zPu.LIZIZ;
                        if (set2 == null) {
                            break;
                        }
                        Iterator it2 = ((HashSet) set2).iterator();
                        while (it2.hasNext()) {
                            if (UrlUtils.matchPattern(host, (String) it2.next())) {
                                Logger.debug();
                                z2 = true;
                            }
                        }
                        if (!z2) {
                            break;
                        }
                    }
                    Set<String> set3 = c1899350zPu.LIZJ;
                    if (set3 != null && ((HashSet) set3).contains(path)) {
                        Logger.debug();
                    } else {
                        Set<String> set4 = c1899350zPu.LIZLLL;
                        if (set4 != null) {
                            Iterator it3 = ((HashSet) set4).iterator();
                            while (it3.hasNext()) {
                                if (path.startsWith((String) it3.next())) {
                                    Logger.debug();
                                    break loop0;
                                }
                            }
                        }
                        Set<String> set5 = c1899350zPu.LJ;
                        if (set5 != null) {
                            Iterator it4 = ((HashSet) set5).iterator();
                            while (it4.hasNext()) {
                                if (path.contains((String) it4.next())) {
                                    Logger.debug();
                                    break loop0;
                                }
                            }
                        }
                        Set<Pattern> set6 = c1899350zPu.LJFF;
                        if (set6 != null) {
                            Iterator it5 = ((HashSet) set6).iterator();
                            while (true) {
                                if (it5.hasNext()) {
                                    Pattern pattern = (Pattern) it5.next();
                                    if (pattern != null) {
                                        try {
                                            if (pattern.matcher(path).matches()) {
                                                try {
                                                    Logger.debug();
                                                    break loop0;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    z = true;
                                                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.con1.hostpathmatch.TTHostPathRuleBaseTNCConfig", "gva", "java/lang/Throwable", ProfileManager.VERSION);
                                                }
                                            } else {
                                                continue;
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    }
                                } else if (!z) {
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                    return (T) pair.second;
                }
            }
            Logger.debug();
            return this.LIZJ;
        }
        return null;
    }

    public final boolean LJ(JSONObject jSONObject) {
        boolean z;
        Set<String> set;
        Set<String> set2;
        Set<String> set3;
        Set<Pattern> set4;
        this.LIZ.set(false);
        ((CopyOnWriteArrayList) this.LIZIZ).clear();
        if (jSONObject.length() == 0) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(LIZ());
        if (jSONObjectOptJSONObject == null || jSONObjectOptJSONObject.length() == 0) {
            return true;
        }
        AtomicBoolean atomicBoolean = this.LIZ;
        if (jSONObjectOptJSONObject.optInt("enabled", 0) > 0) {
            z = true;
        } else {
            z = false;
        }
        atomicBoolean.set(z);
        if (!this.LIZ.get()) {
            return true;
        }
        Object objOpt = jSONObjectOptJSONObject.opt("default");
        if (objOpt != null) {
            this.LIZJ = (T) LIZJ(objOpt);
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("rule_list");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(i);
            if (jSONObjectOptJSONObject2 != null && jSONObjectOptJSONObject2.length() != 0) {
                C1899350zPu c1899350zPu = new C1899350zPu();
                c1899350zPu.LIZ = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("host_eq"));
                c1899350zPu.LIZIZ = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("host_wc"));
                Set<String> set5 = c1899350zPu.LIZ;
                if ((set5 == null || ((HashSet) set5).isEmpty()) && ((set = c1899350zPu.LIZIZ) == null || ((HashSet) set).isEmpty())) {
                    Logger.debug();
                } else {
                    c1899350zPu.LIZJ = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("path_eq"));
                    c1899350zPu.LIZLLL = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("path_prefix"));
                    c1899350zPu.LJ = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("path_contain"));
                    Set setLIZLLL = LIZLLL(jSONObjectOptJSONObject2.optJSONArray("path_pattern"));
                    if (setLIZLLL != null) {
                        c1899350zPu.LJFF = new HashSet();
                        Iterator it = ((HashSet) setLIZLLL).iterator();
                        while (it.hasNext()) {
                            try {
                                ((HashSet) c1899350zPu.LJFF).add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile((String) it.next()));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.con1.hostpathmatch.TTHostPathRuleBaseTNCConfig", "parseTNCConfig", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    Set<String> set6 = c1899350zPu.LIZJ;
                    if ((set6 == null || ((HashSet) set6).isEmpty()) && (((set2 = c1899350zPu.LIZLLL) == null || ((HashSet) set2).isEmpty()) && (((set3 = c1899350zPu.LJ) == null || ((HashSet) set3).isEmpty()) && ((set4 = c1899350zPu.LJFF) == null || ((HashSet) set4).isEmpty())))) {
                        Logger.debug();
                    } else {
                        Object objOpt2 = jSONObjectOptJSONObject2.opt("value");
                        if (objOpt2 == null) {
                            Logger.debug();
                        } else {
                            C2177931A5k c2177931A5kLIZJ = LIZJ(objOpt2);
                            if (c2177931A5kLIZJ == null) {
                                Logger.debug();
                            } else {
                                TextUtils.isEmpty(jSONObjectOptJSONObject2.optString("sign"));
                                ((CopyOnWriteArrayList) this.LIZIZ).add(new Pair(c1899350zPu, c2177931A5kLIZJ));
                            }
                        }
                    }
                }
            }
        }
        return true;
    }
}
