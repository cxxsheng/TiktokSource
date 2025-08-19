package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.05lv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1491605lv extends FrameLayout implements InterfaceC1156830g6I {
    public View a;
    public View b;
    public boolean c;

    @Override // X.InterfaceC1156830g6I
    public ViewGroup getView() {
        return this;
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnCloseClickListener(View.OnClickListener onClickListener) {
    }

    @Override // X.InterfaceC1156830g6I
    public final void showCloseBtn() {
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissLoadingView() {
        View view = this.a;
        if (view != null && !this.c) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void dismissRetryView() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowRetryView() {
        View view = this.b;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1156830g6I
    public final void showLoadingView() {
        View view = this.a;
        if (view != null && !this.c) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final void showRetryView() {
        View view = this.b;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC1156830g6I
    public final boolean isShowLoadingView() {
        View view = this.a;
        if (view == null || this.c || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1156830g6I
    public void setOnRetryClickListener(View.OnClickListener onClickListener) {
        View view = this.b;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, onClickListener);
        }
    }

    public C1491605lv(Context context) {
        super(context);
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d235a, this);
        this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.loading_view);
        this.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.u___res_0x7f0a8b5e);
        this.c = LuckyCatConfigManager.getInstance().isHideContainerLoadingView();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ug.sd.lu.im.bro1.we.ErrorView", "com_bytedance_ug_sdk_luckycat_impl_browser_webview_ErrorView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
