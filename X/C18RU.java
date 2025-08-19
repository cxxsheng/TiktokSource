package X;

import com.ss.android.ugc.aweme.challenge.ChallengeDetailServiceImpl;
import com.ss.android.ugc.aweme.challenge.recommend.RequestCancelException;
import com.ss.android.ugc.aweme.video.hashtag.SearchSugChallengeList;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18RU, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18RU implements Callable<Object> {
    public final C18RT a;
    public final String b;
    public final String c;
    public boolean d;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        C18RO c18roLIZ = C18RP.LIZ(this.b);
        c18roLIZ.getClass();
        if (!Intrinsics.areEqual(c18roLIZ, C18RN.LIZ) && c18roLIZ.LIZLLL == 0) {
            c18roLIZ.LIZLLL = System.currentTimeMillis();
        }
        this.a.mIsLoading = false;
        if (!this.d) {
            SearchSugChallengeList searchSugChallengeListSearchSugChallenge = ChallengeDetailServiceImpl.LIZ().searchSugChallenge(this.b, this.c);
            if (!this.d) {
                return searchSugChallengeListSearchSugChallenge;
            }
            throw new RequestCancelException();
        }
        throw new RequestCancelException();
    }

    public C18RU(C18RT model, Object[] params) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = model;
        Object obj = params[0];
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        this.b = (String) obj;
        Object obj2 = params[1];
        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
        this.c = (String) obj2;
    }
}
