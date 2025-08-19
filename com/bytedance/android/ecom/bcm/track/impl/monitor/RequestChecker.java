package com.bytedance.android.ecom.bcm.track.impl.monitor;

import X.C963270b46;
import X.C967360bAh;
import X.C967400bAl;
import X.C967420bAn;
import X.C967440bAp;
import X.InterfaceC967380bAj;
import com.bytedance.android.btm.api.inner.ALogger;
import com.google.gson.JsonElement;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RequestChecker {
    public final List<C967360bAh> LIZ;

    public RequestChecker(List list) {
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C967360bAh((C963270b46) it.next()));
        }
        this.LIZ = arrayList;
    }

    public final List<C967440bAp> LIZ(JsonElement jsonElement) {
        boolean z;
        C967400bAl c967400bAl;
        List<C967360bAh> list = this.LIZ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            C967360bAh c967360bAh = (C967360bAh) it.next();
            Iterator it2 = ((ArrayList) c967360bAh.LIZIZ).iterator();
            while (true) {
                if (it2.hasNext()) {
                    InterfaceC967380bAj interfaceC967380bAj = (InterfaceC967380bAj) it2.next();
                    String str = c967360bAh.LIZ;
                    ArrayList arrayList2 = new ArrayList();
                    c967400bAl = new C967400bAl(str, arrayList2);
                    interfaceC967380bAj.LIZ(jsonElement, c967400bAl);
                    if (!arrayList2.isEmpty() && !arrayList2.isEmpty()) {
                        Iterator it3 = arrayList2.iterator();
                        while (it3.hasNext()) {
                            if (((C967420bAn) it3.next()).LIZ || (!Intrinsics.areEqual(r1.LIZIZ, "no_value"))) {
                                break;
                            }
                        }
                    }
                } else {
                    String str2 = c967360bAh.LIZ;
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new C967420bAn(3));
                    c967400bAl = new C967400bAl(str2, arrayList3);
                    break;
                }
            }
            ALogger.INSTANCE.bcm("RequestBstMonitor", true, new ALambdaS854S0100000_23(c967400bAl, 6));
            arrayList.add(c967400bAl);
        }
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it4 = arrayList.iterator();
        while (it4.hasNext()) {
            arrayList5.add(Integer.valueOf(((C967400bAl) it4.next()).LIZIZ.size()));
        }
        Integer num = (Integer) CollectionsKt___CollectionsJvmKt.max((Iterable) arrayList5);
        if (num != null) {
            int iIntValue = num.intValue();
            for (int i = 0; i < iIntValue; i++) {
                C967440bAp c967440bAp = new C967440bAp(null);
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    C967400bAl c967400bAl2 = (C967400bAl) it5.next();
                    C967420bAn c967420bAn = (C967420bAn) CollectionsKt___CollectionsKt.getOrNull(c967400bAl2.LIZIZ, i);
                    if (c967420bAn == null) {
                        c967420bAn = C967420bAn.LIZJ;
                    }
                    if (c967440bAp.LIZ && c967420bAn.LIZ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c967440bAp.LIZ = z;
                    c967440bAp.LIZIZ.put(c967400bAl2.LIZ, c967420bAn.LIZIZ);
                }
                arrayList4.add(c967440bAp);
            }
        }
        return arrayList4;
    }
}
