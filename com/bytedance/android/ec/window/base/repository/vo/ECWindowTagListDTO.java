package com.bytedance.android.ec.window.base.repository.vo;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes7.dex */
public final class ECWindowTagListDTO implements Serializable {

    @SerializedName("click_event_name")
    public final String clickEventName;
    public boolean hasReportShow;

    @SerializedName("over_length_strategy")
    public int overLengthStrategy;
    public String scene;

    @SerializedName("show_event_name")
    public final String showEventName;

    @SerializedName("tag_containers")
    public List<ECWindowTagContainerDTO> tagContainers = CollectionsKt__CollectionsKt.emptyList();

    @SerializedName("tag_list_ui")
    public TagListUI tagListUI = new TagListUI();

    @SerializedName("show_event_params")
    public final Map<String, String> showEventParams = new LinkedHashMap();

    @SerializedName("click_event_params")
    public final Map<String, String> clickEventParams = new LinkedHashMap();

    @SerializedName("container_show_max")
    public final int containerShowMax = UserPublishActiveness.INVALID_VALUE;

    @SerializedName("extra_info")
    public final Map<String, String> extraInfo = MapsKt__MapsKt.emptyMap();

    @SerializedName("click_action")
    public final ClickAction clickAction = new ClickAction();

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

    public final List<ECWindowTagContainerDTO> getTagContainers() {
        return this.tagContainers;
    }

    public final TagListUI getTagListUI() {
        return this.tagListUI;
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
            CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.rep.vo.ECWindowTagListDTO", "sinfor4wid1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return (Integer) obj;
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

    public final void setTagContainers(List<ECWindowTagContainerDTO> list) {
        this.tagContainers = list;
    }

    public final void setTagListUI(TagListUI tagListUI) {
        this.tagListUI = tagListUI;
    }

    public final void setUpdateColor(ECWindowTagListDTO eCWindowTagListDTO, float f) {
        int size;
        int size2;
        List<ECWindowTagContainerDTO> list;
        int size3;
        ECWindowTagContainerDTO eCWindowTagContainerDTO;
        ECWindowTagContainerDTO eCWindowTagContainerDTO2;
        if (eCWindowTagListDTO == null) {
            return;
        }
        TagListUI tagListUI = this.tagListUI;
        if (tagListUI != null) {
            tagListUI.setUpdateColor(eCWindowTagListDTO.tagListUI, f);
        }
        List<ECWindowTagContainerDTO> list2 = this.tagContainers;
        if (list2 != null) {
            size = list2.size();
        } else {
            size = 0;
        }
        List<ECWindowTagContainerDTO> list3 = eCWindowTagListDTO.tagContainers;
        if (list3 != null) {
            size2 = list3.size();
        } else {
            size2 = 0;
        }
        if (size == size2 && (list = this.tagContainers) != null) {
            int size4 = list.size();
            for (int i = 0; i < size4; i++) {
                List<ECWindowTagContainerDTO> list4 = eCWindowTagListDTO.tagContainers;
                if (list4 != null) {
                    size3 = list4.size();
                } else {
                    size3 = 0;
                }
                if (i < size3) {
                    List<ECWindowTagContainerDTO> list5 = this.tagContainers;
                    if (list5 != null && (eCWindowTagContainerDTO = (ECWindowTagContainerDTO) CollectionsKt___CollectionsKt.getOrNull(list5, i)) != null) {
                        List<ECWindowTagContainerDTO> list6 = eCWindowTagListDTO.tagContainers;
                        if (list6 != null) {
                            eCWindowTagContainerDTO2 = (ECWindowTagContainerDTO) CollectionsKt___CollectionsKt.getOrNull(list6, i);
                        } else {
                            eCWindowTagContainerDTO2 = null;
                        }
                        eCWindowTagContainerDTO.setUpdateColor(eCWindowTagContainerDTO2, f);
                    }
                } else {
                    return;
                }
            }
        }
    }
}
