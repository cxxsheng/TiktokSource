package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("video_abstract_max_lines")
/* renamed from: X.0Xhy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860150Xhy {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "video_abstract_max_lines", 31744, 4);
        LIZ = intValue;
        if (intValue != -1) {
            z = false;
        }
        LIZIZ = z;
    }
}
