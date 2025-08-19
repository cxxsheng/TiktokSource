package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.fund.transfer.widget.TalkbackKeyboardView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import t.TimonTransmit;

/* renamed from: X.1AXS, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AXS {
    public static boolean LIZJ;
    public final boolean LIZ = true;
    public final TalkbackKeyboardView LIZIZ;

    public C1AXS(TalkbackKeyboardView talkbackKeyboardView) {
        this.LIZIZ = talkbackKeyboardView;
    }

    public static boolean LIZ(Context context, final TalkbackKeyboardView talkbackKeyboardView) throws Resources.NotFoundException {
        if (talkbackKeyboardView != null && talkbackKeyboardView.getVisibility() != 8 && talkbackKeyboardView.getAnimation() == null && !LIZJ && talkbackKeyboardView.getVisibility() != 8 && talkbackKeyboardView.getAnimation() == null) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.cj_pay_slide_out_to_bottom_with_bezier);
            if (animationLoadAnimation != null) {
                animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: X.05pU
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        TalkbackKeyboardView talkbackKeyboardView2 = talkbackKeyboardView;
                        talkbackKeyboardView2.setVisibility(8);
                        Job job = talkbackKeyboardView2.d;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        talkbackKeyboardView.clearAnimation();
                    }
                });
                talkbackKeyboardView.startAnimation(animationLoadAnimation);
                return true;
            }
            return true;
        }
        return false;
    }

    public final void LIZIZ(Context context, DmtEditText editText) throws NoSuchMethodException, Resources.NotFoundException, SecurityException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(editText, "editText");
        AhaUtil.Companion.getClass();
        KeyboardUtils.dismissKeyboard(editText);
        try {
            Method method = EditText.class.getMethod("setShowSoftInputOnFocus", Boolean.TYPE);
            Intrinsics.checkNotNullExpressionValue(method, "getMethod(...)");
            method.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, editText, new Object[]{Boolean.FALSE});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.ut.tal", "hisyskey", "java/lang/Exception", ProfileManager.VERSION);
            C559630LqQ.LJI(e, false, false, 14);
        }
        TalkbackKeyboardView talkbackKeyboardView = this.LIZIZ;
        if (talkbackKeyboardView != null && talkbackKeyboardView.getVisibility() != 0) {
            this.LIZIZ.setVisibility(0);
            LIZJ = true;
            TimonTransmit.android_view_View_postDelayed(this.LIZIZ, new Runnable() { // from class: X.1AXU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1AXS.LIZJ = false;
                }
            }, 500L);
            try {
                Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.cj_pay_slide_in_from_bottom_with_bezier);
                if (animationLoadAnimation != null) {
                    this.LIZIZ.startAnimation(animationLoadAnimation);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fun.tra.ut.tal3", "scuskeyani2", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e2, false, false, 14);
            }
        }
    }
}
