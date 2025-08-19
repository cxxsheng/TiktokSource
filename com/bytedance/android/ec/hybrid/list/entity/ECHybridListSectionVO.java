package com.bytedance.android.ec.hybrid.list.entity;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridListSectionVO implements Cloneable {
    public Map<String, String> extra;
    public ArrayList<ECHybridListItemVO> items;
    public String sectionId;
    public ECHybridListStyleVO sectionStyle;
    public int type;
    public ECSectionOperationType operationType = ECSectionOperationType.NONE;
    public Boolean operationAnimated = Boolean.FALSE;
    public Integer operationScrollLocation = 0;
    public Integer operationScrollLocationDelay = 0;
    public int layoutColumn = 1;

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final ArrayList<ECHybridListItemVO> getItems() {
        return this.items;
    }

    public final int getLayoutColumn() {
        return this.layoutColumn;
    }

    public final Boolean getOperationAnimated() {
        return this.operationAnimated;
    }

    public final Integer getOperationScrollLocation() {
        return this.operationScrollLocation;
    }

    public final Integer getOperationScrollLocationDelay() {
        return this.operationScrollLocationDelay;
    }

    public final ECSectionOperationType getOperationType() {
        return this.operationType;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final ECHybridListStyleVO getSectionStyle() {
        return this.sectionStyle;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean isSlot() {
        ArrayList<ECHybridListItemVO> arrayList = this.items;
        if (arrayList == null || arrayList.size() == 0) {
            return true;
        }
        return false;
    }

    public final List<ECHybridListItemVO> getRealItems() {
        ArrayList<ECHybridListItemVO> arrayList = this.items;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<ECHybridListItemVO> it = arrayList.iterator();
            while (it.hasNext()) {
                ECHybridListItemVO next = it.next();
                if (!next.LJIILIIL()) {
                    arrayList2.add(next);
                }
            }
            return arrayList2;
        }
        return null;
    }

    public int hashCode() {
        int iHashCode;
        String str = this.sectionId;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = ((((iHashCode * 31) + this.layoutColumn) * 31) + this.type) * 31;
        ECHybridListStyleVO eCHybridListStyleVO = this.sectionStyle;
        if (eCHybridListStyleVO != null) {
            iHashCode2 = eCHybridListStyleVO.hashCode();
        }
        return i + iHashCode2;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public ECHybridListSectionVO m261clone() {
        ECHybridListStyleVO eCHybridListStyleVOClone;
        ECHybridListSectionVO eCHybridListSectionVO = new ECHybridListSectionVO();
        eCHybridListSectionVO.sectionId = this.sectionId;
        eCHybridListSectionVO.operationType = this.operationType;
        eCHybridListSectionVO.operationAnimated = this.operationAnimated;
        eCHybridListSectionVO.operationScrollLocation = this.operationScrollLocation;
        eCHybridListSectionVO.operationScrollLocationDelay = this.operationScrollLocationDelay;
        eCHybridListSectionVO.layoutColumn = this.layoutColumn;
        eCHybridListSectionVO.type = this.type;
        ECHybridListStyleVO eCHybridListStyleVO = this.sectionStyle;
        if (eCHybridListStyleVO != null) {
            eCHybridListStyleVOClone = eCHybridListStyleVO.clone();
        } else {
            eCHybridListStyleVOClone = null;
        }
        eCHybridListSectionVO.sectionStyle = eCHybridListStyleVOClone;
        ArrayList<ECHybridListItemVO> arrayList = new ArrayList<>();
        ArrayList<ECHybridListItemVO> arrayList2 = this.items;
        if (arrayList2 != null) {
            Iterator<ECHybridListItemVO> it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().clone());
            }
        }
        eCHybridListSectionVO.items = arrayList;
        HashMap map = new HashMap();
        Map<String, String> map2 = this.extra;
        if (map2 != null) {
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        eCHybridListSectionVO.extra = map;
        return eCHybridListSectionVO;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setItems(ArrayList<ECHybridListItemVO> arrayList) {
        this.items = arrayList;
    }

    public final void setLayoutColumn(int i) {
        this.layoutColumn = i;
    }

    public final void setOperationAnimated(Boolean bool) {
        this.operationAnimated = bool;
    }

    public final void setOperationScrollLocation(Integer num) {
        this.operationScrollLocation = num;
    }

    public final void setOperationScrollLocationDelay(Integer num) {
        this.operationScrollLocationDelay = num;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }

    public final void setSectionStyle(ECHybridListStyleVO eCHybridListStyleVO) {
        this.sectionStyle = eCHybridListStyleVO;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setOperationType(ECSectionOperationType eCSectionOperationType) {
        Intrinsics.checkNotNullParameter(eCSectionOperationType, "<set-?>");
        this.operationType = eCSectionOperationType;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(ECHybridListSectionVO.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO");
        if (Intrinsics.areEqual(this.sectionId, ((ECHybridListSectionVO) obj).sectionId)) {
            return true;
        }
        return false;
    }
}
