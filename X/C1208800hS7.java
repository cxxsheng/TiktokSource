package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.doublefeed.loadmore.presenter.DoubleFeedLoadMoreStatus;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1208800hS7 extends C1208770hS4 {
    public final NextLiveData<Pair<C1208790hS6, DoubleFeedLoadMoreStatus>> a = new NextLiveData<>();
    public final NextLiveData<Unit> b = new NextLiveData<>();

    public final void Yk1(C1208790hS6 c1208790hS6, DoubleFeedLoadMoreStatus status) {
        String strLIZIZ;
        C1208820hS9 c1208820hS9;
        C1208820hS9 c1208820hS92;
        Intrinsics.checkNotNullParameter(status, "status");
        if (c1208790hS6 != null && (c1208820hS92 = c1208790hS6.k) != null) {
            c1208820hS92.LIZLLL = status;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateLoadMoreStatus columnRootId:");
        DoubleFeedLoadMoreStatus doubleFeedLoadMoreStatus = null;
        if (c1208790hS6 != null) {
            strLIZIZ = c1208790hS6.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        sb.append(" status = ");
        sb.append(status);
        sb.append(" 本地修改后存的值");
        if (c1208790hS6 != null && (c1208820hS9 = c1208790hS6.k) != null) {
            doubleFeedLoadMoreStatus = c1208820hS9.LIZLLL;
        }
        sb.append(doubleFeedLoadMoreStatus);
        sb.append(" _loadMoreStatus哈希:");
        sb.append(this.a.hashCode());
        C1200500hEj.LIZIZ("LoadMoreStatus", StringBuilderCache.release(sb));
        this.a.setValue(TuplesKt.to(c1208790hS6, status));
    }
}
