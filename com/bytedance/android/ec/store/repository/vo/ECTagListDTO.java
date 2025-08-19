package com.bytedance.android.ec.store.repository.vo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes7.dex */
public final class ECTagListDTO implements Serializable {

    @SerializedName("click_action")
    public ClickAction clickAction;

    @SerializedName("click_event_name")
    public String clickEventName;

    @SerializedName("click_event_params")
    public Map<String, String> clickEventParams;

    @SerializedName("container_show_max")
    public int containerShowMax;

    @SerializedName("extra_info")
    public Map<String, String> extraInfo;
    public boolean hasReportShow;

    @SerializedName("over_length_strategy")
    public int overLengthStrategy;
    public String scene;

    @SerializedName("show_event_name")
    public String showEventName;

    @SerializedName("show_event_params")
    public Map<String, String> showEventParams;

    @SerializedName("tag_containers")
    public List<ECTagContainerDTO> tagContainers;

    @SerializedName("tag_list_ui")
    public TagListUI tagListUI;

    public final ClickAction getClickAction() {
        return this.clickAction;
    }

    public final String getClickEventName() {
        return this.clickEventName;
    }

    public final Map<String, String> getClickEventParams() {
        return this.clickEventParams;
    }

    public final int getContainerShowMax() {
        return this.containerShowMax;
    }

    public final Map<String, String> getExtraInfo() {
        return this.extraInfo;
    }

    public final boolean getHasReportShow() {
        return this.hasReportShow;
    }

    public final int getOverLengthStrategy() {
        return this.overLengthStrategy;
    }

    public final String getScene() {
        return this.scene;
    }

    public final String getShowEventName() {
        return this.showEventName;
    }

    public final Map<String, String> getShowEventParams() {
        return this.showEventParams;
    }

    public final List<ECTagContainerDTO> getTagContainers() {
        return this.tagContainers;
    }

    public final TagListUI getTagListUI() {
        return this.tagListUI;
    }

    public ECTagListDTO() {
        this.tagListUI = new TagListUI();
        this.showEventParams = new LinkedHashMap();
        this.clickEventParams = new LinkedHashMap();
        this.containerShowMax = UserPublishActiveness.INVALID_VALUE;
        this.extraInfo = MapsKt__MapsKt.emptyMap();
        this.clickAction = new ClickAction();
    }

