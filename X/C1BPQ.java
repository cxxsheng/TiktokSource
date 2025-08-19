package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("hp_edit_panel_config")
/* renamed from: X.1BPQ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPQ {

    @Group(isDefault = true, value = "线上对照")
    public static final C1BPP LIZ = new C1BPP("推荐排序", "当前已是推荐位序", "调整成功", "该频道不支持排序", "确定", "拖动调整频道顺序");
    public static C1BPP LIZIZ;

    public static C1BPP LIZ() {
        C1BPP c1bpp = LIZIZ;
        if (c1bpp != null) {
            return c1bpp;
        }
        C1BPP c1bpp2 = (C1BPP) SettingsManager.getInstance().getValueSafely("hp_edit_panel_config", C1BPP.class, LIZ);
        LIZIZ = c1bpp2;
        return c1bpp2;
    }
}
