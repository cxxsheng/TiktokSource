package X;

import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YUC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YUC {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AwemeRawAd awemeRawAd, Boolean bool, Boolean bool2, InterfaceC1565800qjv callback) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (awemeRawAd != null) {
            String liveGroupId = awemeRawAd.getLiveGroupId();
            if (liveGroupId != null && (lValueOf = Long.valueOf(Long.parseLong(liveGroupId))) != null) {
                C879300YUr.LIZIZ.LJIILJJIL(awemeRawAd, lValueOf.longValue(), bool, callback);
            }
            if (Intrinsics.areEqual(bool2, Boolean.TRUE)) {
                return;
            }
            C0YUT.LIZ(awemeRawAd.getCreativeIdStr(), "live_appoint", awemeRawAd.getLogExtra());
            C875460YFx.LIZ(awemeRawAd);
        }
    }
}
