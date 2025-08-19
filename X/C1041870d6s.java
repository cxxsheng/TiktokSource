package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.experiment.FeedQuickCommentExperiment;
import com.ss.android.ugc.aweme.comment.service.CommentPermissionServiceImpl;
import com.ss.android.ugc.aweme.comment.services.ICommentPermissionService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041870d6s {
    @JvmStatic
    public static final boolean LIZJ() {
        if (LIZIZ().getInt("guide_count", 0) >= 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZLLL() {
        Keva kevaLIZIZ = LIZIZ();
        int i = kevaLIZIZ.getInt("guide_count", 0);
        if (i < 1) {
            kevaLIZIZ.storeInt("guide_count", i + 1);
        }
    }

    public static Keva LIZIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_comment_long_press_keva_");
        sb.append(AccountProxyService.userService().getCurUserId());
        Keva repo = Keva.getRepo(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        return repo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v17, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ(Aweme aweme) {
        ICommentPermissionService iCommentPermissionServiceLIZIZ;
        if (((Number) FeedQuickCommentExperiment.LIZ.getValue()).intValue() != 0 && AccountProxyService.userService().isLogin() && aweme != null && !aweme.isAwemeFromXiGua()) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommentPermissionService.class, false);
            if (serviceFromMap != null) {
                iCommentPermissionServiceLIZIZ = (ICommentPermissionService) serviceFromMap;
            } else {
                iCommentPermissionServiceLIZIZ = CommentPermissionServiceImpl.LIZIZ();
            }
            if (iCommentPermissionServiceLIZIZ.LIZ(aweme)) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (!((Boolean) callScope.getCallResult().value).booleanValue()) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }
}
