package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.HeadBubble;
import java.util.Collection;
import java.util.List;

/* renamed from: X.0APh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266380APh {
    public static final boolean LIZ(HeadBubble headBubble) {
        ImageModel icon = headBubble.getIcon();
        if (icon != null && icon.isValid()) {
            List<String> rollTips = headBubble.getRollTips();
            if (rollTips == null || rollTips.isEmpty()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final boolean LIZIZ(HeadBubble headBubble) {
        List<String> rollTips = headBubble.getRollTips();
        if (rollTips == null || rollTips.size() < 2) {
            return false;
        }
        if (!(rollTips instanceof Collection) || !rollTips.isEmpty()) {
            for (String str : rollTips) {
                if (str == null || str.length() == 0) {
                    return false;
                }
            }
        }
        return true;
    }
}
