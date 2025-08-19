package com.bytedance.android.live.room.api.userinfo.event;

/* loaded from: classes34.dex */
public enum ReportConstant$BusinessSource {
    MysteriousManProfile("MysteriousMan", "神秘人资料卡"),
    NewProfile("NewProfile", "新版资料卡"),
    OldProfile("OldProfile", "旧版资料卡"),
    ManagePanel("ManagePanel", "管理面板"),
    AudienceOperatePanel("AudienceOperatePanel", "用户侧公屏操作面板"),
    ReportAnonymityComment("ReportAnonymityComment", "举报匿名直播间评论"),
    ReportJSB("ReportJSB", "前端调用举报JSB"),
    InputPanel("CommentAssociation", "输入面板文字联想唤起举报页面"),
    ShareAction("ShareAction", "ShareAction"),
    MorePanelReportButton("MorePanelReportButton", "更多面板举报按钮"),
    MorePanelShareButton("MorePanelShareButton", "更多面板分享按钮"),
    PreviewShareButton("PreviewShareButton", "预览流分享按钮"),
    LongPressPanel("LongPressPanel", "长按面板举报"),
    LiveRoomFragmentDislikeMenu("LiveRoomFragmentDislikeMenu", "LiveRoomFragment不喜欢菜单"),
    LiveRoomFragmentDislikeOrHideMenu("LiveRoomFragmentDislikeOrHideMenu", "LiveRoomFragment附带清屏功能的不喜欢菜单"),
    VSMorePanelShareButton("MorePanelShareButton", "VS侧更多面板分享按钮"),
    RoomChannelLinkManagePanel("RoomChannelLinkManagePanel", "频道房语音成员管理面板"),
    ScreenShot("ScreenShot", "截屏举报"),
    LandscapeScreenShot("LandscapeScreenShot", "横屏截屏举报"),
    MultiLinkGuestLink("GuestLink", "多人场景嘉宾连线功能举报");

    public final String businessType;
    public final String description;

    public String getBusinessType() {
        return this.businessType;
    }

    ReportConstant$BusinessSource(String str, String str2) {
        this.businessType = str;
        this.description = str2;
    }
}
