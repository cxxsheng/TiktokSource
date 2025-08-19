package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterPendantHideFrom;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskSourceType;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTimerStatus;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.14yL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20481014yL implements InterfaceC1153530g0y, InterfaceC470190IPe, InterfaceC1158080g8J, InterfaceC20488614zZ, InterfaceC20478414xv, InterfaceC20476514xc, InterfaceC20478314xu, InterfaceC20488214zV {
    public final InterfaceC20481214yN b;
    public volatile boolean d;
    public boolean e;
    public String f;
    public C1222370ho0 g;
    public final C20473914xC h;
    public final Map<String, String> i;
    public final String j;
    public final C20476814xf k;
    public final ArrayList<String> a = new ArrayList<>();
    public final String c = "LuckyCounterPendantHelper";

    @Override // X.InterfaceC20488214zV
    public final String getCurrentScene() {
        return this.f;
    }

    @Override // X.InterfaceC1158080g8J
    public final String getTaskKey() {
        return this.j;
    }

    @Override // X.InterfaceC20488214zV
    public final boolean LIZLLL() {
        return LJIILJJIL(this.f);
    }

    @Override // X.InterfaceC20488214zV
    public final boolean LJI() {
        return LJIILIIL(this.f);
    }

    @Override // X.InterfaceC20488214zV
    public final boolean LJII() {
        if (!LJIILJJIL(this.f)) {
            return false;
        }
        C20473214x5 c20473214x5 = C20473214x5.c;
        String strLIZLLL = this.h.LIZLLL();
        c20473214x5.getClass();
        JSONArray jSONArrayLJIJJ = C20473214x5.LJIJJ(strLIZLLL, "cache_unique_ids");
        if (jSONArrayLJIJJ != null && jSONArrayLJIJJ.length() > 0) {
            int length = jSONArrayLJIJJ.length();
            for (int i = 0; i < length; i++) {
                String strOptString = jSONArrayLJIJJ.optString(i);
                Map<String, String> map = this.i;
                String str = this.f;
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                if (Intrinsics.areEqual(strOptString, ((LinkedHashMap) map).get(str))) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.InterfaceC20488614zZ
    public final void LJIIJJI() {
        synchronized (this) {
            LuckyDogLogger.i(this.c, "releasePendant onCall");
            if (this.d) {
                LuckyDogLogger.i(this.c, "releasePendant() 已经release释放掉了");
                return;
            }
            this.d = true;
            InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
            if (interfaceC20481514yQ != null) {
                interfaceC20481514yQ.LIZ(this);
            }
            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d != null) {
                interfaceC1153320g0d.LJFF(this);
            }
            InterfaceC470200IPf interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class);
            if (interfaceC470200IPf != null) {
                interfaceC470200IPf.LIZIZ(this);
            }
            InterfaceC20481214yN interfaceC20481214yN = this.b;
            if (interfaceC20481214yN != null) {
                interfaceC20481214yN.LIZLLL();
            }
        }
    }

    public final Pair<String, String> LJIIL() {
        if (this.f == null) {
            return new Pair<>(null, null);
        }
        if (!this.i.isEmpty()) {
            Map<String, String> map = this.i;
            String str = this.f;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            CharSequence charSequence = (CharSequence) ((LinkedHashMap) map).get(str);
            if (charSequence != null && charSequence.length() != 0) {
                String str2 = this.f;
                Map<String, String> map2 = this.i;
                if (str2 == null) {
                    Intrinsics.throwNpe();
                }
                return new Pair<>(str2, ((LinkedHashMap) map2).get(str2));
            }
        }
        return new Pair<>(this.f, null);
    }

    @Override // X.InterfaceC20478414xv
    public final void LIZJ(LuckyCounterTimerStatus luckyCounterTimerStatus) {
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        InterfaceC20481214yN interfaceC20481214yN = this.b;
        if (interfaceC20481214yN != null) {
            interfaceC20481214yN.LJII(luckyCounterTimerStatus);
        }
    }

    public final boolean LJIILIIL(String str) {
        List<String> listLIZLLL;
        C20489014zd c20489014zdLJII = this.h.LJII();
        if (c20489014zdLJII != null && (listLIZLLL = c20489014zdLJII.LIZLLL()) != null && CollectionsKt___CollectionsKt.contains(listLIZLLL, str)) {
            return true;
        }
        return false;
    }

    public final boolean LJIILJJIL(String str) {
        List<String> listLJFF;
        C1234470i7W c1234470i7WLIZJ = this.h.LIZJ();
        if (c1234470i7WLIZJ != null && (listLJFF = c1234470i7WLIZJ.LJFF()) != null && CollectionsKt___CollectionsKt.contains(listLJFF, str)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20476514xc
    public final void LJ(LuckyCounterTaskStatus luckyCounterTaskStatus) {
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskStateChange onCall, status: ");
        sb.append(luckyCounterTaskStatus);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        InterfaceC20481214yN interfaceC20481214yN = this.b;
        if (interfaceC20481214yN != null) {
            interfaceC20481214yN.LJIIIIZZ(luckyCounterTaskStatus);
        }
    }

    @Override // X.InterfaceC470190IPe
    public final void LJFF(String str) {
        InterfaceC20481514yQ interfaceC20481514yQ;
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRuleChanged() called; ruleId: ");
        sb.append(str);
        sb.append(", lastScene: ");
        sb.append(this.f);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        String str3 = this.f;
        if (str3 != null && (interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class)) != null) {
            interfaceC20481514yQ.LIZJ(str3, this.g);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        LuckyDogLogger.i(this.c, "onRuleChanged() lastScene为空了");
    }

    @Override // X.InterfaceC1158080g8J
    public final boolean LJIILLIIL(String str) {
        boolean z;
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShowPendant() called; scene:");
        sb.append(str);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual("old_pendant", str) && !Intrinsics.areEqual(str, "task_pendant")) {
            if (!LJIILJJIL(str) && !LJIILIIL(str)) {
                z = false;
            } else {
                z = true;
            }
            this.e = z;
            String str3 = this.c;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("return canShow: ");
            sb2.append(this.e);
            LuckyDogLogger.i(str3, StringBuilderCache.release(sb2));
            return this.e;
        }
        String str4 = this.c;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("不处理旧导量和任务背包的scene, canShow: ");
        sb3.append(this.e);
        LuckyDogLogger.i(str4, StringBuilderCache.release(sb3));
        return this.e;
    }

    @Override // X.InterfaceC20478314xu
    public final void LIZ(float f, float f2) {
        String str = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onTaskProgressChange onCall, progress:");
        sb.append(f2);
        LuckyDogLogger.i(str, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        InterfaceC20481214yN interfaceC20481214yN = this.b;
        if (interfaceC20481214yN != null) {
            interfaceC20481214yN.LJI(f2);
        }
    }

    @Override // X.InterfaceC1158080g8J
    public final void LJIIIZ(String str, C1222370ho0 c1222370ho0) {
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removePendant onCall, scene: ");
        sb.append(str);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        LuckyCounterPendantHideFrom luckyCounterPendantHideFrom = LuckyCounterPendantHideFrom.PENDANT_EXCLUSION;
        LuckyDogLogger.i(this.c, "doHidePendant onCall");
        InterfaceC20481214yN interfaceC20481214yN = this.b;
        if (interfaceC20481214yN != null) {
            interfaceC20481214yN.LJIIJ(str, c1222370ho0, luckyCounterPendantHideFrom);
        }
    }

    @Override // X.InterfaceC1153530g0y
    public final void LJIIIIZZ(String str, C1222370ho0 c1222370ho0) {
        String str2;
        String str3 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnterScene() onCall; scene = ");
        sb.append(str);
        LuckyDogLogger.i(str3, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        this.f = str;
        this.g = c1222370ho0;
        Map<String, String> map = this.i;
        if (c1222370ho0 == null || (str2 = c1222370ho0.LIZJ) == null) {
            str2 = "";
        }
        map.put(str, str2);
        Iterator<InterfaceC20479314y4> it = this.k.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(str);
        }
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZJ(str, c1222370ho0);
        }
    }

    @Override // X.InterfaceC1153530g0y
    public final void LJIIJ(String str, C1222370ho0 c1222370ho0) {
        String str2 = this.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onQuitScene onCall; scene = ");
        sb.append(str);
        sb.append(", extra: ");
        sb.append(c1222370ho0);
        LuckyDogLogger.i(str2, StringBuilderCache.release(sb));
        if (this.d) {
            LuckyDogLogger.i(this.c, "任务已释放 return");
            return;
        }
        if (!Intrinsics.areEqual(str, this.f)) {
            LuckyDogLogger.i(this.c, "当前场景不是要quit的场景，直接return");
            return;
        }
        this.f = null;
        this.g = null;
        this.i.remove(str);
        Iterator<InterfaceC20479314y4> it = this.k.LJ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(null);
        }
        LuckyCounterPendantHideFrom luckyCounterPendantHideFrom = LuckyCounterPendantHideFrom.QUIT_SCENE;
        LuckyDogLogger.i(this.c, "doHidePendant onCall");
        InterfaceC20481214yN interfaceC20481214yN = this.b;
        if (interfaceC20481214yN != null) {
            interfaceC20481214yN.LJIIJ(str, c1222370ho0, luckyCounterPendantHideFrom);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    @Override // X.InterfaceC1158080g8J
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(java.lang.String r5, X.C1222370ho0 r6) {
        /*
            r4 = this;
            java.lang.String r2 = r4.c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "showPendant() onCall,scene:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            boolean r0 = r4.d
            if (r0 == 0) goto L21
            java.lang.String r1 = r4.c
            java.lang.String r0 = "任务已释放 return"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            return
        L21:
            java.lang.String r2 = r4.c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleRuleList onCall, 计次挂件展示前判断规则匹配, scene: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", extra: "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            boolean r0 = r4.LJIILJJIL(r5)
            if (r0 == 0) goto Lb7
            X.14xC r0 = r4.h
            X.0i7W r0 = r0.LIZJ()
            if (r0 == 0) goto Le2
            java.util.Map r0 = r0.LJ()
            if (r0 == 0) goto Le2
            java.lang.Object r1 = r0.get(r5)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Le2
            java.lang.Class<X.0IPf> r0 = X.InterfaceC470200IPf.class
            java.lang.Object r0 = X.C1127650fLE.LIZ(r0)
            X.0IPf r0 = (X.InterfaceC470200IPf) r0
            if (r0 == 0) goto Le2
            java.util.List r2 = r0.LIZJ(r1)
        L68:
            r1 = 1
            if (r2 == 0) goto Le2
            boolean r0 = r2.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r1) goto Le2
            java.util.Iterator r1 = r2.iterator()
        L77:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Le2
            java.lang.Object r3 = r1.next()
            X.0IPd r3 = (X.InterfaceC470180IPd) r3
            boolean r0 = r3.LJ()
            if (r0 != 0) goto L77
            java.lang.String r2 = r4.c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleRuleList() 被规则拦截； rule = "
            r1.append(r0)
            java.lang.Class r0 = r3.getClass()
            java.lang.String r0 = r0.getSimpleName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterPendantHideFrom r2 = com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterPendantHideFrom.RULE_CHANGE
            java.lang.String r1 = r4.c
            java.lang.String r0 = "doHidePendant onCall"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            X.14yN r0 = r4.b
            if (r0 == 0) goto Lb6
            r0.LJIIJ(r5, r6, r2)
        Lb6:
            return
        Lb7:
            boolean r0 = r4.LJIILIIL(r5)
            if (r0 == 0) goto Lf1
            X.14xC r0 = r4.h
            X.14zd r0 = r0.LJII()
            if (r0 == 0) goto Le2
            java.util.Map r0 = r0.LIZJ()
            if (r0 == 0) goto Le2
            java.lang.Object r1 = r0.get(r5)
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto Le2
            java.lang.Class<X.0IPf> r0 = X.InterfaceC470200IPf.class
            java.lang.Object r0 = X.C1127650fLE.LIZ(r0)
            X.0IPf r0 = (X.InterfaceC470200IPf) r0
            if (r0 == 0) goto Le2
            java.util.List r2 = r0.LIZJ(r1)
            goto L68
        Le2:
            java.lang.String r1 = r4.c
            java.lang.String r0 = "doShowPendant onCall"
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r1, r0)
            X.14yN r0 = r4.b
            if (r0 == 0) goto Lb6
            r0.LIZIZ(r5, r6)
            return
        Lf1:
            java.lang.String r2 = r4.c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "handleRuleList() scene没有命中: scene:"
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger.i(r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20481014yL.LIZIZ(java.lang.String, X.0ho0):void");
    }

    public C20481014yL(C20476814xf c20476814xf, LuckyCounterTaskSourceType luckyCounterTaskSourceType, JSONObject jSONObject) {
        InterfaceC20481214yN interfaceC20481214yNLIZJ;
        List<String> listLIZLLL;
        List<String> listLJFF;
        Map<String, List<String>> mapLJ;
        List<String> list;
        InterfaceC470200IPf interfaceC470200IPf;
        Map<String, List<String>> mapLIZJ;
        List<String> list2;
        InterfaceC470200IPf interfaceC470200IPf2;
        this.k = c20476814xf;
        C20473914xC c20473914xC = c20476814xf.LJFF;
        this.h = c20473914xC;
        this.i = new LinkedHashMap();
        c20476814xf.LIZ(this);
        c20476814xf.LIZIZ(this);
        synchronized (c20476814xf) {
            if (!c20476814xf.LIZIZ.contains(this)) {
                c20476814xf.LIZIZ.add(this);
            }
        }
        InterfaceC20481514yQ interfaceC20481514yQ = (InterfaceC20481514yQ) C1127650fLE.LIZ(InterfaceC20481514yQ.class);
        if (interfaceC20481514yQ != null) {
            interfaceC20481514yQ.LIZIZ(this);
        }
        C20489014zd c20489014zdLJII = c20473914xC.LJII();
        String strLJIIIZ = (c20489014zdLJII == null || (strLJIIIZ = c20489014zdLJII.LJIIIZ()) == null) ? "" : strLJIIIZ;
        InterfaceC20480914yK interfaceC20480914yK = (InterfaceC20480914yK) C1127650fLE.LIZ(InterfaceC20480914yK.class);
        if (interfaceC20480914yK != null) {
            interfaceC20481214yNLIZJ = interfaceC20480914yK.LIZJ(strLJIIIZ);
        } else {
            interfaceC20481214yNLIZJ = null;
        }
        this.b = interfaceC20481214yNLIZJ;
        if (interfaceC20481214yNLIZJ != null) {
            interfaceC20481214yNLIZJ.LJIIIZ(c20473914xC, luckyCounterTaskSourceType, jSONObject, this, this);
        }
        C20489014zd c20489014zdLJII2 = c20473914xC.LJII();
        if (c20489014zdLJII2 != null) {
            listLIZLLL = c20489014zdLJII2.LIZLLL();
        } else {
            listLIZLLL = null;
        }
        ArrayList arrayList = (ArrayList) (listLIZLLL instanceof ArrayList ? listLIZLLL : null);
        if (arrayList != null && (!arrayList.isEmpty())) {
            InterfaceC1153320g0d interfaceC1153320g0d = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d != null) {
                interfaceC1153320g0d.LIZJ(this, arrayList);
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                C20489014zd c20489014zdLJII3 = this.h.LJII();
                if (c20489014zdLJII3 != null && (mapLIZJ = c20489014zdLJII3.LIZJ()) != null && (list2 = mapLIZJ.get(next)) != null && (!list2.isEmpty()) && (interfaceC470200IPf2 = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class)) != null) {
                    interfaceC470200IPf2.LJ(this, list2);
                }
            }
            this.a.addAll(arrayList);
        }
        C1234470i7W c1234470i7WLIZJ = this.h.LIZJ();
        if (c1234470i7WLIZJ != null) {
            listLJFF = c1234470i7WLIZJ.LJFF();
        } else {
            listLJFF = null;
        }
        ArrayList arrayList2 = (ArrayList) (listLJFF instanceof ArrayList ? listLJFF : null);
        if (arrayList2 != null && (!arrayList2.isEmpty())) {
            InterfaceC1153320g0d interfaceC1153320g0d2 = (InterfaceC1153320g0d) C1127650fLE.LIZ(InterfaceC1153320g0d.class);
            if (interfaceC1153320g0d2 != null) {
                interfaceC1153320g0d2.LIZJ(this, arrayList2);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                C1234470i7W c1234470i7WLIZJ2 = this.h.LIZJ();
                if (c1234470i7WLIZJ2 != null && (mapLJ = c1234470i7WLIZJ2.LJ()) != null && (list = mapLJ.get(next2)) != null && (!list.isEmpty()) && (interfaceC470200IPf = (InterfaceC470200IPf) C1127650fLE.LIZ(InterfaceC470200IPf.class)) != null) {
                    interfaceC470200IPf.LJ(this, list);
                }
            }
            this.a.addAll(arrayList2);
        }
        this.j = this.h.LIZLLL();
    }
}
