package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_ai_list_use_cache_config")
/* renamed from: X.0Dbi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346670Dbi {

    @Group(isDefault = true, value = "默认打开")
    public static final C319660CYf LIZ;

    static {
        HashMap map = new HashMap();
        map.put("group_invite_recommend-click_group_add_bot_setting", "setting");
        map.put("chat-action_bar", "chat");
        map.put("chat-click_more", "chat");
        map.put("main_page_mango2025-click_mango2025", "chat");
        map.put("social_page_mango2025-click_mango2025", "chat");
        map.put("incentive_chat_panel-click_incentive_chat_panel", "chat");
        LIZ = new C319660CYf(1, map);
    }

    public static boolean LIZ(String enterFrom, String enterMethod) {
        HashMap<String, String> mapLIZ;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        SettingsManager settingsManager = SettingsManager.getInstance();
        C319660CYf c319660CYf = LIZ;
        C319660CYf c319660CYf2 = (C319660CYf) settingsManager.getValueSafely("im_ai_list_use_cache_config", C319660CYf.class, c319660CYf);
        if (c319660CYf2 != null) {
            c319660CYf = c319660CYf2;
        }
        if (c319660CYf.LIZIZ() != 1 || (mapLIZ = c319660CYf.LIZ()) == null) {
            return false;
        }
        if (!mapLIZ.containsKey(enterFrom + '-' + enterMethod)) {
            return false;
        }
        return true;
    }
}
