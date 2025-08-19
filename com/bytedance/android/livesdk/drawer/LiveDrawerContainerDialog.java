package com.bytedance.android.livesdk.drawer;

import X.C071K;
import X.C071L;
import X.C07F3;
import X.C1503405np;
import X.C1621630sBy;
import X.C1956807el;
import X.C1EL6;
import X.C1EL7;
import X.C1ELE;
import X.C935140aKj;
import X.InterfaceC1578305zu;
import Y.AUListenerS228S0100000_46;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DigHoleScreenUtil;
import com.bytedance.android.live.core.widget.BaseDialogFragment;
import com.bytedance.android.live.performance.api.IPerfToolsService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveDrawerContainerDialog extends BaseDialogFragment implements InterfaceC1578305zu, C1ELE {
    public static final C1EL6 Companion = new Object() { // from class: X.1EL6
    };
    public boolean clickClose;
    public boolean drawerClosed;
    public Bundle drawerFeedArgs;
    public boolean lastFling;
    public DataCenter mDataCenter;
    public List<? extends DrawerLayout.DrawerListener> mListeners;
    public Fragment mPanelFragment;
    public RelativeLayout mSearchInputContainer;
    public C1EL7 presenter;
    public View rootView;
    public boolean statusBarAdaptForDouyin;
    public final float PANEL_PADDING_DP = 50.0f;
    public final float PANEL_PADDING_DP_12 = 12.0f;
    public final float NEW_INDICATOR_PADDING = 8.0f;
    public final String DEFAULT_SEARCH = "search";
    public final int ITEM_TAB_TYPE_APPOINTMENT = 5;

    public final List<DrawerLayout.DrawerListener> getMListeners() {
        return this.mListeners;
    }

    public final float getNEW_INDICATOR_PADDING() {
        return this.NEW_INDICATOR_PADDING;
    }

    public final float getPANEL_PADDING_DP_12() {
        return this.PANEL_PADDING_DP_12;
    }

    @Override // X.InterfaceC1578305zu, X.C1ELE
    public void closeContainer() {
        dismissAllowingStateLoss();
        IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
    }

    @Override // X.InterfaceC1578305zu
    public boolean isDialogShowing() {
        if (!isAdded() && !isShowing()) {
            return false;
        }
        return true;
    }

    @Override // X.C1ELE
    public boolean isDrawerShowing() {
        View view = this.rootView;
        if (view == null || view.getX() >= C1621630sBy.LJJI()) {
            return false;
        }
        return true;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        String str;
        super.dismissAllowingStateLoss();
        C07F3.LIZLLL().LJFF();
        if (!this.drawerClosed) {
            if (this.clickClose) {
                str = "click";
            } else {
                str = "pull";
            }
            C1956807el.LIZ(str);
            this.drawerClosed = true;
            this.clickClose = false;
        }
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment
    public boolean onBackPressed() {
        LiveDrawerLayout liveDrawerLayout;
        LiveDrawerLayout liveDrawerLayout2;
        C1EL7 c1el7 = this.presenter;
        if (c1el7 == null || (liveDrawerLayout = c1el7.LJII) == null) {
            return false;
        }
        Intrinsics.checkNotNull(liveDrawerLayout);
        if (!ViewCompat.isAttachedToWindow(liveDrawerLayout) || (liveDrawerLayout2 = c1el7.LJII) == null || !liveDrawerLayout2.isDrawerOpen(8388613)) {
            return false;
        }
        LiveDrawerLayout liveDrawerLayout3 = c1el7.LJII;
        if (liveDrawerLayout3 != null) {
            liveDrawerLayout3.closeDrawer(8388613);
        }
        return true;
    }

    public final void setMListeners(List<? extends DrawerLayout.DrawerListener> list) {
        this.mListeners = list;
    }

    @Override // X.InterfaceC1578305zu
    public void translate(float f) {
        View view = this.rootView;
        if (view != null) {
            view.setX(view.getX() - f);
        }
    }

    private final float constraintValue(float f) {
        float fLJJI = C1621630sBy.LJJI();
        if (f < 0.0f) {
            return 0.0f;
        }
        if (f <= fLJJI) {
            return f;
        }
        return fLJJI;
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 8);
            window.setAttributes(attributes);
        }
        dialogOnCreateDialog.setCanceledOnTouchOutside(false);
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f12093f);
        Context context = getContext();
        FragmentActivity activity = getActivity();
        FragmentManager childFragmentManager = getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.presenter = new C1EL7(context, activity, childFragmentManager, this.mDataCenter, this.mListeners, this.drawerFeedArgs, this);
    }

    @Override // X.InterfaceC1578305zu
    public void show(Activity activity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && fragmentActivity.getSupportFragmentManager().findFragmentByTag("LiveDrawerContainerDialog") == null) {
            showNow(fragmentActivity.getSupportFragmentManager(), "LiveDrawerContainerDialog");
            C07F3.LIZLLL().LIZ();
            IPerfToolsService iPerfToolsService = C935140aKj.LIZ;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            window = dialog.getWindow();
        } else {
            window = null;
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            Intrinsics.checkNotNull(window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
            window.setLayout(-1, -1);
            return;
        }
        if (window == null) {
            return;
        }
        C071K.LIZJ.LIZ();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        window.setLayout(-1, -1);
        if (getActivity() == null || !DigHoleScreenUtil.LIZIZ(getActivity(), true, false)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
    }

    @Override // X.InterfaceC1578305zu
    public void continueShow(boolean z) {
        float x;
        Window window;
        String string;
        WindowManager.LayoutParams attributes;
        float x2;
        Window window2;
        Window window3;
        Window window4;
        if (!isAdded()) {
            return;
        }
        if (z) {
            ALogger.d("LiveDrawerContainerDialog", "收到fling事件直接打开抽屉");
            this.lastFling = true;
            Dialog dialog = getDialog();
            if (dialog != null && (window4 = dialog.getWindow()) != null) {
                attributes = window4.getAttributes();
            } else {
                attributes = null;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
                window3.setAttributes(attributes);
            }
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window2 = dialog3.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window2, 8);
            }
            Dialog dialog4 = getDialog();
            if (dialog4 != null) {
                dialog4.setCanceledOnTouchOutside(true);
            }
            View view = this.rootView;
            if (view != null) {
                x2 = view.getX();
            } else {
                x2 = 0.0f;
            }
            startAnimate(x2, 0.0f);
        } else {
            if (this.lastFling) {
                this.lastFling = false;
                return;
            }
            View view2 = this.rootView;
            if (view2 != null) {
                x = view2.getX();
            } else {
                x = 0.0f;
            }
            if (x < C1621630sBy.LJJI() / 2) {
                ALogger.d("LiveDrawerContainerDialog", "continueShow完全打开");
                startAnimate(x, 0.0f);
                Dialog dialog5 = getDialog();
                if (dialog5 != null && (window = dialog5.getWindow()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 8);
                }
                Dialog dialog6 = getDialog();
                if (dialog6 != null) {
                    dialog6.setCanceledOnTouchOutside(true);
                }
            } else {
                ALogger.d("LiveDrawerContainerDialog", "continueShow没到屏幕一半关闭");
                startAnimate(x, C1621630sBy.LJJI());
                dismissAllowingStateLoss();
            }
        }
        Bundle bundle = this.drawerFeedArgs;
        if (bundle == null || (string = bundle.getString("pull_type")) == null) {
            string = "pull";
        }
        C1956807el.LIZIZ(string, null);
    }

    public final Animator startAnimate(float f, float f2) {
        float fConstraintValue = constraintValue(f);
        float fConstraintValue2 = constraintValue(f2);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fConstraintValue, fConstraintValue2);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration((long) ((Math.abs(fConstraintValue2 - fConstraintValue) / C1621630sBy.LJJI()) * 100));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS228S0100000_46(this, 0));
        valueAnimatorOfFloat.start();
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        return valueAnimatorOfFloat;
    }

    /* JADX WARN: Removed duplicated region for block: B:281:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x054a  */
    @Override // com.bytedance.android.live.core.widget.BaseDialogFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r16, android.os.Bundle r17) {
        /*
            Method dump skipped, instructions count: 1388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.drawer.LiveDrawerContainerDialog.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ae7, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @JvmStatic
    public static final LiveDrawerContainerDialog newInstance(List<? extends DrawerLayout.DrawerListener> list, Bundle bundle, DataCenter dataCenter) {
        Companion.getClass();
        LiveDrawerContainerDialog liveDrawerContainerDialog = new LiveDrawerContainerDialog();
        liveDrawerContainerDialog.setMListeners(list);
        liveDrawerContainerDialog.drawerFeedArgs = bundle;
        liveDrawerContainerDialog.mDataCenter = dataCenter;
        return liveDrawerContainerDialog;
    }
}
