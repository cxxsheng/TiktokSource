package X;

import com.ss.android.ugc.aweme.experiment.VideoDetailLaunchOptAB;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LOM, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LOM {
    public static FeedParam LIZ;
    public static boolean LIZIZ;

    static {
        new C0LOM();
    }

    @JvmStatic
    public static final boolean LIZ(FeedParam params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (VideoDetailLaunchOptAB.LIZIZ().LIZJ()) {
            if (!Intrinsics.areEqual(LIZ, params)) {
                LIZIZ = VideoDetailLaunchOptAB.LIZJ(params.getEventType());
                LIZ = params;
            }
            return LIZIZ;
        }
        return false;
    }
}
