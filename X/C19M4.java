package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.PopupData;
import com.ss.android.ugc.aweme.feed.bottombar.toutiao.bean.SpareOpenAppSchemaItem;
import java.util.List;

/* renamed from: X.19M4, reason: invalid class name */
/* loaded from: classes40.dex */
public abstract class C19M4 {

    @SerializedName("popup_can_show")
    public boolean popupCanShow;

    @SerializedName("popup_data")
    public PopupData popupData;

    @SerializedName("popup_show_limit")
    public int popupShowLimit;

    @SerializedName("reading_bar_popup_ab")
    public boolean readingBarPopupAb;

    @SerializedName("recall_type")
    public String recallType;

    @SerializedName("spare_open_app_schema")
    public List<SpareOpenAppSchemaItem> schemaList;

    @SerializedName("use_common_bar_info")
    public boolean useCommonBarInfo;

    public final boolean getPopupCanShow() {
        return this.popupCanShow;
    }

    public final PopupData getPopupData() {
        return this.popupData;
    }

    public final int getPopupShowLimit() {
        return this.popupShowLimit;
    }

    public final boolean getReadingBarPopupAb() {
        return this.readingBarPopupAb;
    }

    public final String getRecallType() {
        return this.recallType;
    }

    public final List<SpareOpenAppSchemaItem> getSchemaList() {
        return this.schemaList;
    }

    public final boolean getUseCommonBarInfo() {
        return this.useCommonBarInfo;
    }

    public C19M4() {
        this(null, false, false, 0, null, false, null);
    }

    public final void setPopupCanShow(boolean z) {
        this.popupCanShow = z;
    }

    public final void setPopupData(PopupData popupData) {
        this.popupData = popupData;
    }

    public final void setPopupShowLimit(int i) {
        this.popupShowLimit = i;
    }

    public final void setReadingBarPopupAb(boolean z) {
        this.readingBarPopupAb = z;
    }

    public final void setRecallType(String str) {
        this.recallType = str;
    }

    public final void setSchemaList(List<SpareOpenAppSchemaItem> list) {
        this.schemaList = list;
    }

    public final void setUseCommonBarInfo(boolean z) {
        this.useCommonBarInfo = z;
    }

    public C19M4(List<SpareOpenAppSchemaItem> list, boolean z, boolean z2, int i, PopupData popupData, boolean z3, String str) {
        this.schemaList = list;
        this.readingBarPopupAb = z;
        this.popupCanShow = z2;
        this.popupShowLimit = i;
        this.popupData = popupData;
        this.useCommonBarInfo = z3;
        this.recallType = str;
    }
}
