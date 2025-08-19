package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.familiar.friends_story.exp.StoryExpManager;

@SettingsKey("familiar_multi_avatar_enable")
/* renamed from: X.0cdr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023880cdr {
    public static boolean LIZ() {
        if (!SettingsManager.getInstance().getBooleanValue("familiar_multi_avatar_enable", false) || StoryExpManager.LIZ()) {
            return false;
        }
        return true;
    }
}
