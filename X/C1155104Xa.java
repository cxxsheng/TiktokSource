package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.04Xa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1155104Xa {
    public static final SettingKey<Boolean> LIZ;

    static {
        Boolean bool = Boolean.FALSE;
        new SettingKey("web_dialog_user_annie", "web_dialog接口使用annie.", bool, Boolean.TRUE);
        LIZ = new SettingKey<>("live_room_switch_close_all_annie_dialog", "直播间切换时关闭所有annie容器弹窗", bool, bool);
    }
}
