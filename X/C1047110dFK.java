package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dFK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047110dFK {
    public static final boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "<this>");
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.isCommentAreaSwitch() && AwemeRawAdExtensions.getAdCommentStruct(aweme) != null) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(Aweme aweme) {
        if (aweme != null) {
            if (aweme.isAwemeFromXiGua() || aweme.isAwemeFromDongCheDi()) {
                return true;
            }
            return false;
        }
        return false;
    }
}
