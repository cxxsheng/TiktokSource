package X;

import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uGI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1701190uGI {
    public static void LIZ(C1701460uGj videoModel, Long l) {
        Intrinsics.checkNotNullParameter(videoModel, "videoModel");
        if (l != null) {
            IVideoPreloadManager iVideoPreloadManagerLIZ = C13J7.LIZ();
            if (iVideoPreloadManagerLIZ != null) {
                iVideoPreloadManagerLIZ.LJJJLL(videoModel.LIZ, l.longValue());
                return;
            }
            return;
        }
        IVideoPreloadManager iVideoPreloadManagerLIZ2 = C13J7.LIZ();
        if (iVideoPreloadManagerLIZ2 == null) {
            return;
        }
        iVideoPreloadManagerLIZ2.LJJLIIIIJ(videoModel.LIZ);
    }
}
