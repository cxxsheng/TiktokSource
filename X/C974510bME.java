package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.ModuleName;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.TriggerAction;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.monitor.NearbyC2FmpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0bME, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974510bME extends AbstractC974560bMJ {
    public final NearbyPageType LJ;
    public final Fragment LJFF;
    public final String LJI;

    /* JADX WARN: Type inference failed for: r12v1, types: [T, X.0bMT] */
    @Override // X.AbstractC974560bMJ
    public final void LIZIZ() {
        ArrayList arrayList;
        int iIntValue;
        List<C968040bBn> listLJJ;
        int iIntValue2;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C972830bJW<NearbyC2FmpManager> c972830bJW = NearbyC2FmpManager.LJJLIIIJJI;
        NearbyC2FmpManager nearbyC2FmpManagerLIZIZ = C973550bKg.LIZIZ(this.LJ);
        if (nearbyC2FmpManagerLIZIZ != null) {
            nearbyC2FmpManagerLIZIZ.LIZIZ(new InterfaceC987570bhI() { // from class: X.0bMI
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
        List<C974600bMN> list = null;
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
                    int iIntValue3 = entry.getValue().intValue();
                    Integer num = (Integer) linkedHashMap.get(entry.getKey());
                    if (num != null) {
                        iIntValue2 = num.intValue();
                    } else {
                        iIntValue2 = 0;
                    }
                    linkedHashMap.put(key, Integer.valueOf(iIntValue3 + iIntValue2));
                }
            }
            ArrayList arrayList2 = new ArrayList();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            if (UtilsKt.LIZLLL(nearbyPageType)) {
                C974340bLx c974340bLx = C974340bLx.LIZ;
                C974760bMd c974760bMdLIZ = NearbyC2LynxPreloadExp.LIZ();
                if (c974760bMdLIZ != null && (listLJJ = c974760bMdLIZ.LJJ()) != null) {
                    arrayList = new ArrayList();
                    for (Object obj : listLJJ) {
                        List<String> listLJFF = ((C968040bBn) obj).LJFF();
                        if (listLJFF != null && CollectionsKt___CollectionsKt.contains(listLJFF, this.LJI)) {
                            arrayList.add(obj);
                        }
                    }
                } else {
                    arrayList = null;
                }
                Iterator it = ((ArrayList) C974340bLx.LIZIZ(nearbyPageType, arrayList)).iterator();
                while (it.hasNext()) {
                    C968030bBm c968030bBm = (C968030bBm) it.next();
                    String strLJ = c968030bBm.LJ();
                    Integer numLIZ = c968030bBm.LIZ();
                    if (numLIZ != null) {
                        iIntValue = numLIZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    if (strLJ != null && strLJ.length() > 0) {
                        int iLIZIZ = c968030bBm.LIZIZ();
                        while (true) {
                            Object obj2 = linkedHashMap2.get(strLJ);
                            if (obj2 == null) {
                                obj2 = 0;
                            }
                            if (iLIZIZ > ((Number) obj2).intValue()) {
                                Object obj3 = linkedHashMap2.get(strLJ);
                                if (obj3 == null) {
                                    obj3 = 0;
                                }
                                int iIntValue4 = ((Number) obj3).intValue();
                                linkedHashMap2.put(strLJ, Integer.valueOf(iIntValue4 + 1));
                                arrayList2.add(new C974600bMN(ModuleName.FEEDS, strLJ, iIntValue4, iIntValue));
                            }
                        }
                    }
                }
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList2, (Function1) new ALambdaS907S0100000_23(linkedHashMap, (Map<String, ? extends Object>) 26));
            C781840Uex c781840Uex = this.LIZ;
            if (c781840Uex != null) {
                list = (List) c781840Uex.LIZ(List.class);
            }
            if ((list instanceof List) && list != null) {
                for (C974600bMN c974600bMN : list) {
                    Iterator it2 = arrayList2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            if (Intrinsics.areEqual(c974600bMN.LIZIZ, ((C974600bMN) next).LIZIZ)) {
                                if (next != null) {
                                    arrayList2.remove(next);
                                }
                            }
                        }
                    }
                }
            }
            if (C021S.LIZJ(arrayList2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("点击Tab预创建的卡片：");
                sb.append(arrayList2);
                UtilsKt.LJFF(StringBuilderCache.release(sb));
                Context contextRequireContext2 = this.LJFF.requireContext();
                Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                ?? runnableC974660bMT = new RunnableC974660bMT(contextRequireContext2, this.LJ, arrayList2, TriggerAction.INPAGE, C974340bLx.LJ);
                objectRef.element = runnableC974660bMT;
                runnableC974660bMT.LIZIZ();
                this.LIZJ = true;
            }
        }
    }

    public C974510bME(C781840Uex c781840Uex) {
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
        this.LJI = c781840Uex != null ? (String) c781840Uex.LIZ(String.class) : null;
    }
}
