package com.bytedance.android.live.profile.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class EndType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndType[] $VALUES;
    public static final EndType ActivityNullOrPause;
    public static final EndType BroadcastPluginLoadFailed;
    public static final EndType ClickFrequently;
    public static final EndType DialogShowing;
    public static final EndType Dismissed;
    public static final EndType EventIsNull;
    public static final EndType HideProfile;
    public static final EndType HideProfileWithReportDialog;
    public static final EndType HostFragmentInfoErr;
    public static final EndType NetworkRequestError;
    public static final EndType NetworkRequesting;
    public static final EndType ProfileLauncherShowing;
    public static final EndType RoomIllegal;
    public static final EndType Success;
    public static final EndType TransitionProfileLauncherShowing;
    public static final EndType Unlogin;
    public static final EndType ViewInvalid;
    public final String description;
    public final int stateCode;

    public static EnumEntries<EndType> getEntries() {
        return $ENTRIES;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getStateCode() {
        return this.stateCode;
    }

    public static EndType[] values() {
        return (EndType[]) $VALUES.clone();
    }

    static {
        EndType endType = new EndType("Success", 0, 0, "成功");
        Success = endType;
        EndType endType2 = new EndType("DialogShowing", 1, 1, "资料卡面板正在展示");
        DialogShowing = endType2;
        EndType endType3 = new EndType("ProfileLauncherShowing", 2, 2, "接口launcher正在请求中，或面板正在展示");
        ProfileLauncherShowing = endType3;
        EndType endType4 = new EndType("TransitionProfileLauncherShowing", 3, 3, "过渡特效launcher正在请求中，或面板正在展示中");
        TransitionProfileLauncherShowing = endType4;
        EndType endType5 = new EndType("ActivityNullOrPause", 4, 4, "activity为空，或交互层被暂停");
        ActivityNullOrPause = endType5;
        EndType endType6 = new EndType("RoomIllegal", 5, 5, "room信息不合法");
        RoomIllegal = endType6;
        EndType endType7 = new EndType("HideProfile", 6, 6, "直播间不允许打开资料卡，toast拦截");
        HideProfile = endType7;
        EndType endType8 = new EndType("NetworkRequesting", 7, 7, "profile接口正在请求");
        NetworkRequesting = endType8;
        EndType endType9 = new EndType("HostFragmentInfoErr", 8, 8, "fragmentActivity信息错误");
        HostFragmentInfoErr = endType9;
        EndType endType10 = new EndType("NetworkRequestError", 9, 9, "profile接口报错");
        NetworkRequestError = endType10;
        EndType endType11 = new EndType("Dismissed", 10, 10, "请求成功，但是资料卡已经被取消");
        Dismissed = endType11;
        EndType endType12 = new EndType("ClickFrequently", 11, 11, "点击过于频繁");
        ClickFrequently = endType12;
        EndType endType13 = new EndType("ViewInvalid", 12, 12, "view无效");
        ViewInvalid = endType13;
        EndType endType14 = new EndType("EventIsNull", 13, 13, "UserProfileEvent为null");
        EventIsNull = endType14;
        EndType endType15 = new EndType("HideProfileWithReportDialog", 14, 14, "直播间不允许打开资料卡，吊起了举报面板");
        HideProfileWithReportDialog = endType15;
        EndType endType16 = new EndType("BroadcastPluginLoadFailed", 15, 15, "开播插件加载失败");
        BroadcastPluginLoadFailed = endType16;
        EndType endType17 = new EndType("Unlogin", 16, 16, "未登录时不支持打开资料卡");
        Unlogin = endType17;
        EndType[] endTypeArr = {endType, endType2, endType3, endType4, endType5, endType6, endType7, endType8, endType9, endType10, endType11, endType12, endType13, endType14, endType15, endType16, endType17};
        $VALUES = endTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endTypeArr);
    }

    public static EndType valueOf(String str) {
        return (EndType) Enum.valueOf(EndType.class, str);
    }

    public EndType(String str, int i, int i2, String str2) {
        this.stateCode = i2;
        this.description = str2;
    }
}
