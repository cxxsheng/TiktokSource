package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C5643021u;
import X.C589820My1;
import com.bytedance.android.ec.hybrid.list.ECHybridListItemType;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListSectionDTO;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECHybridListDTO implements Serializable {
    public static final Companion Companion = new Companion();
    public static final Lazy<Boolean> reorderOptimizeEnable$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(86));

    @SerializedName("common_log_data")
    public Map<String, ? extends Object> commonLogData;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("has_more")
    public boolean hasMore = true;

    @SerializedName("item_configs")
    public Map<String, ECListItemConfigDTO> itemConfigs;

    @SerializedName("refresh_keep_select")
    public final boolean keepSelectedTabOnRefresh;

    @SerializedName("list_style")
    public ECHybridListStyleDTO listStyle;

    @SerializedName("next_page_count")
    public final Integer nextPageCount;

    @SerializedName("pre_request_count")
    public final Integer preRequestCount;

    @SerializedName("sections")
    public List<ECHybridListSectionDTO> sections;

    public final Map<String, Object> getCommonLogData() {
        return this.commonLogData;
    }

    public final int getCursor() {
        return this.cursor;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final Map<String, ECListItemConfigDTO> getItemConfigs() {
        return this.itemConfigs;
    }

    public final boolean getKeepSelectedTabOnRefresh() {
        return this.keepSelectedTabOnRefresh;
    }

    public final ECHybridListStyleDTO getListStyle() {
        return this.listStyle;
    }

    public final Integer getNextPageCount() {
        return this.nextPageCount;
    }

    public final Integer getPreRequestCount() {
        return this.preRequestCount;
    }

    public final List<ECHybridListSectionDTO> getSections() {
        return this.sections;
    }

    public final Map<String, String> mapItemTypeToSchema() {
        String strTackOutSchema;
        Map<String, ECListItemConfigDTO> map = this.itemConfigs;
        if (map != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : map.keySet()) {
                ECListItemConfigDTO eCListItemConfigDTO = map.get(obj);
                if (eCListItemConfigDTO != null && (strTackOutSchema = eCListItemConfigDTO.tackOutSchema()) != null) {
                    linkedHashMap.put(obj, strTackOutSchema);
                }
            }
            return linkedHashMap;
        }
        return null;
    }

    public final void setCommonLogData(Map<String, ? extends Object> map) {
        this.commonLogData = map;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setItemConfigs(Map<String, ECListItemConfigDTO> map) {
        this.itemConfigs = map;
    }

    public final void setListStyle(ECHybridListStyleDTO eCHybridListStyleDTO) {
        this.listStyle = eCHybridListStyleDTO;
    }

    public final void setSections(List<ECHybridListSectionDTO> list) {
        this.sections = list;
    }

    public static final class Companion {
        public static boolean LIZIZ(Integer num) {
            if (num == null || (num.intValue() != 1001 && num.intValue() != 1002)) {
                int type = ECHybridListItemType.NATIVE_FLEXIBLE_PRODUCT_CARD.getType();
                if (num != null && num.intValue() == type) {
                    return true;
                }
                return false;
            }
            return true;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static void LIZ(final ECHybridListVO origin, final ECHybridListVO eCHybridListVO) {
            ArrayList<ECHybridListSectionVO> sections;
            Intrinsics.checkNotNullParameter(origin, "origin");
            if (ECHybridListDTO.reorderOptimizeEnable$delegate.getValue().booleanValue()) {
                C5643021u.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO$Companion$handleNativeCardWithLastCacheDataOptimize$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        ArrayList<ECHybridListSectionVO> sections2;
                        ECHybridListVO eCHybridListVO2 = eCHybridListVO;
                        if (eCHybridListVO2 != null) {
                            ArrayList<ECHybridListSectionVO> sections3 = eCHybridListVO2.getSections();
                            int i = -1;
                            if (sections3 != null) {
                                Iterator<ECHybridListSectionVO> it = sections3.iterator();
                                int i2 = 0;
                                while (true) {
                                    if (it.hasNext()) {
                                        if (Intrinsics.areEqual(it.next().getSectionId(), "favorite_section")) {
                                            break;
                                        }
                                        i2++;
                                    } else {
                                        i2 = -1;
                                        break;
                                    }
                                }
                                Integer numValueOf = Integer.valueOf(i2);
                                if (numValueOf != null && numValueOf.intValue() >= 0) {
                                    ArrayList<ECHybridListSectionVO> sections4 = eCHybridListVO.getSections();
                                    Intrinsics.checkNotNull(sections4);
                                    ECHybridListSectionVO eCHybridListSectionVO = sections4.get(numValueOf.intValue());
                                    Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO, "get(...)");
                                    ECHybridListSectionVO eCHybridListSectionVO2 = eCHybridListSectionVO;
                                    ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO2.getItems();
                                    if (items != null && !items.isEmpty()) {
                                        ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO2.getItems();
                                        Intrinsics.checkNotNull(items2);
                                        ArrayList arrayList = new ArrayList();
                                        Iterator<ECHybridListItemVO> it2 = items2.iterator();
                                        while (it2.hasNext()) {
                                            ECHybridListItemVO next = it2.next();
                                            ECHybridListDTO.Companion companion = ECHybridListDTO.Companion;
                                            Integer itemType = next.getItemType();
                                            companion.getClass();
                                            if (ECHybridListDTO.Companion.LIZIZ(itemType)) {
                                                arrayList.add(next);
                                            }
                                        }
                                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                                        if (!mutableList.isEmpty() && (sections2 = origin.getSections()) != null) {
                                            Iterator<ECHybridListSectionVO> it3 = sections2.iterator();
                                            int i3 = 0;
                                            while (true) {
                                                if (!it3.hasNext()) {
                                                    break;
                                                }
                                                if (Intrinsics.areEqual(it3.next().getSectionId(), "favorite_section")) {
                                                    i = i3;
                                                    break;
                                                }
                                                i3++;
                                            }
                                            Integer numValueOf2 = Integer.valueOf(i);
                                            if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
                                                ArrayList<ECHybridListSectionVO> sections5 = origin.getSections();
                                                Intrinsics.checkNotNull(sections5);
                                                ECHybridListSectionVO eCHybridListSectionVO3 = sections5.get(numValueOf2.intValue());
                                                Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO3, "get(...)");
                                                ECHybridListSectionVO eCHybridListSectionVO4 = eCHybridListSectionVO3;
                                                ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO4.getItems();
                                                if (items3 != null && !items3.isEmpty()) {
                                                    ArrayList<ECHybridListItemVO> items4 = eCHybridListSectionVO4.getItems();
                                                    Intrinsics.checkNotNull(items4);
                                                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(4, items4.size());
                                                    if (iCoerceAtMost > 0) {
                                                        ArrayList<ECHybridListItemVO> items5 = eCHybridListSectionVO4.getItems();
                                                        Intrinsics.checkNotNull(items5);
                                                        List<ECHybridListItemVO> listSubList = items5.subList(0, iCoerceAtMost - 1);
                                                        Intrinsics.checkNotNullExpressionValue(listSubList, "subList(...)");
                                                        int i4 = 0;
                                                        do {
                                                            ECHybridListDTO.Companion companion2 = ECHybridListDTO.Companion;
                                                            ArrayList<ECHybridListItemVO> items6 = eCHybridListSectionVO4.getItems();
                                                            Intrinsics.checkNotNull(items6);
                                                            Integer itemType2 = items6.get(i4).getItemType();
                                                            companion2.getClass();
                                                            if (!ECHybridListDTO.Companion.LIZIZ(itemType2)) {
                                                                if (mutableList.size() <= 0) {
                                                                    break;
                                                                }
                                                                while (mutableList.size() > 0) {
                                                                    ECHybridListDTO.Companion companion3 = ECHybridListDTO.Companion;
                                                                    ArrayList<ECHybridListItemVO> items7 = eCHybridListSectionVO4.getItems();
                                                                    Intrinsics.checkNotNull(items7);
                                                                    Integer itemType3 = items7.get(i4).getItemType();
                                                                    companion3.getClass();
                                                                    if (ECHybridListDTO.Companion.LIZIZ(itemType3)) {
                                                                        break;
                                                                    }
                                                                    ECHybridListItemVO eCHybridListItemVO = (ECHybridListItemVO) mutableList.remove(mutableList.size() - 1);
                                                                    Iterator<T> it4 = listSubList.iterator();
                                                                    while (true) {
                                                                        if (!it4.hasNext()) {
                                                                            break;
                                                                        }
                                                                        Object next2 = it4.next();
                                                                        ECHybridListItemVO eCHybridListItemVO2 = (ECHybridListItemVO) next2;
                                                                        if (eCHybridListItemVO2.getItemId() != null && Intrinsics.areEqual(eCHybridListItemVO2.getItemId(), eCHybridListItemVO.getItemId())) {
                                                                            if (next2 != null) {
                                                                            }
                                                                        }
                                                                    }
                                                                    ArrayList<ECHybridListItemVO> items8 = eCHybridListSectionVO4.getItems();
                                                                    Intrinsics.checkNotNull(items8);
                                                                    items8.set(i4, eCHybridListItemVO);
                                                                }
                                                                i4++;
                                                            } else {
                                                                i4++;
                                                            }
                                                        } while (i4 < iCoerceAtMost);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            if (eCHybridListVO == null) {
                return;
            }
            ArrayList<ECHybridListSectionVO> sections2 = eCHybridListVO.getSections();
            int i = -1;
            if (sections2 != null) {
                Iterator<ECHybridListSectionVO> it = sections2.iterator();
                int i2 = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getSectionId(), "favorite_section")) {
                            break;
                        } else {
                            i2++;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i2);
                if (numValueOf != null && numValueOf.intValue() >= 0) {
                    ArrayList<ECHybridListSectionVO> sections3 = eCHybridListVO.getSections();
                    Intrinsics.checkNotNull(sections3);
                    ECHybridListSectionVO eCHybridListSectionVO = sections3.get(numValueOf.intValue());
                    Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO, "get(...)");
                    ECHybridListSectionVO eCHybridListSectionVO2 = eCHybridListSectionVO;
                    ArrayList<ECHybridListItemVO> items = eCHybridListSectionVO2.getItems();
                    if (items != null && !items.isEmpty()) {
                        ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO2.getItems();
                        Intrinsics.checkNotNull(items2);
                        ArrayList arrayList = new ArrayList();
                        Iterator<ECHybridListItemVO> it2 = items2.iterator();
                        while (it2.hasNext()) {
                            ECHybridListItemVO next = it2.next();
                            Companion companion = ECHybridListDTO.Companion;
                            Integer itemType = next.getItemType();
                            companion.getClass();
                            if (LIZIZ(itemType)) {
                                arrayList.add(next);
                            }
                        }
                        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                        if (mutableList != null && !mutableList.isEmpty() && (sections = origin.getSections()) != null) {
                            Iterator<ECHybridListSectionVO> it3 = sections.iterator();
                            int i3 = 0;
                            while (true) {
                                if (!it3.hasNext()) {
                                    break;
                                }
                                if (Intrinsics.areEqual(it3.next().getSectionId(), "favorite_section")) {
                                    i = i3;
                                    break;
                                }
                                i3++;
                            }
                            Integer numValueOf2 = Integer.valueOf(i);
                            if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
                                ArrayList<ECHybridListSectionVO> sections4 = origin.getSections();
                                Intrinsics.checkNotNull(sections4);
                                ECHybridListSectionVO eCHybridListSectionVO3 = sections4.get(numValueOf2.intValue());
                                Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO3, "get(...)");
                                ECHybridListSectionVO eCHybridListSectionVO4 = eCHybridListSectionVO3;
                                ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO4.getItems();
                                if (items3 != null && !items3.isEmpty()) {
                                    ArrayList<ECHybridListItemVO> items4 = eCHybridListSectionVO4.getItems();
                                    Intrinsics.checkNotNull(items4);
                                    int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(4, items4.size());
                                    for (int i4 = 0; i4 < iCoerceAtMost; i4++) {
                                        ArrayList<ECHybridListItemVO> items5 = eCHybridListSectionVO4.getItems();
                                        Intrinsics.checkNotNull(items5);
                                        if (!LIZIZ(items5.get(i4).getItemType())) {
                                            if (mutableList.size() > 0) {
                                                Object obj = mutableList.get(mutableList.size() - 1);
                                                ArrayList<ECHybridListItemVO> items6 = eCHybridListSectionVO4.getItems();
                                                Intrinsics.checkNotNull(items6);
                                                items6.set(i4, obj);
                                                mutableList.remove(mutableList.size() - 1);
                                            } else {
                                                return;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v3 */
        /* JADX WARN: Type inference failed for: r5v4 */
        /* JADX WARN: Type inference failed for: r8v0, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r8v1, types: [java.util.Map] */
        /* JADX WARN: Type inference failed for: r8v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
        public static ECHybridListVO LIZLLL(ECHybridListDTO dto, boolean z, C589820My1 c589820My1) {
            ?? EmptyMap;
            String str;
            String lynxConfig;
            String lynxSchema;
            double predictHeight;
            boolean formModifiable;
            HashMap<String, String> extra;
            Intrinsics.checkNotNullParameter(dto, "dto");
            ECHybridListVO eCHybridListVO = new ECHybridListVO();
            eCHybridListVO.setListStyle(ECHybridListStyleDTO.Companion.transform2VO(dto.getListStyle()));
            Map<String, ECListItemConfigDTO> itemConfigs = dto.getItemConfigs();
            ArrayList<ECHybridListSectionVO> arrayList = null;
            ?? r5 = 0;
            if (itemConfigs != null) {
                EmptyMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(itemConfigs.size()));
                Iterator it = itemConfigs.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    Object key = entry.getKey();
                    ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig = new ECHybridListVO.ECHybridListItemConfig(null, null, 3, null);
                    Gson gson = new Gson();
                    ECListItemConfigDTO eCListItemConfigDTO = (ECListItemConfigDTO) entry.getValue();
                    if (eCListItemConfigDTO != null) {
                        lynxConfig = eCListItemConfigDTO.getLynxConfig();
                    } else {
                        lynxConfig = null;
                    }
                    ECLynxConfigDTO eCLynxConfigDTO = (ECLynxConfigDTO) GsonProtectorUtils.fromJson(gson, lynxConfig, ECLynxConfigDTO.class);
                    ECLynxConfigDTO.Companion.getClass();
                    ECHybridListLynxItemConfigVO eCHybridListLynxItemConfigVO = new ECHybridListLynxItemConfigVO();
                    if (eCLynxConfigDTO != null) {
                        lynxSchema = eCLynxConfigDTO.getLynxSchema();
                    } else {
                        lynxSchema = null;
                    }
                    eCHybridListLynxItemConfigVO.setLynxSchema(lynxSchema);
                    double fixedHeight = 0.0d;
                    if (eCLynxConfigDTO != null) {
                        predictHeight = eCLynxConfigDTO.getPredictHeight();
                    } else {
                        predictHeight = 0.0d;
                    }
                    eCHybridListLynxItemConfigVO.setPredictHeight(predictHeight);
                    if (eCLynxConfigDTO != null) {
                        fixedHeight = eCLynxConfigDTO.getFixedHeight();
                    }
                    eCHybridListLynxItemConfigVO.setFixedHeight(fixedHeight);
                    if (eCLynxConfigDTO != null) {
                        formModifiable = eCLynxConfigDTO.getFormModifiable();
                    } else {
                        formModifiable = false;
                    }
                    eCHybridListLynxItemConfigVO.c = formModifiable;
                    if (eCLynxConfigDTO != null) {
                        extra = eCLynxConfigDTO.getExtra();
                    } else {
                        extra = null;
                    }
                    eCHybridListLynxItemConfigVO.d = extra;
                    eCHybridListItemConfig.setLynxConfig(eCHybridListLynxItemConfigVO);
                    EmptyMap.put(key, eCHybridListItemConfig);
                }
            } else {
                EmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCHybridListVO.setItemConfigs(new HashMap<>((Map) EmptyMap));
            if (c589820My1 == null) {
                c589820My1 = new C589820My1(-1, r5 == true ? 1 : 0, 126);
            }
            Map<String, String> extra2 = dto.getExtra();
            if (extra2 == null || (str = extra2.get("session_id")) == null) {
                str = "";
            }
            c589820My1.d = str;
            c589820My1.f = dto.getCommonLogData();
            List<ECHybridListSectionDTO> sections = dto.getSections();
            if (sections != null) {
                arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(sections, 10));
                for (ECHybridListSectionDTO eCHybridListSectionDTO : sections) {
                    ECHybridListSectionDTO.Companion.getClass();
                    arrayList.add(ECHybridListSectionDTO.Companion.LIZ(eCHybridListSectionDTO, z, c589820My1));
                }
            }
            eCHybridListVO.setSections(arrayList);
            eCHybridListVO.setExtra(dto.getExtra());
            return eCHybridListVO;
        }

        public static void LIZJ(ECHybridListVO origin, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, Function1 deepOpt) {
            ArrayList<ECHybridListSectionVO> sections;
            ArrayList<ECHybridListItemVO> items;
            ArrayList<ECHybridListSectionVO> sections2;
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(deepOpt, "deepOpt");
            if (!z) {
                return;
            }
            int i = -1;
            int i2 = 0;
            if (z2) {
                try {
                    ArrayList<ECHybridListSectionVO> sections3 = origin.getSections();
                    if (sections3 != null) {
                        Iterator<ECHybridListSectionVO> it = sections3.iterator();
                        int i3 = 0;
                        while (true) {
                            if (it.hasNext()) {
                                if (Intrinsics.areEqual(it.next().getSectionId(), "category_tab_section")) {
                                    break;
                                } else {
                                    i3++;
                                }
                            } else {
                                i3 = -1;
                                break;
                            }
                        }
                        Integer numValueOf = Integer.valueOf(i3);
                        if (numValueOf != null && numValueOf.intValue() >= 0) {
                            ArrayList<ECHybridListSectionVO> sections4 = origin.getSections();
                            Intrinsics.checkNotNull(sections4);
                            sections4.remove(numValueOf.intValue());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.ent1.dt.ech30", "optdow2str18ou", "java/lang/Exception", ProfileManager.VERSION);
                    ECHybridMonitorUtil.INSTANCE.getClass();
                    ECHybridMonitorUtil.LIZ("optDowngradeStraightOut", "prase data", null);
                    return;
                }
            }
            if (z3 && (sections2 = origin.getSections()) != null) {
                Iterator<ECHybridListSectionVO> it2 = sections2.iterator();
                int i4 = 0;
                while (true) {
                    if (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().getSectionId(), "favorite_section")) {
                            break;
                        } else {
                            i4++;
                        }
                    } else {
                        i4 = -1;
                        break;
                    }
                }
                Integer numValueOf2 = Integer.valueOf(i4);
                if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
                    ArrayList<ECHybridListSectionVO> sections5 = origin.getSections();
                    Intrinsics.checkNotNull(sections5);
                    ECHybridListSectionVO eCHybridListSectionVO = sections5.get(numValueOf2.intValue());
                    Intrinsics.checkNotNullExpressionValue(eCHybridListSectionVO, "get(...)");
                    ECHybridListSectionVO eCHybridListSectionVO2 = eCHybridListSectionVO;
                    ArrayList<ECHybridListItemVO> items2 = eCHybridListSectionVO2.getItems();
                    if (items2 != null && !items2.isEmpty()) {
                        ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO2.getItems();
                        Intrinsics.checkNotNull(items3);
                        int size = items3.size();
                        int i5 = size - 1;
                        int i6 = 0;
                        while (i6 < i5) {
                            ArrayList<ECHybridListItemVO> items4 = eCHybridListSectionVO2.getItems();
                            Intrinsics.checkNotNull(items4);
                            if (LIZIZ(items4.get(i6).getItemType())) {
                                i6++;
                            } else {
                                while (true) {
                                    ArrayList<ECHybridListItemVO> items5 = eCHybridListSectionVO2.getItems();
                                    Intrinsics.checkNotNull(items5);
                                    if (LIZIZ(items5.get(i5).getItemType()) || i6 >= i5) {
                                        break;
                                    } else {
                                        i5--;
                                    }
                                }
                                ArrayList<ECHybridListItemVO> items6 = eCHybridListSectionVO2.getItems();
                                Intrinsics.checkNotNull(items6);
                                if (!LIZIZ(items6.get(i5).getItemType())) {
                                    break;
                                }
                                ArrayList<ECHybridListItemVO> items7 = eCHybridListSectionVO2.getItems();
                                Intrinsics.checkNotNull(items7);
                                ECHybridListItemVO eCHybridListItemVO = items7.get(i5);
                                Intrinsics.checkNotNullExpressionValue(eCHybridListItemVO, "get(...)");
                                ArrayList<ECHybridListItemVO> items8 = eCHybridListSectionVO2.getItems();
                                Intrinsics.checkNotNull(items8);
                                ArrayList<ECHybridListItemVO> items9 = eCHybridListSectionVO2.getItems();
                                Intrinsics.checkNotNull(items9);
                                items8.set(i5, items9.get(i6));
                                ArrayList<ECHybridListItemVO> items10 = eCHybridListSectionVO2.getItems();
                                Intrinsics.checkNotNull(items10);
                                items10.set(i6, eCHybridListItemVO);
                                i6++;
                                i5--;
                            }
                        }
                        int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(4, size);
                        boolean z6 = true;
                        for (int i7 = 0; i7 < iCoerceAtMost; i7++) {
                            ArrayList<ECHybridListItemVO> items11 = eCHybridListSectionVO2.getItems();
                            Intrinsics.checkNotNull(items11);
                            if (!LIZIZ(items11.get(i7).getItemType())) {
                                z6 = false;
                            }
                        }
                        if (!z6 && z4) {
                            deepOpt.invoke(origin);
                        }
                    } else {
                        return;
                    }
                }
            }
            if (z5 && (sections = origin.getSections()) != null) {
                Iterator<ECHybridListSectionVO> it3 = sections.iterator();
                int i8 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    if (!Intrinsics.areEqual(it3.next().getSectionId(), "multi_in_one_section")) {
                        i8++;
                    } else {
                        i = i8;
                        break;
                    }
                }
                Integer numValueOf3 = Integer.valueOf(i);
                if (numValueOf3 != null && numValueOf3.intValue() >= 0) {
                    ArrayList<ECHybridListSectionVO> sections6 = origin.getSections();
                    Intrinsics.checkNotNull(sections6);
                    Iterator<ECHybridListSectionVO> it4 = sections6.iterator();
                    while (it4.hasNext()) {
                        ECHybridListSectionVO next = it4.next();
                        int i9 = i2 + 1;
                        if (i2 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        ECHybridListSectionVO eCHybridListSectionVO3 = next;
                        if (i2 > numValueOf3.intValue() && (items = eCHybridListSectionVO3.getItems()) != null) {
                            Iterator<ECHybridListItemVO> it5 = items.iterator();
                            while (it5.hasNext()) {
                                it5.next().w = true;
                            }
                        }
                        i2 = i9;
                    }
                }
            }
        }
    }
}
