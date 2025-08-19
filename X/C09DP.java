package X;

import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;

/* renamed from: X.09DP, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09DP {
    public C09DQ LIZ;

    public static boolean LIZ(Aweme aweme) {
        if (aweme == null || IPadCommonServiceDelegate.INSTANCE.LJII() || !aweme.isCopyRightLongVideo() || C1693080u3D.LIZLLL(aweme) || !CommercializeFeedServiceImpl.LJJJJZI().LJIIL(aweme)) {
            return false;
        }
        return true;
    }
}
