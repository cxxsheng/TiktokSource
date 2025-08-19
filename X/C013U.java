package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_mix_video_card_pre_measure")
/* renamed from: X.013U, reason: invalid class name */
/* loaded from: classes.dex */
public final class C013U {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "search_mix_video_card_pre_measure", 31744, 1) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
