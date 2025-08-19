package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeABKt;

@ABKey("listen_aweme_legacy_scenes")
/* renamed from: X.0Uwg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C792830Uwg {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "listen_aweme_legacy_scenes", 31744, false) || !ListenAwemeABKt.LIZ()) {
            z = false;
        }
        LIZ = z;
    }
}
