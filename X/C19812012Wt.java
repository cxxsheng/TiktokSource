package X;

import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Wt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19812012Wt implements InterfaceC970480bFj {
    @Override // X.InterfaceC970480bFj
    public final void LIZ(Aweme aweme, C19818112Zc innerAdLog) {
        AwemeRawAd awemeRawAdLIZIZ;
        String str;
        Intrinsics.checkNotNullParameter(innerAdLog, "innerAdLog");
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && CommonAdDataBaseUtils.LJJLJLI(awemeRawAdLIZIZ)) {
            AwemeSplashInfo splashInfo = awemeRawAdLIZIZ.getSplashInfo();
            if (splashInfo != null) {
                str = splashInfo.anchorId;
            } else {
                str = null;
            }
            innerAdLog.LIZJ(str, "anchor_id");
        }
    }
}
