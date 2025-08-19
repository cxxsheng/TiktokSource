package com.bytedance.android.livesdk.gift.model;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.api.gift.GiftPage")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class GiftPage extends FlexModelBase<IGiftPage> implements IGiftPage {
    public static final int PAGE_TYPE_NOBLE = 4;
    public static final int PAGE_TYPE_VIP = 6;
    public static Map<Integer, String> pageNameMap = new HashMap();

    @SerializedName("background_image")
    public IImageModel backgroundImage;

    @SerializedName("remaining_gifts")
    public List<IBaseGift> baseGifts;

    @SerializedName("display")
    public boolean display;

    @SerializedName("event_name")
    public String eventName;

    @IgnoreProtoFieldCheck
    @SerializedName("force_insert_index")
    public Map<Integer, Long> forceInsertMap;

    @SerializedName("gifts")
    public List<Gift> gifts;

    @SerializedName("lite_gifts")
    public List<ILiteGift> liteGifts;

    @SerializedName("page_info")
    public PageInfo pageInfo;

    @SerializedName("page_name")
    public String pageName;

    @SerializedName("sort_strategy")
    public int pageSortStrategy;

    @SerializedName("page_type")
    public int pageType;

    @SerializedName("multiple_selected_receiver_image")
    public IImageModel receiversModBg;

    @SerializedName("scroll_page_names")
    public List<IScrollPageNameInfo> scrollPageNames;

    @SerializedName("section_info")
    public List<PageSectionInfo> sectionList;

    @SerializedName(Constants.EXTRA_KEY_TOPICS)
    public List<IGiftTopic> topicList;

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public IImageModel getBackgroundImage() {
        return this.backgroundImage;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public boolean getDisplay() {
        return this.display;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public String getEventName() {
        return this.eventName;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public Map<Integer, Long> getForceInsertMap() {
        return this.forceInsertMap;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public PageInfo getPageInfo() {
        return this.pageInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public String getPageName() {
        return this.pageName;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public int getPageSortStrategy() {
        return this.pageSortStrategy;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public int getPageType() {
        return this.pageType;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public IImageModel getReceiversModBg() {
        return this.receiversModBg;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public List<IScrollPageNameInfo> getScrollPageNames() {
        return this.scrollPageNames;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public List<PageSectionInfo> getSectionList() {
        return this.sectionList;
    }

    public GiftPage() {
        super(IGiftPage.class);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public List<IBaseGift> getBaseGifts() {
        ArrayList arrayList = new ArrayList();
        List<IBaseGift> list = this.baseGifts;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public List<IGift> getGifts() {
        ArrayList arrayList = new ArrayList();
        List<Gift> list = this.gifts;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public List<ILiteGift> getLiteGifts() {
        ArrayList arrayList = new ArrayList();
        List<ILiteGift> list = this.liteGifts;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public List<IGiftTopic> getTopicList() {
        ArrayList arrayList = new ArrayList();
        List<IGiftTopic> list = this.topicList;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setBackgroundImage(IImageModel iImageModel) {
        this.backgroundImage = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setDisplay(boolean z) {
        this.display = z;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public void setEventName(String str) {
        this.eventName = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    @SerializedName("force_insert_index")
    public void setForceInsertMap(Map<Integer, Long> map) {
        this.forceInsertMap = map;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfo = pageInfo;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setPageName(String str) {
        this.pageName = str;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setPageSortStrategy(int i) {
        this.pageSortStrategy = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setPageType(int i) {
        this.pageType = i;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setReceiversModBg(IImageModel iImageModel) {
        this.receiversModBg = iImageModel;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setSectionList(List<PageSectionInfo> list) {
        this.sectionList = list;
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setBaseGifts(List<? extends IBaseGift> list) {
        this.baseGifts = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setLiteGifts(List<? extends ILiteGift> list) {
        this.liteGifts = new ArrayList(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setScrollPageNames(List<? extends IScrollPageNameInfo> list) {
        this.scrollPageNames = KotlinTypeUtilsKt.LIZ(list);
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage
    public void setTopicList(List<? extends IGiftTopic> list) {
        this.topicList = new ArrayList(list);
    }

    public static int convertPageTypeFromString(String str) {
        if (TextUtils.equals(str, "prop")) {
            return 5;
        }
        return 0;
    }

    public static String convertPageTypeToChinese(int i) {
        String str = pageNameMap.get(Integer.valueOf(i));
        if (str == null) {
            return "礼物";
        }
        return str;
    }

    public static void updatePageNameMap(List<GiftPage> list) {
        for (GiftPage giftPage : list) {
            pageNameMap.put(Integer.valueOf(giftPage.pageType), giftPage.pageName);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.model.IGiftPage, com.bytedance.android.livesdk.gift.model.IGiftPageBase
    public void setGifts(List<? extends IGift> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<? extends IGift> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        this.gifts = arrayList;
    }
}
