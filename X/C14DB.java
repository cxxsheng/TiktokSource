package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.ad.feed.bonus.AdBonusLayout;
import com.ss.android.ugc.aweme.feed.model.AdQpons;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14DB, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14DB {
    public final boolean LIZ;
    public final Function1<Integer, Unit> LIZIZ;
    public View LIZJ;
    public Context LIZLLL;
    public Aweme LJ;
    public AwemeRawAd LJFF;
    public AdQpons LJI;
    public AdBonusLayout LJII;
    public final C14DC LJIIIIZZ;
    public final C14DA LJIIIZ;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r7) {
        /*
            Method dump skipped, instructions count: 333
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14DB.LIZ(java.lang.String):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.14DC] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.14DA] */
    public C14DB(boolean z, Function1<? super Integer, Unit> onClick) {
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        this.LIZ = z;
        this.LIZIZ = onClick;
        this.LJIIIIZZ = new Runnable() { // from class: X.14DC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.LIZJ;
                if (view != null) {
                    view.setVisibility(0);
                }
                this.a.LIZ("othershow");
                final C14DB c14db = this.a;
                AdBonusLayout adBonusLayout = c14db.LJII;
                if (adBonusLayout != null) {
                    TimonTransmit.android_view_View_postDelayed(adBonusLayout, new Runnable() { // from class: X.14DD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            AdBonusLayout adBonusLayout2 = c14db.LJII;
                            if (adBonusLayout2 != null) {
                                adBonusLayout2.LIZ();
                            }
                        }
                    }, 500L);
                }
            }
        };
        this.LJIIIZ = new Runnable() { // from class: X.14DA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C14DB c14db = this.a;
                View view = c14db.LIZJ;
                if (view != null) {
                    TimonTransmit.android_view_View_removeCallbacks(view, c14db.LJIIIIZZ);
                }
                final View view2 = this.a.LIZJ;
                if (view2 != null) {
                    view2.animate().alpha(0.0f).setDuration(500L).setListener(new AnimatorListenerAdapter() { // from class: X.03ab
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            view2.setVisibility(8);
                            view2.setAlpha(1.0f);
                        }
                    }).start();
                }
            }
        };
    }
}
