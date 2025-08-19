package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;

@SettingsKey("compilation_next_episode_scene")
/* renamed from: X.02yH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C803802yH {

    @Group(isDefault = true, value = "默认场景")
    public static final String[] LIZ;
    public static final String[] LIZIZ;

    static {
        String[] strArr = {"homepage_hot", "homepage_follow", "others_homepage", "chat", "general_search", "media_history"};
        LIZ = strArr;
        LIZIZ = (String[]) SettingsManager.getInstance().getValueSafely("compilation_next_episode_scene", String[].class, strArr);
    }
}
