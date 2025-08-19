package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.feed.cache.FeedCacheLoader;
import com.ss.android.ugc.aweme.feed.experiment.FeedCacheUserChangeDiscardExp;
import com.ss.android.ugc.aweme.feed.helper.CommentPreloadHelper;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.UnconsumedFeedCacheMultiFeedsConfig;
import com.ss.android.ugc.aweme.feed.plato.business.experience.cache.FirstUnreadFeedHolder;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedListRestoreService;
import com.ss.android.ugc.aweme.feed.plato.business.experience.restore.impl.RecommendFeedRestoreService;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.PlaytimeEvaluatorHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iHZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240700iHZ implements IAccountUserService.IAccountUserChangeListener {
    public static final C1240700iHZ a = new C1240700iHZ();

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final String getListenerTag() {
        return "FeedUserChangeListener";
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserInfoUpdate(User user, User newUser) {
        Intrinsics.checkNotNullParameter(newUser, "newUser");
    }

    public static void LIZ() {
        FeedCacheCenterService.LIZIZ().clearCache("userChange:clearAll");
        if (!((Boolean) FeedCacheUserChangeDiscardExp.LIZ.getValue()).booleanValue()) {
            return;
        }
        FeedCacheLoader.LIZ.getClass();
        FeedCacheLoader.LJIIIIZZ = false;
        synchronized (FeedCacheLoader.LIZJ) {
            FeedCacheLoader.LIZLLL().LIZJ();
        }
        RecommendFeedRestoreService.LJII().LIZ();
        FirstUnreadFeedHolder.LIZ();
        if (UnconsumedFeedCacheMultiFeedsConfig.LIZIZ) {
            RecommendFeedListRestoreService.LJIIIZ().LJI();
        }
        ((ExecutorService) PlaytimeEvaluatorHelper.LJFF.getValue()).submit(new Runnable() { // from class: X.029l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                PlaytimeEvaluatorHelper.LIZJ().clear();
            }
        });
        ILegouBizService.LIZ.getClass();
        ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
        Intrinsics.checkNotNullExpressionValue(iLegouBizServiceLJJIJLIJ, "getService(...)");
        iLegouBizServiceLJJIJLIJ.LJFF();
        C1023200ccl.LIZIZ.LIZ().reset();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogin(User user) {
        LIZ();
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserLogout(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (AccountProxyService.userService().allUidList().isEmpty()) {
            LIZ();
        }
        if (C081500Cc.LIZ == 1) {
            CommentPreloadHelper.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
    public final void onUserSwitched(User oldUser, User newUser) {
        Intrinsics.checkNotNullParameter(oldUser, "oldUser");
        Intrinsics.checkNotNullParameter(newUser, "newUser");
        LIZ();
    }
}
