package com.bytedance.android.live.profile.monitor;

import X.C957790avG;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes16.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType AnchorId;
    public static final DataType ClickUserPosition;
    public static final C957790avG Companion;
    public static final DataType ErrorCode;
    public static final DataType GetCacheCount;
    public static final DataType GetXmlCacheCount;
    public static final DataType HideProfile;
    public static final DataType HideProfileCheckFirst;
    public static final DataType HitXmlCacheCount;
    public static final DataType IsAdmin;
    public static final DataType IsClearAndRecord;
    public static final DataType IsExistDialogShowing;
    public static final DataType IsForceSecret;
    public static final DataType IsHitCache;
    public static final DataType IsIntercomHideUserCard;
    public static final DataType IsMyLive;
    public static final DataType IsMyLiveEnable;
    public static final DataType IsPreLoad;
    public static final DataType IsPreOtherAnchor;
    public static final DataType IsRefreshRequest;
    public static final DataType IsRoomHideProfile;
    public static final DataType IsShopDSL;
    public static final DataType IsSkipExistPanelCheck;
    public static final DataType IsSkipPrivacyCheck;
    public static final DataType IsToAnchor;
    public static final DataType IsToSelf;
    public static final DataType IsToUnionAnchor;
    public static final DataType LiveNetQuality;
    public static final DataType MonitorVersion;
    public static final DataType OpenAnchorPanelCount;
    public static final DataType OpenPanelCount;
    public static final DataType OptimizeIdentity;
    public static final DataType PageType;
    public static final DataType PreInflateType;
    public static final DataType ProfileMode;
    public static final DataType ProfileOpenMode;
    public static final DataType ReportSource;
    public static final DataType RequestLogId;
    public static final DataType RequestSuccess;
    public static final DataType RoomId;
    public static final DataType SecTargetUid;
    public static final DataType SelfIsAnchor;
    public static final DataType SelfUid;
    public static final DataType Source;
    public static final DataType State;
    public static final DataType StateMsg;
    public static final DataType TTNetQuality;
    public static final DataType TargetDisplayRoleRequest;
    public static final DataType TargetIsMysteryMan;
    public static final DataType TargetUid;
    public static final DataType TimeAfterEnterRoom;
    public static final DataType UpdateTimeNode;
    public static final DataType WebcastUid;
    public final String description;
    public final String key;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    @JvmStatic
    public static final String valueOf(boolean z) {
        Companion.getClass();
        return z ? ProfileManager.VERSION : "0";
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v107, types: [X.0avG] */
    static {
        DataType dataType = new DataType("MonitorVersion", 0, "data_monitor_version", "ProfileMonitor版本");
        MonitorVersion = dataType;
        DataType dataType2 = new DataType("RequestSuccess", 1, "data_request_success", "请求成功或失败");
        RequestSuccess = dataType2;
        DataType dataType3 = new DataType("ErrorCode", 2, "data_error_code", "请求错误码");
        ErrorCode = dataType3;
        DataType dataType4 = new DataType("State", 3, "data_state", "最后结束的状态，具体见EndType");
        State = dataType4;
        DataType dataType5 = new DataType("StateMsg", 4, "data_state_msg", "结束状态的附加信息");
        StateMsg = dataType5;
        DataType dataType6 = new DataType("TargetUid", 5, "data_target_uid", "目标uid");
        TargetUid = dataType6;
        DataType dataType7 = new DataType("SecTargetUid", 6, "data_sec_target_uid", "secUid");
        SecTargetUid = dataType7;
        DataType dataType8 = new DataType("WebcastUid", 7, "data_webcast_uid", "匿名直播间的webcastUid");
        WebcastUid = dataType8;
        DataType dataType9 = new DataType("IsAdmin", 8, "data_is_admin", "自己是否是管理员");
        IsAdmin = dataType9;
        DataType dataType10 = new DataType("IsToSelf", 9, "data_is_to_self", "是否是看自己");
        IsToSelf = dataType10;
        DataType dataType11 = new DataType("IsToAnchor", 10, "data_is_to_anchor", "是否是看主播");
        IsToAnchor = dataType11;
        DataType dataType12 = new DataType("IsToUnionAnchor", 11, "data_is_to_union_anchor", "是否是看联合主播");
        IsToUnionAnchor = dataType12;
        DataType dataType13 = new DataType("SelfIsAnchor", 12, "data_self_is_anchor", "自己是否是主播");
        SelfIsAnchor = dataType13;
        DataType dataType14 = new DataType("IsRoomHideProfile", 13, "data_is_room_hide_profile", "直播间是否不允许打开资料卡");
        IsRoomHideProfile = dataType14;
        DataType dataType15 = new DataType("IsForceSecret", 14, "data_is_force_secret", "匿名直播间时，是否跳过主播和管理员权限，强制匿名");
        IsForceSecret = dataType15;
        DataType dataType16 = new DataType("IsIntercomHideUserCard", 15, "data_is_intercom_hide_user_card", "其他直播用户，不允许打开资料卡");
        IsIntercomHideUserCard = dataType16;
        DataType dataType17 = new DataType("ClickUserPosition", 16, "data_click_user_position", "点击区域");
        ClickUserPosition = dataType17;
        DataType dataType18 = new DataType("ReportSource", 17, "data_report_source", "举报来源");
        ReportSource = dataType18;
        DataType dataType19 = new DataType("IsSkipPrivacyCheck", 18, "data_is_skip_privacy_check", "是否跳过匿名直播间检查");
        IsSkipPrivacyCheck = dataType19;
        DataType dataType20 = new DataType("Source", 19, "data_source", "来源");
        Source = dataType20;
        DataType dataType21 = new DataType("HideProfileCheckFirst", 20, "data_hide_profile_check_first", "第一次匿名检查之后的结果");
        HideProfileCheckFirst = dataType21;
        DataType dataType22 = new DataType("HideProfile", 21, "data_hide_profile", "匿名直播间检查最终结果");
        HideProfile = dataType22;
        DataType dataType23 = new DataType("IsClearAndRecord", 22, "data_is_clear_and_record", "是否处于清屏录屏状态");
        IsClearAndRecord = dataType23;
        DataType dataType24 = new DataType("ProfileOpenMode", 23, "data_profile_open_mode", "资料卡模式，正常or过渡");
        ProfileOpenMode = dataType24;
        DataType dataType25 = new DataType("RequestLogId", 24, "data_request_log_id", "请求的logId");
        RequestLogId = dataType25;
        DataType dataType26 = new DataType("TargetDisplayRoleRequest", 25, "data_target_display_role_request", "请求时判断的目标身份，未知、正常or神秘人");
        TargetDisplayRoleRequest = dataType26;
        DataType dataType27 = new DataType("TargetIsMysteryMan", 26, "data_target_is_mystery_man", "请求完成之后判断是否是神秘人");
        TargetIsMysteryMan = dataType27;
        DataType dataType28 = new DataType("OptimizeIdentity", 27, "data_optimize_identity", "资料卡链路");
        OptimizeIdentity = dataType28;
        DataType dataType29 = new DataType("ProfileMode", 28, "data_profile_mode", "资料卡模式");
        ProfileMode = dataType29;
        DataType dataType30 = new DataType("PageType", 29, "data_page_type", "资料卡视角");
        PageType = dataType30;
        DataType dataType31 = new DataType("SelfUid", 30, "data_self_uid", "自己的uid");
        SelfUid = dataType31;
        DataType dataType32 = new DataType("RoomId", 31, "data_room_id", "房间id");
        RoomId = dataType32;
        DataType dataType33 = new DataType("IsShopDSL", 32, "data_is_shop_dsl", "店铺区使用dsl");
        IsShopDSL = dataType33;
        DataType dataType34 = new DataType("IsPreLoad", 33, "data_is_preload", "是否是预加载链路");
        IsPreLoad = dataType34;
        DataType dataType35 = new DataType("GetCacheCount", 34, "data_get_cache_count", "当前是第几次获取缓存");
        GetCacheCount = dataType35;
        DataType dataType36 = new DataType("IsHitCache", 35, "data_is_hit_cache", "是否命中缓存");
        IsHitCache = dataType36;
        DataType dataType37 = new DataType("IsRefreshRequest", 36, "data_is_refresh_request", "是否是二次刷新请求");
        IsRefreshRequest = dataType37;
        DataType dataType38 = new DataType("UpdateTimeNode", 37, "data_update_time_node", "更新时机节点");
        UpdateTimeNode = dataType38;
        DataType dataType39 = new DataType("TTNetQuality", 38, "data_ttnet_quality", "TTNet统计的网络质量");
        TTNetQuality = dataType39;
        DataType dataType40 = new DataType("LiveNetQuality", 39, "data_livenet_quality", "直播统计的网络质量");
        LiveNetQuality = dataType40;
        DataType dataType41 = new DataType("OpenPanelCount", 40, "data_open_panel_count", "当前直播间内打开资料卡次数");
        OpenPanelCount = dataType41;
        DataType dataType42 = new DataType("OpenAnchorPanelCount", 41, "data_open_anchor_panel_count", "当前直播间内打开主播资料卡的次数");
        OpenAnchorPanelCount = dataType42;
        DataType dataType43 = new DataType("TimeAfterEnterRoom", 42, "data_time_after_enter_room", "进房之后多少毫秒点击打开资料卡");
        TimeAfterEnterRoom = dataType43;
        DataType dataType44 = new DataType("AnchorId", 43, "data_anchor_id", "主播id");
        AnchorId = dataType44;
        DataType dataType45 = new DataType("GetXmlCacheCount", 44, "data_get_xml_cache_count", "获取布局资源缓存次数");
        GetXmlCacheCount = dataType45;
        DataType dataType46 = new DataType("HitXmlCacheCount", 45, "data_hit_xml_cache_count", "命中布局资源缓存次数");
        HitXmlCacheCount = dataType46;
        DataType dataType47 = new DataType("PreInflateType", 46, "data_is_pre_inflate", "布局资源预加载类型");
        PreInflateType = dataType47;
        DataType dataType48 = new DataType("IsExistDialogShowing", 47, "data_is_exist_dialog_showing", "是否已有面板正在展示");
        IsExistDialogShowing = dataType48;
        DataType dataType49 = new DataType("IsSkipExistPanelCheck", 48, "data_is_skip_exist_panel_check", "是否跳过已有面板检查");
        IsSkipExistPanelCheck = dataType49;
        DataType dataType50 = new DataType("IsMyLiveEnable", 49, "data_is_my_live_enable", "用户是否命中我的直播实验");
        IsMyLiveEnable = dataType50;
        DataType dataType51 = new DataType("IsMyLive", 50, "data_is_my_live", "当前资料卡是否是我的直播模式");
        IsMyLive = dataType51;
        DataType dataType52 = new DataType("IsPreOtherAnchor", 51, "data_is_preload_other_anchor", "是否是预请求PK主播");
        IsPreOtherAnchor = dataType52;
        DataType[] dataTypeArr = {dataType, dataType2, dataType3, dataType4, dataType5, dataType6, dataType7, dataType8, dataType9, dataType10, dataType11, dataType12, dataType13, dataType14, dataType15, dataType16, dataType17, dataType18, dataType19, dataType20, dataType21, dataType22, dataType23, dataType24, dataType25, dataType26, dataType27, dataType28, dataType29, dataType30, dataType31, dataType32, dataType33, dataType34, dataType35, dataType36, dataType37, dataType38, dataType39, dataType40, dataType41, dataType42, dataType43, dataType44, dataType45, dataType46, dataType47, dataType48, dataType49, dataType50, dataType51, dataType52};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
        Companion = new Object() { // from class: X.0avG
        };
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.description = str3;
    }
}
