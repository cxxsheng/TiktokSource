package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.utils.MLChannelKevaHelper;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1686690tsu extends AbstractC2204171B8i {
    public boolean a;

    @Override // X.AbstractC2204171B8i
    public final void onCardClick() {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        super.onCardClick();
        Aweme aweme = getAweme();
        if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
            str = chanFeedVideoStruct.source;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "placer_revisit_video")) {
            MLChannelKevaHelper.LJ(0);
            MLChannelKevaHelper.LJFF(System.currentTimeMillis());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardDisplay(CardContextState contextState) {
        String str;
        ChanFeedVideoStruct chanFeedVideoStruct;
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        super.onCardDisplay(contextState);
        if (!this.a) {
            this.a = true;
            Aweme aweme = getAweme();
            if (aweme != null && (chanFeedVideoStruct = aweme.chanFeedVideo) != null) {
                str = chanFeedVideoStruct.source;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "placer_revisit_video")) {
                MLChannelKevaHelper.LJ(MLChannelKevaHelper.LIZIZ() + 1);
                MLChannelKevaHelper.LJFF(System.currentTimeMillis());
            }
        }
    }
}
