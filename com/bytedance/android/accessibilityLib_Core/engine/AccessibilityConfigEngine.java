package com.bytedance.android.accessibilityLib_Core.engine;

import X.C563130Lw4;
import X.C563140Lw5;
import X.C563330LwO;
import X.C563430LwY;
import com.bytedance.android.accessibilityLib_Core.base.AccessiblityScope;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig;
import com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig;
import com.bytedance.android.accessibilityLib_Core.processor.RemoteConfigProcessor;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class AccessibilityConfigEngine {
    public static boolean LIZJ;
    public static final ArrayList<IBaseConfig> LIZ = new ArrayList<>();
    public static final ArrayList<IBaseConfig> LIZIZ = new ArrayList<>();
    public static final ArrayList<IBaseConfig> LIZLLL = new ArrayList<>();
    public static final ArrayList<C563140Lw5> LJ = new ArrayList<>();
    public static final HashMap<IBaseConfig, Boolean> LJFF = new HashMap<>();
    public static final ArrayList<IBaseLargeTouchAreaConfig> LJI = new ArrayList<>();

    public static void LJ() {
        AccessibilityCommonToolExtKt.LJ("AccessibilityConfigEngineStart");
        try {
            Set services = ServiceManager.get().getServices(IBaseConfig.class);
            if (services != null) {
                LIZ.addAll(services);
            } else {
                AccessibilityCommonToolExtKt.LJ("collect all config is null");
            }
            Iterator<IBaseConfig> it = LIZ.iterator();
            while (it.hasNext()) {
                it.next().build();
            }
            Set services2 = ServiceManager.get().getServices(IBaseLargeTouchAreaConfig.class);
            if (services2 != null) {
                LJI.addAll(services2);
            } else {
                AccessibilityCommonToolExtKt.LJ("collect large touch area config is null");
            }
            AccessibilityCommonToolExtKt.LJ("collect end,all config size = " + LIZ.size() + ",large touch area config size = " + LJI.size());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.eng.acc19", "col1loccon", "java/lang/Exception", ProfileManager.VERSION);
            AccessibilityCommonToolExtKt.LJ("Try exception occur " + e.getMessage());
        }
        Iterator<IBaseConfig> it2 = LIZ.iterator();
        while (it2.hasNext()) {
            IBaseConfig next = it2.next();
            if (C563330LwO.LIZIZ[next.getScope().ordinal()] == 1) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("AccessibilityConfigEngine >>> configName = ");
                sb.append(next.name());
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                LIZJ(next);
            } else {
                AccessibilityCommonToolExtKt.LIZ(next, AFLambdaS367S0000000_13.get$arr$(14));
            }
        }
        RemoteConfigProcessor.LIZ(true);
    }

    public static void LIZJ(final IBaseConfig iBaseConfig) {
        if ((iBaseConfig.getScope() == AccessiblityScope.Fragment || iBaseConfig.getScope() == AccessiblityScope.Activity || iBaseConfig.getScope() == AccessiblityScope.ViewGroup) && iBaseConfig.LIZLLL() && iBaseConfig.LIZJ() != -1) {
            LJI.add(new IBaseLargeTouchAreaConfig() { // from class: X.0LwP
                @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig
                public final String name() {
                    return iBaseConfig.name();
                }

                @Override // com.bytedance.android.accessibilityLib_Core.config.base.IBaseLargeTouchAreaConfig
                public final List<Integer> LIZ() {
                    return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(iBaseConfig.LIZJ()));
                }
            });
        }
        LIZLLL.add(iBaseConfig);
    }

    public static void LIZLLL(List configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("before remove configList = ");
        ArrayList<IBaseConfig> arrayList = LIZLLL;
        sb.append(arrayList.size());
        sb.append(", _largeTouchAreaConfigList = ");
        ArrayList<IBaseLargeTouchAreaConfig> arrayList2 = LJI;
        sb.append(arrayList2.size());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
        arrayList.removeAll(CollectionsKt___CollectionsKt.toSet(configList));
        CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS897S0100000_13(configList, (List<? extends IBaseConfig>) 19));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("after remove configList = ");
        sb2.append(arrayList.size());
        sb2.append(", _largeTouchAreaConfigList = ");
        sb2.append(arrayList2.size());
        AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
    }

    public static C563140Lw5 LIZ(int i, int i2) {
        ArrayList<C563140Lw5> arrayList = LJ;
        C563140Lw5 c563140Lw5 = null;
        if (arrayList.isEmpty()) {
            return null;
        }
        Iterator<C563140Lw5> it = arrayList.iterator();
        while (it.hasNext()) {
            C563140Lw5 next = it.next();
            C563140Lw5 c563140Lw52 = next;
            if (C563130Lw4.LIZIZ(c563140Lw52) && C563430LwY.LIZ(Integer.valueOf(i))) {
                int i3 = c563140Lw52.LIZIZ;
                if (i3 == i && c563140Lw52.LIZ == i2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("predicateInDynamicLabel step1 true for ");
                    sb.append(c563140Lw52);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
                } else if (i3 == i) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("predicateInDynamicLabel step2 true for ");
                    sb2.append(c563140Lw52);
                    AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                }
                c563140Lw5 = next;
                break;
            }
        }
        return c563140Lw5;
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ee, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("predicate true for v.id = ");
        r1.append(X.C563220LwD.LIZIZ(r13));
        r1.append(",resid = ");
        r1.append(X.C563220LwD.LIZ(r13));
        com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt.LJ(com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x010d, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0117, code lost:
    
        if (r7 == X.C563480Lwd.LIZ(r10)) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZIZ(com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig r13, X.C563320LwN r14) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.accessibilityLib_Core.engine.AccessibilityConfigEngine.LIZIZ(com.bytedance.android.accessibilityLib_Core.config.base.IBaseConfig, X.0LwN):boolean");
    }
}
