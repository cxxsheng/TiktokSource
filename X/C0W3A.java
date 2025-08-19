package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("private_account_switch_dialog_text_config")
/* renamed from: X.0W3A, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3A {

    @Group(isDefault = true, value = "默认")
    public static final C0W38 LIZ = new C0W38(new C0W37("开启私密账号？", "开启后陌生人无法找到你，你的名片和作品不会被推荐。你的作品只有粉丝可见，他人关注你需要向你申请。", "创建新账号", "确定开启", "再想想", "继续"), new C0W39("关闭私密账号？", "关闭后任何人都能查看你的作品，关注你无须申请。请注意：待处理的关注申请会直接通过。", "再想想", "确认关闭"));

    public static C0W37 LIZ() {
        SettingsManager settingsManager = SettingsManager.getInstance();
        C0W38 c0w38 = LIZ;
        C0W38 c0w382 = (C0W38) settingsManager.getValueSafely("private_account_switch_dialog_text_config", C0W38.class, c0w38);
        if (c0w382 != null) {
            c0w38 = c0w382;
        }
        C0W37 c0w37LIZIZ = c0w38.LIZIZ();
        if (c0w37LIZIZ == null) {
            return new C0W37("开启私密账号？", "开启后陌生人无法找到你，你的名片和作品不会被推荐。你的作品只有粉丝可见，他人关注你需要向你申请。", "创建新账号", "确定开启", "再想想", "继续");
        }
        return c0w37LIZIZ;
    }
}
