package X;

import O.O;
import android.content.Context;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.comment.services.CommentDependService;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.CommentDependServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dM0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051250dM0 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        CommentDependService.Companion.getClass();
        if (!CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).needBindMobile() || CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getBindPhoneForCommentAB() != 30) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void LIZ(final Context context, final InterfaceC1051300dM5 publishAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(publishAction, "publishAction");
        CommentDependService.Companion.getClass();
        if (!CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).needBindMobile()) {
            publishAction.LIZ();
            return;
        }
        int bindPhoneForCommentAB = CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).getBindPhoneForCommentAB();
        if (bindPhoneForCommentAB != 10) {
            if (bindPhoneForCommentAB != 30) {
                if (bindPhoneForCommentAB != 40) {
                    if (bindPhoneForCommentAB != 20) {
                        if (bindPhoneForCommentAB != 21) {
                            if (SharePrefCache.inst().getIsFirstPublishComment()) {
                                SharePrefCache.inst().setIsFirstPublishComment(false);
                                CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createDialogForComment(context, R.string.__res_0x7f110deb, new Runnable() { // from class: X.0dM4
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        publishAction.LIZ();
                                    }
                                });
                                return;
                            } else {
                                publishAction.LIZ();
                                return;
                            }
                        }
                        if (SharePrefCache.inst().getIsFirstPublishComment()) {
                            SharePrefCache.inst().setIsFirstPublishComment(false);
                            CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createDialogForComment(context, R.string.__res_0x7f110deb, new Runnable() { // from class: X.0dM2
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    publishAction.LIZ();
                                }
                            });
                            return;
                        } else {
                            publishAction.LIZ();
                            return;
                        }
                    }
                    SharePrefCache.inst().setIsFirstPublishComment(false);
                    CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createDialogForComment(context, R.string.__res_0x7f110deb, new Runnable() { // from class: X.0dM1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            publishAction.LIZ();
                        }
                    });
                    return;
                }
                CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createDialogForComment(context, R.string.__res_0x7f110deb, new Runnable() { // from class: X.08HX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Context context2 = context;
                        DmtToast.makeNegativeToast(context2, context2.getString(R.string.__res_0x7f111649)).show();
                        User curUser = AccountProxyService.userService().getCurUser();
                        if (curUser != null) {
                            CrashlyticsWrapper.log("comment_failed", O.C("user id = ", curUser.getUid(), " first comment = ", Boolean.valueOf(SharePrefCache.inst().getIsFirstPublishComment()), " failed reason = 用户拒绝绑定 bind phone = ", curUser.getBindPhone()));
                        }
                    }
                });
                return;
            }
            CommentDependServiceImpl.createCommentDependServicebyMonsterPlugin(false).createDialogForComment(context, R.string.__res_0x7f110deb, new Runnable() { // from class: X.0dM3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    publishAction.LIZ();
                }
            });
            return;
        }
        publishAction.LIZ();
    }
}
