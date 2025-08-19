package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("series_video_pre_request_non_precise")
/* renamed from: X.00co, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C161100co {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_video_pre_request_non_precise", 31744, 0) != 1) {
            z = false;
        }
        LIZ = z;
    }
}
