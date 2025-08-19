package X;

import Y.ATListenerS634S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.panel.TeenAlbumFeedPanel;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.playcontrol.TeenAlbumPlayControlContext;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.viewholder.TeenAlbumFeedViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k11, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307320k11 extends AbstractC1307410k1A {
    public final ConstraintLayout LIZJ;
    public final LottieAnimationView LIZLLL;
    public final C1307340k13 LJ;

    @Override // X.AbstractC1307410k1A
    public final void LIZIZ() {
        ConstraintLayout constraintLayout;
        if (this.LIZLLL != null && (constraintLayout = this.LIZJ) != null) {
            constraintLayout.animate().alpha(1.0f).setDuration(150L).withStartAction(new Runnable() { // from class: X.0k12
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ.setVisibility(0);
                    this.a.LIZLLL.setRepeatCount(4);
                    C1307320k11 c1307320k11 = this.a;
                    c1307320k11.LIZLLL.addAnimatorListener(c1307320k11.LJ);
                    this.a.LIZLLL.playAnimation();
                }
            }).start();
            Function1<? super Boolean, Unit> function1 = C0WDN.LIZ;
            if (function1 != null) {
                function1.invoke(Boolean.TRUE);
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.LIZJ, new ATListenerS634S0100000_28(this, 7));
        }
    }

    public final void LIZJ() {
        ConstraintLayout constraintLayout = this.LIZJ;
        if (constraintLayout != null && constraintLayout.getVisibility() == 0) {
            this.LIZJ.setVisibility(8);
            LottieAnimationView lottieAnimationView = this.LIZLLL;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
            Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp(AppContextManager.INSTANCE.getApplicationContext(), "teen_album", 0);
            Intrinsics.checkNotNullExpressionValue(kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp, "getRepoFromSp(...)");
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoFromSp.storeBoolean("album_control_new_guide", false);
            Function1<? super Boolean, Unit> function1 = C0WDN.LIZ;
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0k13] */
    public C1307320k11(TeenAlbumPlayControlContext playControlContext) {
        super(playControlContext);
        Intrinsics.checkNotNullParameter(playControlContext, "playControlContext");
        TeenAlbumFeedPanel teenAlbumFeedPanel = playControlContext.LIZ;
        this.LIZJ = teenAlbumFeedPanel.v;
        this.LIZLLL = teenAlbumFeedPanel.w;
        this.LJ = new AnimatorListenerAdapter() { // from class: X.0k13
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZJ();
            }
        };
    }

    @Override // X.AbstractC1307410k1A
    public final void LIZ(C1307460k1F event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 101) {
            TeenAlbumFeedViewHolder teenAlbumFeedViewHolderLIZJ = this.LIZ.LIZJ();
            if (teenAlbumFeedViewHolderLIZJ != null) {
                teenAlbumFeedViewHolderLIZJ.A.LIZ();
                teenAlbumFeedViewHolderLIZJ.LJJIII();
            }
            TeenAlbumPlayControlContext teenAlbumPlayControlContext = this.LIZ;
            teenAlbumPlayControlContext.LIZ((AbstractC1307410k1A) teenAlbumPlayControlContext.LJII.getValue());
            this.LIZ.LIZLLL();
        }
    }
}
