package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.playlet.service.IPlayletDataService;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

/* renamed from: X.0uHi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1702070uHi {
    public final FeedParam LIZ;
    public final FragmentActivity LIZIZ;
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(63));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(64));

    public C1702070uHi(FragmentActivity fragmentActivity, FeedParam feedParam) {
        this.LIZ = feedParam;
        this.LIZIZ = fragmentActivity;
    }

    public final int LIZ(Aweme aweme, List<Aweme> list, int i, boolean z) {
        String previousPage;
        if (list == null || i < 0 || i > list.size()) {
            return -5;
        }
        if (!z) {
            if (i >= 0 && i <= list.size()) {
                Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i);
                if (aweme2 != null && aweme2.isAd()) {
                    return -3;
                }
                Aweme aweme3 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i - 1);
                if (aweme3 != null && aweme3.isAd()) {
                    return -3;
                }
            } else {
                return -3;
            }
        }
        IPlayletDataService iPlayletDataService = (IPlayletDataService) this.LIZLLL.getValue();
        if (iPlayletDataService == null) {
            return -5;
        }
        FragmentActivity fragmentActivity = this.LIZIZ;
        FeedParam feedParam = this.LIZ;
        if (feedParam != null) {
            previousPage = feedParam.getPreviousPage();
        } else {
            previousPage = null;
        }
        return iPlayletDataService.LIZIZ(fragmentActivity, previousPage, i, aweme, z);
    }
}
