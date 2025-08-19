package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.playerkit.configpickerimpl.data.ConditionConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13Ot, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20046013Ot {
    public Map<String, InterfaceC1777920wG3<String>> LIZ;
    public Map<String, InterfaceC1777920wG3<String>> LIZIZ;
    public final C20046113Ou LIZJ = new C20046113Ou();
    public final C20046213Ov LIZLLL = new C20046213Ov();
    public final C779350Uaw LJ;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Uau] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Uaw] */
    public C20046013Ot() {
        final ?? r0 = new AbstractC779340Uav() { // from class: X.0Uau
            @Override // X.AbstractC779340Uav
            public final boolean LIZ(String str, List<String> list) {
                if (list != null && list.size() != 0 && !TextUtils.isEmpty(str)) {
                    return list.contains(str);
                }
                return false;
            }
        };
        this.LJ = new AbstractC779340Uav(r0) { // from class: X.0Uaw
            {
                this.LIZ = r0;
            }

            @Override // X.AbstractC779340Uav
            public final boolean LIZ(String str, List<String> list) throws NumberFormatException {
                if (list == null || list.size() == 0 || TextUtils.isEmpty(str)) {
                    return false;
                }
                if (list.size() != 2) {
                    return this.LIZ.LIZ(str, list);
                }
                try {
                    float f = Float.parseFloat(str);
                    float f2 = Float.parseFloat(list.get(0));
                    float f3 = Float.parseFloat(list.get(1));
                    if (f2 < f3 && (Math.abs(f2 % 1.0f) - 0.0f > 1.0E-4f || Math.abs(f3 % 1.0f) - 0.0f > 1.0E-4f)) {
                        if (f < f2 || f > f3) {
                            return false;
                        }
                        return true;
                    }
                    return this.LIZ.LIZ(str, list);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla3.con44.pic9.con45", "isinran", "java/lang/Exception", ProfileManager.VERSION);
                    return this.LIZ.LIZ(str, list);
                }
            }
        };
    }

    public final List<ConditionConfig> LIZIZ(List<ConditionConfig> list) {
        ArrayList arrayList = new ArrayList();
        for (ConditionConfig conditionConfig : list) {
            Map<String, List<String>> mapLIZ = conditionConfig.LIZ();
            Map<String, List<String>> mapLIZLLL = conditionConfig.LIZLLL();
            if (LIZ(this.LIZIZ, mapLIZ) && LIZ(this.LIZ, mapLIZLLL)) {
                arrayList.add(conditionConfig);
            }
        }
        return arrayList;
    }

    public final void LIZJ(C20046313Ow c20046313Ow) {
        this.LIZJ.LIZ = c20046313Ow;
        C20046213Ov c20046213Ov = this.LIZLLL;
        c20046213Ov.getClass();
        c20046213Ov.LIZJ = c20046313Ow.LJI;
        ((CopyOnWriteArrayList) c20046213Ov.LIZIZ).clear();
        List<C13OU> list = c20046313Ow.LJFF;
        if (list != null && list.size() > 0) {
            ((CopyOnWriteArrayList) c20046213Ov.LIZIZ).addAll(list);
        }
        this.LIZ = this.LIZJ.LIZ();
        C20046213Ov c20046213Ov2 = this.LIZLLL;
        c20046213Ov2.getClass();
        final HashMap map = new HashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c20046213Ov2.LIZ);
        arrayList.addAll(c20046213Ov2.LIZIZ);
        ArrayList arrayList2 = new ArrayList();
        if (arrayList.size() == 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("portraitParsers filter: null parsers：");
            sb.append(arrayList);
            StringBuilderCache.release(sb);
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next != null) {
                    arrayList2.add(next);
                }
            }
        }
        HashSet hashSet = new HashSet();
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            hashSet.add(((C13OU) it2.next()).key());
        }
        final String str = c20046213Ov2.LIZJ;
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            final C13OU c13ou = (C13OU) it3.next();
            if (PlayerSettingCenter.isEnablePortraitParseOpt().booleanValue()) {
                map.put(c13ou.key(), new InterfaceC1777920wG3<String>() { // from class: X.13Oz
                    public String LIZ;

                    @Override // X.InterfaceC1777920wG3
                    public final String get() {
                        if (this.LIZ == null) {
                            this.LIZ = c13ou.parseAndNormalize(str);
                        }
                        return this.LIZ;
                    }
                });
            } else {
                C20044513Oe.LIZ(c13ou.key(), new InterfaceC20044413Od() { // from class: X.13Ox
                    @Override // X.InterfaceC20044413Od
                    public final Object execute() {
                        C13OU c13ou2 = c13ou;
                        String str2 = str;
                        Map map2 = map;
                        final String andNormalize = c13ou2.parseAndNormalize(str2);
                        map2.put(c13ou2.key(), new InterfaceC1777920wG3() { // from class: X.13P3
                            @Override // X.InterfaceC1777920wG3
                            public final Object get() {
                                return andNormalize;
                            }
                        });
                        return map2;
                    }
                });
            }
        }
        this.LIZIZ = map;
        if (!PlayerSettingCenter.isEnablePortraitParseOpt().booleanValue()) {
            String.format("ConditionMatcher update portraits: server:%s, client:%s", this.LIZ, this.LIZIZ);
        }
    }

    public final boolean LIZ(Map<String, InterfaceC1777920wG3<String>> map, Map<String, List<String>> map2) {
        if (map2 == null || map2.size() == 0) {
            return true;
        }
        if (map == null || map.size() == 0) {
            return false;
        }
        for (Map.Entry<String, List<String>> entry : map2.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            if (!map.containsKey(key)) {
                return false;
            }
            if (!LIZ(map.get(key).get(), value)) {
                return false;
            }
        }
        return true;
    }
}
