package X;

import com.ss.android.ugc.aweme.draw.ab.DrawAdImageRewardTime;
import com.ss.android.ugc.aweme.draw.ab.DrawAdLiveRewardTime;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14bn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20341214bn {
    public static final long LIZIZ(int i) {
        return TimeUnit.SECONDS.toMillis(i);
    }

    public static final int LIZ(Aweme aweme) {
        long jIntValue;
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        if (aweme.isLive()) {
            return ((Number) DrawAdLiveRewardTime.LIZ.getValue()).intValue();
        }
        if (AwemeRawAdExtensions.LJIIJ(aweme)) {
            return ((Number) DrawAdImageRewardTime.LIZ.getValue()).intValue();
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        Integer num = aweme.duration;
        if (num != null) {
            jIntValue = num.intValue();
        } else {
            jIntValue = 0;
        }
        return (int) timeUnit.toSeconds(jIntValue);
    }
}
