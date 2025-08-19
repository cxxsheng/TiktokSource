package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.view.animation.DecelerateInterpolator;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.discover.ui.NoticeView;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.concurrent.TimeUnit;
import t.TimonTransmit;

/* renamed from: X.11BO, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C11BO {
    public final NoticeView LIZ;
    public final Context LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public final void LIZIZ() {
        KevaSpAopHook.getSharedPreferences(this.LIZIZ, "perfect_user_info", 0).edit().putLong("last_guide_close_time", System.currentTimeMillis()).apply();
    }

    public final boolean LIZJ() {
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null && AccountProxyService.userService().isLogin()) {
            if (TextUtils.isEmpty(curUser.getBindPhone())) {
                if (!SharePrefCache.inst().getHasEnterBindPhone().getCache().booleanValue()) {
                    this.LIZJ = true;
                    return true;
                }
            } else if (curUser.getGender() == 0 || TextUtils.isEmpty(curUser.getBirthday())) {
                if (System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(this.LIZIZ, "perfect_user_info", 0).getLong("last_guide_close_time", 0L) > TimeUnit.DAYS.toMillis(7L)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public C11BO(NoticeView noticeView) {
        this.LIZ = noticeView;
        noticeView.setVisibility(8);
        this.LIZIZ = noticeView.getContext();
    }

    public final void LIZ(boolean z) {
        NoticeView noticeView = this.LIZ;
        if (noticeView != null && this.LIZLLL) {
            this.LIZLLL = false;
            if (z) {
                DecelerateInterpolator decelerateInterpolator = new DecelerateInterpolator(1.0f);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(150L);
                objectAnimatorOfFloat.setInterpolator(decelerateInterpolator);
                TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.11BR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        super.onAnimationEnd(animator);
                        this.a.LIZ.setVisibility(8);
                        this.a.LIZ.setAlpha(1.0f);
                    }
                });
                objectAnimatorOfFloat.start();
            } else {
                noticeView.setVisibility(8);
            }
            if (!this.LIZJ) {
                LIZIZ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, null);
        }
    }
}
