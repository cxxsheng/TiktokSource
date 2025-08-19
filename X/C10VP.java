package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.storytab.exp.StoryTabFooterForceShowAddMateSettings;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.10VP, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10VP {
    public static final C10VP LIZ = new C10VP();
    public static final Map<String, C10YS> LIZIZ = new LinkedHashMap();

    public final boolean LIZ(User user) {
        if (user == null || user.storyTabHint != 2) {
            Lazy lazy = StoryTabFooterForceShowAddMateSettings.LIZ;
            if (!((Boolean) StoryTabFooterForceShowAddMateSettings.LIZ.getValue()).booleanValue()) {
                return false;
            }
        }
        return true;
    }
}
