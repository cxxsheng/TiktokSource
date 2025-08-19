package com.bytedance.android.live.core.tetris.componentx.schedule;

import X.C06L8;
import X.C06LT;
import X.C06MG;
import X.C1568205yH;
import X.C1568305yI;
import X.C16040069r;
import X.InterfaceC1634406Lj;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.ComponentManagerABHelper;
import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ComponentSchedulingManager {
    public ComponentLoadStrategyInfo LIZIZ;
    public C16040069r LIZLLL;
    public Map<LayerType, LayerDescriptorList> LJ;
    public InterfaceC1634406Lj LJFF;
    public C06MG LJI;
    public ComponentBatchBaseLoadState LJII;
    public boolean LJIIIIZZ;
    public LayerContext LJIIJJI;
    public final String LIZ = "ComponentSchedulingManager";
    public SchedueType LIZJ = SchedueType.TOGETHER;
    public final int LJIIIZ = 3;
    public ScenInfo LJIIJ = ScenInfo.AUDIENCE_PORTRAIT;
    public final LinkedHashMap<LayerType, LinkedHashMap<Integer, C06LT>> LJIIL = new LinkedHashMap<>();
    public LinkedHashMap<Integer, C06LT> LJIILIIL = new LinkedHashMap<>();
    public final Map<String, LayerDescriptor<? extends LayerContext>> LJIILJJIL = new LinkedHashMap();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SchedueType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SchedueType[] $VALUES;
        public static final C1568305yI Companion;
        public static final SchedueType INORDER;
        public static final SchedueType TOGETHER;
        public final String key;

        public static EnumEntries<SchedueType> getEntries() {
            return $ENTRIES;
        }

        public final String getKey() {
            return this.key;
        }

        public static SchedueType[] values() {
            return (SchedueType[]) $VALUES.clone();
        }

        /* JADX WARN: Type inference failed for: r0v5, types: [X.05yI] */
        static {
            SchedueType schedueType = new SchedueType("TOGETHER", 0, "together");
            TOGETHER = schedueType;
            SchedueType schedueType2 = new SchedueType("INORDER", 1, "inorder");
            INORDER = schedueType2;
            SchedueType[] schedueTypeArr = {schedueType, schedueType2};
            $VALUES = schedueTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(schedueTypeArr);
            Companion = new Object() { // from class: X.05yI
            };
        }

        public static SchedueType valueOf(String str) {
            return (SchedueType) Enum.valueOf(SchedueType.class, str);
        }

        public SchedueType(String str, int i, String str2) {
            this.key = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ScenInfo {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ScenInfo[] $VALUES;
        public static final ScenInfo ANCHOR;
        public static final ScenInfo AUDIENCE_LANDSCAPE;
        public static final ScenInfo AUDIENCE_PORTRAIT;

        public static EnumEntries<ScenInfo> getEntries() {
            return $ENTRIES;
        }

        public static ScenInfo[] values() {
            return (ScenInfo[]) $VALUES.clone();
        }

        static {
            ScenInfo scenInfo = new ScenInfo("AUDIENCE_LANDSCAPE", 0);
            AUDIENCE_LANDSCAPE = scenInfo;
            ScenInfo scenInfo2 = new ScenInfo("AUDIENCE_PORTRAIT", 1);
            AUDIENCE_PORTRAIT = scenInfo2;
            ScenInfo scenInfo3 = new ScenInfo("ANCHOR", 2);
            ANCHOR = scenInfo3;
            ScenInfo[] scenInfoArr = {scenInfo, scenInfo2, scenInfo3};
            $VALUES = scenInfoArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scenInfoArr);
        }

        public static ScenInfo valueOf(String str) {
            return (ScenInfo) Enum.valueOf(ScenInfo.class, str);
        }

        public ScenInfo(String str, int i) {
        }
    }

    public final List<ElementType> LIZJ() {
        LayerDescriptor layerDescriptorLIZLLL;
        ElementType elementTypeLJIILLIIL;
        ArrayList arrayList = new ArrayList();
        Map<String, LayerDescriptor<? extends LayerContext>> map = this.LJIILJJIL;
        if (map != null) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                LayerContext layerContext = this.LJIIJJI;
                if (layerContext != null && (layerDescriptorLIZLLL = LIZLLL((LayerDescriptor) entry.getValue())) != null && (elementTypeLJIILLIIL = layerDescriptorLIZLLL.LJIILLIIL(layerContext)) != null) {
                    arrayList.add(elementTypeLJIILLIIL);
                }
            }
        }
        return arrayList;
    }

    public final void LJII() {
        ComponentBatchBaseLoadState componentBatchBaseLoadState = this.LJII;
        if (componentBatchBaseLoadState != null) {
            componentBatchBaseLoadState.LIZ();
        }
        Map<String, LayerDescriptor<? extends LayerContext>> map = this.LJIILJJIL;
        if (map != null) {
            ((LinkedHashMap) map).clear();
        }
        LinkedHashMap<Integer, C06LT> linkedHashMap = this.LJIILIIL;
        if (linkedHashMap != null) {
            linkedHashMap.clear();
        }
        LinkedHashMap<LayerType, LinkedHashMap<Integer, C06LT>> linkedHashMap2 = this.LJIIL;
        if (linkedHashMap2 != null) {
            linkedHashMap2.clear();
        }
        this.LJIIIIZZ = false;
        this.LIZIZ = null;
        ALogger.i(this.LIZ, "OnDestory");
    }

    public static LayerDescriptor LIZLLL(LayerDescriptor layerDescriptor) {
        if (!(layerDescriptor instanceof LayerDescriptor)) {
            return null;
        }
        return layerDescriptor;
    }

    public final LayerDescriptorList LIZ(LayerDescriptorList descriptorList) {
        LayerDescriptorList layerDescriptorListLIZ;
        Intrinsics.checkNotNullParameter(descriptorList, "descriptorList");
        C16040069r c16040069r = this.LIZLLL;
        if (c16040069r != null) {
            layerDescriptorListLIZ = c16040069r.LIZ(descriptorList);
        } else {
            layerDescriptorListLIZ = null;
        }
        this.LJIIIIZZ = true;
        if (layerDescriptorListLIZ != null) {
            return layerDescriptorListLIZ;
        }
        return descriptorList;
    }

    public final Map<LayerType, LayerDescriptorList> LJ(Map<LayerType, List<ElementType>> componentsElementTypeList) {
        String tag;
        Intrinsics.checkNotNullParameter(componentsElementTypeList, "componentsElementTypeList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<LayerType, List<ElementType>> entry : componentsElementTypeList.entrySet()) {
            LayerDescriptorList layerDescriptorList = new LayerDescriptorList();
            for (ElementType elementType : entry.getValue()) {
                Map<String, LayerDescriptor<? extends LayerContext>> map = this.LJIILJJIL;
                StringBuilder sb = StringBuilderCache.get();
                String str = null;
                if (elementType != null) {
                    tag = elementType.getTag();
                } else {
                    tag = null;
                }
                sb.append(tag);
                if (elementType != null) {
                    str = elementType.LIZ;
                }
                sb.append(str);
                Object obj = ((LinkedHashMap) map).get(StringBuilderCache.release(sb));
                if (obj != null) {
                    layerDescriptorList.add(obj);
                }
            }
            linkedHashMap.put(entry.getKey(), layerDescriptorList);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C06L8 LIZIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor<com.bytedance.android.live.core.tetris.layer.LayerContext> r10) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.tetris.componentx.schedule.ComponentSchedulingManager.LIZIZ(com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor):X.06L8");
    }

    public final void LJFF(Map<LayerType, LayerDescriptorList> layerDescriptorList) {
        SortedMap sortedMap;
        double d;
        String str;
        List<C06L8> arrayList;
        LayerDescriptorList layerDescriptorList2;
        Double dValueOf;
        String tag;
        String str2;
        C06L8 c06l8LIZIZ;
        ElementType elementTypeLJIILLIIL;
        ElementType elementTypeLJIILLIIL2;
        double d2;
        String str3;
        List<C06L8> arrayList2;
        LayerDescriptorList layerDescriptorList3;
        String tag2;
        String str4;
        C06L8 c06l8LIZIZ2;
        ElementType elementTypeLJIILLIIL3;
        ElementType elementTypeLJIILLIIL4;
        int i = C1568205yH.LIZ[this.LIZJ.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Intrinsics.checkNotNullParameter(layerDescriptorList, "layerDescriptorList");
                for (Map.Entry<LayerType, LayerDescriptorList> entry : layerDescriptorList.entrySet()) {
                    LayerType key = entry.getKey();
                    LayerDescriptorList value = entry.getValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LayerDescriptorList layerDescriptorListLIZ = LIZ(value);
                    if (layerDescriptorListLIZ != null) {
                        Iterator<LayerDescriptor<? extends LayerContext>> it = layerDescriptorListLIZ.iterator();
                        while (it.hasNext()) {
                            LayerDescriptor<? extends LayerContext> next = it.next();
                            LayerContext layerContext = this.LJIIJJI;
                            if (layerContext != null) {
                                LayerDescriptor layerDescriptorLIZLLL = LIZLLL(next);
                                if (layerDescriptorLIZLLL == null || (elementTypeLJIILLIIL4 = layerDescriptorLIZLLL.LJIILLIIL(layerContext)) == null || (tag2 = elementTypeLJIILLIIL4.getTag()) == null) {
                                    tag2 = "";
                                }
                                LayerDescriptor layerDescriptorLIZLLL2 = LIZLLL(next);
                                if (layerDescriptorLIZLLL2 == null || (elementTypeLJIILLIIL3 = layerDescriptorLIZLLL2.LJIILLIIL(layerContext)) == null || (str4 = elementTypeLJIILLIIL3.LIZ) == null) {
                                    str4 = "";
                                }
                                LayerDescriptor<LayerContext> layerDescriptorLIZLLL3 = LIZLLL(next);
                                if (layerDescriptorLIZLLL3 != null) {
                                    c06l8LIZIZ2 = LIZIZ(layerDescriptorLIZLLL3);
                                } else {
                                    c06l8LIZIZ2 = null;
                                }
                                if (ComponentManagerABHelper.LIZIZ()) {
                                    String str5 = this.LIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("createComponentSchedulingInfo ___ tag = ");
                                    sb.append(tag2);
                                    sb.append(" description = ");
                                    sb.append(str4);
                                    ALogger.i(str5, StringBuilderCache.release(sb));
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(tag2);
                                sb2.append(str4);
                                linkedHashMap.put(StringBuilderCache.release(sb2), c06l8LIZIZ2);
                                LayerDescriptor layerDescriptorLIZLLL4 = LIZLLL(next);
                                if (layerDescriptorLIZLLL4 != null) {
                                    Map<String, LayerDescriptor<? extends LayerContext>> map = this.LJIILJJIL;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    LayerContext layerContext2 = this.LJIIJJI;
                                    Intrinsics.checkNotNull(layerContext2);
                                    sb3.append(layerDescriptorLIZLLL4.LJIILLIIL(layerContext2).getTag());
                                    LayerContext layerContext3 = this.LJIIJJI;
                                    Intrinsics.checkNotNull(layerContext3);
                                    sb3.append(layerDescriptorLIZLLL4.LJIILLIIL(layerContext3).LIZ);
                                    map.put(StringBuilderCache.release(sb3), next);
                                }
                            }
                        }
                    }
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        C06L8 c06l8 = (C06L8) entry2.getValue();
                        if (c06l8 != null) {
                            d2 = c06l8.LIZIZ;
                        } else {
                            d2 = 0.0d;
                        }
                        C06L8 c06l82 = (C06L8) entry2.getValue();
                        if (c06l82 == null || (str3 = c06l82.LIZ) == null) {
                            str3 = "unknow";
                        }
                        int iLJI = LJI(d2, str3);
                        C06LT c06lt = (C06LT) linkedHashMap2.get(Integer.valueOf(iLJI));
                        C06LT c06lt2 = (C06LT) linkedHashMap2.get(Integer.valueOf(iLJI));
                        if (c06lt2 != null) {
                            arrayList2 = c06lt2.LIZ;
                        } else {
                            arrayList2 = null;
                        }
                        C06LT c06lt3 = (C06LT) linkedHashMap2.get(Integer.valueOf(iLJI));
                        if (c06lt3 != null) {
                            layerDescriptorList3 = c06lt3.LIZIZ;
                        } else {
                            layerDescriptorList3 = null;
                        }
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList<>();
                        }
                        if (layerDescriptorList3 == null) {
                            layerDescriptorList3 = new LayerDescriptorList();
                        }
                        if (c06lt == null) {
                            c06lt = new C06LT(arrayList2, layerDescriptorList3);
                        }
                        C06L8 c06l83 = (C06L8) entry2.getValue();
                        if (c06l83 != null) {
                            Object obj = ((LinkedHashMap) this.LJIILJJIL).get(c06l83.LIZ);
                            if (obj != null) {
                                if (!layerDescriptorList3.contains(obj)) {
                                    layerDescriptorList3.add(obj);
                                    arrayList2.add(c06l83);
                                } else {
                                    String str6 = this.LIZ;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("重复组件 loadingList ");
                                    sb4.append(obj);
                                    ALogger.i(str6, StringBuilderCache.release(sb4));
                                }
                            }
                        }
                        layerDescriptorList3.clear();
                        ArrayList arrayList3 = new ArrayList();
                        Iterator<T> it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            LayerDescriptor<? extends LayerContext> layerDescriptor = ((C06L8) it2.next()).LIZJ;
                            if (layerDescriptor != null) {
                                arrayList3.add(layerDescriptor);
                            }
                        }
                        Iterator it3 = arrayList3.iterator();
                        while (it3.hasNext()) {
                            layerDescriptorList3.add(it3.next());
                        }
                        c06lt.LIZ = arrayList2;
                        c06lt.LIZIZ = layerDescriptorList3;
                        this.LJIILIIL.put(Integer.valueOf(iLJI), c06lt);
                    }
                    this.LJIIL.put(key, new LinkedHashMap<>(MapsKt__MapsJVMKt.toSortedMap(linkedHashMap2)));
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        Intrinsics.checkNotNullParameter(layerDescriptorList, "layerDescriptorList");
        for (Map.Entry<LayerType, LayerDescriptorList> entry3 : layerDescriptorList.entrySet()) {
            entry3.getKey();
            LayerDescriptorList layerDescriptorListLIZ2 = LIZ(entry3.getValue());
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            if (layerDescriptorListLIZ2 != null) {
                Iterator<LayerDescriptor<? extends LayerContext>> it4 = layerDescriptorListLIZ2.iterator();
                while (it4.hasNext()) {
                    LayerDescriptor<? extends LayerContext> next2 = it4.next();
                    LayerContext layerContext4 = this.LJIIJJI;
                    if (layerContext4 != null) {
                        LayerDescriptor layerDescriptorLIZLLL5 = LIZLLL(next2);
                        if (layerDescriptorLIZLLL5 == null || (elementTypeLJIILLIIL2 = layerDescriptorLIZLLL5.LJIILLIIL(layerContext4)) == null || (tag = elementTypeLJIILLIIL2.getTag()) == null) {
                            tag = "";
                        }
                        LayerDescriptor layerDescriptorLIZLLL6 = LIZLLL(next2);
                        if (layerDescriptorLIZLLL6 == null || (elementTypeLJIILLIIL = layerDescriptorLIZLLL6.LJIILLIIL(layerContext4)) == null || (str2 = elementTypeLJIILLIIL.LIZ) == null) {
                            str2 = "";
                        }
                        LayerDescriptor<LayerContext> layerDescriptorLIZLLL7 = LIZLLL(next2);
                        if (layerDescriptorLIZLLL7 != null) {
                            c06l8LIZIZ = LIZIZ(layerDescriptorLIZLLL7);
                        } else {
                            c06l8LIZIZ = null;
                        }
                        if (ComponentManagerABHelper.LIZIZ()) {
                            String str7 = this.LIZ;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("createComponentSchedulingInfo ___ tag = ");
                            sb5.append(tag);
                            sb5.append(" description = ");
                            sb5.append(str2);
                            ALogger.i(str7, StringBuilderCache.release(sb5));
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append(tag);
                        sb6.append(str2);
                        linkedHashMap3.put(StringBuilderCache.release(sb6), c06l8LIZIZ);
                        LayerDescriptor layerDescriptorLIZLLL8 = LIZLLL(next2);
                        if (layerDescriptorLIZLLL8 != null) {
                            Map<String, LayerDescriptor<? extends LayerContext>> map2 = this.LJIILJJIL;
                            StringBuilder sb7 = StringBuilderCache.get();
                            LayerContext layerContext5 = this.LJIIJJI;
                            Intrinsics.checkNotNull(layerContext5);
                            sb7.append(layerDescriptorLIZLLL8.LJIILLIIL(layerContext5).getTag());
                            LayerContext layerContext6 = this.LJIIJJI;
                            Intrinsics.checkNotNull(layerContext6);
                            sb7.append(layerDescriptorLIZLLL8.LJIILLIIL(layerContext6).LIZ);
                            map2.put(StringBuilderCache.release(sb7), next2);
                        }
                    }
                }
            }
            for (Map.Entry entry4 : linkedHashMap3.entrySet()) {
                C06L8 c06l84 = (C06L8) entry4.getValue();
                if (c06l84 != null) {
                    d = c06l84.LIZIZ;
                } else {
                    d = 0.0d;
                }
                C06L8 c06l85 = (C06L8) entry4.getValue();
                if (c06l85 == null || (str = c06l85.LIZ) == null) {
                    str = "unknow";
                }
                int iLJI2 = LJI(d, str);
                C06LT c06lt4 = this.LJIILIIL.get(Integer.valueOf(iLJI2));
                C06LT c06lt5 = this.LJIILIIL.get(Integer.valueOf(iLJI2));
                if (c06lt5 != null) {
                    arrayList = c06lt5.LIZ;
                } else {
                    arrayList = null;
                }
                C06LT c06lt6 = this.LJIILIIL.get(Integer.valueOf(iLJI2));
                if (c06lt6 != null) {
                    layerDescriptorList2 = c06lt6.LIZIZ;
                } else {
                    layerDescriptorList2 = null;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                if (layerDescriptorList2 == null) {
                    layerDescriptorList2 = new LayerDescriptorList();
                }
                if (c06lt4 == null) {
                    c06lt4 = new C06LT(arrayList, layerDescriptorList2);
                }
                C06L8 c06l86 = (C06L8) entry4.getValue();
                if (c06l86 != null) {
                    Object obj2 = ((LinkedHashMap) this.LJIILJJIL).get(c06l86.LIZ);
                    if (obj2 != null) {
                        if (!layerDescriptorList2.contains(obj2)) {
                            Iterator<C06L8> it5 = arrayList.iterator();
                            int i2 = 0;
                            while (true) {
                                if (!it5.hasNext()) {
                                    break;
                                }
                                if (it5.next().LIZIZ > c06l86.LIZIZ) {
                                    if (i2 != -1) {
                                        C06L8 c06l87 = (C06L8) CollectionsKt___CollectionsKt.getOrNull(arrayList, i2);
                                        if (c06l87 != null) {
                                            dValueOf = Double.valueOf(c06l87.LIZIZ);
                                        } else {
                                            dValueOf = null;
                                        }
                                        if (Intrinsics.areEqual(dValueOf, c06l86.LIZIZ)) {
                                            arrayList.add(c06l86);
                                        } else {
                                            arrayList.add(i2, c06l86);
                                        }
                                    }
                                } else {
                                    i2++;
                                }
                            }
                            arrayList.add(c06l86);
                            if (ComponentManagerABHelper.LIZIZ()) {
                                String str8 = this.LIZ;
                                StringBuilder sb8 = StringBuilderCache.get();
                                sb8.append("loadingList  当前添加的组件为 ");
                                sb8.append(obj2);
                                ALogger.i(str8, StringBuilderCache.release(sb8));
                            }
                        } else {
                            String str9 = this.LIZ;
                            StringBuilder sb9 = StringBuilderCache.get();
                            sb9.append("重复组件 loadingList ");
                            sb9.append(obj2);
                            ALogger.i(str9, StringBuilderCache.release(sb9));
                        }
                    }
                }
                layerDescriptorList2.clear();
                ArrayList arrayList4 = new ArrayList();
                Iterator<T> it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    LayerDescriptor<? extends LayerContext> layerDescriptor2 = ((C06L8) it6.next()).LIZJ;
                    if (layerDescriptor2 != null) {
                        arrayList4.add(layerDescriptor2);
                    }
                }
                Iterator it7 = arrayList4.iterator();
                while (it7.hasNext()) {
                    layerDescriptorList2.add(it7.next());
                }
                c06lt4.LIZ = arrayList;
                c06lt4.LIZIZ = layerDescriptorList2;
                this.LJIILIIL.put(Integer.valueOf(iLJI2), c06lt4);
            }
        }
        LinkedHashMap<Integer, C06LT> linkedHashMap4 = this.LJIILIIL;
        if (ComponentManagerABHelper.LIZ() && ComponentManagerABHelper.LJ().LIZLLL()) {
            int i3 = this.LJIIIZ;
            if (i3 >= 0) {
                int i4 = 0;
                while (true) {
                    if (!linkedHashMap4.containsKey(Integer.valueOf(i4))) {
                        linkedHashMap4.put(Integer.valueOf(i4), new C06LT(null, null));
                    }
                    if (i4 == i3) {
                        break;
                    } else {
                        i4++;
                    }
                }
            } else {
                sortedMap = null;
                if (linkedHashMap4 != null) {
                    break;
                }
            }
            sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap4);
        } else if (linkedHashMap4 != null) {
            sortedMap = MapsKt__MapsJVMKt.toSortedMap(linkedHashMap4);
        } else {
            sortedMap = null;
        }
        this.LJIILIIL = new LinkedHashMap<>(sortedMap);
    }

    public final int LJI(double d, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        int i = 1;
        if (0.0d <= d && d <= 1.0d) {
            i = 0;
        } else if (1.0d > d || d > 2.0d) {
            if (2.0d <= d && d <= 3.0d) {
                i = 2;
            } else if (3.0d <= d && d <= 4.0d) {
                i = 3;
            } else if (4.0d <= d && d <= 5.0d) {
                i = 4;
            } else if (5.0d <= d && d <= 6.0d) {
                i = 5;
            } else {
                i = (int) d;
            }
        }
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name = ");
        sb.append(name);
        sb.append(" ____ priority = ");
        sb.append(d);
        sb.append(" ____ priorityLevel = ");
        sb.append(i);
        ALogger.i(str, StringBuilderCache.release(sb));
        return i;
    }
}
