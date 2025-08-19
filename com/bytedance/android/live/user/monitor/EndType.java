package com.bytedance.android.live.user.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class EndType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EndType[] $VALUES;
    public static final EndType CtxOrAdminNull;
    public static final EndType IsFromCameraChange;
    public static final EndType IsViewValid;
    public static final EndType NoLogin;
    public static final EndType NoMatchId;
    public static final EndType NoMatchRoomID;
    public static final EndType NoPermissionChange;
    public static final EndType NoTypeMatch;
    public static final EndType RequestError;
    public static final EndType RespIsNotUser;
    public static final EndType Success;
    public final String desc;
    public final String key;

    public static EnumEntries<EndType> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getKey() {
        return this.key;
    }

    public static EndType[] values() {
        return (EndType[]) $VALUES.clone();
    }

    static {
        EndType endType = new EndType("IsViewValid", 0, "end_is_view_valid", "widget无效");
        IsViewValid = endType;
        EndType endType2 = new EndType("RespIsNotUser", 1, "end_resp_is_not_user", "接口返回不是User对象");
        RespIsNotUser = endType2;
        EndType endType3 = new EndType("RequestError", 2, "end_request_error", "借口失败");
        RequestError = endType3;
        EndType endType4 = new EndType("Success", 3, "end_success", "成功");
        Success = endType4;
        EndType endType5 = new EndType("IsFromCameraChange", 4, "data_is_from_camera_change", "cmd_widget_loaded的IsFromCameraChange");
        IsFromCameraChange = endType5;
        EndType endType6 = new EndType("NoLogin", 5, "end_no_login", "未登录");
        NoLogin = endType6;
        EndType endType7 = new EndType("NoMatchId", 6, "end_no_match_id", "id不匹配");
        NoMatchId = endType7;
        EndType endType8 = new EndType("NoTypeMatch", 7, "end_no_type_match", "msg中actionType不匹配");
        NoTypeMatch = endType8;
        EndType endType9 = new EndType("NoMatchRoomID", 8, "end_no_match_room_id", "roomId不匹配");
        NoMatchRoomID = endType9;
        EndType endType10 = new EndType("CtxOrAdminNull", 9, "end_ctx_or_admin_null", "UserContext或者Admin为null");
        CtxOrAdminNull = endType10;
        EndType endType11 = new EndType("NoPermissionChange", 10, "end_no_permission_change", "权限变化列表为null");
        NoPermissionChange = endType11;
        EndType[] endTypeArr = {endType, endType2, endType3, endType4, endType5, endType6, endType7, endType8, endType9, endType10, endType11};
        $VALUES = endTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(endTypeArr);
    }

    public static EndType valueOf(String str) {
        return (EndType) Enum.valueOf(EndType.class, str);
    }

    public EndType(String str, int i, String str2, String str3) {
        this.key = str2;
        this.desc = str3;
    }
}
