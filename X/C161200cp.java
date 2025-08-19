package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey(preciseExperiment = true, value = "series_video_pre_request")
/* renamed from: X.00cp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C161200cp {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (ABManager.getInstance().getIntValue(true, "series_video_pre_request", 31744, 0) != 1 && !C161100co.LIZ) {
            z = false;
        }
        LIZ = z;
    }
}
