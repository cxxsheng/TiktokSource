package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.core.ui.compliance.button.normal.SplashAdWaveButton;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18bw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21361318bw extends RelativeLayout implements InterfaceC21346718Za {
    public final AbstractC21360818br a;
    public final C18ZN b;
    public SplashAdWaveButton c;
    public C21351818aP d;
    public C21361218bv e;

    @Override // X.C18ZR
    public final boolean LIZIZ() {
        return false;
    }

    @Override // X.C18ZR
    public final void LIZJ() {
    }

    @Override // X.C18ZR
    public final void LJ() {
    }

    @Override // X.C18ZR
    public final void LJFF(int i) {
    }

    @Override // X.C18ZR
    public final void LJII() {
    }

    @Override // X.InterfaceC21346718Za
    public NormalAdButton getCustomView() {
        SplashAdWaveButton splashAdWaveButton = this.c;
        if (splashAdWaveButton != null) {
            splashAdWaveButton.LIZIZ();
            NormalAdButton mAdButton$SplashAd_release = splashAdWaveButton.getMAdButton$SplashAd_release();
            mAdButton$SplashAd_release.c.setVisibility(4);
            mAdButton$SplashAd_release.getIconIv().setVisibility(4);
            return splashAdWaveButton.getMAdButton$SplashAd_release();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        C21369918dK c21369918dK;
        super.onDetachedFromWindow();
        C21361218bv c21361218bv = this.e;
        if (c21361218bv != null && (c21369918dK = (C21369918dK) c21361218bv.f.getValue()) != null) {
            c21369918dK.LIZJ();
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.co.ui.com6.but.nor.ComplianceButtonContainerView", "com_ss_android_ad_splash_core_ui_compliance_button_normal_ComplianceButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21361318bw(Context context, C21359518be styleProvider) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(styleProvider, "styleProvider");
        new LinkedHashMap();
        super(context);
        this.a = styleProvider.LIZLLL;
        this.b = styleProvider.LIZIZ;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new AbstractViewOnTouchListenerC21355118aw() { // from class: X.18bx
            @Override // X.AbstractViewOnTouchListenerC21355118aw
            public final boolean LIZ(MotionEvent event, View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(event, "event");
                C21361218bv c21361218bv = this.b.e;
                if (c21361218bv != null) {
                    c21361218bv.onTouch(v, event);
                    return true;
                }
                return true;
            }
        });
    }
}
