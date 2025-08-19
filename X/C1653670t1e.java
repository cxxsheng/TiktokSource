package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0t1e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1653670t1e {
    @JvmStatic
    public static boolean LIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (aweme == null || AwemeRawAdExtensions.LIZIZ(aweme) == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isInteractiveVideo()) {
            return false;
        }
        return true;
    }
}
