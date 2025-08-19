package com.bytedance.android.live.impl.processor;

import X.C647502Xu;
import X.C908450Zdg;
import X.C939920aSR;
import X.C939940aST;
import X.InterfaceC1591810rPs;
import X.InterfaceC923820a2T;
import Y.AComparatorS75S0000000_22;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.impl.monitor.StrategyTeaLogHelper;
import com.bytedance.android.live.strategy.api.CombbineFactorInfo;
import com.bytedance.android.live.strategy.api.CombineBaseInfo;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes16.dex */
public abstract class BaseFactorProcessor {
    public List<CombineInfo> LIZIZ;
    public final Map<String, Object> LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public volatile boolean LJIIJ;
    public final Map<String, List<CombineInfo>> LJIIJJI;
    public final String LIZ = "BaseFactorProcessor";
    public final C647502Xu LIZJ = new C647502Xu();
    public final List<InterfaceC923820a2T> LIZLLL = new ArrayList();
    public final Map<String, Long> LJ = new LinkedHashMap();
    public final Map<String, Long> LJFF = new LinkedHashMap();
    public final C939920aSR LJI = new InterfaceC923820a2T() { // from class: X.0aSR
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // X.InterfaceC923820a2T
        public final boolean LIZ(Object currentCharacter, Object obj, String str) {
            Intrinsics.checkNotNullParameter(currentCharacter, "currentCharacter");
            boolean z = false;
            if (obj != null && str != null) {
                switch (str.hashCode()) {
                    case -913705004:
                        str.equals("all not");
                        return false;
                    case -567445985:
                        if (!str.equals("contains") || !(obj instanceof ArrayList)) {
                            return false;
                        }
                        ArrayList arrayList = (ArrayList) obj;
                        Object obj2 = arrayList.get(0);
                        if (obj2 instanceof Integer) {
                            return CollectionsKt___CollectionsKt.contains(arrayList, Integer.valueOf(C939940aST.LIZLLL(currentCharacter)));
                        }
                        if (obj2 instanceof Double) {
                            return CollectionsKt___CollectionsKt.contains(arrayList, Double.valueOf(C939940aST.LIZIZ(currentCharacter)));
                        }
                        if (obj2 instanceof Long) {
                            return CollectionsKt___CollectionsKt.contains(arrayList, Long.valueOf(C939940aST.LJ(currentCharacter)));
                        }
                        if (!(obj2 instanceof String)) {
                            return false;
                        }
                        return CollectionsKt___CollectionsKt.contains(arrayList, C939940aST.LJFF(currentCharacter));
                    case -83901120:
                        if (!str.equals("!contains") || !(obj instanceof ArrayList)) {
                            return false;
                        }
                        ArrayList arrayList2 = (ArrayList) obj;
                        Object obj3 = arrayList2.get(0);
                        if (obj3 instanceof Integer) {
                            if (CollectionsKt___CollectionsKt.contains(arrayList2, Integer.valueOf(C939940aST.LIZLLL(currentCharacter)))) {
                                return false;
                            }
                        } else if (obj3 instanceof Double) {
                            if (CollectionsKt___CollectionsKt.contains(arrayList2, Double.valueOf(C939940aST.LIZIZ(currentCharacter)))) {
                                return false;
                            }
                        } else if (obj3 instanceof Long) {
                            if (CollectionsKt___CollectionsKt.contains(arrayList2, Long.valueOf(C939940aST.LJ(currentCharacter)))) {
                                return false;
                            }
                        } else if (!(obj3 instanceof String) || CollectionsKt___CollectionsKt.contains(arrayList2, C939940aST.LJFF(currentCharacter))) {
                            return false;
                        }
                        return true;
                    case 60:
                        if (str.equals("<")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) >= ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) >= ((Double) obj).doubleValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (!(obj instanceof Long) || C939940aST.LJ(currentCharacter) >= ((Long) obj).longValue()) {
                                return false;
                            }
                            return true;
                        }
                        break;
                    case BaseNotice.CREATOR /* 62 */:
                        if (str.equals(">")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) <= ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) <= ((Double) obj).doubleValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (!(obj instanceof Long) || C939940aST.LJ(currentCharacter) <= ((Long) obj).longValue()) {
                                return false;
                            }
                            return true;
                        }
                        break;
                    case 1084:
                        if (str.equals("!=")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) == ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) == ((Double) obj).doubleValue()) {
                                    z = true;
                                }
                                return !z;
                            }
                            if (obj instanceof Long) {
                                if (C939940aST.LJ(currentCharacter) == ((Long) obj).longValue()) {
                                    return false;
                                }
                                return true;
                            }
                            return !Intrinsics.areEqual(currentCharacter, obj);
                        }
                        break;
                    case 1921:
                        if (str.equals("<=")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) > ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) > ((Double) obj).doubleValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (!(obj instanceof Long) || C939940aST.LJ(currentCharacter) > ((Long) obj).longValue()) {
                                return false;
                            }
                            return true;
                        }
                        break;
                    case 1952:
                        if (str.equals("==")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) != ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) != ((Double) obj).doubleValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Long) {
                                if (C939940aST.LJ(currentCharacter) != ((Long) obj).longValue()) {
                                    return false;
                                }
                                return true;
                            }
                            return Intrinsics.areEqual(currentCharacter, obj);
                        }
                        break;
                    case 1983:
                        if (str.equals(">=")) {
                            if (obj instanceof Integer) {
                                if (C939940aST.LIZLLL(currentCharacter) < ((Integer) obj).intValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (obj instanceof Double) {
                                if (C939940aST.LIZIZ(currentCharacter) < ((Double) obj).doubleValue()) {
                                    return false;
                                }
                                return true;
                            }
                            if (!(obj instanceof Long) || C939940aST.LJ(currentCharacter) < ((Long) obj).longValue()) {
                                return false;
                            }
                            return true;
                        }
                        break;
                    case 3365:
                        if (!str.equals("in") || !(obj instanceof ArrayList)) {
                            return false;
                        }
                        ArrayList arrayList3 = (ArrayList) obj;
                        if (arrayList3.size() != 2) {
                            return false;
                        }
                        Object obj4 = arrayList3.get(0);
                        if (obj4 instanceof Integer) {
                            int iLIZLLL = C939940aST.LIZLLL(currentCharacter);
                            Object obj5 = arrayList3.get(0);
                            Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type kotlin.Int");
                            if (iLIZLLL < ((Integer) obj5).intValue()) {
                                return false;
                            }
                            int iLIZLLL2 = C939940aST.LIZLLL(currentCharacter);
                            Object obj6 = arrayList3.get(1);
                            Intrinsics.checkNotNull(obj6, "null cannot be cast to non-null type kotlin.Int");
                            if (iLIZLLL2 > ((Integer) obj6).intValue()) {
                                return false;
                            }
                        } else if (obj4 instanceof Double) {
                            double dLIZIZ = C939940aST.LIZIZ(currentCharacter);
                            Object obj7 = arrayList3.get(0);
                            Intrinsics.checkNotNull(obj7, "null cannot be cast to non-null type kotlin.Double");
                            if (dLIZIZ < ((Double) obj7).doubleValue()) {
                                return false;
                            }
                            double dLIZIZ2 = C939940aST.LIZIZ(currentCharacter);
                            Object obj8 = arrayList3.get(1);
                            Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type kotlin.Double");
                            if (dLIZIZ2 > ((Double) obj8).doubleValue()) {
                                return false;
                            }
                        } else {
                            if (!(obj4 instanceof Long)) {
                                return false;
                            }
                            long jLJ = C939940aST.LJ(currentCharacter);
                            Object obj9 = arrayList3.get(0);
                            Intrinsics.checkNotNull(obj9, "null cannot be cast to non-null type kotlin.Long");
                            if (jLJ < ((Long) obj9).longValue()) {
                                return false;
                            }
                            long jLJ2 = C939940aST.LJ(currentCharacter);
                            Object obj10 = arrayList3.get(1);
                            Intrinsics.checkNotNull(obj10, "null cannot be cast to non-null type kotlin.Long");
                            if (jLJ2 > ((Long) obj10).longValue()) {
                                return false;
                            }
                        }
                        return true;
                    case 35078:
                        if (!str.equals("!in") || !(obj instanceof ArrayList)) {
                            return false;
                        }
                        ArrayList arrayList4 = (ArrayList) obj;
                        if (arrayList4.size() != 2) {
                            return false;
                        }
                        Object obj11 = arrayList4.get(0);
                        if (obj11 instanceof Integer) {
                            int iLIZLLL3 = C939940aST.LIZLLL(currentCharacter);
                            Object obj12 = arrayList4.get(0);
                            Intrinsics.checkNotNull(obj12, "null cannot be cast to non-null type kotlin.Int");
                            if (iLIZLLL3 >= ((Integer) obj12).intValue()) {
                                int iLIZLLL4 = C939940aST.LIZLLL(currentCharacter);
                                Object obj13 = arrayList4.get(1);
                                Intrinsics.checkNotNull(obj13, "null cannot be cast to non-null type kotlin.Int");
                                if (iLIZLLL4 <= ((Integer) obj13).intValue()) {
                                    return false;
                                }
                            }
                        } else if (obj11 instanceof Double) {
                            double dLIZIZ3 = C939940aST.LIZIZ(currentCharacter);
                            Object obj14 = arrayList4.get(0);
                            Intrinsics.checkNotNull(obj14, "null cannot be cast to non-null type kotlin.Double");
                            if (dLIZIZ3 >= ((Double) obj14).doubleValue()) {
                                double dLIZIZ4 = C939940aST.LIZIZ(currentCharacter);
                                Object obj15 = arrayList4.get(1);
                                Intrinsics.checkNotNull(obj15, "null cannot be cast to non-null type kotlin.Double");
                                if (dLIZIZ4 <= ((Double) obj15).doubleValue()) {
                                    return false;
                                }
                            }
                        } else {
                            if (!(obj11 instanceof Long)) {
                                return false;
                            }
                            long jLJ3 = C939940aST.LJ(currentCharacter);
                            Object obj16 = arrayList4.get(0);
                            Intrinsics.checkNotNull(obj16, "null cannot be cast to non-null type kotlin.Long");
                            if (jLJ3 >= ((Long) obj16).longValue()) {
                                long jLJ4 = C939940aST.LJ(currentCharacter);
                                Object obj17 = arrayList4.get(1);
                                Intrinsics.checkNotNull(obj17, "null cannot be cast to non-null type kotlin.Long");
                                if (jLJ4 <= ((Long) obj17).longValue()) {
                                    return false;
                                }
                            }
                        }
                        return true;
                    case 96673:
                        if (str.equals("all")) {
                            return true;
                        }
                        break;
                }
            }
            return false;
        }
    };

    public abstract LiveData LJ(CombineInfo combineInfo, LiveData liveData);

    public final boolean LIZ() {
        if (!((Boolean) this.LJIIIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0aSR] */
    public BaseFactorProcessor() {
        new ConcurrentHashMap();
        this.LJII = new LinkedHashMap();
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(364));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(363));
        this.LJIIJJI = new LinkedHashMap();
    }

    public final void LIZLLL(List<CombineInfo> combineInfos) {
        Intrinsics.checkNotNullParameter(combineInfos, "combineInfos");
        this.LIZIZ = combineInfos;
        ((LinkedHashMap) this.LJ).clear();
        ((LinkedHashMap) this.LJFF).clear();
        ((LinkedHashMap) this.LJII).clear();
        ((LinkedHashMap) this.LJIIJJI).clear();
        StrategyTeaLogHelper.LIZ.clear();
        if (!((ArrayList) this.LIZLLL).contains(this.LJI)) {
            ((ArrayList) this.LIZLLL).add(this.LJI);
        }
        this.LJIIJ = true;
    }

    public final void LJI(String faName, C908450Zdg<Object> data, Map<String, Object> characterCache, boolean z) {
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(characterCache, "characterCache");
        if (data.getValue() == null) {
            return;
        }
        Object value = data.getValue();
        Intrinsics.checkNotNull(value);
        C908450Zdg c908450ZdgLIZIZ = LIZIZ(faName, value, data, characterCache, z);
        if (c908450ZdgLIZIZ != null) {
            c908450ZdgLIZIZ.getValue();
        }
    }

    public final void LJFF(String faName, String strategyId, Object obj, C908450Zdg<Object> c908450Zdg, boolean z) {
        Object value;
        InterfaceC1591810rPs roomDataContext;
        if (!((Boolean) this.LJIIIIZZ.getValue()).booleanValue()) {
            return;
        }
        if (!z) {
            value = c908450Zdg.getValue();
        } else {
            Map<String, Object> map = this.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(faName);
            sb.append('|');
            sb.append(strategyId);
            value = ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
        }
        if (value != null && Intrinsics.areEqual(value, obj)) {
            return;
        }
        if (z) {
            Map<String, Object> map2 = this.LJII;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(faName);
            sb2.append('|');
            sb2.append(strategyId);
            map2.put(StringBuilderCache.release(sb2), obj);
        }
        if (c908450Zdg.hasActiveObservers()) {
            if (LIZ()) {
                String str = this.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("update log send faName:");
                sb3.append(faName);
                sb3.append(",combineId:");
                sb3.append(strategyId);
                ALogger.i(str, StringBuilderCache.release(sb3));
            }
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = StrategyTeaLogHelper.LIZ;
            Intrinsics.checkNotNullParameter(faName, "faName");
            Intrinsics.checkNotNullParameter(strategyId, "strategyId");
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(faName);
            sb4.append('|');
            sb4.append(strategyId);
            Map<String, String> map3 = StrategyTeaLogHelper.LIZ.get(StringBuilderCache.release(sb4));
            if (map3 != null && StrategyTeaLogHelper.LIZ(faName, map3)) {
                IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
                Class<?> clsSb = null;
                if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null) {
                    clsSb = roomDataContext.Sb();
                }
                if (((Boolean) StrategyTeaLogHelper.LJFF.getValue()).booleanValue()) {
                    MiddlewareLiveLogger.inst().sendLogTotallyAsync("livesdk_live_strategy_info", map3, clsSb);
                } else {
                    MiddlewareLiveLogger.inst().sendLog("livesdk_live_strategy_info", map3, clsSb);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 14, insn: 0x02f9: INVOKE (r3v0 ?? I:androidx.lifecycle.LiveData), (r14 I:java.lang.Object) VIRTUAL call: androidx.lifecycle.LiveData.setValue(java.lang.Object):void A[Catch: all -> 0x0300, MD:(T):void (m), TRY_LEAVE] (LINE:84411129), block:B:152:0x02e5 */
    public final synchronized C908450Zdg LIZIZ(String faName, Object obj, C908450Zdg data, Map characterCache, boolean z) {
        Object value;
        Object objSortedWith;
        CopyOnWriteArrayList<CombbineFactorInfo> faList;
        Boolean boolValueOf;
        Integer totalDuration;
        int iIntValue;
        String combineInfoId;
        Integer currentStrategyState;
        String combineInfoId2;
        Integer totalDuration2;
        int iIntValue2;
        String combineInfoId3;
        String combineInfoId4;
        String combineInfoId5;
        Intrinsics.checkNotNullParameter(faName, "faName");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(characterCache, "characterCache");
        if (!this.LJIIJ) {
            return null;
        }
        System.currentTimeMillis();
        try {
            ArrayList arrayList = new ArrayList();
            if (this.LJIIJJI.containsKey(faName)) {
                objSortedWith = ((LinkedHashMap) this.LJIIJJI).get(faName);
            } else {
                List<CombineInfo> list = this.LIZIZ;
                if (list != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : list) {
                        CombineInfo combineInfo = (CombineInfo) obj2;
                        if (combineInfo != null && (faList = combineInfo.getFaList()) != null && !faList.isEmpty()) {
                            Iterator<CombbineFactorInfo> it = faList.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                if (Intrinsics.areEqual(it.next().getFaName(), faName)) {
                                    arrayList2.add(obj2);
                                    break;
                                }
                            }
                        }
                    }
                    objSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList2, new AComparatorS75S0000000_22(0));
                    if (objSortedWith != null) {
                        this.LJIIJJI.put(faName, objSortedWith);
                    }
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("combineInfos");
                    objSortedWith = null;
                }
            }
            List<CombineInfo> list2 = (List) objSortedWith;
            if (list2 != null) {
                for (CombineInfo combineInfo2 : list2) {
                    C647502Xu c647502Xu = this.LIZJ;
                    String combineOp = combineInfo2.getCombineOp();
                    if (combineOp == null) {
                        combineOp = "";
                    }
                    c647502Xu.getClass();
                    String strLIZ = C647502Xu.LIZ(combineOp);
                    if (strLIZ != null) {
                        C647502Xu c647502Xu2 = this.LIZJ;
                        ALambdaS245S0300000_22 aLambdaS245S0300000_22 = new ALambdaS245S0300000_22(combineInfo2, (CombineInfo) characterCache, (Map<String, Object>) this, (BaseFactorProcessor) 8);
                        c647502Xu2.getClass();
                        boolValueOf = Boolean.valueOf(C647502Xu.LIZIZ(strLIZ, aLambdaS245S0300000_22));
                    } else {
                        boolValueOf = null;
                    }
                    List<CombineInfo> list3 = this.LIZIZ;
                    if (list3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("combineInfos");
                        list3 = null;
                    }
                    String strValueOf = String.valueOf(list3.indexOf(combineInfo2));
                    CombineBaseInfo combineBaseInfo = combineInfo2.getCombineBaseInfo();
                    if (combineBaseInfo != null && (currentStrategyState = combineBaseInfo.getCurrentStrategyState()) != null && currentStrategyState.intValue() == 3) {
                        CombineBaseInfo combineBaseInfo2 = combineInfo2.getCombineBaseInfo();
                        if (combineBaseInfo2 != null) {
                            combineInfoId2 = combineBaseInfo2.getCombineInfoId();
                        } else {
                            combineInfoId2 = null;
                        }
                        if (!CollectionsKt___CollectionsKt.contains(arrayList, combineInfoId2)) {
                            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                                if (combineInfo2.getTotalDuration() == null || ((totalDuration2 = combineInfo2.getTotalDuration()) != null && totalDuration2.intValue() == 0)) {
                                    LIZJ(combineInfo2, obj, faName, z, data, true, arrayList);
                                } else if (((LinkedHashMap) this.LJFF).get(strValueOf) == null) {
                                    this.LJFF.put(strValueOf, Long.valueOf(System.currentTimeMillis()));
                                } else {
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    Object obj3 = ((LinkedHashMap) this.LJFF).get(strValueOf);
                                    Intrinsics.checkNotNull(obj3);
                                    long jLongValue = jCurrentTimeMillis - ((Number) obj3).longValue();
                                    Integer totalDuration3 = combineInfo2.getTotalDuration();
                                    if (totalDuration3 != null) {
                                        iIntValue2 = totalDuration3.intValue() * 1000;
                                    } else {
                                        iIntValue2 = 0;
                                    }
                                    if (jLongValue >= iIntValue2) {
                                        List<CombineInfo> list4 = (List) objSortedWith;
                                        if (list4 != null) {
                                            for (CombineInfo combineInfo3 : list4) {
                                                List<CombineInfo> list5 = this.LIZIZ;
                                                if (list5 == null) {
                                                    Intrinsics.throwUninitializedPropertyAccessException("combineInfos");
                                                    list5 = null;
                                                }
                                                String strValueOf2 = String.valueOf(list5.indexOf(combineInfo3));
                                                CombineBaseInfo combineBaseInfo3 = combineInfo3.getCombineBaseInfo();
                                                if (combineBaseInfo3 != null) {
                                                    combineInfoId3 = combineBaseInfo3.getCombineInfoId();
                                                } else {
                                                    combineInfoId3 = null;
                                                }
                                                CombineBaseInfo combineBaseInfo4 = combineInfo2.getCombineBaseInfo();
                                                if (combineBaseInfo4 != null) {
                                                    combineInfoId4 = combineBaseInfo4.getCombineInfoId();
                                                } else {
                                                    combineInfoId4 = null;
                                                }
                                                if (Intrinsics.areEqual(combineInfoId3, combineInfoId4) && !Intrinsics.areEqual(strValueOf2, strValueOf)) {
                                                    this.LJFF.remove(strValueOf2);
                                                }
                                            }
                                        }
                                        LIZJ(combineInfo2, obj, faName, z, data, true, arrayList);
                                    }
                                }
                            } else {
                                this.LJFF.remove(strValueOf);
                                ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = StrategyTeaLogHelper.LIZ;
                                CombineBaseInfo combineBaseInfo5 = combineInfo2.getCombineBaseInfo();
                                if (combineBaseInfo5 == null || (combineInfoId5 = combineBaseInfo5.getCombineInfoId()) == null) {
                                    combineInfoId5 = "";
                                }
                                StrategyTeaLogHelper.LIZIZ(faName, combineInfoId5);
                            }
                        }
                    } else if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        if (combineInfo2.getTotalDuration() == null || ((totalDuration = combineInfo2.getTotalDuration()) != null && totalDuration.intValue() == 0)) {
                            LIZJ(combineInfo2, obj, faName, z, data, false, arrayList);
                            return data;
                        }
                        if (((LinkedHashMap) this.LJ).get(strValueOf) == null) {
                            this.LJ.put(strValueOf, Long.valueOf(System.currentTimeMillis()));
                        } else {
                            long jCurrentTimeMillis2 = System.currentTimeMillis();
                            Object obj4 = ((LinkedHashMap) this.LJ).get(strValueOf);
                            Intrinsics.checkNotNull(obj4);
                            long jLongValue2 = jCurrentTimeMillis2 - ((Number) obj4).longValue();
                            Integer totalDuration4 = combineInfo2.getTotalDuration();
                            if (totalDuration4 != null) {
                                iIntValue = totalDuration4.intValue() * 1000;
                            } else {
                                iIntValue = 0;
                            }
                            if (jLongValue2 >= iIntValue) {
                                List<CombineInfo> list6 = (List) objSortedWith;
                                if (list6 != null) {
                                    for (CombineInfo combineInfo4 : list6) {
                                        List<CombineInfo> list7 = this.LIZIZ;
                                        if (list7 == null) {
                                            Intrinsics.throwUninitializedPropertyAccessException("combineInfos");
                                            list7 = null;
                                        }
                                        String strValueOf3 = String.valueOf(list7.indexOf(combineInfo4));
                                        if (!Intrinsics.areEqual(strValueOf3, strValueOf)) {
                                            this.LJ.remove(strValueOf3);
                                        }
                                    }
                                }
                                LIZJ(combineInfo2, obj, faName, z, data, false, arrayList);
                                return data;
                            }
                        }
                    } else {
                        this.LJ.remove(strValueOf);
                        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = StrategyTeaLogHelper.LIZ;
                        CombineBaseInfo combineBaseInfo6 = combineInfo2.getCombineBaseInfo();
                        if (combineBaseInfo6 == null || (combineInfoId = combineBaseInfo6.getCombineInfoId()) == null) {
                            combineInfoId = "";
                        }
                        StrategyTeaLogHelper.LIZIZ(faName, combineInfoId);
                    }
                }
            }
            if (LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("No strategy data or op matches ");
                sb.append(faName);
                sb.append(' ');
                ALogger.i("strategy_tag", StringBuilderCache.release(sb));
            }
            data.setValue(obj);
            return data;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.pro13.bas211", "h", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("strategy_tag", e.getMessage());
            data.setValue(value);
            return data;
        }
    }

    public final void LIZJ(CombineInfo combineInfo, Object obj, String faName, boolean z, C908450Zdg c908450Zdg, boolean z2, List list) {
        Object faValue;
        String combineInfoId;
        String str;
        String string;
        String string2;
        String string3;
        String combineInfoId2;
        String combineInfoId3;
        String combineInfoId4;
        String combineInfoId5;
        String combineInfoId6;
        String str2;
        String str3;
        Integer currentStrategyState;
        CopyOnWriteArrayList<CombbineFactorInfo> faList = combineInfo.getFaList();
        if (faList != null) {
            Iterator<CombbineFactorInfo> it = faList.iterator();
            while (it.hasNext()) {
                CombbineFactorInfo next = it.next();
                if (Intrinsics.areEqual(next.getFaName(), faName)) {
                    faValue = next.getFaValue();
                }
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        faValue = null;
        Object objLIZ = C939940aST.LIZ(faValue, obj);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CombineBaseInfo combineBaseInfo = combineInfo.getCombineBaseInfo();
        String str4 = "";
        if (combineBaseInfo == null || (combineInfoId = combineBaseInfo.getCombineInfoId()) == null) {
            combineInfoId = "";
        }
        linkedHashMap.put("combine_info_id", combineInfoId);
        String combineId = combineInfo.getCombineId();
        if (combineId == null) {
            combineId = "";
        }
        linkedHashMap.put("detail_combine_id", combineId);
        if (faName == null) {
            str = "";
        } else {
            str = faName;
        }
        linkedHashMap.put("fa_name", str);
        if (objLIZ == null || (string = objLIZ.toString()) == null) {
            string = "";
        }
        linkedHashMap.put("fa_value", string);
        CombineBaseInfo combineBaseInfo2 = combineInfo.getCombineBaseInfo();
        if (combineBaseInfo2 == null || (currentStrategyState = combineBaseInfo2.getCurrentStrategyState()) == null || (string2 = currentStrategyState.toString()) == null) {
            string2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        linkedHashMap.put("combine_info_type", string2);
        linkedHashMap.put("use_sp_cache", String.valueOf(z));
        Integer priority = combineInfo.getPriority();
        if (priority == null || (string3 = priority.toString()) == null) {
            string3 = "";
        }
        linkedHashMap.put("priority", string3);
        if (!z2) {
            ConcurrentHashMap<String, Map<String, String>> concurrentHashMap = StrategyTeaLogHelper.LIZ;
            CombineBaseInfo combineBaseInfo3 = combineInfo.getCombineBaseInfo();
            if (combineBaseInfo3 == null || (combineInfoId5 = combineBaseInfo3.getCombineInfoId()) == null) {
                combineInfoId5 = "";
            }
            Intrinsics.checkNotNullParameter(faName, "faName");
            Iterator<Map.Entry<String, Map<String, String>>> it2 = StrategyTeaLogHelper.LIZ.entrySet().iterator();
            while (it2.hasNext()) {
                Map.Entry<String, Map<String, String>> next2 = it2.next();
                if (Intrinsics.areEqual(StringsKt__StringsKt.split$default((CharSequence) next2.getKey(), new String[]{"|"}, false, 0, 6, (Object) null).get(0), faName) && (((str2 = next2.getValue().get("combine_info_type")) != null && Integer.parseInt(str2) == 1) || ((str3 = next2.getValue().get("combine_info_type")) != null && Integer.parseInt(str3) == 2))) {
                    it2.remove();
                }
            }
            StrategyTeaLogHelper.LIZJ(faName, combineInfoId5, linkedHashMap);
            CombineBaseInfo combineBaseInfo4 = combineInfo.getCombineBaseInfo();
            if (combineBaseInfo4 == null || (combineInfoId6 = combineBaseInfo4.getCombineInfoId()) == null) {
                combineInfoId6 = "";
            }
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Any");
            Intrinsics.checkNotNull(c908450Zdg, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<kotlin.Any>");
            LJFF(faName, combineInfoId6, objLIZ, c908450Zdg, z2);
            c908450Zdg.setValue(objLIZ);
            LJ(combineInfo, c908450Zdg);
            if (LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(faName);
                sb.append(" is shot by ");
                String combineId2 = combineInfo.getCombineId();
                if (combineId2 != null) {
                    str4 = combineId2;
                }
                sb.append(str4);
                sb.append(",faValue: ");
                sb.append(objLIZ);
                ALogger.i("strategy_tag", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        ConcurrentHashMap<String, Map<String, String>> concurrentHashMap2 = StrategyTeaLogHelper.LIZ;
        CombineBaseInfo combineBaseInfo5 = combineInfo.getCombineBaseInfo();
        if (combineBaseInfo5 == null || (combineInfoId2 = combineBaseInfo5.getCombineInfoId()) == null) {
            combineInfoId2 = "";
        }
        StrategyTeaLogHelper.LIZJ(faName, combineInfoId2, linkedHashMap);
        CombineBaseInfo combineBaseInfo6 = combineInfo.getCombineBaseInfo();
        if (combineBaseInfo6 == null || (combineInfoId3 = combineBaseInfo6.getCombineInfoId()) == null) {
            combineInfoId3 = "";
        }
        ((ArrayList) list).add(combineInfoId3);
        CombineBaseInfo combineBaseInfo7 = combineInfo.getCombineBaseInfo();
        if (combineBaseInfo7 != null && (combineInfoId4 = combineBaseInfo7.getCombineInfoId()) != null) {
            str4 = combineInfoId4;
        }
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Any");
        Intrinsics.checkNotNull(c908450Zdg, "null cannot be cast to non-null type com.bytedance.android.live.strategy.api.StrategyMutableLiveData<kotlin.Any>");
        LJFF(faName, str4, objLIZ, c908450Zdg, z2);
    }
}
