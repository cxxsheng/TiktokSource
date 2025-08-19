package X;

import Y.ACListenerS48S0100000_11;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.launch.MiniAppLaunchConfig;
import com.tt.miniapp.view.lift.LiftLayout;
import com.tt.miniapp.view.refresh.SwipeSizeDetectLayout;
import defpackage.v2;

/* renamed from: X.0J0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C489340J0v extends C489600J1v {
    public final BdpAppContext b;
    public ViewGroup c;
    public LiftLayout d;
    public SwipeSizeDetectLayout e;
    public final C489610J1w f;
    public final MiniAppLaunchConfig g;

    @Override // com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout
    public int getShadowHeight() {
        return this.d.getShadowHeight();
    }

    public void setEnableLift(boolean z) {
        LiftLayout liftLayout = this.d;
        if (liftLayout != null) {
            liftLayout.setEnableLift(z);
        }
    }

    public void setState(int i) {
        this.d.setState(i);
    }

    public void setStateChangeListener(LiftLayout.StateChangeListener stateChangeListener) {
        this.d.setStateChangeListener(stateChangeListener);
    }

    @Override // X.C489600J1v, com.tt.miniapp.base.ui.viewwindow.ViewWindowSlideLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.ui.con.men.it.InteractMenuPage", "com_bytedance_bdp_app_interactgame_biz_ui_container_menu_item_InteractMenuPage_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C489340J0v(BdpAppContext bdpAppContext, C489610J1w c489610J1w) {
        super(bdpAppContext.getApplicationContext(), c489610J1w);
        this.g = MiniAppLaunchConfig.DEFAULT;
        this.b = bdpAppContext;
        this.f = c489610J1w;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1d72, this);
        this.d = (LiftLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.l2n);
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.np__res_0x7f0a5c0b);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS48S0100000_11(this, 30));
        SwipeSizeDetectLayout swipeSizeDetectLayout = (SwipeSizeDetectLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.q80);
        this.e = swipeSizeDetectLayout;
        swipeSizeDetectLayout.setRefreshEnabled(false);
        this.e.setEnabled(false);
    }
}
