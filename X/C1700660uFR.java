package X;

import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.utils.RealTimeBannerUtils;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelFirstBannerUtils;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uFR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700660uFR extends AbstractC2204171B8i {
    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        String aid;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        if (!MLChannelFirstBannerUtils.LIZJ) {
            MLChannelFirstBannerUtils.LIZJ = true;
            MLChannelFirstBannerUtils.LJIJI(MLChannelFirstBannerUtils.LJII() + 1);
            MLChannelFirstBannerUtils.LJIIZILJ();
        }
        Keva keva = RealTimeBannerUtils.LIZ;
        Aweme aweme = getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        RealTimeBannerUtils.LIZJ(aid);
    }
}
