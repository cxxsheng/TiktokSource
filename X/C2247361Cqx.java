package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMGreetCardInsertExp;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cqx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247361Cqx extends AbsIMGreetFeedDataProvider {
    public static final int LIZLLL;
    public final Map<String, C564710Lyc> LIZJ = new LinkedHashMap();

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
    public final List<Aweme> LIZJ(User user) {
        List<Aweme> list;
        Intrinsics.checkNotNullParameter(user, "user");
        String secUid = user.getSecUid();
        if (secUid != null) {
            C564710Lyc c564710Lyc = (C564710Lyc) ((LinkedHashMap) this.LIZJ).get(secUid);
            if (c564710Lyc == null || (list = c564710Lyc.c) == null) {
                return new ArrayList();
            }
            return list;
        }
        return new ArrayList();
    }

    /* JADX WARN: Removed duplicated region for block: B:127:0x01fc A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0287 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0100  */
    @Override // com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.AbsIMGreetFeedDataProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.ss.android.ugc.aweme.profile.model.User> LIZ(int r14) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2247361Cqx.LIZ(int):java.util.List");
    }
}
