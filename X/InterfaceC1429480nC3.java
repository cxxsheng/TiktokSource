package X;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0nC3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public interface InterfaceC1429480nC3 {
    public static final SettingKey<Boolean> LIZ;
    public static final SettingKey<List<String>> LIZIZ;
    public static final SettingKey<Boolean> LIZJ;
    public static final SettingKey<Boolean> LIZLLL;

    static {
        Boolean bool = Boolean.FALSE;
        LIZ = new SettingKey<>("live_lynx_mapping_switch", "lynx mapping 开关", bool, bool);
        LIZIZ = new SettingKey<>("live_jsb_whitelist", "直播JSB白名单", new ArrayList(), new ArrayList());
        Boolean bool2 = Boolean.TRUE;
        LIZJ = new SettingKey<>("live_jsb2_enable_finder_register_fix", "直播容器JSB2MethodFinder修复开启开关", bool2, bool2);
        LIZLLL = new SettingKey<>("enable_anniex_live_pia_fetch_fix", "修复 AnnieXLive PIA FetchV3Method 复用导致的 bug ", bool2, bool2);
    }
}
