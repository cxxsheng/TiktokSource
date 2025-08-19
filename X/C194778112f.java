package X;

import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.jedi.model.fetcher.AbstractFetcher;
import com.bytedance.jedi.model.repository.Repository;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.discover.model.SearchUserList;
import com.ss.android.ugc.aweme.friends.recommendlist.repository.SearchUserApi;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.112f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C194778112f extends Repository {
    public final C194783112k a = new AbstractFetcher<Long, List<? extends SearchUser>, C194784112l, SearchUserList>() { // from class: X.112k
        public final SearchUserApi LIZ;

        {
            SearchUserApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(SearchUserApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.LIZ = (SearchUserApi) objCreate;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertKeyActual(Object obj) {
            C194784112l req = (C194784112l) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            return Long.valueOf(req.LIZ);
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher
        public final Observable<SearchUserList> requestActual(C194784112l c194784112l) {
            C194784112l req = c194784112l;
            Intrinsics.checkNotNullParameter(req, "req");
            Observable<SearchUserList> observableSubscribeOn = this.LIZ.searchUserList(req.LIZ, req.LIZIZ, req.LIZJ, req.LIZLLL, req.LJ, req.LJFF, req.LJI).subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }

        @Override // com.bytedance.jedi.model.fetcher.AbstractFetcher, com.bytedance.jedi.model.fetcher.IFetcher
        public final Object convertValActual(Object req, Object obj) {
            SearchUserList resp = (SearchUserList) obj;
            Intrinsics.checkNotNullParameter(req, "req");
            Intrinsics.checkNotNullParameter(resp, "resp");
            if (resp.status_code == 0) {
                return resp.getUserList();
            }
            return null;
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.112k] */
    public C194778112f() {
        new C346040Dah<SearchUser>() { // from class: X.1130
        };
    }

    public final Single LJJ(String keyword, long j) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        C194784112l c194784112l = new C194784112l(keyword, j);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchUserList: param=");
        sb.append(c194784112l);
        C19332710dW.LIZ(StringBuilderCache.release(sb));
        Single singleFromObservable = Single.fromObservable(request(c194784112l));
        Intrinsics.checkNotNullExpressionValue(singleFromObservable, "fromObservable(...)");
        return singleFromObservable;
    }
}
