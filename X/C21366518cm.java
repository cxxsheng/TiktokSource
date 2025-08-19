package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.wave.SplashAdCommonWaveButtonView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18cm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366518cm extends AbstractC21365618cd {
    public SplashAdCommonWaveButtonView j;
    public C21366318ck k;
    public int l;

    @Override // X.AbstractC21365618cd
    public int getMiddleHeight() {
        return this.l;
    }

    @Override // X.AbstractC21365618cd
    public final void LJIIJJI() {
        SplashAdCommonWaveButtonView splashAdCommonWaveButtonView = this.j;
        if (splashAdCommonWaveButtonView != null) {
            splashAdCommonWaveButtonView.LIZIZ();
        }
        C049Y shadowView = getShadowView();
        if (shadowView != null) {
            shadowView.setVisibility(8);
        }
    }

    @Override // X.AbstractC21365618cd
    public Map<String, View> getShopStyleViewMap() {
        ImageView storeImageView$style_aweme_release;
        Map<String, View> styleViewMap = getStyleViewMap();
        C21366318ck c21366318ck = this.k;
        if (c21366318ck != null) {
            storeImageView$style_aweme_release = c21366318ck.getStoreImageView$style_aweme_release();
        } else {
            storeImageView$style_aweme_release = null;
        }
        styleViewMap.put("image_view", storeImageView$style_aweme_release);
        return super.getShopStyleViewMap();
    }

    @Override // X.AbstractC21365618cd
    public void setMiddleHeight(int i) {
        this.l = i;
    }

    @Override // X.AbstractC21365618cd, X.C21366018ch, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        if (Boolean.TRUE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(true, motionEvent, this);
                    return true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.but.sto.SplashStoreButtonContainerView", "com_ss_android_ad_splash_goods_button_store_SplashStoreButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21366518cm(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.l = 150;
    }
}
