package X;

import com.ss.android.ugc.aweme.feed.model.AddictionInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322560kPb {
    public static final int LIZ(Aweme aweme) {
        AddictionInfo addictionInfo;
        if (aweme != null && (addictionInfo = aweme.getAddictionInfo()) != null) {
            return addictionInfo.getVideoFromPreferenceType();
        }
        return 0;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            AddictionInfo addictionInfo = aweme.getAddictionInfo();
            if (addictionInfo != null && addictionInfo.getVideoFromPreferenceType() == 1) {
                return true;
            }
            AddictionInfo addictionInfo2 = aweme.getAddictionInfo();
            if (addictionInfo2 != null && addictionInfo2.getVideoFromPreferenceType() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static final void LIZJ(String message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (z) {
            CrashlyticsWrapper.log("TAGPreferenceView", message);
        }
    }
}
