package com.bytedance.android.ec.window.base.repository.vo;

import X.C0O20;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowTagContainerDTO implements Serializable {

    @SerializedName("click_action")
    public final ClickAction clickAction;

    @SerializedName("click_event_name")
    public final String clickEventName;

    @SerializedName("priority")
    public final int priority;

    @SerializedName("show_event_name")
    public final String showEventName;

    @SerializedName("tag_type")
    public String tagType;

    @SerializedName("type")
    public final int type = -1;

    @SerializedName("sub_tag_list")
    public List<C0O20> subTagList = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("container_ui")
    public TagContainerUI tagContainerUI = new TagContainerUI();

    @SerializedName("show_event_params")
    public final Map<String, String> showParams = new LinkedHashMap();

    @SerializedName("click_event_params")
    public Map<String, String> clickParams = new LinkedHashMap();

    @SerializedName("extra_info")
    public Map<String, String> extraInfo = MapsKt__MapsKt.emptyMap();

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

    public final List<C0O20> getSubTagList() {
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

    public final void setClickParams(Map<String, String> map) {
        this.clickParams = map;
    }

    public final void setSubTagList(List<C0O20> list) {
        this.subTagList = list;
    }

    public final void setTagContainerUI(TagContainerUI tagContainerUI) {
        this.tagContainerUI = tagContainerUI;
    }

    public final void setTagType(String str) {
        this.tagType = str;
    }

    public final void setExtraInfo(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraInfo = map;
    }

    public final void setUpdateColor(ECWindowTagContainerDTO eCWindowTagContainerDTO, float f) {
        Integer numValueOf;
        List<C0O20> list;
        C0O20 c0o20;
        if (eCWindowTagContainerDTO == null) {
            return;
        }
        TagContainerUI tagContainerUI = this.tagContainerUI;
        if (tagContainerUI != null) {
            tagContainerUI.setUpdateColor(eCWindowTagContainerDTO.tagContainerUI, f);
        }
        List<C0O20> list2 = this.subTagList;
        if (list2 != null && !list2.isEmpty()) {
            List<C0O20> list3 = this.subTagList;
            Integer numValueOf2 = null;
            if (list3 != null) {
                numValueOf = Integer.valueOf(list3.size());
            } else {
                numValueOf = null;
            }
            List<C0O20> list4 = eCWindowTagContainerDTO.subTagList;
            if (list4 != null) {
                numValueOf2 = Integer.valueOf(list4.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2) && (list = this.subTagList) != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    List<C0O20> list5 = this.subTagList;
                    if (list5 != null && (c0o20 = (C0O20) CollectionsKt___CollectionsKt.getOrNull(list5, 0)) != null) {
                        List<C0O20> list6 = eCWindowTagContainerDTO.subTagList;
                        if (list6 != null) {
                            CollectionsKt___CollectionsKt.getOrNull(list6, i);
                        }
                        c0o20.LJIIIIZZ();
                    }
                }
            }
        }
    }
}
