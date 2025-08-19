package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.04L2, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04L2 extends SettingKey<Boolean> {
    public static final C04L2 LIZ = new C04L2();

    /* JADX WARN: Illegal instructions before constructor call */
    public C04L2() {
        Boolean bool = Boolean.FALSE;
        super("live_room_switch_close_all_annie_dialog_v2", "直播间切换时关闭所有annie容器弹窗（时机在RoomFragment销毁时）", bool, bool);
    }
}
