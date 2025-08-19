package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedComponentHideCtrl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uCz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699140uCz {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme, String str) {
        FeedComponentHideCtrl feedComponentHideCtrl;
        if (!C1699130uCy.LIZJ()) {
            return false;
        }
        if (Intrinsics.areEqual("homepage_hot", str) && aweme != null && (aweme.getHideMixEntry() || ((feedComponentHideCtrl = aweme.feedComponentHideCtrl) != null && feedComponentHideCtrl.hideMix))) {
            return false;
        }
        if ((!C1699130uCy.LJIILIIL(aweme) && !C1699130uCy.LJIL(aweme) && !C1699130uCy.LJI(aweme) && !C1699130uCy.LJIIJJI(aweme)) || (aweme != null && aweme.isRelieve())) {
            return false;
        }
        return true;
    }
}
