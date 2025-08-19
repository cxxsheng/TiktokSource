package com.bytedance.android.bst.impl.config;

import X.C1F13;
import X.C1F15;
import X.C1F2A;
import X.C2303921Ezz;
import X.C2304131F0u;
import X.C2304351F1q;
import X.C2304371F1s;
import X.C2304401F1v;
import X.C2304411F1w;
import X.C2304431F1y;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.config.IBstConfigProvider;
import com.bytedance.android.bst.impl.ext.ExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.lazydata.LazyDataManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS133S1000000_40;
import kotlin.jvm.internal.ALambdaS48S2000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class SettingsManager {
    public static boolean LIZIZ;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(38));
    public static C1F13 LIZJ = new C1F13();
    public static C2304411F1w LIZLLL = new C2304411F1w();
    public static C2304411F1w LJ = new C2304411F1w();
    public static final CopyOnWriteArrayList<C2304431F1y> LJFF = new CopyOnWriteArrayList<>();
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(36));

    public static Function1 LIZLLL() {
        return (Function1) LIZ.getValue();
    }

    public static boolean LJI() {
        return LIZJ.LJ();
    }

    public static boolean LJII() {
        return LIZLLL.LIZ();
    }

    public static void LJIIJJI() {
        IBstConfigProvider iBstConfigProviderLIZ = ConfigManagerProvider.LIZLLL.LIZ();
        if (iBstConfigProviderLIZ != null && iBstConfigProviderLIZ.LIZ()) {
            C2303921Ezz.LIZ(AFLambdaS348S0000000_50.get$arr$(39));
            C2303921Ezz.LIZ(AFLambdaS348S0000000_50.get$arr$(40));
            C2303921Ezz.LIZ(AFLambdaS348S0000000_50.get$arr$(41));
        }
    }

    public static void LJIIJ() {
        IBstConfigProvider iBstConfigProviderLIZ = ConfigManagerProvider.LIZLLL.LIZ();
        if (iBstConfigProviderLIZ != null && iBstConfigProviderLIZ.LIZ() && LazyDataManager.LIZLLL("bst_rules")) {
            C2304131F0u c2304131F0u = new C2304131F0u();
            LazyDataManager.LJ(c2304131F0u, "bst_rules");
            LJ = LIZ(c2304131F0u);
        } else {
            C2304411F1w c2304411F1w = (C2304411F1w) LJIIIZ(LIZLLL.getClass(), "bst_ab_configs");
            if (c2304411F1w == null) {
                c2304411F1w = LIZLLL;
            }
            LIZLLL = c2304411F1w;
            C2304131F0u c2304131F0u2 = (C2304131F0u) LJIIIZ(C2304131F0u.class, "bst_rules");
            if (c2304131F0u2 == null) {
                c2304131F0u2 = new C2304131F0u();
            }
            LJ = LIZ(c2304131F0u2);
        }
        LIZIZ = true;
        ExtKt.LJ(AFLambdaS348S0000000_50.get$arr$(37));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d2  */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.1F12] */
    /* JADX WARN: Type inference failed for: r0v32, types: [X.1F12, com.ss.android.ugc.aweme.lazydata.LazyDataBase] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ() {
        /*
            com.bytedance.android.bst.impl.config.ConfigManagerProvider r1 = com.bytedance.android.bst.impl.config.ConfigManagerProvider.LIZLLL
            com.bytedance.android.bst.api.config.IBstConfigProvider r0 = r1.LIZ()
            if (r0 == 0) goto L11
            boolean r0 = r0.LIZ()
            if (r0 != 0) goto L11
            LIZLLL()
        L11:
            com.bytedance.android.bst.api.config.IBstConfigProvider r0 = r1.LIZ()
            java.lang.String r5 = "SettingsManager"
            java.lang.String r6 = "bst_config_inner"
            java.lang.String r8 = "bst_ab_configs"
            if (r0 == 0) goto L6d
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L6d
            boolean r0 = com.ss.android.ugc.aweme.lazydata.LazyDataManager.LIZLLL(r8)
            if (r0 == 0) goto L6d
            boolean r0 = com.ss.android.ugc.aweme.lazydata.LazyDataManager.LIZLLL(r6)
            if (r0 == 0) goto L6d
            X.1F1w r0 = com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL
            com.ss.android.ugc.aweme.lazydata.LazyDataManager.LJ(r0, r8)
            com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL = r0
            X.1F12 r0 = new X.1F12
            r0.<init>()
            com.ss.android.ugc.aweme.lazydata.LazyDataManager.LJ(r0, r6)
            X.1F13 r0 = r0.LIZ()
            com.bytedance.android.bst.impl.config.SettingsManager.LIZJ = r0
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "MainSwitch: "
            r1.append(r0)
            X.1F13 r0 = com.bytedance.android.bst.impl.config.SettingsManager.LIZJ
            boolean r0 = r0.LJ()
            r1.append(r0)
            java.lang.String r0 = " abv1: "
            r1.append(r0)
            X.1F1w r0 = com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL
            boolean r0 = r0.LIZ()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.bst.api.ext.ExtKt.bstLog(r5, r0)
            return
        L6d:
            X.1F1w r7 = com.bytedance.android.bst.impl.config.SettingsManager.LIZLLL
            java.lang.String r3 = "bst_enable"
            kotlin.jvm.functions.Function1 r0 = LIZLLL()     // Catch: java.lang.Exception -> L9a
            java.lang.Object r2 = r0.invoke(r8)     // Catch: java.lang.Exception -> L9a
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L9a
            kotlin.jvm.internal.ALambdaS48S2000000_50 r1 = new kotlin.jvm.internal.ALambdaS48S2000000_50     // Catch: java.lang.Exception -> L9a
            r0 = 2
            r1.<init>(r8, r2, r0)     // Catch: java.lang.Exception -> L9a
            com.bytedance.android.bst.impl.ext.ExtKt.LIZ(r1)     // Catch: java.lang.Exception -> L9a
            if (r2 == 0) goto L90
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L9a
            r0.<init>(r2)     // Catch: java.lang.Exception -> L9a
            java.lang.Object r0 = r0.opt(r3)     // Catch: java.lang.Exception -> L9a
            goto Lb0
        L90:
            kotlin.jvm.internal.ALambdaS133S1000000_40 r1 = new kotlin.jvm.internal.ALambdaS133S1000000_40     // Catch: java.lang.Exception -> L9a
            r0 = 1
            r1.<init>(r8, r0)     // Catch: java.lang.Exception -> L9a
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ(r5, r1)     // Catch: java.lang.Exception -> L9a
            goto Laf
        L9a:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.bst.im.con1.SettingsManager"
            java.lang.String r2 = "readJsonProperty"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            kotlin.jvm.internal.ALambdaS109S1000000_11 r1 = new kotlin.jvm.internal.ALambdaS109S1000000_11
            r0 = 2
            r1.<init>(r8, r0)
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ(r5, r1)
        Laf:
            r0 = 0
        Lb0:
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto Ld2
            boolean r0 = r0.booleanValue()
        Lb8:
            r7.LJ(r0)
            java.lang.Class<X.1F12> r0 = X.C1F12.class
            java.lang.Object r0 = LJIIIZ(r0, r6)
            X.1F12 r0 = (X.C1F12) r0
            if (r0 != 0) goto Lca
            X.1F12 r0 = new X.1F12
            r0.<init>()
        Lca:
            X.1F13 r0 = r0.LIZ()
            com.bytedance.android.bst.impl.config.SettingsManager.LIZJ = r0
            goto L45
        Ld2:
            r0 = 0
            goto Lb8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.bst.impl.config.SettingsManager.LJ():void");
    }

    public static C2304371F1s LIZIZ(BaseBstModel baseBstModel) {
        C2304371F1s next;
        Iterator<C2304371F1s> it = LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                C2304371F1s c2304371F1s = next;
                if (Intrinsics.areEqual(c2304371F1s.LIZ(), baseBstModel.getBiz()) && Intrinsics.areEqual(c2304371F1s.LJ(), baseBstModel.getKey())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2304371F1s c2304371F1s2 = next;
        if (c2304371F1s2 == null) {
            return new C2304371F1s();
        }
        return c2304371F1s2;
    }

    public static C2304371F1s LIZJ(C1F2A c1f2a) {
        C2304371F1s next;
        Iterator<C2304371F1s> it = LJ.LIZIZ().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LJ(), c1f2a.getKey())) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2304371F1s c2304371F1s = next;
        if (c2304371F1s == null) {
            return new C2304371F1s();
        }
        return c2304371F1s;
    }

    public static boolean LJFF(String str) {
        C2304401F1v c2304401F1v;
        if (!LJI()) {
            return false;
        }
        Iterator<C2304401F1v> it = LJ.LIZJ().iterator();
        while (true) {
            c2304401F1v = null;
            if (!it.hasNext()) {
                break;
            }
            C2304401F1v next = it.next();
            C2304401F1v c2304401F1v2 = next;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c2304401F1v2.LIZIZ(), false, 2, (Object) null) && Intrinsics.areEqual(c2304401F1v2.LJ(), "native")) {
                c2304401F1v = next;
                break;
            }
        }
        C2304401F1v c2304401F1v3 = c2304401F1v;
        if (c2304401F1v3 == null) {
            return true;
        }
        return c2304401F1v3.LIZ();
    }

    public static boolean LJIIIIZZ(String str) {
        C2304401F1v c2304401F1v;
        if (!LJI()) {
            return true;
        }
        Iterator<C2304401F1v> it = LJ.LIZJ().iterator();
        while (true) {
            c2304401F1v = null;
            if (!it.hasNext()) {
                break;
            }
            C2304401F1v next = it.next();
            C2304401F1v c2304401F1v2 = next;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) c2304401F1v2.LIZIZ(), false, 2, (Object) null) && Intrinsics.areEqual(c2304401F1v2.LJ(), "native")) {
                c2304401F1v = next;
                break;
            }
        }
        C2304401F1v c2304401F1v3 = c2304401F1v;
        if (c2304401F1v3 == null) {
            return false;
        }
        return c2304401F1v3.LIZJ();
    }

    public static C2304411F1w LIZ(C2304131F0u c2304131F0u) {
        C2304411F1w c2304411F1w = new C2304411F1w();
        c2304411F1w.LJ(true);
        c2304411F1w.LJFF();
        ArrayList<C2304401F1v> arrayListLIZJ = c2304411F1w.LIZJ();
        ArrayList<C1F15> arrayListLIZ = c2304131F0u.LIZ();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLIZ, 10));
        Iterator<C1F15> it = arrayListLIZ.iterator();
        while (it.hasNext()) {
            C1F15 next = it.next();
            C2304401F1v c2304401F1v = new C2304401F1v();
            c2304401F1v.LJI(next.LIZIZ());
            c2304401F1v.LJIIIIZZ(next.LIZLLL());
            c2304401F1v.LJFF(next.LIZ());
            c2304401F1v.LJII(next.LIZJ());
            arrayList.add(c2304401F1v);
        }
        arrayListLIZJ.addAll(arrayList);
        ArrayList<C2304371F1s> arrayListLIZIZ = c2304411F1w.LIZIZ();
        C2304351F1q[] c2304351F1qArrLIZIZ = c2304131F0u.LIZIZ();
        ArrayList arrayList2 = new ArrayList(c2304351F1qArrLIZIZ.length);
        for (C2304351F1q c2304351F1q : c2304351F1qArrLIZIZ) {
            C2304371F1s c2304371F1s = new C2304371F1s();
            c2304371F1s.LJII(c2304351F1q.LIZLLL());
            c2304371F1s.LIZIZ().LIZLLL(c2304351F1q.LIZ().LIZIZ());
            c2304371F1s.LIZIZ().LIZJ(c2304351F1q.LIZ().LIZ());
            c2304371F1s.LJFF(c2304351F1q.LIZIZ());
            c2304371F1s.LJI(c2304351F1q.LIZJ());
            arrayList2.add(c2304371F1s);
        }
        arrayListLIZIZ.addAll(arrayList2);
        return c2304411F1w;
    }

    public static Object LJIIIZ(Class cls, String str) {
        try {
            String str2 = (String) LIZLLL().invoke(str);
            ExtKt.LIZ(new ALambdaS48S2000000_50(str, str2, 1));
            if (str2 != null) {
                return ((Gson) LJI.getValue()).fromJson(str2, cls);
            }
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ("SettingsManager", new ALambdaS133S1000000_40(str, 0));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.bst.im.con1.SettingsManager", "paset1", "java/lang/Exception", ProfileManager.VERSION);
            com.bytedance.android.bst.api.ext.ExtKt.LIZJ("SettingsManager", new ALambdaS105S1000000_7(str, 0));
            return null;
        }
    }
}
