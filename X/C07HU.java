package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.07HU, reason: invalid class name */
/* loaded from: classes34.dex */
public interface C07HU {
    public static final SettingKey<Boolean> LIZ;
    public static final SettingKey<Integer> LIZIZ;
    public static final SettingKey<Boolean> LIZJ;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new SettingKey<>("live_dynamic_toolbar_modify_theme", bool, "toolbar标准化换肤能力");
        new SettingKey("live_new_common_slot", Boolean.TRUE, "新公共槽位");
        LIZIZ = new SettingKey<>("live_commerce_room_gift", "电商直播间关闭礼物功能实验", 0, 0);
        LIZJ = new SettingKey<>("use_new_admin_danmaku", bool, "管理员弹幕效果弱化开关");
    }
}
