package com.bytedance.android.ec.hybrid.list.entity.dto;

import X.C589820My1;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECSectionOperationType;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListItemDTO;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridListSectionDTO implements Serializable {
    public static final Companion Companion = new Companion();

    @SerializedName("ab_values")
    public final Map<String, Object> abValues;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("items")
    public ArrayList<ECHybridListItemDTO> items;

    @SerializedName("layout_column")
    public int layoutColumn;

    @SerializedName("operation_animated")
    public boolean operationAnimated;

    @SerializedName("operation_scroll_location")
    public int operationScrollLocation;

    @SerializedName("operation_scroll_location_delay")
    public int operationScrollLocationDelay;

    @SerializedName("operation_type")
    public ECSectionOperationType operationType;

    @SerializedName("section_id")
    public String sectionId;

    @SerializedName("section_style")
    public ECHybridListStyleDTO sectionStyle;

    @SerializedName("type")
    public int type;

    public final Map<String, Object> getAbValues() {
        return this.abValues;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final ArrayList<ECHybridListItemDTO> getItems() {
        return this.items;
    }

    public final int getLayoutColumn() {
        return this.layoutColumn;
    }

    public final boolean getOperationAnimated() {
        return this.operationAnimated;
    }

    public final int getOperationScrollLocation() {
        return this.operationScrollLocation;
    }

    public final int getOperationScrollLocationDelay() {
        return this.operationScrollLocationDelay;
    }

    public final ECSectionOperationType getOperationType() {
        return this.operationType;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final ECHybridListStyleDTO getSectionStyle() {
        return this.sectionStyle;
    }

    public final int getType() {
        return this.type;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setItems(ArrayList<ECHybridListItemDTO> arrayList) {
        this.items = arrayList;
    }

    public final void setLayoutColumn(int i) {
        this.layoutColumn = i;
    }

    public final void setOperationAnimated(boolean z) {
        this.operationAnimated = z;
    }

    public final void setOperationScrollLocation(int i) {
        this.operationScrollLocation = i;
    }

    public final void setOperationScrollLocationDelay(int i) {
        this.operationScrollLocationDelay = i;
    }

    public final void setOperationType(ECSectionOperationType eCSectionOperationType) {
        this.operationType = eCSectionOperationType;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }

    public final void setSectionStyle(ECHybridListStyleDTO eCHybridListStyleDTO) {
        this.sectionStyle = eCHybridListStyleDTO;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public static final class Companion {
        public static ECHybridListSectionVO LIZ(ECHybridListSectionDTO eCHybridListSectionDTO, boolean z, C589820My1 c589820My1) {
            ArrayList<ECHybridListItemVO> arrayList;
            C589820My1 c589820My12;
            int size;
            if (eCHybridListSectionDTO == null) {
                return new ECHybridListSectionVO();
            }
            final ECHybridListSectionVO eCHybridListSectionVO = new ECHybridListSectionVO();
            eCHybridListSectionVO.setSectionId(eCHybridListSectionDTO.getSectionId());
            ECSectionOperationType operationType = eCHybridListSectionDTO.getOperationType();
            if (operationType != null) {
                eCHybridListSectionVO.setOperationType(operationType);
            }
            eCHybridListSectionVO.setOperationAnimated(Boolean.valueOf(eCHybridListSectionDTO.getOperationAnimated()));
            eCHybridListSectionVO.setOperationScrollLocation(Integer.valueOf(eCHybridListSectionDTO.getOperationScrollLocation()));
            eCHybridListSectionVO.setOperationScrollLocationDelay(Integer.valueOf(eCHybridListSectionDTO.getOperationScrollLocationDelay()));
            eCHybridListSectionVO.setLayoutColumn(eCHybridListSectionDTO.getLayoutColumn());
            eCHybridListSectionVO.setType(eCHybridListSectionDTO.getType());
            eCHybridListSectionVO.setSectionStyle(ECHybridListStyleDTO.Companion.transform2VO(eCHybridListSectionDTO.getSectionStyle()));
            ArrayList<ECHybridListItemDTO> items = eCHybridListSectionDTO.getItems();
            if (items != null) {
                arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(items, 10));
                Iterator<ECHybridListItemDTO> it = items.iterator();
                int i = 0;
                while (it.hasNext()) {
                    ECHybridListItemDTO next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ECHybridListItemDTO eCHybridListItemDTO = next;
                    ECHybridListItemDTO.Companion companion = ECHybridListItemDTO.Companion;
                    String sectionId = eCHybridListSectionVO.getSectionId();
                    if (c589820My1 != null) {
                        ArrayList<ECHybridListItemDTO> items2 = eCHybridListSectionDTO.getItems();
                        if (items2 != null) {
                            size = items2.size();
                        } else {
                            size = -1;
                        }
                        Map<String, Object> abValues = eCHybridListSectionDTO.getAbValues();
                        int i3 = c589820My1.a;
                        String sessionId = c589820My1.d;
                        Map<String, ? extends Object> map = c589820My1.f;
                        String str = c589820My1.g;
                        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                        c589820My12 = new C589820My1(i3, i, size, sessionId, abValues, map, str);
                    } else {
                        c589820My12 = null;
                    }
                    companion.getClass();
                    arrayList.add(ECHybridListItemDTO.Companion.LIZIZ(eCHybridListItemDTO, sectionId, z, c589820My12));
                    i = i2;
                }
            } else {
                arrayList = null;
            }
            eCHybridListSectionVO.setItems(arrayList);
            eCHybridListSectionVO.setExtra(eCHybridListSectionDTO.getExtra());
            ECHybrid.INSTANCE.getClass();
            ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mw5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ArrayList<ECHybridListItemVO> items3 = eCHybridListSectionVO.getItems();
                    if (items3 != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(items3, 10));
                        Iterator<ECHybridListItemVO> it2 = items3.iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().LIZIZ());
                        }
                    }
                }
            });
            return eCHybridListSectionVO;
        }
    }
}
