package X;

import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875460YFx {
    public static final void LIZ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    public static final void LIZIZ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("play", awemeRawAd.getPlayTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }

    public static final void LIZJ(AwemeRawAd awemeRawAd) {
        Intrinsics.checkNotNullParameter(awemeRawAd, "<this>");
        ISendTrackService.LIZ.getClass();
        C930390aD4.LIZ().LIZ("show", awemeRawAd.getTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
    }
}
