package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("relation_button_text")
/* renamed from: X.10kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19377410kj {

    @Group(isDefault = true, value = "默认值")
    public static final C19377510kk LIZ;
    public static final C19377510kk LIZIZ;

    static {
        C19377510kk c19377510kk = new C19377510kk("移除", "通过");
        LIZ = c19377510kk;
        LIZIZ = (C19377510kk) SettingsManager.getInstance().getValueSafely("relation_button_text", C19377510kk.class, c19377510kk);
    }
}
