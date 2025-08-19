package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0YOs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C877750YOs {
    static {
        new C877750YOs();
    }

    @JvmStatic
    public static final long LIZ(Aweme aweme) {
        AwemeStatistics statistics;
        AwemeRawAd awemeRawAdLIZIZ;
        AdEventData adEventData;
        if (aweme == null || (statistics = aweme.getStatistics()) == null) {
            return 0L;
        }
        long commentCount = statistics.getCommentCount();
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
        String enterFrom = null;
        if (awemeRawAdLIZIZ2 != null && awemeRawAdLIZIZ2.getCommentArea() != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.isCommentAreaSwitch()) {
            if (commentCount <= 0) {
                boolean z = C01AU.LIZ;
                if (C01AU.LIZ) {
                    AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ3 != null && (adEventData = awemeRawAdLIZIZ3.getAdEventData()) != null) {
                        enterFrom = adEventData.getEnterFrom();
                    }
                    if (!TextUtils.equals(enterFrom, "general_search")) {
                        return commentCount;
                    }
                } else {
                    return commentCount;
                }
            }
            return commentCount + 1;
        }
        return commentCount;
    }
}
