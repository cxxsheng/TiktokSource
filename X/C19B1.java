package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeAdData;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19B1, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19B1 implements InterfaceC938890aQm {
    public final Aweme LIZ;

    @Override // X.InterfaceC938890aQm
    public final String LIZ() {
        return "quick_slide_predict_for_ad";
    }

    @Override // X.InterfaceC938890aQm
    public final boolean isEnable() {
        AwemeAdData awemeAdData;
        Boolean enableComponentShowAdvance;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZ);
        if (awemeRawAdLIZIZ != null && (awemeAdData = awemeRawAdLIZIZ.adData) != null && (enableComponentShowAdvance = awemeAdData.getEnableComponentShowAdvance()) != null) {
            return enableComponentShowAdvance.booleanValue();
        }
        return false;
    }

    public C19B1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }
}
