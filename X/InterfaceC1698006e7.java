package X;

import com.bytedance.android.live.core.setting.SettingKey;

/* renamed from: X.06e7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1698006e7 {
    public static final SettingKey<Boolean> LIZ;

    static {
        Boolean bool = Boolean.FALSE;
        SettingKey<Boolean> settingKey = new SettingKey<>("live_cold_start_widget_load_opt", "冷启widget加载优化", bool, bool);
        settingKey.setPreloadCache(true);
        LIZ = settingKey;
    }
}
