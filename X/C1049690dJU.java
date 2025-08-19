package X;

import Y.ATListenerS630S0100000_24;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewStub;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.lottie.LottieComposition;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0dJU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049690dJU extends AbstractC19823812aX<View> {
    public final String b = "CommentPinchGuideKeva";

    @Override // com.bytedance.ies.popviewmanager.BasePopViewTask, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(context, "context");
        C1061010dbk c1061010dbk = new C1061010dbk();
        String repoName = this.b;
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        c1061010dbk.LIZ = repoName;
        c1061010dbk.LIZJ(1);
        C1061020dbl.LIZ(c1061010dbk.LIZIZ());
        if (!C1061020dbl.LJII(this.b)) {
            return false;
        }
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        Fragment fragmentFindFragmentByTag = null;
        if (fragmentActivityLIZJ != null && (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) != null) {
            fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("comment_page");
        }
        InterfaceC1049710dJW interfaceC1049710dJW = (InterfaceC1049710dJW) C1056400dUJ.LIZ(InterfaceC1049710dJW.class, fragmentFindFragmentByTag);
        if (interfaceC1049710dJW != null) {
            interfaceC1049710dJW.vX();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentManager supportFragmentManager;
        T tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final LottieAnimationView lottieAnimationView;
        T tInflate;
        View view;
        ViewStub viewStub;
        View view2;
        Intrinsics.checkNotNullParameter(context, "context");
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        if (fragmentActivityLIZJ == null || (supportFragmentManager = fragmentActivityLIZJ.getSupportFragmentManager()) == null) {
            return null;
        }
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("comment_page");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (fragmentFindFragmentByTag != null && (view2 = fragmentFindFragmentByTag.getView()) != null) {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tea);
        } else {
            tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = 0;
        }
        objectRef.element = tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (tCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == 0) {
            if (fragmentFindFragmentByTag != null && (view = fragmentFindFragmentByTag.getView()) != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ebk)) != null) {
                tInflate = viewStub.inflate();
            } else {
                tInflate = 0;
            }
            objectRef.element = tInflate;
        }
        View view3 = (View) objectRef.element;
        if (view3 == null || (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.td__res_0x7f0a7fc7)) == null) {
            return null;
        }
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03YG
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                objectRef.element.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                objectRef.element.setVisibility(8);
            }
        });
        View view4 = (View) objectRef.element;
        if (view4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view4, new ATListenerS630S0100000_24(lottieAnimationView, 23));
        }
        String strLIZ = C2310951FRa.LIZ("commentPinch");
        if (strLIZ != null && strLIZ.length() != 0) {
            C2310951FRa.LIZIZ(strLIZ, new InterfaceC1038570d1Y() { // from class: X.0dJV
                @Override // X.InterfaceC1038570d1Y
                public final void LIZ(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    View view5 = objectRef.element;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                }

                @Override // X.InterfaceC1038570d1Y
                public final void LIZIZ(LottieComposition lottieComposition) {
                    Intrinsics.checkNotNullParameter(lottieComposition, "lottieComposition");
                    LottieAnimationView lottieAnimationView2 = lottieAnimationView;
                    Ref.ObjectRef<View> objectRef2 = objectRef;
                    C1049690dJU c1049690dJU = this;
                    lottieAnimationView2.setImageAssetDelegate(null);
                    lottieAnimationView2.setComposition(lottieComposition);
                    lottieAnimationView2.setRepeatCount(3);
                    lottieAnimationView2.cancelAnimation();
                    View view5 = objectRef2.element;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                    lottieAnimationView2.playAnimation();
                    C1061020dbl.LIZIZ(c1049690dJU.b);
                }
            });
        }
        return objectRef.element;
    }
}
