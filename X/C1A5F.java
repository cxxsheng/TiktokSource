package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.1A5F, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A5F {
    public static volatile C1A5F LIZJ;
    public volatile int LIZ;
    public final List<C1A5I> LIZIZ = new CopyOnWriteArrayList();

    public static C1A5F LIZJ() {
        if (LIZJ == null) {
            synchronized (C1A5F.class) {
                if (LIZJ == null) {
                    LIZJ = new C1A5F();
                }
            }
        }
        return LIZJ;
    }

    public final C1A5I LIZ(String str) {
        Iterator it = ((CopyOnWriteArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            C1A5I c1a5i = (C1A5I) it.next();
            if (c1a5i.LJIIIIZZ.equals(str)) {
                return c1a5i;
            }
        }
        return null;
    }

    public final void LJ(String str) {
        Logger.debug();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.LIZ = jSONObject.optInt("enabled_v2", 0);
            ((CopyOnWriteArrayList) this.LIZIZ).clear();
            JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject, "match_rules");
            for (int i = 0; i < jSONArray.length(); i++) {
                LJI((JSONObject) jSONArray.get(i));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.CronetSsCallConfig", "onNetConfigChanged", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.debug();
        }
    }

    public final void LJI(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        ArrayList arrayList = new ArrayList();
        LJFF("host_group", arrayList, jSONObject);
        ArrayList arrayList2 = new ArrayList();
        LJFF("concurrent_hosts", arrayList2, jSONObject);
        if (!arrayList.isEmpty() && arrayList2.size() >= 2) {
            C1A5I c1a5i = new C1A5I(arrayList, arrayList2);
            ArrayList arrayList3 = new ArrayList();
            if (LJFF("equal_group", arrayList3, jSONObject)) {
                c1a5i.LIZJ = arrayList3;
            }
            ArrayList arrayList4 = new ArrayList();
            if (LJFF("prefix_group", arrayList4, jSONObject)) {
                c1a5i.LIZLLL = arrayList4;
            }
            ArrayList arrayList5 = new ArrayList();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("pattern_group");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i);
                    if (!TextUtils.isEmpty(strOptString)) {
                        try {
                            arrayList5.add(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(strOptString, 2));
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.fr.bas.n.ht.cro.im.CronetSsCallConfig", "parseUrlMatchRule", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                    }
                }
                c1a5i.LJ = arrayList5;
            }
            c1a5i.LJII = jSONObject.optInt("fail_count", UserPublishActiveness.INVALID_VALUE);
            c1a5i.LJI = jSONObject.optInt("forbid_seconds", 0);
            c1a5i.LJIIL = jSONObject.optInt("connect_interval_millis", ReportExperiment.REPORT_RANDOM_MAX);
            boolean z3 = true;
            if (jSONObject.optInt("bypass_rs_enabled", 1) > 0) {
                z = true;
            } else {
                z = false;
            }
            c1a5i.LJIILJJIL = z;
            String strOptString2 = jSONObject.optString("concurrent_route");
            c1a5i.LJIILL = strOptString2;
            if (TextUtils.isEmpty(strOptString2)) {
                c1a5i.LJIILL = jSONObject.optString("rs_name", null);
            }
            if (jSONObject.optInt("fin_fix_enabled", 0) > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            c1a5i.LJIILLIIL = z2;
            c1a5i.LJIIZILJ = jSONObject.optInt("max_wait_seconds", 0);
            if (c1a5i.LJIIL <= 0) {
                return;
            }
            if (jSONObject.optInt("retry_for_not_2xx_code", 0) <= 0) {
                z3 = false;
            }
            c1a5i.LJIILIIL = z3;
            HashSet hashSet = new HashSet();
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("block_code_list");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    hashSet.add(Integer.valueOf(jSONArrayOptJSONArray2.optInt(i2)));
                }
                c1a5i.LJFF = hashSet;
            }
            ((CopyOnWriteArrayList) this.LIZIZ).add(c1a5i);
        }
    }

    public final boolean LIZIZ(int i, String str) {
        C1A5I c1a5iLIZ;
        Set<Integer> set;
        if (i != 0 && !TextUtils.isEmpty(str) && (c1a5iLIZ = LIZ(str)) != null && (set = c1a5iLIZ.LJFF) != null) {
            return ((HashSet) set).contains(Integer.valueOf(i));
        }
        return false;
    }

    public final void LIZLLL(String str, boolean z) {
        C1A5I c1a5iLIZ;
        if (TextUtils.isEmpty(str) || (c1a5iLIZ = LIZ(str)) == null) {
            return;
        }
        Logger.debug();
        if (z) {
            if (c1a5iLIZ.LJIIIZ == 0 && !c1a5iLIZ.LJIIJJI) {
                return;
            }
            c1a5iLIZ.LJIIIZ = 0;
            c1a5iLIZ.LJIIJJI = false;
            return;
        }
        int i = c1a5iLIZ.LJIIIZ + 1;
        c1a5iLIZ.LJIIIZ = i;
        if (i < c1a5iLIZ.LJII) {
            return;
        }
        if (!c1a5iLIZ.LJIIJJI) {
            c1a5iLIZ.LJIIJJI = true;
            c1a5iLIZ.LJIIJ = SystemClock.uptimeMillis();
        }
        Logger.debug();
    }

    public static boolean LJFF(String str, List list, JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject == null || TextUtils.isEmpty(str) || (jSONArrayOptJSONArray = jSONObject.optJSONArray(str)) == null) {
            return false;
        }
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            String strOptString = jSONArrayOptJSONArray.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                ((ArrayList) list).add(strOptString);
            }
        }
        return true;
    }
}
