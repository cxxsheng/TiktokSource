package X;

import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.container.view.RadiusFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupDialog;
import com.bytedance.ies.bullet.service.popup.ui.AbsPopupFragment;
import com.bytedance.ies.bullet.service.popup.ui.primary.PrimaryDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1540150q4Y extends AbstractC1540160q4Z {
    public abstract int LJIIJJI();

    @Override // X.AbstractC1540160q4Z
    public final void LIZIZ() {
        Dialog dialog = this.LIZ.getDialog();
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJI() {
        Dialog dialog = this.LIZ.getDialog();
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final void LJIIJ() {
        Dialog dialog = this.LIZ.getDialog();
        if (dialog != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        }
    }

    @Override // X.AbstractC1540160q4Z
    public final AbsPopupDialog LJIIIIZZ() {
        Context contextRequireContext = this.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "fragment.requireContext()");
        return new PrimaryDialog(contextRequireContext);
    }

    @Override // X.AbstractC1540160q4Z
    public final void LIZ() {
        RadiusFrameLayout radiusFrameLayout;
        FrameLayout.LayoutParams layoutParams;
        int iLJII;
        if (this.LIZ.isContainerViewInitialized() && (radiusFrameLayout = (RadiusFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZ.getPopupContainerView(), R.id.csr)) != null) {
            ViewGroup.LayoutParams layoutParams2 = radiusFrameLayout.getLayoutParams();
            layoutParams2.width = this.LIZ.getConfig().getWidth();
            layoutParams2.height = this.LIZ.getConfig().getHeight();
            radiusFrameLayout.setRadius(LJ());
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.LIZ.getAct().getWindow());
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "fragment.act.window.decorView");
            if ((GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & 4) == 0 && !this.LIZ.getConfig().getHideStatusBar() && this.LIZ.getConfig().getHeightPercent() == 100) {
                try {
                    iLJII = BulletDeviceUtils.INSTANCE.LJII(this.LIZ.getAct());
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ie.bul.se.po.ui.pri40.pri41", "gstabarhe", "java/lang/Throwable", ProfileManager.VERSION);
                    Object objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                    Result.m1869exceptionOrNullimpl(objCreateFailure);
                    iLJII = 0;
                }
                radiusFrameLayout.setPadding(0, iLJII, 0, 0);
            }
            ViewGroup.LayoutParams layoutParams3 = radiusFrameLayout.getLayoutParams();
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams.gravity = LJIIJJI();
            }
            if (this.LIZ.getConfig().getUniformStyleAdapter()) {
                radiusFrameLayout.requestLayout();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1540150q4Y(AbsPopupFragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }
}
