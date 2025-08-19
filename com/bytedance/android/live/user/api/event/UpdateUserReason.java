package com.bytedance.android.live.user.api.event;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes34.dex */
public final class UpdateUserReason {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UpdateUserReason[] $VALUES;
    public static final UpdateUserReason ADMIN_CHANGE;
    public static final UpdateUserReason ADMIN_PRIVILEGE_MESSAGE;
    public static final UpdateUserReason ADMIN_PROMPT_CHANGE;
    public static final UpdateUserReason BAN_STATE_CHANGE;
    public static final UpdateUserReason BIZ_UPDATE_USER;
    public static final UpdateUserReason ENTER_ROOM_UPDATE;
    public static final UpdateUserReason MSG_UNKNOWN;
    public static final UpdateUserReason ON_USER_LOGIN;
    public static final UpdateUserReason RECHARGE_PAY_SUCCESS;
    public static final UpdateUserReason REFRESH_USER_MESSAGE;
    public static final UpdateUserReason REV_UPDATE;
    public static final UpdateUserReason USER_CONTEXT_CREATE_DEFAULT;
    public final String desc;
    public final String reason;
    public final UpdateUserType updateUserType;

    public static EnumEntries<UpdateUserReason> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getReason() {
        return this.reason;
    }

    public final UpdateUserType getUpdateUserType() {
        return this.updateUserType;
    }

    public static UpdateUserReason[] values() {
        return (UpdateUserReason[]) $VALUES.clone();
    }

    @Override // java.lang.Enum
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateUserReason(reason=");
        sb.append(this.reason);
        sb.append(", desc=");
        sb.append(this.desc);
        sb.append(", updateUserType=");
        sb.append(this.updateUserType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    static {
        UpdateUserType updateUserType = UpdateUserType.IN_ROOM;
        UpdateUserReason updateUserReason = new UpdateUserReason("USER_CONTEXT_CREATE_DEFAULT", 0, "user_context_create_default", "UserContext创建时默认值", updateUserType);
        USER_CONTEXT_CREATE_DEFAULT = updateUserReason;
        UpdateUserReason updateUserReason2 = new UpdateUserReason("ENTER_ROOM_UPDATE", 1, "enter_room_update", "进房后更新当前用户信息", updateUserType);
        ENTER_ROOM_UPDATE = updateUserReason2;
        UpdateUserReason updateUserReason3 = new UpdateUserReason("REFRESH_USER_MESSAGE", 2, "refresh_user_message", "刷新User信息的消息", updateUserType);
        REFRESH_USER_MESSAGE = updateUserReason3;
        UpdateUserReason updateUserReason4 = new UpdateUserReason("ON_USER_LOGIN", 3, "on_user_login", "用户登录", updateUserType);
        ON_USER_LOGIN = updateUserReason4;
        UpdateUserReason updateUserReason5 = new UpdateUserReason("ADMIN_CHANGE", 4, "admin_change", "管理员状态变化", updateUserType);
        ADMIN_CHANGE = updateUserReason5;
        UpdateUserReason updateUserReason6 = new UpdateUserReason("ADMIN_PROMPT_CHANGE", 5, "admin_prompt_change", "管理员提词权限变化", updateUserType);
        ADMIN_PROMPT_CHANGE = updateUserReason6;
        UpdateUserReason updateUserReason7 = new UpdateUserReason("BAN_STATE_CHANGE", 6, "ban_state_change", "用户禁言状态变化", updateUserType);
        BAN_STATE_CHANGE = updateUserReason7;
        UpdateUserReason updateUserReason8 = new UpdateUserReason("ADMIN_PRIVILEGE_MESSAGE", 7, "admin_privilege_message", "细分权限更新消息", updateUserType);
        ADMIN_PRIVILEGE_MESSAGE = updateUserReason8;
        UpdateUserReason updateUserReason9 = new UpdateUserReason("RECHARGE_PAY_SUCCESS", 8, "recharge_pay_success", "充值成功", updateUserType);
        RECHARGE_PAY_SUCCESS = updateUserReason9;
        UpdateUserReason updateUserReason10 = new UpdateUserReason("REV_UPDATE", 9, "rev_update", "营收更新", updateUserType);
        REV_UPDATE = updateUserReason10;
        UpdateUserReason updateUserReason11 = new UpdateUserReason("BIZ_UPDATE_USER", 10, "biz_update_user", "业务方主动更新", updateUserType);
        BIZ_UPDATE_USER = updateUserReason11;
        UpdateUserReason updateUserReason12 = new UpdateUserReason("MSG_UNKNOWN", 11, "msg_unknown", "MemberMessage未知的type", updateUserType);
        MSG_UNKNOWN = updateUserReason12;
        UpdateUserReason[] updateUserReasonArr = {updateUserReason, updateUserReason2, updateUserReason3, updateUserReason4, updateUserReason5, updateUserReason6, updateUserReason7, updateUserReason8, updateUserReason9, updateUserReason10, updateUserReason11, updateUserReason12};
        $VALUES = updateUserReasonArr;
        $ENTRIES = EnumEntriesKt.enumEntries(updateUserReasonArr);
    }

    public static UpdateUserReason valueOf(String str) {
        return (UpdateUserReason) Enum.valueOf(UpdateUserReason.class, str);
    }

    public UpdateUserReason(String str, int i, String str2, String str3, UpdateUserType updateUserType) {
        this.reason = str2;
        this.desc = str3;
        this.updateUserType = updateUserType;
    }
}
