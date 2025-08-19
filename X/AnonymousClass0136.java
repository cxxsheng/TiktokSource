package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_paragraph_component_video_text")
/* renamed from: X.0136, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0136 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_paragraph_component_video_text", 31744, 1) == 0) {
            z = false;
        }
        LIZ = z;
    }
}
