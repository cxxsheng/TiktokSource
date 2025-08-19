package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.book.book.comment.CommentDialogFragment;
import com.bytedance.ies.ugc.aweme.book.book.model.BookDetailParams;
import com.bytedance.ies.ugc.aweme.book.book.vm.LearningBookDetailViewModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Eh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19254410Eh {
    public static boolean LIZ(Context context, C10EA commentConfig, LearningBookDetailViewModel learningBookDetailViewModel) {
        Object objCreateFailure;
        String enterFrom;
        String enterMethod;
        Intrinsics.checkNotNullParameter(commentConfig, "commentConfig");
        FragmentActivity fragmentActivityTryAsFragmentActivity = ObjectExtKt.tryAsFragmentActivity(context);
        if (fragmentActivityTryAsFragmentActivity == null || fragmentActivityTryAsFragmentActivity.isFinishing()) {
            return false;
        }
        if (!AccountProxyService.userService().isLogin()) {
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            BookDetailParams bookDetailParams = commentConfig.LIZ;
            String str = "";
            if (bookDetailParams == null || (enterFrom = bookDetailParams.getEnterFrom()) == null) {
                enterFrom = "";
            }
            BookDetailParams bookDetailParams2 = commentConfig.LIZ;
            if (bookDetailParams2 != null && (enterMethod = bookDetailParams2.getEnterMethod()) != null) {
                str = enterMethod;
            }
            AccountProxyService.showLogin(currentActivity, enterFrom, str, null);
            return false;
        }
        CommentService.LIZ.getClass();
        if (CommentServiceImpl.LLLL().LJIJJLI(context)) {
            return false;
        }
        try {
            CommentDialogFragment commentDialogFragment = new CommentDialogFragment();
            commentDialogFragment.setConfig(commentConfig);
            commentDialogFragment.setDetailViewModel(learningBookDetailViewModel);
            commentDialogFragment.show(fragmentActivityTryAsFragmentActivity.getSupportFragmentManager(), "CommentDialogFragment");
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.boo.boo.com4.com335", "s", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        return Result.m1873isSuccessimpl(objCreateFailure);
    }
}
