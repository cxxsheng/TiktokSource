package com.bytedance.android.live.impl.strategy;

import X.C923740a2L;
import com.bytedance.android.live.strategy.api.CombbineFactorInfo;
import com.bytedance.android.live.strategy.api.CombinCharacterInfo;
import com.bytedance.android.live.strategy.api.CombineInfo;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class Strategy implements Serializable {
    public static final C923740a2L Companion = new Object() { // from class: X.0a2L
    };
    public static final long serialVersionUID = 1;

    @SerializedName("ab_info")
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> abInfos;

    @SerializedName("combine")
    public final CopyOnWriteArrayList<CombineInfo> combineStrategys;
    public Map<String, List<String>> factorsCacheMapByChName;

    @SerializedName("id")
    public final String id;

    @SerializedName("strategy_hash")
    public final String strategyHash;

    public final Strategy copy(String str, String str2, CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList, ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> concurrentHashMap) {
        return new Strategy(str, str2, copyOnWriteArrayList, concurrentHashMap);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Strategy)) {
            return false;
        }
        Strategy strategy = (Strategy) obj;
        return Intrinsics.areEqual(this.id, strategy.id) && Intrinsics.areEqual(this.strategyHash, strategy.strategyHash) && Intrinsics.areEqual(this.combineStrategys, strategy.combineStrategys) && Intrinsics.areEqual(this.abInfos, strategy.abInfos);
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.strategyHash;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
        int iHashCode3 = (iHashCode2 + (copyOnWriteArrayList == null ? 0 : copyOnWriteArrayList.hashCode())) * 31;
        ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> concurrentHashMap = this.abInfos;
        return iHashCode3 + (concurrentHashMap != null ? concurrentHashMap.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Strategy(id=");
        sb.append(this.id);
        sb.append(", strategyHash=");
        sb.append(this.strategyHash);
        sb.append(", combineStrategys=");
        sb.append(this.combineStrategys);
        sb.append(", abInfos=");
        sb.append(this.abInfos);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> getAbInfos() {
        return this.abInfos;
    }

    public final CopyOnWriteArrayList<CombineInfo> getCombineStrategys() {
        return this.combineStrategys;
    }

    public final Map<String, List<String>> getFactorsCacheMapByChName() {
        return this.factorsCacheMapByChName;
    }

    public final String getId() {
        return this.id;
    }

    public final String getStrategyHash() {
        return this.strategyHash;
    }

    public final void clearCache() {
        this.factorsCacheMapByChName.clear();
    }

    public Strategy() {
        this("", GeckoXAdapter.INVALID_BUCKET_ID, new CopyOnWriteArrayList(), new ConcurrentHashMap());
    }

    public final Strategy deepCopy() {
        Object objFromJson = GsonProtectorUtils.fromJson(new Gson(), SerializeUtilKt.toJson(this), (Class<Object>) Strategy.class);
        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
        return (Strategy) objFromJson;
    }

    public final List<String> getChList() {
        CopyOnWriteArrayList<CombinCharacterInfo> chList;
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
        if (copyOnWriteArrayList != null) {
            Iterator<CombineInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                CombineInfo next = it.next();
                if (next != null && (chList = next.getChList()) != null) {
                    Iterator<CombinCharacterInfo> it2 = chList.iterator();
                    while (it2.hasNext()) {
                        String chName = it2.next().getChName();
                        if (chName != null) {
                            arrayList.add(chName);
                        }
                    }
                }
            }
        }
        return CollectionsKt___CollectionsKt.distinct(arrayList);
    }

    public final synchronized Pair<List<Long>, Map<String, Long>> getIntervalData() {
        ArrayList arrayList;
        LinkedHashMap linkedHashMap;
        CopyOnWriteArrayList<CombinCharacterInfo> chList;
        long jLongValue;
        arrayList = new ArrayList();
        linkedHashMap = new LinkedHashMap();
        CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
        if (copyOnWriteArrayList != null) {
            Iterator<CombineInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                CombineInfo next = it.next();
                if (next != null && (chList = next.getChList()) != null) {
                    Iterator<CombinCharacterInfo> it2 = chList.iterator();
                    while (it2.hasNext()) {
                        CombinCharacterInfo next2 = it2.next();
                        if (next2 != null) {
                            Long lValueOf = Long.valueOf(next2.getCheckInterval());
                            String chName = next2.getChName();
                            if (lValueOf != null && chName != null && lValueOf.longValue() > 0) {
                                if (linkedHashMap.containsKey(chName)) {
                                    Long l = (Long) linkedHashMap.get(chName);
                                    if (l == null) {
                                        arrayList.add(lValueOf);
                                        linkedHashMap.put(chName, lValueOf);
                                    } else {
                                        if (lValueOf.longValue() > l.longValue()) {
                                            jLongValue = l.longValue();
                                        } else {
                                            jLongValue = lValueOf.longValue();
                                        }
                                        linkedHashMap.put(chName, Long.valueOf(jLongValue));
                                    }
                                } else {
                                    arrayList.add(lValueOf);
                                    linkedHashMap.put(chName, lValueOf);
                                }
                            }
                        }
                    }
                }
            }
        }
        return new Pair<>(arrayList, linkedHashMap);
    }

    public final void setFactorsCacheMapByChName(Map<String, List<String>> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.factorsCacheMapByChName = map;
    }

    public final synchronized List<CombineInfo> getCombineInfosByFaName(String faName) {
        ArrayList arrayList;
        CopyOnWriteArrayList<CombbineFactorInfo> faList;
        String faName2;
        Intrinsics.checkNotNullParameter(faName, "faName");
        CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
        if (copyOnWriteArrayList != null) {
            arrayList = new ArrayList();
            Iterator<CombineInfo> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                CombineInfo next = it.next();
                CombineInfo combineInfo = next;
                boolean z = false;
                if (combineInfo != null && (faList = combineInfo.getFaList()) != null && !faList.isEmpty()) {
                    Iterator<CombbineFactorInfo> it2 = faList.iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        CombbineFactorInfo next2 = it2.next();
                        if (next2 != null) {
                            faName2 = next2.getFaName();
                        } else {
                            faName2 = null;
                        }
                        if (Intrinsics.areEqual(faName2, faName)) {
                            z = true;
                            break;
                        }
                    }
                }
                if (z) {
                    arrayList.add(next);
                }
            }
        } else {
            arrayList = new ArrayList();
        }
        return arrayList;
    }

    public final synchronized List<String> getFactorsByChName(String chName) {
        List<String> arrayList;
        CopyOnWriteArrayList<CombbineFactorInfo> faList;
        String faName;
        CopyOnWriteArrayList<CombinCharacterInfo> chList;
        String chName2;
        Intrinsics.checkNotNullParameter(chName, "chName");
        if (!this.factorsCacheMapByChName.containsKey(chName)) {
            ArrayList arrayList2 = new ArrayList();
            CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
            if (copyOnWriteArrayList != null) {
                ArrayList arrayList3 = new ArrayList();
                Iterator<CombineInfo> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    CombineInfo next = it.next();
                    CombineInfo combineInfo = next;
                    boolean z = false;
                    if (combineInfo != null && (chList = combineInfo.getChList()) != null && !chList.isEmpty()) {
                        Iterator<CombinCharacterInfo> it2 = chList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            CombinCharacterInfo next2 = it2.next();
                            if (next2 != null) {
                                chName2 = next2.getChName();
                            } else {
                                chName2 = null;
                            }
                            if (Intrinsics.areEqual(chName2, chName)) {
                                z = true;
                                break;
                            }
                        }
                    }
                    if (z) {
                        arrayList3.add(next);
                    }
                }
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    CombineInfo combineInfo2 = (CombineInfo) it3.next();
                    if (combineInfo2 != null && (faList = combineInfo2.getFaList()) != null) {
                        Iterator<CombbineFactorInfo> it4 = faList.iterator();
                        while (it4.hasNext()) {
                            CombbineFactorInfo next3 = it4.next();
                            if (next3 != null && (faName = next3.getFaName()) != null) {
                                arrayList2.add(faName);
                            }
                        }
                    }
                }
            }
            this.factorsCacheMapByChName.put(chName, CollectionsKt___CollectionsKt.distinct(arrayList2));
        }
        arrayList = this.factorsCacheMapByChName.get(chName);
        if (arrayList == null) {
            arrayList = new ArrayList<>();
        }
        return arrayList;
    }

    public final Strategy filterUsefulCombineInfoByFactors(Set<String> filterFaList) {
        Set<Map.Entry<String, CopyOnWriteArrayList<CombineInfo>>> setEntrySet;
        Set setIntersect;
        Set setIntersect2;
        Intrinsics.checkNotNullParameter(filterFaList, "filterFaList");
        try {
            CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList = this.combineStrategys;
            if (copyOnWriteArrayList != null) {
                Iterator<CombineInfo> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    CombineInfo next = it.next();
                    CopyOnWriteArrayList<CombbineFactorInfo> faList = next.getFaList();
                    if (faList != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(faList, 10));
                        Iterator<CombbineFactorInfo> it2 = faList.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(it2.next().getFaName());
                        }
                        Set set = CollectionsKt___CollectionsKt.toSet(arrayList);
                        if (set == null || (setIntersect2 = CollectionsKt___CollectionsKt.intersect(set, filterFaList)) == null || setIntersect2.isEmpty()) {
                        }
                    }
                    CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList2 = this.combineStrategys;
                    if (copyOnWriteArrayList2 != null) {
                        copyOnWriteArrayList2.remove(next);
                    }
                }
            }
            ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> concurrentHashMap = this.abInfos;
            if (concurrentHashMap != null && (setEntrySet = concurrentHashMap.entrySet()) != null) {
                Iterator<T> it3 = setEntrySet.iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (entry != null) {
                        CopyOnWriteArrayList copyOnWriteArrayList3 = (CopyOnWriteArrayList) entry.getValue();
                        if (copyOnWriteArrayList3 != null) {
                            Iterator it4 = copyOnWriteArrayList3.iterator();
                            while (it4.hasNext()) {
                                CombineInfo combineInfo = (CombineInfo) it4.next();
                                CopyOnWriteArrayList<CombbineFactorInfo> faList2 = combineInfo.getFaList();
                                if (faList2 != null) {
                                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(faList2, 10));
                                    Iterator<CombbineFactorInfo> it5 = faList2.iterator();
                                    while (it5.hasNext()) {
                                        arrayList2.add(it5.next().getFaName());
                                    }
                                    Set set2 = CollectionsKt___CollectionsKt.toSet(arrayList2);
                                    if (set2 == null || (setIntersect = CollectionsKt___CollectionsKt.intersect(set2, filterFaList)) == null || setIntersect.isEmpty()) {
                                    }
                                }
                                CopyOnWriteArrayList copyOnWriteArrayList4 = (CopyOnWriteArrayList) entry.getValue();
                                if (copyOnWriteArrayList4 != null) {
                                    copyOnWriteArrayList4.remove(combineInfo);
                                }
                            }
                        }
                        CopyOnWriteArrayList copyOnWriteArrayList5 = (CopyOnWriteArrayList) entry.getValue();
                        if (copyOnWriteArrayList5 == null || copyOnWriteArrayList5.isEmpty()) {
                        }
                    }
                    ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> concurrentHashMap2 = this.abInfos;
                    if (concurrentHashMap2 != null) {
                        concurrentHashMap2.remove(entry.getKey());
                    }
                }
            }
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.str.Strategy", "filterUsefulCombineInfoByFactors", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public Strategy(String str, String str2, CopyOnWriteArrayList<CombineInfo> copyOnWriteArrayList, ConcurrentHashMap<String, CopyOnWriteArrayList<CombineInfo>> concurrentHashMap) {
        this.id = str;
        this.strategyHash = str2;
        this.combineStrategys = copyOnWriteArrayList;
        this.abInfos = concurrentHashMap;
        this.factorsCacheMapByChName = new LinkedHashMap();
    }
}
