package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.reward.InspireInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18wa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21489318wa implements InterfaceC970480bFj {
    public static final C21489318wa LIZ = new C21489318wa();

    @Override // X.InterfaceC970480bFj
    public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
        int styleType;
        InspireInfo inspireInfo;
        Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
        if (aweme == null) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && (inspireInfo = awemeRawAdLIZIZ.getInspireInfo()) != null) {
            styleType = inspireInfo.getStyleType();
        } else {
            styleType = 1;
        }
        innerAdLog.LIZJ(Integer.valueOf(styleType), "inspire_style_type");
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getInspireInfo() != null) {
            innerAdLog.LIZJ("coin", "reward_type");
        }
    }
}
