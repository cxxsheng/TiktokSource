package X;

import Y.AComparatorS80S0000000_27;
import android.content.Context;
import android.os.Process;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0jM5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1281940jM5 extends AbstractC1282070jMI {
    public boolean LIZIZ;
    public long LIZJ;
    public final C1281890jM0 LIZLLL;
    public C1281880jLz LJ;
    public final Map<Long, C1281890jM0> LJFF;
    public final Map<Long, C1281880jLz> LJI;
    public final C1282030jME LJII;
    public C1281960jM7 LJIIIIZZ;
    public final C1281910jM2 LJIIIZ;
    public C1281930jM4 LJIIJ;
    public final Map<Long, C1281920jM3> LJIIJJI;
    public final Map<Long, C1282000jMB> LJIIL;
    public final C1282010jMC LJIILIIL;
    public C967500bAv LJIILJJIL;
    public final ArrayList<Long> LJIILL;
    public List<Long> LJIILLIIL;

    /* JADX WARN: Removed duplicated region for block: B:286:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x0157 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0150  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(long r28) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 2136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1281940jM5.LJ(long):void");
    }

    public final synchronized void LIZJ() {
        if (this.LIZIZ) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (this.LIZ.getConfig().LIZIZ || this.LIZ.getConfig().LIZJ) {
                LJ(jElapsedRealtime);
            }
            if (this.LIZ.getConfig().LJIIIIZZ) {
                LIZLLL();
            }
            this.LIZJ = jElapsedRealtime;
        }
    }

    public final List<C1282000jMB> LIZIZ() {
        if ((this.LIZ.getConfig().LIZIZ && this.LIZ.getConfig().LJ) || (this.LIZ.getConfig().LIZJ && this.LIZ.getConfig().LJFF)) {
            ArrayList arrayList = new ArrayList(((HashMap) this.LJIIL).values());
            Collections.sort(arrayList, new AComparatorS80S0000000_27(28));
            return arrayList;
        }
        return null;
    }

    public final List<List<Integer>> LIZ() {
        if (this.LIZ.getConfig().LJIIIIZZ) {
            C1281880jLz c1281880jLz = this.LJ;
            List<LinkedHashMap<Long, Long>> list = c1281880jLz.LIZJ;
            if (c1281880jLz.LJII == 0) {
                c1281880jLz.LJII = c1281880jLz.LIZIZ(list);
            }
            long j = c1281880jLz.LJII;
            if (list != null && j > 0) {
                ArrayList arrayList = new ArrayList();
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    LinkedHashMap linkedHashMap = (LinkedHashMap) it.next();
                    ArrayList arrayList2 = new ArrayList();
                    int size = linkedHashMap.size() / 4;
                    int i = 0;
                    long jLongValue = 0;
                    long jLongValue2 = 0;
                    int i2 = 0;
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        Object key = entry.getKey();
                        Long l = (Long) entry.getValue();
                        if (key != null && l != null) {
                            jLongValue2 += l.longValue();
                            if (i < 3) {
                                if (i2 < size) {
                                    jLongValue += l.longValue();
                                    i2++;
                                } else {
                                    arrayList2.add(Integer.valueOf((int) ((jLongValue / j) * 100.0d)));
                                    jLongValue = l.longValue();
                                    i++;
                                    i2 = 1;
                                }
                            } else if (i == 3) {
                                jLongValue += l.longValue();
                            }
                        }
                    }
                    double d = jLongValue;
                    double d2 = j;
                    arrayList2.add(Integer.valueOf((int) ((d / d2) * 100.0d)));
                    arrayList2.add(Integer.valueOf((int) ((jLongValue2 / d2) * 100.0d)));
                    arrayList.add(arrayList2);
                }
                return arrayList;
            }
        }
        return null;
    }

    public final void LIZLLL() {
        boolean z;
        C1281970jM8 config = this.LIZ.getConfig();
        int i = C1281950jM6.LJIIIIZZ | config.LIZ;
        if (config.LJIIIZ) {
            i &= -9;
        }
        if ((i & 2) > 0) {
            z = true;
        } else {
            z = false;
        }
        C1281880jLz c1281880jLz = (C1281880jLz) this.LIZLLL.LIZ(i);
        if (c1281880jLz == null) {
            return;
        }
        c1281880jLz.LIZ(this.LJ);
        this.LJ = c1281880jLz;
        ArrayList<Long> arrayListLIZ = C630202Rd.LIZ();
        HashSet hashSet = new HashSet();
        Iterator<Long> it = arrayListLIZ.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            C1281890jM0 c1281890jM0 = (C1281890jM0) ((HashMap) this.LJFF).get(Long.valueOf(jLongValue));
            if (c1281890jM0 == null) {
                c1281890jM0 = new C1281890jM0((int) jLongValue);
                ((HashMap) this.LJFF).put(Long.valueOf(jLongValue), c1281890jM0);
            }
            C1281880jLz c1281880jLz2 = (C1281880jLz) c1281890jM0.LIZ(i);
            if (c1281880jLz2 == null) {
                hashSet.add(Long.valueOf(jLongValue));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dead tid found from refresh cpu freq stat: ");
                sb.append(jLongValue);
                DebugLog.d(StringBuilderCache.release(sb));
            } else {
                c1281880jLz2.LIZ((C1281880jLz) ((HashMap) this.LJI).get(Long.valueOf(jLongValue)));
                ((HashMap) this.LJI).put(Long.valueOf(jLongValue), c1281880jLz2);
                if (C630202Rd.LIZ == -1) {
                    C630202Rd.LIZ = Process.myPid();
                }
                if (C630202Rd.LIZ == jLongValue) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("not merge main thread, id:");
                    sb2.append(jLongValue);
                    DebugLog.d(StringBuilderCache.release(sb2));
                } else {
                    C1281880jLz c1281880jLz3 = this.LJ;
                    c1281880jLz3.getClass();
                    List<LinkedHashMap<Long, Long>> list = c1281880jLz2.LIZ;
                    ArrayList arrayList = (ArrayList) c1281880jLz2.LIZIZ;
                    if (!arrayList.isEmpty()) {
                        list = arrayList;
                    }
                    if (((ArrayList) c1281880jLz3.LIZJ).isEmpty()) {
                        ((ArrayList) c1281880jLz3.LIZJ).addAll(list);
                    } else {
                        int size = ((ArrayList) c1281880jLz3.LIZJ).size();
                        if (size != list.size()) {
                            DebugLog.LJ("merge freqTime size error");
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            for (int i2 = 0; i2 < size; i2++) {
                                LinkedHashMap linkedHashMap = (LinkedHashMap) ((ArrayList) c1281880jLz3.LIZJ).get(i2);
                                LinkedHashMap<Long, Long> linkedHashMap2 = list.get(i2);
                                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                                for (Map.Entry entry : linkedHashMap.entrySet()) {
                                    Object key = entry.getKey();
                                    Long l = (Long) entry.getValue();
                                    Long l2 = linkedHashMap2.get(key);
                                    if (l2 != null) {
                                        linkedHashMap3.put(key, Long.valueOf(l.longValue() + l2.longValue()));
                                    } else {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("merge freqTimeDetla freq not found ");
                                        sb3.append(key);
                                        DebugLog.LJ(StringBuilderCache.release(sb3));
                                    }
                                }
                                arrayList2.add(linkedHashMap3);
                            }
                            c1281880jLz3.LIZJ = arrayList2;
                        }
                    }
                }
                if (!z) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("current tid ");
                    sb4.append(jLongValue);
                    sb4.append(" stat : ");
                    sb4.append(c1281880jLz2);
                    DebugLog.d(StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("current tid ");
                    sb5.append(jLongValue);
                    sb5.append(" delta : ");
                    if (c1281880jLz2.LJI == 0) {
                        c1281880jLz2.LJI = c1281880jLz2.LIZIZ(c1281880jLz2.LIZIZ);
                    }
                    sb5.append(c1281880jLz2.LJI);
                    DebugLog.d(StringBuilderCache.release(sb5));
                }
            }
        }
        Set setKeySet = ((HashMap) this.LJFF).keySet();
        if (setKeySet != null && !setKeySet.isEmpty()) {
            for (Object obj : setKeySet) {
                if (!arrayListLIZ.contains(obj)) {
                    hashSet.add(obj);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("dead tid found from compare last cpu freq stat: ");
                    sb6.append(obj);
                    DebugLog.d(StringBuilderCache.release(sb6));
                }
            }
        }
        Iterator it2 = hashSet.iterator();
        while (it2.hasNext()) {
            long jLongValue2 = ((Long) it2.next()).longValue();
            ((HashMap) this.LJFF).remove(Long.valueOf(jLongValue2));
            ((HashMap) this.LJI).remove(Long.valueOf(jLongValue2));
        }
    }

    public C1281940jM5(Context context, InterfaceC1276120jCh interfaceC1276120jCh) {
        super(context, interfaceC1276120jCh);
        this.LIZLLL = new C1281890jM0();
        this.LJ = new C1281880jLz();
        this.LJFF = new HashMap();
        this.LJI = new HashMap();
        this.LJII = new C1282030jME();
        this.LJIIIIZZ = new C1281960jM7();
        this.LJIIIZ = new C1281910jM2();
        this.LJIIJ = new C1281930jM4();
        this.LJIIJJI = new HashMap();
        this.LJIIL = new HashMap();
        this.LJIILIIL = new C1282010jMC();
        this.LJIILJJIL = new C967500bAv();
        this.LJIILL = new ArrayList<>();
    }
}
