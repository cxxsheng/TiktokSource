package com.bytedance.android.live.core.tetris.componentx.schedule;

import X.C06LR;
import X.C06LT;
import X.C06M5;
import X.C06M7;
import X.C06MC;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class BatchTogetherConditionManager extends C06LR {
    public final C06M5 LIZ;
    public final LinkedHashMap<Integer, C06LT> LIZIZ;
    public final String LIZJ;
    public Map<Integer, Set<BatchLoadConditionType>> LIZLLL;
    public final Map<Integer, Map<BatchLoadConditionType, Boolean>> LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class BatchLoadConditionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BatchLoadConditionType[] $VALUES;
        public static final BatchLoadConditionType END_BATCH_ONLOAD;
        public static final BatchLoadConditionType END_DELAY_TIME;
        public static final BatchLoadConditionType END_ROOM_ENTER;
        public static final BatchLoadConditionType END_WIDGET;

        public static EnumEntries<BatchLoadConditionType> getEntries() {
            return $ENTRIES;
        }

        public static BatchLoadConditionType[] values() {
            return (BatchLoadConditionType[]) $VALUES.clone();
        }

        static {
            BatchLoadConditionType batchLoadConditionType = new BatchLoadConditionType("END_WIDGET", 0);
            END_WIDGET = batchLoadConditionType;
            BatchLoadConditionType batchLoadConditionType2 = new BatchLoadConditionType("END_DELAY_TIME", 1);
            END_DELAY_TIME = batchLoadConditionType2;
            BatchLoadConditionType batchLoadConditionType3 = new BatchLoadConditionType("END_BATCH_ONLOAD", 2);
            END_BATCH_ONLOAD = batchLoadConditionType3;
            BatchLoadConditionType batchLoadConditionType4 = new BatchLoadConditionType("END_ROOM_ENTER", 3);
            END_ROOM_ENTER = batchLoadConditionType4;
            BatchLoadConditionType[] batchLoadConditionTypeArr = {batchLoadConditionType, batchLoadConditionType2, batchLoadConditionType3, batchLoadConditionType4};
            $VALUES = batchLoadConditionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(batchLoadConditionTypeArr);
        }

        public static BatchLoadConditionType valueOf(String str) {
            return (BatchLoadConditionType) Enum.valueOf(BatchLoadConditionType.class, str);
        }

        public BatchLoadConditionType(String str, int i) {
        }
    }

    @Override // X.C06LR
    public final void LIZ(Map<Integer, Set<BatchLoadConditionType>> conditionsMap) {
        Intrinsics.checkNotNullParameter(conditionsMap, "conditionsMap");
        if (conditionsMap.isEmpty()) {
            return;
        }
        this.LIZLLL.clear();
        this.LIZLLL = conditionsMap;
        for (Map.Entry<Integer, Set<BatchLoadConditionType>> entry : conditionsMap.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Set<BatchLoadConditionType> value = entry.getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<BatchLoadConditionType> it = value.iterator();
            while (it.hasNext()) {
                linkedHashMap.put(it.next(), Boolean.FALSE);
            }
            this.LJ.put(Integer.valueOf(iIntValue), linkedHashMap);
        }
        LIZIZ(0, BatchLoadConditionType.END_BATCH_ONLOAD);
    }

    public BatchTogetherConditionManager(C06M7 c06m7, LinkedHashMap componentSchedulingList) {
        Intrinsics.checkNotNullParameter(componentSchedulingList, "componentSchedulingList");
        this.LIZ = c06m7;
        this.LIZIZ = componentSchedulingList;
        this.LIZJ = "BatchTogetherConditionManager";
        this.LIZLLL = new LinkedHashMap();
        this.LJ = new LinkedHashMap();
    }

    @Override // X.C06LR
    public final void LIZJ(int i, BatchLoadConditionType batchLoadConditionType) {
        if (batchLoadConditionType == BatchLoadConditionType.END_BATCH_ONLOAD) {
            Integer num = (Integer) C06MC.LIZ(Integer.valueOf(i), this.LIZIZ);
            if (num != null) {
                i = num.intValue();
            } else {
                i = UserPublishActiveness.INVALID_VALUE;
            }
        }
        LIZIZ(i, batchLoadConditionType);
    }

    @Override // X.C06LR
    public final void LIZIZ(int i, BatchLoadConditionType batchLoadConditionType) {
        String str;
        if (batchLoadConditionType != null) {
            Map map = (Map) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
            if (map != null && map.containsKey(batchLoadConditionType)) {
                Map map2 = (Map) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
                if (map2 != null) {
                    map2.put(batchLoadConditionType, Boolean.TRUE);
                }
                String str2 = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stage ");
                sb.append(i);
                sb.append(": Condition updated: ");
                sb.append(batchLoadConditionType);
                ALogger.i(str2, StringBuilderCache.release(sb));
                Map map3 = (Map) ((LinkedHashMap) this.LJ).get(Integer.valueOf(i));
                if (map3 != null) {
                    if (!map3.isEmpty()) {
                        Iterator it = map3.entrySet().iterator();
                        while (it.hasNext()) {
                            if (!((Boolean) ((Map.Entry) it.next()).getValue()).booleanValue()) {
                                ALogger.i(this.LIZJ, "Stage " + i + ": Not all conditions met. currentTimeMillis = " + System.currentTimeMillis());
                                for (Map.Entry entry : map3.entrySet()) {
                                    Object key = entry.getKey();
                                    boolean zBooleanValue = ((Boolean) entry.getValue()).booleanValue();
                                    String str3 = this.LIZJ;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("Stage ");
                                    sb2.append(i);
                                    sb2.append(": Condition ");
                                    sb2.append(key);
                                    sb2.append(" is ");
                                    if (zBooleanValue) {
                                        str = "met";
                                    } else {
                                        str = "not met";
                                    }
                                    sb2.append(str);
                                    sb2.append(". currentTimeMillis = ");
                                    sb2.append(System.currentTimeMillis());
                                    ALogger.i(str3, StringBuilderCache.release(sb2));
                                }
                                return;
                            }
                        }
                    }
                    ALogger.i(this.LIZJ, "Stage " + i + ": All conditions met. currentTimeMillis = " + System.currentTimeMillis());
                    String str4 = this.LIZJ;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Stage ");
                    sb3.append(i);
                    sb3.append(": All conditions met, notifying LoadListener...");
                    ALogger.i(str4, StringBuilderCache.release(sb3));
                    C06M5 c06m5 = this.LIZ;
                    if (c06m5 != null) {
                        c06m5.LIZ(i);
                        return;
                    }
                    return;
                }
                String str5 = this.LIZJ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Stage ");
                sb4.append(i);
                sb4.append(": Condition status not found.");
                ALogger.i(str5, StringBuilderCache.release(sb4));
                return;
            }
        }
        String str6 = this.LIZJ;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("Stage ");
        sb5.append(i);
        sb5.append(": Invalid or null condition provided: ");
        sb5.append(batchLoadConditionType);
        ALogger.i(str6, StringBuilderCache.release(sb5));
    }
}
