package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;

@SettingsKey("story_image_play_time")
/* renamed from: X.014o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C3167014o {
    @JvmStatic
    public static final int LIZ() {
        return SettingsManager.getInstance().getIntValue("story_image_play_time", 4) * 1000;
    }
}
