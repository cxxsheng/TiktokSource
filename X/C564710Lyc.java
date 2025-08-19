package X;

import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lyc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C564710Lyc implements C0XH9<Aweme> {
    public final User a;
    public BaseListPresenter<AbstractC1023460cdB<Aweme, FeedItemList>> b;
    public final List<Aweme> c;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<Aweme> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    public C564710Lyc(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        this.a = user;
        this.c = new ArrayList();
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) {
        ((ArrayList) this.c).clear();
        if (list != null) {
            ((ArrayList) this.c).addAll(list);
        }
    }
}
