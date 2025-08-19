package X;

import bolts.Task;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.discover.hitrank.RankApi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GZs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421970GZs implements InterfaceC421980GZt {
    public static final C421970GZs LIZ = new C421970GZs();
    public static RankApi LIZIZ;

    public final void LIZ(int i, Aweme aweme) {
        if (!C1351440lAB.LIZIZ.LIZ(i, aweme)) {
            return;
        }
        Intrinsics.checkNotNull(aweme);
        LIZIZ(i, aweme.getAuthor());
    }

    public final void LIZIZ(int i, User user) {
        if (!C1351440lAB.LIZIZ.LIZIZ(i, user)) {
            return;
        }
        Intrinsics.checkNotNull(user);
        LIZJ(i, user.getUid(), user.getSecUid(), null);
    }

    public final void LIZJ(final int i, final String str, final String str2, final List list) {
        if (!AccountProxyService.get().userService().isLogin()) {
            return;
        }
        if (LIZIZ == null) {
            LIZIZ = (RankApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create(CommonConstants.LIZIZ).create(RankApi.class);
        }
        Task.callInBackground(new Callable() { // from class: X.0FxZ
            @Override // java.util.concurrent.Callable
            public final Object call() {
                RankApi rankApi = C421970GZs.LIZIZ;
                Intrinsics.checkNotNull(rankApi);
                return rankApi.finishHitRankTask(str, 1, i, list, str2).get();
            }
        });
    }
}
