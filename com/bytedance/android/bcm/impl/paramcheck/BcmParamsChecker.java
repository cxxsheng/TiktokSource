package com.bytedance.android.bcm.impl.paramcheck;

import X.C2302581Exp;
import X.C2302631Exu;
import X.C2302661Exx;
import X.C2304101F0r;
import X.InterfaceC2302561Exn;
import X.InterfaceC2302571Exo;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.paramcheck.checker.BcmCheckErrorType;
import com.bytedance.android.bcm.impl.paramcheck.checker.ExtraRuleChecker;
import com.bytedance.android.btm.api.BtmThreadExecutor;
import com.bytedance.android.btm.api.inner.ALogger;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class BcmParamsChecker {
    public static final BcmRuleStore LIZ = new BcmRuleStore();
    public static final CopyOnWriteArrayList<InterfaceC2302571Exo> LIZIZ = new CopyOnWriteArrayList<>(CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC2302571Exo[]{new C2302631Exu(), new C2302661Exx(), new InterfaceC2302571Exo() { // from class: X.1Ext
        @Override // X.InterfaceC2302571Exo
        public final List<C2302601Exr> LIZ(InterfaceC2302561Exn interfaceC2302561Exn, C2302581Exp c2302581Exp, boolean z) {
            Map<String, Object> map;
            Set<String> setKeySet;
            List<C2302721Ey3> list = c2302581Exp.LIZ;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((C2302721Ey3) obj).LJFF()) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((C2302721Ey3) it.next()).LIZIZ());
            }
            Set mutableSet = CollectionsKt___CollectionsKt.toMutableSet(arrayList2);
            BcmParams bcmParams = interfaceC2302561Exn.getBcmParams();
            if (bcmParams != null && (map = bcmParams.toMap()) != null && (setKeySet = map.keySet()) != null) {
                mutableSet.removeAll(setKeySet);
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableSet, 10));
            Iterator it2 = mutableSet.iterator();
            while (it2.hasNext()) {
                arrayList3.add(C2302651Exw.LIZ((String) it2.next(), BcmCheckErrorType.MISS_PARAM, null, null));
            }
            return arrayList3;
        }
    }, new ExtraRuleChecker()}));

    public static void LIZ(InterfaceC2302561Exn interfaceC2302561Exn) {
        C2302581Exp c2302581ExpLIZ = LIZ.LIZ(interfaceC2302561Exn.getBtm());
        if (c2302581ExpLIZ != null) {
            ALogger.INSTANCE.bcm("ParamsChecker", false, new ALambdaS575S0200000_50(interfaceC2302561Exn, c2302581ExpLIZ, 0));
            BtmThreadExecutor.DefaultImpls.submitCPUTask$default(C2304101F0r.LJ, new BcmParamsChecker$checkReal$2(interfaceC2302561Exn, c2302581ExpLIZ), false, 2, null);
        } else {
            ALogger.INSTANCE.bcm("ParamsChecker", false, new ALambdaS881S0100000_50(interfaceC2302561Exn, 7));
        }
    }
}
