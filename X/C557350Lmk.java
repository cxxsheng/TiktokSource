package X;

import Y.ACListenerS40S0100000_2;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Lmk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C557350Lmk {
    public View LIZ;
    public boolean LIZIZ;

    public final void LIZIZ() {
        View view = this.LIZ;
        if (view != null && view.getVisibility() == 0) {
            LIZ();
        }
    }

    public final void LIZ() {
        if (this.LIZIZ) {
            return;
        }
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.LIZ, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(300L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Lml
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ = true;
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                C557350Lmk c557350Lmk = this.a;
                c557350Lmk.LIZIZ = false;
                View view = c557350Lmk.LIZ;
                if (view != null) {
                    view.setVisibility(8);
                }
            }
        });
        objectAnimatorOfFloat.start();
    }

    public final void LIZJ() {
        TextView textView;
        TextView textView2;
        StringBuilder sb = StringBuilderCache.get();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        sb.append(platformAbility.getAccount().getCurUserId());
        sb.append('_');
        sb.append("is_first_show_guide");
        String strRelease = StringBuilderCache.release(sb);
        Keva repo = Keva.getRepo("video_publish_guide_repo");
        int i = repo.getInt(strRelease, 0);
        if (i < 1) {
            repo.storeInt(strRelease, i + 1);
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                if (this.LIZ == null) {
                    View viewInflate = LayoutInflater.from(topActivity).inflate(R.layout.__res_0x7f0d1be4, (ViewGroup) null);
                    if (viewInflate != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kes), new ACListenerS40S0100000_2(this, 4698));
                    } else {
                        viewInflate = null;
                    }
                    this.LIZ = viewInflate;
                    if (viewInflate != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.hgx)) != null) {
                        textView2.setText(platformAbility.getBrand().getString(R.string.__res_0x7f114b6d, (Map<String, String>) null));
                    }
                    View view = this.LIZ;
                    if (view != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.u6__res_0x7f0a8abe)) != null) {
                        textView.setText(platformAbility.getBrand().getString(R.string.__res_0x7f1146b2, (Map<String, String>) null));
                    }
                }
                View view2 = this.LIZ;
                if (view2 != null) {
                    ((ViewGroup) topActivity.findViewById(android.R.id.content)).addView(view2);
                }
            }
        }
    }
}
