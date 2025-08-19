package com.bytedance.android.live.user.monitor;

import X.C07AP;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class DataType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DataType[] $VALUES;
    public static final DataType AddPermissions;
    public static final DataType AdminPrivileges;
    public static final DataType CallFrom;
    public static final C07AP Companion;
    public static final DataType CurrAnchorId;
    public static final DataType CurrRoomId;
    public static final DataType CurrUID;
    public static final DataType DeletePermissions;
    public static final DataType EndTime;
    public static final DataType EndType;
    public static final DataType IsAdmin;
    public static final DataType IsAnchor;
    public static final DataType IsLogin;
    public static final DataType IsMuted;
    public static final DataType LogId;
    public static final DataType MemberMessageType;
    public static final DataType MsgActionType;
    public static final DataType MsgIsAdmin;
    public static final DataType MsgIsBan;
    public static final DataType MsgIsPrompt;
    public static final DataType MsgRoomId;
    public static final DataType MsgUserId;
    public static final DataType NewPermissions;
    public static final DataType OldPermissions;
    public static final DataType Request;
    public static final DataType RequestErrorMsg;
    public static final DataType RequestSuccess;
    public static final DataType RevReason;
    public static final DataType StartTime;
    public static final DataType UpdateReason;
    public static final DataType UpdateUser;
    public static final DataType UserAttrNull;
    public final String desc;
    public final String key;

    public static EnumEntries<DataType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getKey() {
        return this.key;
    }

    public static DataType[] values() {
        return (DataType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v65, types: [X.07AP] */
    static {
        DataType dataType = new DataType("UpdateReason", 0, "data_update_reason", "更新原因");
        UpdateReason = dataType;
        DataType dataType2 = new DataType("IsLogin", 1, "data_is_login", "是否登录");
        IsLogin = dataType2;
        DataType dataType3 = new DataType("Request", 2, "data_request", "请求webcast/user接口");
        Request = dataType3;
        DataType dataType4 = new DataType("CallFrom", 3, "data_call_from", "请求来源");
        CallFrom = dataType4;
        DataType dataType5 = new DataType("RequestSuccess", 4, "data_request_success", "请求成功或失败");
        RequestSuccess = dataType5;
        DataType dataType6 = new DataType("RequestErrorMsg", 5, "data_request_error_msg", "请求失败信息");
        RequestErrorMsg = dataType6;
        DataType dataType7 = new DataType("LogId", 6, "data_log_id", "log_id");
        LogId = dataType7;
        DataType dataType8 = new DataType("UpdateUser", 7, "data_update_user", "更新User");
        UpdateUser = dataType8;
        DataType dataType9 = new DataType("IsAnchor", 8, "data_is_anchor", "自己是主播");
        IsAnchor = dataType9;
        DataType dataType10 = new DataType("UserAttrNull", 9, "data_user_attr_null", "新User的userAttr是空的");
        UserAttrNull = dataType10;
        DataType dataType11 = new DataType("IsAdmin", 10, "data_is_admin", "自己是否是管理员");
        IsAdmin = dataType11;
        DataType dataType12 = new DataType("IsMuted", 11, "data_is_muted", "自己是否被禁言");
        IsMuted = dataType12;
        DataType dataType13 = new DataType("AdminPrivileges", 12, "data_admin_privileges", "新权限");
        AdminPrivileges = dataType13;
        DataType dataType14 = new DataType("OldPermissions", 13, "data_old_permissions", "之前的权限");
        OldPermissions = dataType14;
        DataType dataType15 = new DataType("NewPermissions", 14, "data_new_permissions", "现在的权限");
        NewPermissions = dataType15;
        DataType dataType16 = new DataType("AddPermissions", 15, "data_add_permissions", "新增的权限");
        AddPermissions = dataType16;
        DataType dataType17 = new DataType("DeletePermissions", 16, "data_delete_permissions", "删除的权限");
        DeletePermissions = dataType17;
        DataType dataType18 = new DataType("MsgUserId", 17, "data_msg_user_id", "消息下发的uid");
        MsgUserId = dataType18;
        DataType dataType19 = new DataType("MsgActionType", 18, "data_msg_action_type", "消息actionType");
        MsgActionType = dataType19;
        DataType dataType20 = new DataType("CurrUID", 19, "data_curr_uid", "当前用户的uid");
        CurrUID = dataType20;
        DataType dataType21 = new DataType("CurrRoomId", 20, "data_curr_room_id", "当前roomId");
        CurrRoomId = dataType21;
        DataType dataType22 = new DataType("CurrAnchorId", 21, "data_curr_anchor_id", "当前主播id");
        CurrAnchorId = dataType22;
        DataType dataType23 = new DataType("MsgRoomId", 22, "data_msg_room_id", "msg里的roomId");
        MsgRoomId = dataType23;
        DataType dataType24 = new DataType("MemberMessageType", 23, "data_member_message_type", "MemberMessage的类型");
        MemberMessageType = dataType24;
        DataType dataType25 = new DataType("MsgIsAdmin", 24, "data_msg_is_admin", "msg中是否是管理员");
        MsgIsAdmin = dataType25;
        DataType dataType26 = new DataType("MsgIsPrompt", 25, "data_msg_is_prompt", "消息中是否是提词权限");
        MsgIsPrompt = dataType26;
        DataType dataType27 = new DataType("MsgIsBan", 26, "data_msg_is_ban", "消息中是否被禁言");
        MsgIsBan = dataType27;
        DataType dataType28 = new DataType("RevReason", 27, "data_rev_reason", "营收更新原因");
        RevReason = dataType28;
        DataType dataType29 = new DataType("EndType", 28, "data_end_type", "结束原因");
        EndType = dataType29;
        DataType dataType30 = new DataType("StartTime", 29, "data_start_time", "开始时间");
        StartTime = dataType30;
        DataType dataType31 = new DataType("EndTime", 30, "data_end_time", "结束时间");
        EndTime = dataType31;
        DataType[] dataTypeArr = {dataType, dataType2, dataType3, dataType4, dataType5, dataType6, dataType7, dataType8, dataType9, dataType10, dataType11, dataType12, dataType13, dataType14, dataType15, dataType16, dataType17, dataType18, dataType19, dataType20, dataType21, dataType22, dataType23, dataType24, dataType25, dataType26, dataType27, dataType28, dataType29, dataType30, dataType31};
        $VALUES = dataTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dataTypeArr);
        Companion = new Object() { // from class: X.07AP
        };
    }

    public static DataType valueOf(String str) {
        return (DataType) Enum.valueOf(DataType.class, str);
    }

    public DataType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.desc = str3;
    }
}
