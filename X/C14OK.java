package X;

import com.ss.android.ugc.aweme.ml.video.channel.experiment.AutoRefreshSetting;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14OK, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OK {
    public static final boolean LIZ(long j) {
        long jLongValue;
        Lazy lazy = AutoRefreshSetting.LIZ;
        if (Intrinsics.areEqual(((C14OL) lazy.getValue()).LIZ(), Boolean.TRUE)) {
            Long lLIZIZ = ((C14OL) lazy.getValue()).LIZIZ();
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            } else {
                jLongValue = 0;
            }
            if (j > jLongValue) {
                return true;
            }
            return false;
        }
        return false;
    }
}
