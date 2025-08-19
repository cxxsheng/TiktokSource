package com.bytedance.android.ec.store.repository.vo;

import X.C0O23;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes7.dex */
public final class ECTagContainerDTO implements Serializable {

    @SerializedName("click_action")
    public ClickAction clickAction;

    @SerializedName("click_event_name")
    public String clickEventName;

    @SerializedName("click_event_params")
    public Map<String, String> clickParams;

    @SerializedName("extra_info")
    public Map<String, String> extraInfo;

    @SerializedName("priority")
    public int priority;

    @SerializedName("show_event_name")
    public String showEventName;

    @SerializedName("show_event_params")
    public Map<String, String> showParams;

    @SerializedName("sub_tag_list")
    public List<C0O23> subTagList;

    @SerializedName("container_ui")
    public TagContainerUI tagContainerUI;

    @SerializedName("tag_type")
    public String tagType;

    @SerializedName("type")
    public int type;

    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    public final String getClickEventName() {
        return this.clickEventName;
    }

    public final Map<String, String> getClickParams() {
        return this.clickParams;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final int getPriority() {
        return this.priority;
    }

    public final String getShowEventName() {
        return this.showEventName;
    }

    public final Map<String, String> getShowParams() {
        return this.showParams;
    }

    public final List<C0O23> getSubTagList() {
        return this.subTagList;
    }

    public final TagContainerUI getTagContainerUI() {
        return this.tagContainerUI;
    }

    public final String getTagType() {
        return this.tagType;
    }

    public final int getType() {
        return this.type;
    }

    public ECTagContainerDTO() {
        this.type = -1;
        this.subTagList = CollectionsKt__CollectionsKt.emptyList();
        this.tagContainerUI = new TagContainerUI();
        this.showParams = new LinkedHashMap();
        this.clickParams = new LinkedHashMap();
        this.extraInfo = MapsKt__MapsKt.emptyMap();
    }

    public final void setClickAction(ClickAction clickAction) {
        this.clickAction = clickAction;
    }

    public final void setClickEventName(String str) {
        this.clickEventName = str;
    }

    public final void setClickParams(Map<String, String> map) {
        this.clickParams = map;
    }

    public final void setPriority(int i) {
        this.priority = i;
    }

    public final void setShowEventName(String str) {
        this.showEventName = str;
    }

    public final void setShowParams(Map<String, String> map) {
        this.showParams = map;
    }

    public final void setSubTagList(List<C0O23> list) {
        this.subTagList = list;
    }

    public final void setTagContainerUI(TagContainerUI tagContainerUI) {
        this.tagContainerUI = tagContainerUI;
    }

    public final void setTagType(String str) {
        this.tagType = str;
    }

    public final void setType(int i) {
        this.type = i;
    }

    public final void setExtraInfo(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraInfo = map;
    }

    public ECTagContainerDTO(Map<String, ? extends Object> map) {
        String string;
        ArrayList arrayList;
        Map map2;
        int iIntValue;
        Map map3;
        String string2;
        String string3;
        Map<String, String> map4;
        Map<String, String> map5;
        Map<String, String> map6;
        Number number;
        List list;
        Number number2;
        int iIntValue2 = -1;
        this.type = -1;
        this.subTagList = CollectionsKt__CollectionsKt.emptyList();
        this.tagContainerUI = new TagContainerUI();
        this.showParams = new LinkedHashMap();
        this.clickParams = new LinkedHashMap();
        this.extraInfo = MapsKt__MapsKt.emptyMap();
        if (map == null) {
            return;
        }
        Object obj = map.get("type");
        if ((obj instanceof Number) && (number2 = (Number) obj) != null) {
            iIntValue2 = number2.intValue();
        }
        this.type = iIntValue2;
        Object obj2 = map.get("tag_type");
        if (obj2 != null) {
            string = obj2.toString();
        } else {
            string = null;
        }
        this.tagType = string;
        Object obj3 = map.get("sub_tag_list");
        if ((obj3 instanceof List) && (list = (List) obj3) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0O23((Map) it.next()));
            }
        } else {
            arrayList = null;
        }
        this.subTagList = arrayList;
        Object obj4 = map.get("container_ui");
        if (obj4 instanceof Map) {
            map2 = (Map) obj4;
        } else {
            map2 = null;
        }
        this.tagContainerUI = new TagContainerUI(map2);
        Object obj5 = map.get("priority");
        if ((obj5 instanceof Number) && (number = (Number) obj5) != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        this.priority = iIntValue;
        Object obj6 = map.get("click_action");
        if (obj6 instanceof Map) {
            map3 = (Map) obj6;
        } else {
            map3 = null;
        }
        this.clickAction = new ClickAction(map3);
        Object obj7 = map.get("show_event_name");
        if (obj7 != null) {
            string2 = obj7.toString();
        } else {
            string2 = null;
        }
        this.showEventName = string2;
        Object obj8 = map.get("click_event_name");
        if (obj8 != null) {
            string3 = obj8.toString();
        } else {
            string3 = null;
        }
        this.clickEventName = string3;
        Object obj9 = map.get("show_event_params");
        if (TypeIntrinsics.isMutableMap(obj9)) {
            map4 = (Map) obj9;
        } else {
            map4 = null;
        }
        this.showParams = map4;
        Object obj10 = map.get("click_event_params");
        if (TypeIntrinsics.isMutableMap(obj10)) {
            map5 = (Map) obj10;
        } else {
            map5 = null;
        }
        this.clickParams = map5;
        Object obj11 = map.get("extra_info");
        this.extraInfo = (!(obj11 instanceof Map) || (map6 = (Map) obj11) == null) ? MapsKt__MapsKt.emptyMap() : map6;
    }

    public final void setUpdateColor(ECTagContainerDTO eCTagContainerDTO, float f) {
        Integer numValueOf;
        List<C0O23> list;
        C0O23 c0o23;
        if (eCTagContainerDTO == null) {
            return;
        }
        TagContainerUI tagContainerUI = this.tagContainerUI;
        if (tagContainerUI != null) {
            tagContainerUI.setUpdateColor(eCTagContainerDTO.tagContainerUI, f);
        }
        List<C0O23> list2 = this.subTagList;
        if (list2 != null && !list2.isEmpty()) {
            List<C0O23> list3 = this.subTagList;
            Integer numValueOf2 = null;
            if (list3 != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            List<C0O23> list4 = eCTagContainerDTO.subTagList;
            if (list4 != null) {
                numValueOf2 = Integer.valueOf(list4.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && (list = this.subTagList) != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    List<C0O23> list5 = this.subTagList;
                    if (list5 != null && (c0o23 = (C0O23) CollectionsKt___CollectionsKt.getOrNull(list5, 0)) != null) {
                        List<C0O23> list6 = eCTagContainerDTO.subTagList;
                        if (list6 != null) {
                            CollectionsKt___CollectionsKt.getOrNull(list6, i);
                        }
                        c0o23.LJIILIIL();
                    }
                }
            }
        }
    }
}
