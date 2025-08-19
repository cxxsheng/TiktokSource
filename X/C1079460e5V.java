package X;

import com.ss.android.ugc.aweme.commerce.AwemeCommerceStruct;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e5V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079460e5V {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeCommerceStruct commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo();
        if (commerceVideoAuthInfo != null && (commerceVideoAuthInfo.getAdBanMask() & 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        AwemeCommerceStruct commerceVideoAuthInfo = aweme.getCommerceVideoAuthInfo();
        if (commerceVideoAuthInfo != null && (commerceVideoAuthInfo.getAdBanMask() & 2) == 2) {
            return true;
        }
        return false;
    }
}
