package X;

import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z59, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z59 extends C0Z3F<C0Z5R, SearchAwemeFeed> {
    @Override // X.C0Z3F, X.C2244551CmQ
    public final boolean sendRequest(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return false;
    }

    @Override // X.C0Z3F
    public final List<SearchAwemeFeed> getItems() {
        AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) this.mModel;
        if (abstractC1023460cdB != null) {
            return abstractC1023460cdB.getItems();
        }
        return null;
    }

    @Override // X.C0Z3F
    public final List<Aweme> getAwemeList() {
        List<Aweme> awemeList;
        C0Z5R c0z5r = (C0Z5R) this.mModel;
        if (c0z5r == null || (awemeList = c0z5r.getAwemeList()) == null) {
            return new ArrayList();
        }
        return awemeList;
    }

    @Override // X.C0Z3F
    public final String LJJJLZIJ(SearchAwemeFeed searchAwemeFeed) {
        Aweme aweme;
        SearchAwemeFeed searchAwemeFeed2 = searchAwemeFeed;
        if (searchAwemeFeed2 != null && (aweme = searchAwemeFeed2.getAweme()) != null) {
            String strLIZIZ = C16EO.LIZIZ(aweme);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getAid(...)");
            return strLIZIZ;
        }
        return "";
    }

    public final void LJJLIIIJJI(C0Z5N param) {
        Intrinsics.checkNotNullParameter(param, "param");
        super.sendRequest(Integer.valueOf(param.LIZ), param);
    }
}
