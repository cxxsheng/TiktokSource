package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_mix_video_quick_strategy")
/* renamed from: X.0XlQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C862290XlQ {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z;
        boolean z2 = false;
        if (ABManager.getInstance().getIntValue(true, "search_mix_video_quick_strategy", 31744, 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZ = z;
        if (ABManager.getInstance().getIntValue(true, "search_mix_video_quick_strategy", 31744, 1) == 1) {
            z2 = true;
        }
        LIZIZ = z2;
        ABManager.getInstance().getIntValue(true, "search_mix_video_quick_strategy", 31744, 1);
    }
}
