package com.bytedance.android.btm.impl.page.lifecycle.layer1_inner;

import X.C1F0T;
import X.C438700H2b;
import X.InterfaceC2303931F0a;
import android.app.Activity;
import android.app.Dialog;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmPageLifecycle;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.monitor.BtmMonitor;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.lifecycle.layer2.FilterDispatcher;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.model.PageInfoStack;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS28S2000000_23;
import kotlin.jvm.internal.ALambdaS63S0001000_4;
import kotlin.jvm.internal.ALambdaS64S0001000_7;
import kotlin.jvm.internal.ALambdaS67S0001000_18;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes47.dex */
public class BaseBackResumer {
    public final String LIZ;
    public final ResumeFuncOrigin LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;

    public static Set LIZ(Set set) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int step = 0;
        for (Object obj : set) {
            String str = BtmPageRecorder.LIZ;
            PageInfo pageInfoLJII = BtmPageRecorder.LJII(obj);
            if (pageInfoLJII != null) {
                if (pageInfoLJII.getStep() > step) {
                    step = pageInfoLJII.getStep();
                    linkedHashSet.clear();
                    linkedHashSet.add(obj);
                } else if (pageInfoLJII.getStep() == step) {
                    linkedHashSet.add(obj);
                }
            }
        }
        return linkedHashSet;
    }

    public static Set LIZLLL(Set set) {
        BtmPageLifecycle.State pageState;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            String str = BtmPageRecorder.LIZ;
            PageInfoStack pageInfoStackLJIIIIZZ = BtmPageRecorder.LJIIIIZZ(obj);
            if (pageInfoStackLJIIIIZZ != null) {
                pageState = pageInfoStackLJIIIIZZ.getPageState();
            } else {
                pageState = null;
            }
            if (pageState == BtmPageLifecycle.State.CREATED) {
                linkedHashSet.add(obj);
            }
        }
        return linkedHashSet;
    }

    public final boolean LJIIIIZZ(C1F0T c1f0t) {
        Object objLIZ;
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBackResumer_");
        sb.append("tryResumeTopPage");
        aLogger.btmLayer1(StringBuilderCache.release(sb), false, new ALambdaS881S0100000_50(this, 48));
        InterfaceC2303931F0a interfaceC2303931F0aLJIIL = c1f0t.LJIIL(c1f0t.e);
        if (interfaceC2303931F0aLJIIL != null && (objLIZ = interfaceC2303931F0aLJIIL.LIZ()) != null) {
            String str = FilterDispatcher.LIZ;
            if (FilterDispatcher.LJ(objLIZ, this.LIZIZ) == null) {
                return true;
            }
        }
        return false;
    }

    public static void LJI(Object obj, C1F0T c1f0t) {
        Object obj2 = ((LinkedHashMap) c1f0t.k).get(new C438700H2b(obj));
        if (obj2 == null) {
            Intrinsics.throwNpe();
        }
        FilterDispatcher.LJFF(obj, (ResumeFuncOrigin) obj2);
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0018 A[PHI: r1
      0x0018: PHI (r1v2 java.lang.String) = (r1v0 java.lang.String), (r1v3 java.lang.String) binds: [B:12:0x0038, B:5:0x0016] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(android.app.Activity r13, final java.lang.String r14) {
        /*
            r12 = this;
            java.lang.Class r0 = r13.getClass()
            java.lang.String r5 = r0.getName()
            java.lang.String r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LIZ
            com.bytedance.android.btm.impl.page.model.PageInfo r0 = com.bytedance.android.btm.impl.page.BtmPageRecorder.LJII(r13)
            java.lang.String r2 = "null"
            if (r0 == 0) goto L37
            java.lang.String r1 = r0.getPageBtm()
            if (r1 == 0) goto L37
        L18:
            java.lang.String r0 = r0.getBtmPre()
            if (r0 == 0) goto L1f
            r2 = r0
        L1f:
            com.bytedance.android.btm.impl.monitor.BtmMonitor r3 = com.bytedance.android.btm.impl.monitor.BtmMonitor.LIZJ
            int r4 = r12.LIZLLL
            java.lang.String r0 = "activityClassName"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r5, r0)
            r6 = 0
            r8 = 0
            com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer$monitorZero$1 r9 = new com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer$monitorZero$1
            r9.<init>()
            r10 = 28
            r7 = r6
            r11 = r6
            com.bytedance.android.btm.api.inner.IMonitor.DefaultImpls.monitor$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return
        L37:
            r1 = r2
            if (r0 == 0) goto L1f
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer.LIZJ(android.app.Activity, java.lang.String):void");
    }

    public static Set LJFF(C1F0T c1f0t, Set set) {
        Object objLIZ;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj : set) {
            if (obj instanceof Dialog) {
                linkedHashSet.clear();
                linkedHashSet.add(obj);
                return linkedHashSet;
            }
            if (obj instanceof DialogFragment) {
                linkedHashSet.add(obj);
            } else if (obj instanceof Fragment) {
                linkedHashSet.add(obj);
            }
        }
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        linkedHashSet2.addAll(linkedHashSet);
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (c1f0t != null) {
                for (InterfaceC2303931F0a interfaceC2303931F0aLJIIJJI = c1f0t.LJIIJJI(next); interfaceC2303931F0aLJIIJJI != null; interfaceC2303931F0aLJIIJJI = interfaceC2303931F0aLJIIJJI.getParentNode()) {
                    InterfaceC2303931F0a parentNode = interfaceC2303931F0aLJIIJJI.getParentNode();
                    if (parentNode != null) {
                        objLIZ = parentNode.LIZ();
                    } else {
                        objLIZ = null;
                    }
                    TypeIntrinsics.asMutableCollection(linkedHashSet2).remove(objLIZ);
                }
            }
        }
        return linkedHashSet2;
    }

    public final boolean LJII(Activity activity, C1F0T c1f0t) {
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBackResumer_");
        sb.append("tryResumeManualPages");
        aLogger.btmLayer1(StringBuilderCache.release(sb), false, new ALambdaS881S0100000_50(this, 46));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((ArrayList) c1f0t.j).iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                String str = FilterDispatcher.LIZ;
                if (FilterDispatcher.LIZ(obj, this.LIZIZ) == null) {
                    linkedHashSet.add(obj);
                }
            }
        }
        if (linkedHashSet.size() == 1) {
            String str2 = FilterDispatcher.LIZ;
            FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(linkedHashSet), this.LIZIZ);
            return true;
        }
        if (linkedHashSet.size() <= 1) {
            return false;
        }
        String str3 = FilterDispatcher.LIZ;
        FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(linkedHashSet), this.LIZIZ);
        LIZIZ(this, activity, linkedHashSet);
        return true;
    }

    public final boolean LJIIIZ(Activity activity, C1F0T c1f0t) {
        ALogger aLogger = ALogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBackResumer_");
        sb.append("tryResumeUnManualPages");
        aLogger.btmLayer1(StringBuilderCache.release(sb), false, new ALambdaS881S0100000_50(this, 49));
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = ((ArrayList) c1f0t.i).iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (obj != null) {
                String str = FilterDispatcher.LIZ;
                if (FilterDispatcher.LIZ(obj, this.LIZIZ) == null) {
                    linkedHashSet.add(obj);
                }
            }
        }
        if (linkedHashSet.size() == 1) {
            String str2 = FilterDispatcher.LIZ;
            FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(linkedHashSet), this.LIZIZ);
            return true;
        }
        if (linkedHashSet.size() > 1) {
            Set setLJFF = LJFF(c1f0t, linkedHashSet);
            if (setLJFF.size() == 1) {
                String str3 = FilterDispatcher.LIZ;
                FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(setLJFF), this.LIZIZ);
                return true;
            }
            if (setLJFF.size() > 1) {
                String str4 = FilterDispatcher.LIZ;
                FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(setLJFF), this.LIZIZ);
                LIZIZ(this, activity, setLJFF);
                return true;
            }
        }
        return false;
    }

    public void LJ(Activity activity, C1F0T c1f0t) {
        ALogger.INSTANCE.btmLayer1(this.LIZ, false, AFLambdaS348S0000000_50.get$arr$(139));
        new LinkedHashSet();
        HashSet hashSet = new HashSet(((c1f0t.k.size() * 4) / 3) + 1);
        for (Map.Entry entry : ((LinkedHashMap) c1f0t.k).entrySet()) {
            Object obj = ((Reference) entry.getKey()).get();
            if (obj != null) {
                String str = FilterDispatcher.LIZ;
                if (FilterDispatcher.LIZ(obj, (ResumeFuncOrigin) entry.getValue()) == null) {
                    hashSet.add(obj);
                }
            }
        }
        int size = hashSet.size();
        ALogger aLogger = ALogger.INSTANCE;
        aLogger.btmLayer1(this.LIZ, false, new ALambdaS67S0001000_18(size, 1));
        if (size == 0) {
            LIZJ(activity, "filter");
            return;
        }
        if (size == 1) {
            LJI(CollectionsKt___CollectionsKt.last(hashSet), c1f0t);
            return;
        }
        Set setLJFF = LJFF(c1f0t, hashSet);
        int size2 = setLJFF.size();
        aLogger.btmLayer1(this.LIZ, false, new ALambdaS64S0001000_7(size2, 3));
        if (size2 == 0) {
            LIZJ(activity, "removeParent");
            return;
        }
        if (size2 == 1) {
            LJI(CollectionsKt___CollectionsKt.last(setLJFF), c1f0t);
            return;
        }
        Set setLIZLLL = LIZLLL(setLJFF);
        int size3 = setLIZLLL.size();
        aLogger.btmLayer1(this.LIZ, false, new ALambdaS64S0001000_7(size3, 4));
        if (size3 != 0) {
            if (size3 == 1) {
                LJI(CollectionsKt___CollectionsKt.last(setLIZLLL), c1f0t);
                return;
            }
            setLJFF = setLIZLLL;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Object obj2 : setLJFF) {
            ResumeFuncOrigin resumeFuncOrigin = (ResumeFuncOrigin) ((LinkedHashMap) c1f0t.k).get(new C438700H2b(obj2));
            if (resumeFuncOrigin != null && resumeFuncOrigin.isManual()) {
                linkedHashSet.add(obj2);
            }
        }
        int size4 = linkedHashSet.size();
        ALogger aLogger2 = ALogger.INSTANCE;
        aLogger2.btmLayer1(this.LIZ, false, new ALambdaS63S0001000_4(size4, 1));
        if (size4 != 0) {
            if (size4 == 1) {
                LJI(CollectionsKt___CollectionsKt.last(linkedHashSet), c1f0t);
                return;
            }
            setLJFF = linkedHashSet;
        }
        aLogger2.btmLayer1(this.LIZ, false, new ALambdaS870S0100000_39(c1f0t, 12));
        InterfaceC2303931F0a interfaceC2303931F0aLJIIL = c1f0t.LJIIL(c1f0t.e);
        if (interfaceC2303931F0aLJIIL != null) {
            Object objLIZ = interfaceC2303931F0aLJIIL.LIZ();
            if (objLIZ != null && setLJFF.contains(objLIZ)) {
                aLogger2.btmLayer1(this.LIZ, false, AFLambdaS348S0000000_50.get$arr$(140));
                LJI(objLIZ, c1f0t);
                return;
            }
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.element = 1;
            InterfaceC2303931F0a interfaceC2303931F0aLIZLLL = interfaceC2303931F0aLJIIL.LIZLLL();
            while (interfaceC2303931F0aLIZLLL != null && intRef.element <= 3) {
                Object objLIZ2 = interfaceC2303931F0aLIZLLL.LIZ();
                if (objLIZ2 != null && setLJFF.contains(objLIZ2)) {
                    ALogger.INSTANCE.btmLayer1(this.LIZ, false, new Function0<String>() { // from class: com.bytedance.android.btm.impl.page.lifecycle.layer1_inner.BaseBackResumer$onActivityPostResumed$8
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("pre ");
                            sb.append(intRef.element);
                            return StringBuilderCache.release(sb);
                        }
                    });
                    LJI(objLIZ2, c1f0t);
                    return;
                } else {
                    interfaceC2303931F0aLIZLLL = interfaceC2303931F0aLIZLLL.LIZLLL();
                    intRef.element++;
                }
            }
        }
        Set setLIZ = LIZ(setLJFF);
        int size5 = setLIZ.size();
        ALogger aLogger3 = ALogger.INSTANCE;
        aLogger3.btmLayer1(this.LIZ, false, new ALambdaS64S0001000_7(size5, 5));
        if (size5 == 0) {
            LIZJ(activity, "largeStep");
            return;
        }
        if (size5 == 1) {
            String str2 = FilterDispatcher.LIZ;
            FilterDispatcher.LJFF(CollectionsKt___CollectionsKt.last(setLIZ), this.LIZIZ);
        } else {
            aLogger3.btmLayer1(this.LIZ, false, AFLambdaS348S0000000_50.get$arr$(138));
            LJI(CollectionsKt___CollectionsKt.last(setLIZ), c1f0t);
            LIZIZ(this, activity, setLIZ);
        }
    }

    public BaseBackResumer(ResumeFuncOrigin resumeFuncOrigin, int i, int i2) {
        this.LIZIZ = resumeFuncOrigin;
        this.LIZJ = i;
        this.LIZLLL = i2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseBackResumer_");
        sb.append("resume_new");
        this.LIZ = StringBuilderCache.release(sb);
    }

    public static void LIZIZ(BaseBackResumer baseBackResumer, Activity activity, Set set) {
        baseBackResumer.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj : set) {
            String str = BtmPageRecorder.LIZ;
            arrayList.add(BtmPageRecorder.LJII(obj));
        }
        String name = activity.getClass().getName();
        Lazy lazy = BtmMonitor.LIZ;
        BtmMonitor.LJ(baseBackResumer.LIZJ, null, null, new ALambdaS870S0100000_39(arrayList, 11), new ALambdaS28S2000000_23(name, "", 1), null, 182);
    }
}
