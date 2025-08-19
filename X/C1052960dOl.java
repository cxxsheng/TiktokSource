package X;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.account.service.ILoginService;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLimitCount;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLoginGuideSettings;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentLoginGuideStyle;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentPadEnableSettings;
import com.ss.android.ugc.aweme.comment.experiment.NotLoginCommentUpScrollGuide;
import com.ss.android.ugc.aweme.comment.model.CommentLoginButtonStruct;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dOl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1052960dOl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LJ() {
        return !AccountProxyService.userService().isLogin();
    }

    public static boolean LIZLLL() {
        if (((Boolean) NotLoginCommentUpScrollGuide.LIZ.getValue()).booleanValue() && LJ() && LJII()) {
            return true;
        }
        return false;
    }

    public static boolean LJFF() {
        if (((Number) NotLoginCommentLoginGuideStyle.LIZ.getValue()).intValue() != 0 && LJ() && LJII()) {
            return true;
        }
        return false;
    }

    public static boolean LJII() {
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && !((Boolean) NotLoginCommentPadEnableSettings.LIZ.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    public static int LIZIZ() {
        Lazy lazy = NotLoginCommentLimitCount.LIZ;
        if (((Number) lazy.getValue()).intValue() == 0 || !LJ() || !LJII()) {
            return 0;
        }
        return ((Number) lazy.getValue()).intValue();
    }

    public static void LJI(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        CrashlyticsWrapper.log(4, "comment_log_not_login_comment_manager", message);
    }

    public static void LIZ(List list) {
        if (!(list instanceof Collection) || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof CommentLoginButtonStruct) {
                    return;
                }
            }
        }
        list.add(new CommentLoginButtonStruct());
    }

    public static boolean LIZJ(VideoCommentPageParam videoCommentPageParam, Fragment fragment) {
        NotLoginParam notLoginParam;
        if (videoCommentPageParam == null || (notLoginParam = videoCommentPageParam.getNotLoginParam()) == null || notLoginParam.getCommentLimitCount() <= 0 || !(fragment instanceof CommentListFragment)) {
            return false;
        }
        return true;
    }

    public static void LJIIIIZZ(Context context, String enterMethod, VideoCommentPageParam videoCommentPageParam, final Function0 function0) {
        String enterFrom;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        if (!LJ() || !(context instanceof Activity)) {
            return;
        }
        if (videoCommentPageParam == null || (enterFrom = videoCommentPageParam.getEnterFrom()) == null) {
            enterFrom = "";
        }
        String strLIZIZ = ((C1043490d9U) NotLoginCommentLoginGuideSettings.LIZIZ.getValue()).LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "登录看更多精彩评论";
        }
        ILoginService iLoginServiceLoginService = AccountProxyService.loginService();
        IAccountService.LoginParamBuilder loginParamBuilder = new IAccountService.LoginParamBuilder();
        loginParamBuilder.setActivity((Activity) context);
        Bundle bundle = new Bundle();
        bundle.putString("login_title", strLIZIZ);
        bundle.putString("loginDesc", strLIZIZ);
        bundle.putBoolean("show_half_page", true);
        bundle.putBoolean("login_activity_without_anim", true);
        loginParamBuilder.LIZLLL = bundle;
        loginParamBuilder.setEnterFrom(enterFrom);
        loginParamBuilder.setEnterMethod(enterMethod);
        if (function0 != null) {
            loginParamBuilder.setOnLoginAndLogoutResult(new IAccountService.OnLoginAndLogoutResult() { // from class: X.0dOm
                @Override // com.ss.android.ugc.aweme.account.service.IAccountService.OnLoginAndLogoutResult
                public final void onResult(int i, int i2, Object obj) {
                    if (i2 == 1 && i == 1) {
                        function0.invoke();
                    }
                }
            });
        }
        iLoginServiceLoginService.LIZJ(loginParamBuilder.build());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoginGuide: ");
        sb.append(videoCommentPageParam);
        sb.append(", enterFrom: ");
        sb.append(enterFrom);
        sb.append(", enterMethod: ");
        sb.append(enterMethod);
        LJI(StringBuilderCache.release(sb));
    }
}
