package X;

import Y.AComparatorS78S0000000_25;
import Y.AObjectS4S0000100_43;
import com.bytedance.android.live.recharge.model.diamond.IDiamondExtra;
import com.bytedance.android.live.recharge.platform.business.model.diamond.IPanelExtraInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17jN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21152617jN {
    public static final boolean LIZ = C21146817iR.LIZ().getEnableLastUseRec();
    public static final long LIZIZ = C21146817iR.LIZ().getLastRechargeLimit();
    public static final boolean LIZJ = C21146817iR.LIZ().isLimitMinPrice();

    /* JADX WARN: Removed duplicated region for block: B:13:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(com.bytedance.android.live.recharge.order.Order r7, X.InterfaceC21157517kA r8) {
        /*
            java.lang.String r0 = "order"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "panelContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.17jw r1 = r7.getDeal()
            boolean r0 = r1 instanceof X.C21156817k3
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L68
            r0 = r1
            X.17k3 r0 = (X.C21156817k3) r0
            boolean r0 = r0.LJII
            if (r0 == 0) goto L73
            X.17jn r0 = r8.LIZ()
            boolean r0 = r0.LJ
            if (r0 != 0) goto L68
        L23:
            X.17jw r0 = r7.getDeal()
            long r3 = r0.LJI()
            long r1 = X.C21152617jN.LIZIZ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L73
            X.17jw r0 = r7.getDeal()
            long r3 = r0.LJI()
        L39:
            kotlin.Pair[] r2 = new kotlin.Pair[r5]
            java.lang.Class<X.17PT> r0 = X.C17PT.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.17PT r0 = (X.C17PT) r0
            java.lang.String r1 = r0.getCurrentUserId()
            java.lang.Long r0 = java.lang.Long.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r6] = r0
            java.util.HashMap r3 = kotlin.collections.MapsKt.hashMapOf(r2)
            kotlin.reflect.KProperty<java.lang.Object>[] r0 = X.C1649400sul.LIZ
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.tools.kcp.spongepreference.runtime.Preference r2 = X.C1649400sul.LIZLLL
            kotlin.reflect.KProperty<java.lang.Object>[] r1 = X.C1649400sul.LIZ
            r0 = 2
            r1 = r1[r0]
            r0 = 0
            r2.setValue(r0, r1, r3)
            return
        L68:
            boolean r0 = r1 instanceof X.C21165317lQ
            if (r0 == 0) goto L73
            X.17lQ r1 = (X.C21165317lQ) r1
            boolean r0 = r1.LJIIJ
            if (r0 == 0) goto L73
            goto L23
        L73:
            r3 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21152617jN.LIZ(com.bytedance.android.live.recharge.order.Order, X.17kA):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static InterfaceC21156717k2 LIZIZ(InterfaceC21156717k2 dealSet, InterfaceC21157517kA interfaceC21157517kA) {
        String str;
        AbstractC21156117jw abstractC21156117jw;
        C21155217jn c21155217jnLIZ;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        Object obj = null;
        if (interfaceC21157517kA != null && (c21155217jnLIZ = interfaceC21157517kA.LIZ()) != null) {
            str = c21155217jnLIZ.LIZIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "click") || !LIZ) {
            return dealSet;
        }
        Long l = (Long) ((HashMap) C1649400sul.LIZLLL.getValue(null, C1649400sul.LIZ[2])).get(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUserId());
        long j = 0;
        if (l != null) {
            long jLongValue = l.longValue();
            if (jLongValue <= 0 || dealSet.LIZJ().isEmpty()) {
                return dealSet;
            }
            if (LIZJ) {
                Iterator<T> it = dealSet.LIZJ().iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((C21156817k3) next).LIZIZ == dealSet.LJIIIIZZ()) {
                        obj = next;
                        break;
                    }
                }
                C21156817k3 c21156817k3 = (C21156817k3) obj;
                if (c21156817k3 != null || (c21156817k3 = (C21156817k3) CollectionsKt___CollectionsKt.firstOrNull((List) dealSet.LIZJ())) != null) {
                    j = c21156817k3.LIZJ;
                }
                if (jLongValue <= j) {
                    return dealSet;
                }
            }
            int i = (int) jLongValue;
            C21156817k3 c21156817k32 = new C21156817k3(666666L, i, i / 10, 0, "上次使用", "", true, i, i, "");
            List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(dealSet.LIZJ(), new AComparatorS78S0000000_25(77)));
            int iBinarySearch$default = CollectionsKt__CollectionsKt.binarySearch$default(mutableList, 0, 0, new AObjectS4S0000100_43(jLongValue, 2), 3, (Object) null);
            if (iBinarySearch$default >= 0) {
                abstractC21156117jw = (AbstractC21156117jw) mutableList.get(iBinarySearch$default);
                mutableList.set(iBinarySearch$default, c21156817k32);
            } else {
                int i2 = (-iBinarySearch$default) - 1;
                if (i2 == 0) {
                    abstractC21156117jw = (AbstractC21156117jw) mutableList.get(i2);
                    mutableList.set(i2, c21156817k32);
                } else if (i2 == mutableList.size()) {
                    abstractC21156117jw = (AbstractC21156117jw) CollectionsKt__MutableCollectionsKt.removeFirst(mutableList);
                    mutableList.add(c21156817k32);
                } else {
                    int i3 = i2 - 1;
                    C21156817k3 c21156817k33 = (C21156817k3) mutableList.get(i3);
                    C21156817k3 c21156817k34 = (C21156817k3) mutableList.get(i2);
                    long j2 = c21156817k32.LIZJ;
                    if (j2 - c21156817k33.LIZJ <= c21156817k34.LIZJ - j2) {
                        i2 = i3;
                    }
                    abstractC21156117jw = (AbstractC21156117jw) mutableList.get(i2);
                    mutableList.set(i2, c21156817k32);
                }
            }
            long j3 = c21156817k32.LIZIZ;
            Map<Long, IPanelExtraInfo> panelExtraInfo = dealSet.getPanelExtraInfo();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<Long, IPanelExtraInfo> entry : panelExtraInfo.entrySet()) {
                if (entry.getKey().longValue() != ((C21156817k3) abstractC21156117jw).LIZJ) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Map<Long, IDiamondExtra> mapLJFF = dealSet.LJFF();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Map.Entry<Long, IDiamondExtra> entry2 : mapLJFF.entrySet()) {
                if (entry2.getKey().longValue() != ((C21156817k3) abstractC21156117jw).LIZJ) {
                    linkedHashMap2.put(entry2.getKey(), entry2.getValue());
                }
            }
            return C21156517k0.LIZ(dealSet, mutableList, Long.valueOf(j3), Long.valueOf(j3), linkedHashMap2, linkedHashMap, 4);
        }
        return dealSet;
    }
}
