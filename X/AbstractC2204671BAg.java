package X;

import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import com.ss.android.ugc.aweme.ml.video.channel.newarch.card.c2card.live.JxFeedLiveCardPreviewOpt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BAg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public abstract class AbstractC2204671BAg implements InterfaceC2204751BAo {
    public void LIZJ(CardConfig.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public void LIZLLL(C2204831BAw builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    @Override // X.InterfaceC2204751BAo
    public boolean isFullSpan() {
        return false;
    }

    @Override // X.InterfaceC2204751BAo
    public final String LIZ() {
        Lazy lazy = JxFeedLiveCardPreviewOpt.LIZ;
        if (((Boolean) JxFeedLiveCardPreviewOpt.LIZ.getValue()).booleanValue()) {
            return "playable_live";
        }
        return "static_live";
    }
}
