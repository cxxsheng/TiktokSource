package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.SettingAccessibility2080;
import com.ss.android.ugc.aweme.im.sdk.chat.view.IMBubbleLayout;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0OAz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619380OAz extends PopupWindow {
    public final IMBubbleLayout LIZ;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        getContentView().animate().scaleX(0.5f).scaleY(0.5f).alpha(0.0f).setDuration(150L).setInterpolator(new FastOutLinearInInterpolator()).withEndAction(new Runnable() { // from class: X.0OB0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View contentView = this.a.getContentView();
                contentView.setScaleX(1.0f);
                contentView.setScaleY(1.0f);
                C619380OAz c619380OAz = this.a;
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    C619380OAz.LIZ(c619380OAz);
                    return;
                }
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZ(c619380OAz);
                }
                C619380OAz.LIZ(c619380OAz);
            }
        }).start();
    }

    public static void LIZ(C619380OAz c619380OAz) {
        super.dismiss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C619380OAz(Context context, int i) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        setWidth(-2);
        setHeight(-2);
        setFocusable(SettingAccessibility2080.enable());
        setTouchable(true);
        setOutsideTouchable(true);
        setInputMethodMode(2);
        setAnimationStyle(0);
        setContentView(LayoutInflater.from(context).inflate(i, (ViewGroup) null));
        setBackgroundDrawable(new ColorDrawable(0));
        View contentView = getContentView();
        this.LIZ = contentView != null ? (IMBubbleLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, R.id.plp) : null;
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(final View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZIZ(this, view, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C619380OAz.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        if (view != null) {
            getContentView().setAlpha(0.0f);
            final IMBubbleLayout iMBubbleLayout = this.LIZ;
            if (iMBubbleLayout != null) {
                TimonTransmit.android_view_View_post(iMBubbleLayout, new Runnable() { // from class: X.0OB1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(iMBubbleLayout, iArr);
                        int[] iArr2 = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr2);
                        int width = (iArr2[0] - iArr[0]) + (view.getWidth() / 2);
                        iMBubbleLayout.setExpectArrowX(width);
                        iMBubbleLayout.invalidate();
                        C619380OAz c619380OAz = this;
                        IMBubbleLayout iMBubbleLayout2 = iMBubbleLayout;
                        c619380OAz.getContentView().setPivotX(width + c619380OAz.getContentView().getPaddingStart());
                        if (iMBubbleLayout2.c) {
                            c619380OAz.getContentView().setPivotY(c619380OAz.getContentView().getHeight());
                        } else {
                            c619380OAz.getContentView().setPivotY(0.0f);
                        }
                        View contentView = c619380OAz.getContentView();
                        contentView.setScaleX(0.5f);
                        contentView.setScaleY(0.5f);
                        contentView.setAlpha(0.5f);
                        c619380OAz.getContentView().animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).setDuration(150L).setInterpolator(new FastOutSlowInInterpolator()).start();
                    }
                });
            }
        }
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
