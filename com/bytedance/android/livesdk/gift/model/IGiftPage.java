package com.bytedance.android.livesdk.gift.model;

import X.C1649730svI;
import X.InterfaceC21248217yn;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.List;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes27.dex */
public interface IGiftPage extends FlexModel<IGiftPage>, IGiftPageBase {
    public static final C1649730svI Companion = new Object() { // from class: X.0svI
    };

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    IImageModel getBackgroundImage();

    List<IBaseGift> getBaseGifts();

    boolean getDisplay();

    String getEventName();

    Map<Integer, Long> getForceInsertMap();

    List<IGift> getGifts();

    List<ILiteGift> getLiteGifts();

    PageInfo getPageInfo();

    String getPageName();

    int getPageSortStrategy();

    int getPageType();

    IImageModel getReceiversModBg();

    List<IScrollPageNameInfo> getScrollPageNames();

    List<PageSectionInfo> getSectionList();

    List<IGiftTopic> getTopicList();

    void setBackgroundImage(IImageModel iImageModel);

    void setBaseGifts(List<? extends IBaseGift> list);

    void setDisplay(boolean z);

    void setEventName(String str);

    void setForceInsertMap(Map<Integer, Long> map);

    void setGifts(List<? extends IGift> list);

    void setLiteGifts(List<? extends ILiteGift> list);

    void setPageInfo(PageInfo pageInfo);

    void setPageName(String str);

    void setPageSortStrategy(int i);

    void setPageType(int i);

    void setReceiversModBg(IImageModel iImageModel);

    void setScrollPageNames(List<? extends IScrollPageNameInfo> list);

    void setSectionList(List<PageSectionInfo> list);

    void setTopicList(List<? extends IGiftTopic> list);
}