    public final Integer singleFormWidth() {
        Object objCreateFailure;
        Object obj = null;
        try {
            String str = this.extraInfo.get("single_form_width");
            if (str != null) {
                objCreateFailure = Integer.valueOf(Integer.parseInt(str));
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.rep.vo.ect20", "sinfor4wid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
    }

    public final void setClickEventName(String str) {
        this.clickEventName = str;
    }

    public final void setClickEventParams(Map<String, String> map) {
        this.clickEventParams = map;
    }

    public final void setContainerShowMax(int i) {
        this.containerShowMax = i;
    }

    public final void setHasReportShow(boolean z) {
        this.hasReportShow = z;
    }

    public final void setOverLengthStrategy(int i) {
        this.overLengthStrategy = i;
    }

    public final void setScene(String str) {
        this.scene = str;
    }

    public final void setShowEventName(String str) {
        this.showEventName = str;
    }

    public final void setShowEventParams(Map<String, String> map) {
        this.showEventParams = map;
    }

    public final void setTagContainers(List<ECTagContainerDTO> list) {
        this.tagContainers = list;
    }

    public final void setTagListUI(TagListUI tagListUI) {
        this.tagListUI = tagListUI;
    }

    public final void setClickAction(ClickAction clickAction) {
        Intrinsics.checkNotNullParameter(clickAction, "<set-?>");
        this.clickAction = clickAction;
    }

    public final void setExtraInfo(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extraInfo = map;
    }

    public ECTagListDTO(Map<String, ? extends Object> map) {
        Map map2;
        int iIntValue;
        String str;
        Map<String, String> map3;
        Map<String, String> map4;
        Map<String, String> map5;
        Number number;
        String str2;
        Number number2;
        List list;
        this.tagListUI = new TagListUI();
        this.showEventParams = new LinkedHashMap();
        this.clickEventParams = new LinkedHashMap();
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        this.containerShowMax = UserPublishActiveness.INVALID_VALUE;
        this.extraInfo = MapsKt__MapsKt.emptyMap();
        this.clickAction = new ClickAction();
        if (map == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Object obj = map.get("tag_containers");
        if ((obj instanceof List) && (list = (List) obj) != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ECTagContainerDTO((Map) it.next()));
            }
        }
        this.tagContainers = arrayList;
        Object obj2 = map.get("tag_list_ui");
        if (obj2 instanceof Map) {
            map2 = (Map) obj2;
        } else {
            map2 = null;
        }
        this.tagListUI = new TagListUI(map2);
        Object obj3 = map.get("over_length_strategy");
        if ((obj3 instanceof Number) && (number2 = (Number) obj3) != null) {
            iIntValue = number2.intValue();
        } else {
            iIntValue = 0;
        }
        this.overLengthStrategy = iIntValue;
        Object obj4 = map.get("show_event_name");
        if (obj4 instanceof String) {
            str = (String) obj4;
        } else {
            str = null;
        }
        String str3 = "";
        this.showEventName = str == null ? "" : str;
        Object obj5 = map.get("click_event_name");
        if ((obj5 instanceof String) && (str2 = (String) obj5) != null) {
            str3 = str2;
        }
        this.clickEventName = str3;
        Object obj6 = map.get("show_event_params");
        if (TypeIntrinsics.isMutableMap(obj6)) {
            map3 = (Map) obj6;
        } else {
            map3 = null;
        }
        this.showEventParams = map3;
        Object obj7 = map.get("click_event_params");
        if (TypeIntrinsics.isMutableMap(obj7)) {
            map4 = (Map) obj7;
        } else {
            map4 = null;
        }
        this.clickEventParams = map4;
        Object obj8 = map.get("container_show_max");
        if ((obj8 instanceof Number) && (number = (Number) obj8) != null) {
            iIntValue2 = number.intValue();
        }
        this.containerShowMax = iIntValue2;
        Object obj9 = map.get("extra_info");
        this.extraInfo = (!(obj9 instanceof Map) || (map5 = (Map) obj9) == null) ? MapsKt__MapsKt.emptyMap() : map5;
        Object obj10 = map.get("click_action");
        this.clickAction = new ClickAction(obj10 instanceof Map ? (Map) obj10 : null);
    }

    public final void setUpdateColor(ECTagListDTO eCTagListDTO, float f) {
        int size;
        int size2;
        List<ECTagContainerDTO> list;
        int size3;
        ECTagContainerDTO eCTagContainerDTO;
        ECTagContainerDTO eCTagContainerDTO2;
        if (eCTagListDTO == null) {
            return;
        }
        TagListUI tagListUI = this.tagListUI;
        if (tagListUI != null) {
            tagListUI.setUpdateColor(eCTagListDTO.tagListUI, f);
        }
        List<ECTagContainerDTO> list2 = this.tagContainers;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        List<ECTagContainerDTO> list3 = eCTagListDTO.tagContainers;
        if (list3 != null) {
            size2 = list3.size();
        } else {
            size2 = 0;
        }
        if (size == size2 && (list = this.tagContainers) != null) {
            int size4 = list.size();
            for (int i = 0; i < size4; i++) {
                List<ECTagContainerDTO> list4 = eCTagListDTO.tagContainers;
                if (list4 != null) {
                    size3 = list4.size();
                } else {
                    size3 = 0;
                }
                if (i < size3) {
                    List<ECTagContainerDTO> list5 = this.tagContainers;
                    if (list5 != null && (eCTagContainerDTO = (ECTagContainerDTO) CollectionsKt___CollectionsKt.getOrNull(list5, i)) != null) {
                        List<ECTagContainerDTO> list6 = eCTagListDTO.tagContainers;
                        if (list6 != null) {
                            eCTagContainerDTO2 = (ECTagContainerDTO) CollectionsKt___CollectionsKt.getOrNull(list6, i);
                        } else {
                            eCTagContainerDTO2 = null;
                        }
                        eCTagContainerDTO.setUpdateColor(eCTagContainerDTO2, f);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
