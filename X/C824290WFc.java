package X;

import Y.ACListenerS57S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WFc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C824290WFc extends PopupWindow {
    public final AbstractC2142408Kt LIZ;
    public long LIZIZ;
    public AnimatorSet LIZJ;
    public AnimatorSet LIZLLL;
    public final List<Animator> LJ;
    public final List<Animator> LJFF;
    public C0WD3 LJI;
    public String LJII;
    public final RunnableC824300WFd LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public CaptionDismissReason LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    public final void LIZJ() {
        AnimatorSet animatorSet;
        AnimatorSet animatorSet2;
        if (this.LJIIIZ) {
            ThreadUtils.LIZ(this.LJIIIIZZ);
        }
        AnimatorSet animatorSet3 = this.LIZJ;
        if (animatorSet3 != null && animatorSet3.isRunning() && (animatorSet2 = this.LIZJ) != null) {
            animatorSet2.cancel();
        }
        AnimatorSet animatorSet4 = this.LIZLLL;
        if (animatorSet4 != null && animatorSet4.isRunning() && (animatorSet = this.LIZLLL) != null) {
            animatorSet.cancel();
        }
        this.LIZJ = null;
        this.LIZLLL = null;
        LIZLLL();
    }

    public final void LIZLLL() {
        if (!this.LJIIJJI) {
            ((ArrayList) this.LJFF).clear();
            ((ArrayList) this.LJ).clear();
            this.LIZJ = null;
            this.LIZLLL = null;
            if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
                C851540XLx.LIZ(this);
            }
            super.dismiss();
            C0WD3 c0wd3 = this.LJI;
            if (c0wd3 != null) {
                c0wd3.LIZIZ(this.LJIIL, this.LJII);
            }
            this.LJIIJJI = true;
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        AnimatorSet animatorSet;
        if (this.LJIIJ) {
            this.LJIIL = CaptionDismissReason.AUTO_DISMISS;
            return;
        }
        if (this.LJIIIZ) {
            ThreadUtils.LIZ(this.LJIIIIZZ);
        }
        AnimatorSet animatorSet2 = this.LIZJ;
        if (animatorSet2 != null && animatorSet2.isRunning() && (animatorSet = this.LIZJ) != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.LIZLLL = animatorSet3;
        animatorSet3.playTogether(this.LJFF);
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new C824320WFf(this));
        animatorSet3.start();
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0WFd] */
    public C824290WFc(AbstractC2142408Kt captionView) {
        Intrinsics.checkNotNullParameter(captionView, "captionView");
        this.LIZ = captionView;
        this.LIZIZ = 5000L;
        this.LJ = new ArrayList();
        this.LJFF = new ArrayList();
        this.LJIIIIZZ = new Runnable() { // from class: X.0WFd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C824290WFc c824290WFc = this.a;
                c824290WFc.LJIIJ = true;
                c824290WFc.LJIIL = CaptionDismissReason.AUTO_DISMISS;
                AnimatorSet animatorSet = new AnimatorSet();
                c824290WFc.LIZLLL = animatorSet;
                animatorSet.playTogether(c824290WFc.LJFF);
                TimonTransmit.android_animation_Animator_addListener(animatorSet, new C824320WFf(c824290WFc));
                animatorSet.start();
            }
        };
        this.LJIIL = CaptionDismissReason.OTHER;
        this.LJIILIIL = true;
        this.LJIILJJIL = true;
        setAnimationStyle(0);
        FrameLayout frameLayout = new FrameLayout(captionView.getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        frameLayout.addView(captionView);
        setContentView(frameLayout);
        setWidth(captionView.getCaptionEndWidth());
        setHeight(captionView.getCaptionHeight());
        captionView.setOnCloseClickListener(new ACListenerS57S0100000_20(this, 205));
        captionView.setOnCaptionClickListener(new ACListenerS57S0100000_20(this, 206));
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C824290WFc.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZJ = animatorSet;
        animatorSet.playTogether(this.LJ);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C824310WFe(this));
        animatorSet.start();
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C824290WFc.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        AnimatorSet animatorSet = new AnimatorSet();
        this.LIZJ = animatorSet;
        animatorSet.playTogether(this.LJ);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new C824310WFe(this));
        animatorSet.start();
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
