package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.IMGreetUserProfileCardInfoProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cqw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247351Cqw extends AbsIMGreetFeedDataProvider {
    public static final int LIZLLL;
    public final Map<String, IMGreetUserProfileCardInfoProvider> LIZJ = new LinkedHashMap();

    static {
        int iLIZJ;
        IMGreetCardInsertExp iMGreetCardInsertExp = IMGreetCardInsertExp.LIZJ;
        if (iMGreetCardInsertExp.LJI()) {
            iLIZJ = iMGreetCardInsertExp.LIZIZ().LIZLLL();
        } else {
            iLIZJ = C2247381Cqz.LIZJ();
        }
        LIZLLL = iLIZJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider
    public final Boolean LJ(String str) {
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider;
        if (str == null || (iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) this.LIZJ).get(str)) == null) {
            return null;
        }
        return iMGreetUserProfileCardInfoProvider.LJ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider
    public final List<Aweme> LIZJ(User user) {
        C2247261Cqn c2247261Cqn;
        List list;
        Intrinsics.checkNotNullParameter(user, "user");
        String secUid = user.getSecUid();
        if (secUid != null) {
            IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) this.LIZJ).get(secUid);
            if (iMGreetUserProfileCardInfoProvider == null || (c2247261Cqn = iMGreetUserProfileCardInfoProvider.LIZLLL) == null || (list = c2247261Cqn.LIZIZ) == null) {
                return new ArrayList();
            }
            return list;
        }
        return new ArrayList();
    }

    public final void LJFF(User user, InterfaceC2247341Cqv listener) {
        IMGreetUserProfileCardInfoProvider iMGreetUserProfileCardInfoProvider;
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(listener, "listener");
        String secUid = user.getSecUid();
        if (secUid != null && (iMGreetUserProfileCardInfoProvider = (IMGreetUserProfileCardInfoProvider) ((LinkedHashMap) this.LIZJ).get(secUid)) != null) {
            iMGreetUserProfileCardInfoProvider.LIZJ = listener;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.profile.model.User> LIZIZ(int r13, java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247351Cqw.LIZIZ(int, java.lang.String):java.util.List");
    }
}
