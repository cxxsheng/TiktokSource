package X;

import Y.ACListenerS6S0300000_4;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kP8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322270kP8 extends AbstractC19823812aX<View> {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(final C112J context) throws Throwable {
        InterfaceC1339640kr9 interfaceC1339640kr9;
        FragmentActivity fragmentActivityLIZJ;
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(context, "context");
        Fragment fragmentLJ = context.LJ();
        while (fragmentLJ != 0 && !(fragmentLJ instanceof InterfaceC1339640kr9)) {
            fragmentLJ = fragmentLJ.getParentFragment();
        }
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if ((fragmentLJ instanceof InterfaceC1339640kr9) && (interfaceC1339640kr9 = (InterfaceC1339640kr9) fragmentLJ) != null && (fragmentActivityLIZJ = context.LIZJ()) != null) {
            Fragment fragment = interfaceC1339640kr9.getFragment();
            if (fragment != null) {
                view = fragment.getView();
            } else {
                view = null;
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.x7w);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivityLIZJ), R.layout.__res_0x7f0d1592, viewGroup, false);
                    viewGroup.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.x7u);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        View viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH");
                        if ((viewLJIIJ instanceof View) && viewLJIIJ != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.x7v) != null) {
                            int[] iArr = new int[2];
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewLJIIJ, iArr);
                            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams();
                            layoutParams.width = viewLJIIJ.getMeasuredWidth();
                            layoutParams.height = viewLJIIJ.getMeasuredHeight();
                            if (layoutParams instanceof ConstraintLayout.LayoutParams) {
                                int i = iArr[0];
                                if (i == 0) {
                                    ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                                    layoutParams2.startToStart = 0;
                                    layoutParams2.endToEnd = 0;
                                } else {
                                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i;
                                }
                            }
                            layoutParams.width = viewLJIIJ.getMeasuredWidth();
                            layoutParams.height = viewLJIIJ.getMeasuredHeight();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, layoutParams);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS6S0300000_4(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, context, 88));
                        }
                    }
                }
                FragmentActivity fragmentActivityLIZJ2 = context.LIZJ();
                if (fragmentActivityLIZJ2 != null) {
                    DialogShowingManager.Companion.getInstance(fragmentActivityLIZJ2).setShootGuideShowing(true);
                }
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.0f);
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().alpha(1.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.03nl
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id.x7r);
                        if (lottieAnimationView == null) {
                            return;
                        }
                        lottieAnimationView.loop(true);
                        lottieAnimationView.setImageAssetsFolder("homepage_vertical_guide_images");
                        lottieAnimationView.setAnimation("homepage_vertical_guide.json");
                        lottieAnimationView.playAnimation();
                    }
                }).start();
                TimonTransmit.android_view_View_postDelayed(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.08N6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1322270kP8 c1322270kP8 = this.a;
                        View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                        C112J c112j = context;
                        c1322270kP8.getClass();
                        C1322270kP8.LJFF(view2, c112j);
                    }
                }, 4000L);
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static void LJFF(final View view, C112J c112j) {
        if (view.getVisibility() == 8) {
            return;
        }
        final FragmentActivity fragmentActivityLIZJ = c112j.LIZJ();
        view.animate().alpha(0.0f).setDuration(300L).withEndAction(new Runnable() { // from class: X.0jkL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                view.setVisibility(8);
                FragmentActivity fragmentActivity = fragmentActivityLIZJ;
                if (fragmentActivity != null) {
                    DialogShowingManager.Companion.getInstance(fragmentActivity).setShootGuideShowing(false);
                }
            }
        }).start();
    }
}
