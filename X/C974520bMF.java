package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.GrouponFeedUsingSaasExperiment;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bMF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974520bMF extends AbstractC974560bMJ {
    public final NearbyPageType LJ;
    public final Fragment LJFF;

    /* JADX WARN: Type inference failed for: r11v1, types: [T, X.0bMT] */
    @Override // X.AbstractC974560bMJ
    public final void LIZIZ() {
        List<C974600bMN> list;
        List<C968040bBn> listLJJIIZI;
        int iIntValue;
        List<C968040bBn> listLJJIIZ;
        int iIntValue2;
        int iIntValue3;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LJ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LIZIZ(new InterfaceC987570bhI() { // from class: X.0bMH
                @Override // X.InterfaceC987570bhI
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC987570bhI
                public final void LJ(boolean z) {
                }

                @Override // X.InterfaceC987570bhI
                public final void LJJI() {
                }

                @Override // X.InterfaceC987570bhI
                public final void LJJIIJZLJL() {
                    RunnableC974660bMT runnableC974660bMT = objectRef.element;
                    if (runnableC974660bMT != null) {
                        runnableC974660bMT.LIZ();
                    }
                    C972830bJW<NearbyC2FmpManager> c972830bJW2 = NearbyC2FmpManager.LJJLIIIJJI;
                    NearbyC2FmpManager nearbyC2FmpManagerLIZIZ2 = C973550bKg.LIZIZ(this.LJ);
                    if (nearbyC2FmpManagerLIZIZ2 != null) {
                        nearbyC2FmpManagerLIZIZ2.LJJJLL(this);
                    }
                }

                @Override // X.InterfaceC987570bhI
                public final void LJIIIIZZ(String area, boolean z) {
                    Intrinsics.checkNotNullParameter(area, "area");
                }
            });
        }
        Fragment fragment = this.LJFF;
        if (fragment != null && fragment.getContext() != null) {
            Context contextRequireContext = this.LJFF.requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            NearbyPageType nearbyPageType = this.LJ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Map<C974310bLu, Integer> mapLIZ = C974340bLx.LIZLLL.LIZ(new C974280bLr(contextRequireContext, nearbyPageType));
            if (mapLIZ != null) {
                linkedHashMap.putAll(mapLIZ);
            }
            Map<C974310bLu, Integer> mapLIZIZ = C974340bLx.LJ.LIZIZ(new C974280bLr(contextRequireContext, nearbyPageType));
            if (mapLIZIZ != null) {
                for (Map.Entry<C974310bLu, Integer> entry : mapLIZIZ.entrySet()) {
                    C974310bLu key = entry.getKey();
                    int iIntValue4 = entry.getValue().intValue();
                    Integer num = (Integer) linkedHashMap.get(entry.getKey());
                    if (num != null) {
                        iIntValue3 = num.intValue();
                    } else {
                        iIntValue3 = 0;
                    }
                    linkedHashMap.put(key, Integer.valueOf(iIntValue4 + iIntValue3));
                }
            }
            ArrayList arrayList = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (C990340bll.LIZLLL(nearbyPageType)) {
                C974340bLx c974340bLx = C974340bLx.LIZ;
                C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ != null) {
                    listLJJIIZ = c974760bMdLIZ.LJJIIZ();
                } else {
                    listLJJIIZ = null;
                }
                Iterator it = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIIZ)).iterator();
                while (it.hasNext()) {
                    C968030bBm c968030bBm = (C968030bBm) it.next();
                    String strLJ = c968030bBm.LJ();
                    Integer numLIZ = c968030bBm.LIZ();
                    if (numLIZ != null) {
                        iIntValue2 = numLIZ.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    if (strLJ != null && strLJ.length() > 0) {
                        int iLIZIZ = c968030bBm.LIZIZ();
                        while (true) {
                            Object obj = linkedHashMap2.get(strLJ);
                            if (obj == null) {
                                obj = 0;
                            }
                            if (iLIZIZ > ((Number) obj).intValue()) {
                                Object obj2 = linkedHashMap2.get(strLJ);
                                if (obj2 == null) {
                                    obj2 = 0;
                                }
                                int iIntValue5 = ((Number) obj2).intValue();
                                linkedHashMap2.put(strLJ, Integer.valueOf(iIntValue5 + 1));
                                arrayList.add(new C974600bMN(ModuleName.DIAMOND, strLJ, iIntValue5, iIntValue2));
                            }
                        }
                    }
                }
            }
            Lazy lazy = UtilsKt.LIZ;
            Intrinsics.checkNotNullParameter(nearbyPageType, "nearbyPageType");
            if (GrouponFeedUsingSaasExperiment.LIZ(nearbyPageType)) {
                C974340bLx c974340bLx2 = C974340bLx.LIZ;
                C974760bMd c974760bMdLIZ2 = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ2 != null) {
                    listLJJIIZI = c974760bMdLIZ2.LJJIIZI();
                } else {
                    listLJJIIZI = null;
                }
                Iterator it2 = ((ArrayList) C974340bLx.LIZLLL(nearbyPageType, listLJJIIZI)).iterator();
                while (it2.hasNext()) {
                    C968030bBm c968030bBm2 = (C968030bBm) it2.next();
                    String strLJ2 = c968030bBm2.LJ();
                    Integer numLIZ2 = c968030bBm2.LIZ();
                    if (numLIZ2 != null) {
                        iIntValue = numLIZ2.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (strLJ2 != null && strLJ2.length() > 0) {
                        int iLIZIZ2 = c968030bBm2.LIZIZ();
                        while (true) {
                            Object obj3 = linkedHashMap2.get(strLJ2);
                            if (obj3 == null) {
                                obj3 = 0;
                            }
                            if (iLIZIZ2 > ((Number) obj3).intValue()) {
                                Object obj4 = linkedHashMap2.get(strLJ2);
                                if (obj4 == null) {
                                    obj4 = 0;
                                }
                                int iIntValue6 = ((Number) obj4).intValue();
                                linkedHashMap2.put(strLJ2, Integer.valueOf(iIntValue6 + 1));
                                arrayList.add(new C974600bMN(ModuleName.FEEDS, strLJ2, iIntValue6, iIntValue));
                            }
                        }
                    }
                }
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) new ALambdaS907S0100000_23(linkedHashMap, (Map<String, ? extends Object>) 25));
            C781840Uex c781840Uex = this.LIZ;
            if (c781840Uex != null) {
                list = (List) c781840Uex.LIZ(List.class);
            } else {
                list = null;
            }
            if ((list instanceof List) && list != null) {
                for (C974600bMN c974600bMN : list) {
                    Iterator it3 = arrayList.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (Intrinsics.areEqual(c974600bMN.LIZIZ, ((C974600bMN) next).LIZIZ)) {
                                if (next != null) {
                                    arrayList.remove(next);
                                }
                            }
                        }
                    }
                }
            }
            if (C021S.LIZJ(arrayList)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("进入团购页预创建的卡片：");
                sb.append(arrayList);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
                Context contextRequireContext2 = this.LJFF.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                ?? runnableC974660bMT = new RunnableC974660bMT(contextRequireContext2, this.LJ, arrayList, TriggerAction.INPAGE, C974340bLx.LJ);
                objectRef.element = runnableC974660bMT;
                runnableC974660bMT.LIZIZ();
                this.LIZJ = true;
            }
        }
    }

    public C974520bMF(C781840Uex c781840Uex) {
        Fragment fragment;
        NearbyPageType nearbyPageType;
        super(c781840Uex);
        this.LJ = (c781840Uex == null || (nearbyPageType = (NearbyPageType) c781840Uex.LIZ(NearbyPageType.class)) == null) ? NearbyPageType.TAB_GROUP_BUY : nearbyPageType;
        if (c781840Uex != null) {
            fragment = (Fragment) c781840Uex.LIZ(Fragment.class);
        } else {
            fragment = null;
        }
        this.LJFF = fragment;
    }
}
