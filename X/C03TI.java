package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.03TI, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03TI implements InterfaceC888203Sj<Map<String, ? extends Map<String, ? extends Object>>> {
    public final C03TG LIZ;
    public final FixSizeThreadSafeLinkedHashMap<String, Map<String, Map<String, Object>>> LIZIZ;
    public final ConcurrentHashMap<String, List<C03TH>> LIZJ;

    @Override // X.InterfaceC888203Sj
    public final void LIZ() {
    }

    @Override // X.InterfaceC888203Sj
    public final FixSizeThreadSafeLinkedHashMap getData() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC888203Sj
    public final Map<String, ? extends Map<String, ? extends Object>> LIZIZ(String str) {
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            return this.LIZIZ.get(str);
        }
        return null;
    }

    public C03TI(C03TG config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZIZ = new FixSizeThreadSafeLinkedHashMap<>(config.LIZ(), 0.75f, false);
        ConcurrentHashMap<String, List<C03TH>> concurrentHashMap = new ConcurrentHashMap<>();
        for (C03TH c03th : config.LIZIZ()) {
            List<C03TH> arrayList = concurrentHashMap.get(c03th.LIZ());
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            arrayList.add(c03th);
            concurrentHashMap.put(c03th.LIZ(), arrayList);
        }
        this.LIZJ = concurrentHashMap;
    }

    @Override // X.InterfaceC888203Sj
    public final boolean LIZLLL(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject != null && this.LIZJ.get(event) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC888203Sj
    public final void LIZJ(String event, JSONObject jSONObject) {
        List<C03TH> list;
        boolean z;
        Set<String> setKeySet;
        Intrinsics.checkNotNullParameter(event, "event");
        if (jSONObject == null || (list = this.LIZJ.get(event)) == null) {
            return;
        }
        for (C03TH c03th : list) {
            String strOptString = jSONObject.optString(c03th.LIZJ());
            if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                String strOptString2 = jSONObject.optString(c03th.LJFF());
                if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2)) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z || TextUtils.equals(c03th.LJFF(), "ANY")) {
                    Map<String, String[]> mapLIZIZ = c03th.LIZIZ();
                    if (!mapLIZIZ.isEmpty()) {
                        for (Map.Entry<String, String[]> entry : mapLIZIZ.entrySet()) {
                            if (!ArraysKt___ArraysKt.contains(entry.getValue(), jSONObject.optString(entry.getKey()))) {
                                break;
                            }
                        }
                    }
                    if (TextUtils.equals(c03th.LJFF(), "ANY")) {
                        Map<String, Map<String, Object>> map = this.LIZIZ.get(strOptString);
                        if (map != null && (setKeySet = map.keySet()) != null) {
                            Iterator<T> it = setKeySet.iterator();
                            while (it.hasNext()) {
                                LJ(c03th, jSONObject, strOptString, (String) it.next());
                            }
                        }
                    } else {
                        Intrinsics.checkNotNull(strOptString2);
                        LJ(c03th, jSONObject, strOptString, strOptString2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [X.03TJ] */
    public final void LJ(C03TH c03th, JSONObject jSONObject, final String str, String str2) {
        String str3;
        Object objOptString;
        Map<String, Map<String, Object>> map;
        String string;
        Map<String, Object> map2;
        String string2;
        String string3;
        Map<String, Object> map3;
        String string4;
        Map<String, Object> map4;
        Map<String, Object> map5;
        Map<String, Object> map6;
        String strLJFF = c03th.LJ().LJFF();
        int iHashCode = strLJFF.hashCode();
        Object obj = null;
        if (iHashCode != -995427962) {
            if (iHashCode != 1717531575) {
                if (iHashCode == 1957570017 && strLJFF.equals("instant")) {
                    objOptString = c03th.LJ().LJ();
                } else {
                    return;
                }
            } else if (strLJFF.equals("params_list")) {
                List<String> listLIZJ = c03th.LJ().LIZJ();
                if (listLIZJ.isEmpty()) {
                    return;
                }
                int i = 0;
                objOptString = null;
                for (Object obj2 : listLIZJ) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str4 = (String) obj2;
                    if (i < listLIZJ.size() - 1) {
                        String strOptString = jSONObject.optString(str4);
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        if (!StringsKt__StringsKt.isBlank(strOptString)) {
                            try {
                                jSONObject = new JSONObject(strOptString);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.pla1.bu.exp2.seq.rec1.seq4", "com8refva", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        } else {
                            objOptString = null;
                        }
                    } else {
                        objOptString = jSONObject.opt(str4);
                    }
                    i = i2;
                }
            } else {
                return;
            }
        } else if (strLJFF.equals("params")) {
            Object objLJ = c03th.LJ().LJ();
            if (objLJ instanceof String) {
                str3 = (String) objLJ;
            } else {
                str3 = null;
            }
            objOptString = jSONObject.optString(str3);
        } else {
            return;
        }
        if (this.LIZIZ.get(str) == null) {
            this.LIZIZ.put(str, new C899203Wp(this.LIZ.LJFF(), new ConcurrentHashMap(10), new Comparator<String>() { // from class: X.03TJ
                /* JADX WARN: Removed duplicated region for block: B:12:0x002a A[PHI: r7
                  0x002a: PHI (r7v3 java.util.Map<java.lang.String, java.lang.Object>) = (r7v0 java.util.Map<java.lang.String, java.lang.Object>), (r7v5 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:11:0x0028, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0032 A[PHI: r7
                  0x0032: PHI (r7v2 java.util.Map<java.lang.String, java.lang.Object>) = (r7v0 java.util.Map<java.lang.String, java.lang.Object>), (r7v3 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:11:0x0028, B:13:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
                @Override // java.util.Comparator
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int compare(java.lang.String r9, java.lang.String r10) {
                    /*
                        r8 = this;
                        if (r9 != 0) goto L4
                        r3 = -1
                        return r3
                    L4:
                        if (r10 == 0) goto L9a
                        X.03TI r0 = r8.a
                        X.03TG r0 = r0.LIZ
                        java.util.List r2 = r0.LJ()
                        X.03TI r0 = r8.a
                        com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.bean.FixSizeThreadSafeLinkedHashMap<java.lang.String, java.util.Map<java.lang.String, java.util.Map<java.lang.String, java.lang.Object>>> r1 = r0.LIZIZ
                        java.lang.String r0 = r2
                        java.lang.Object r5 = r1.get(r0)
                        java.util.Map r5 = (java.util.Map) r5
                        if (r5 == 0) goto L24
                        java.lang.Object r7 = r5.get(r9)
                        java.util.Map r7 = (java.util.Map) r7
                        if (r7 != 0) goto L2a
                    L24:
                        java.util.Map r7 = kotlin.collections.MapsKt.emptyMap()
                        if (r5 == 0) goto L32
                    L2a:
                        java.lang.Object r6 = r5.get(r10)
                        java.util.Map r6 = (java.util.Map) r6
                        if (r6 != 0) goto L36
                    L32:
                        java.util.Map r6 = kotlin.collections.MapsKt.emptyMap()
                    L36:
                        java.util.Iterator r4 = r2.iterator()
                    L3a:
                        boolean r0 = r4.hasNext()
                        if (r0 == 0) goto L6c
                        java.lang.Object r2 = r4.next()
                        java.lang.Object r0 = r7.get(r2)
                        java.lang.String r1 = "0"
                        if (r0 == 0) goto L52
                        java.lang.String r0 = r0.toString()
                        if (r0 != 0) goto L53
                    L52:
                        r0 = r1
                    L53:
                        int r3 = X.C03TO.LIZJ(r0)
                        java.lang.Object r0 = r6.get(r2)
                        if (r0 == 0) goto L64
                        java.lang.String r0 = r0.toString()
                        if (r0 == 0) goto L64
                        r1 = r0
                    L64:
                        int r0 = X.C03TO.LIZJ(r1)
                        if (r3 == r0) goto L3a
                        int r3 = r3 - r0
                        return r3
                    L6c:
                        if (r5 == 0) goto L9a
                        boolean r0 = r5 instanceof X.C899203Wp
                        if (r0 == 0) goto L9a
                        X.03Wp r5 = (X.C899203Wp) r5
                        if (r5 == 0) goto L9a
                        java.util.concurrent.ConcurrentHashMap<K, java.lang.Long> r0 = r5.e
                        java.lang.Object r0 = r0.get(r9)
                        java.lang.Long r0 = (java.lang.Long) r0
                        r3 = 0
                        if (r0 == 0) goto L97
                        long r1 = r0.longValue()
                    L86:
                        java.util.concurrent.ConcurrentHashMap<K, java.lang.Long> r0 = r5.e
                        java.lang.Object r0 = r0.get(r10)
                        java.lang.Long r0 = (java.lang.Long) r0
                        if (r0 == 0) goto L94
                        long r3 = r0.longValue()
                    L94:
                        long r1 = r1 - r3
                        int r3 = (int) r1
                        return r3
                    L97:
                        r1 = 0
                        goto L86
                    L9a:
                        r3 = 0
                        return r3
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C03TJ.compare(java.lang.Object, java.lang.Object):int");
                }
            }));
        }
        Map<String, Map<String, Object>> map7 = this.LIZIZ.get(str);
        if ((map7 == null || map7.get(str2) == null) && (map = this.LIZIZ.get(str)) != null) {
            map.put(str2, new ConcurrentHashMap(10));
        }
        Map<String, Map<String, Object>> map8 = this.LIZIZ.get(str);
        if (map8 != null && (map6 = map8.get(str2)) != null) {
            obj = map6.get(c03th.LJ().LIZLLL());
        }
        String strLIZIZ = c03th.LJ().LIZIZ();
        int iHashCode2 = strLIZIZ.hashCode();
        String str5 = "0";
        if (iHashCode2 != 3555) {
            if (iHashCode2 != 96417) {
                if (iHashCode2 == 113762 && strLIZIZ.equals("set")) {
                    if (objOptString == null) {
                        Map<String, Map<String, Object>> map9 = this.LIZIZ.get(str);
                        if (map9 != null && (map5 = map9.get(str2)) != null) {
                            map5.remove(c03th.LJ().LIZLLL());
                            return;
                        }
                        return;
                    }
                    Map<String, Map<String, Object>> map10 = this.LIZIZ.get(str);
                    if (map10 == null || (map4 = map10.get(str2)) == null) {
                        return;
                    }
                    map4.put(c03th.LJ().LIZLLL(), objOptString);
                    return;
                }
                return;
            }
            if (!strLIZIZ.equals("add")) {
                return;
            }
            if (obj == null || (string3 = obj.toString()) == null) {
                string3 = "0";
            }
            int iLIZJ = C03TO.LIZJ(string3);
            if (objOptString != null && (string4 = objOptString.toString()) != null) {
                str5 = string4;
            }
            int iLIZJ2 = C03TO.LIZJ(str5);
            Map<String, Map<String, Object>> map11 = this.LIZIZ.get(str);
            if (map11 == null || (map3 = map11.get(str2)) == null) {
                return;
            }
            map3.put(c03th.LJ().LIZLLL(), Integer.valueOf(iLIZJ + iLIZJ2));
            return;
        }
        if (!strLIZIZ.equals("or")) {
            return;
        }
        if (obj == null || (string = obj.toString()) == null) {
            string = "0";
        }
        int iLIZJ3 = C03TO.LIZJ(string);
        if (objOptString != null && (string2 = objOptString.toString()) != null) {
            str5 = string2;
        }
        int iLIZJ4 = C03TO.LIZJ(str5);
        Map<String, Map<String, Object>> map12 = this.LIZIZ.get(str);
        if (map12 == null || (map2 = map12.get(str2)) == null) {
            return;
        }
        map2.put(c03th.LJ().LIZLLL(), Integer.valueOf(iLIZJ4 | iLIZJ3));
    }
}
