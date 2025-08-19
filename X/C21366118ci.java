package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.core.mask.scene.GoodsDisplayTransitAnime$start$4;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.splash.core.ui.button.wave.SplashAdCommonWaveButtonView;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ci, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21366118ci extends AbstractC21365618cd {
    public SplashAdCommonWaveButtonView j;
    public C21366218cj k;
    public int l;

    @Override // X.AbstractC21365618cd
    public int getMiddleHeight() {
        return this.l;
    }

    @Override // X.AbstractC21365618cd
    public final void LJIILL() {
        InterfaceC21355618b1 interfaceC21355618b1;
        C21366218cj c21366218cj = this.k;
        if (c21366218cj != null && (interfaceC21355618b1 = c21366218cj.n) != null) {
            interfaceC21355618b1.stop();
        }
    }

    @Override // X.AbstractC21365618cd
    public final void LJIIJJI() {
        ImageView imageView;
        C049Y shadowView = getShadowView();
        if (shadowView != null) {
            shadowView.setVisibility(8);
        }
        SplashAdCommonWaveButtonView splashAdCommonWaveButtonView = this.j;
        if (splashAdCommonWaveButtonView != null) {
            splashAdCommonWaveButtonView.LIZIZ();
        }
        C21366218cj c21366218cj = this.k;
        if (c21366218cj != null && (imageView = c21366218cj.f4469m) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(c21366218cj.h, imageView);
        }
    }

    @Override // X.AbstractC21365618cd
    public Map<String, View> getShopStyleViewMap() {
        ImageView shopImageView$style_aweme_release;
        Map<String, View> styleViewMap = getStyleViewMap();
        C21366218cj c21366218cj = this.k;
        if (c21366218cj != null) {
            shopImageView$style_aweme_release = c21366218cj.getShopImageView$style_aweme_release();
        } else {
            shopImageView$style_aweme_release = null;
        }
        styleViewMap.put("image_view", shopImageView$style_aweme_release);
        return super.getShopStyleViewMap();
    }

    @Override // X.AbstractC21365618cd
    public void setMiddleHeight(int i) {
        this.l = i;
    }

    @Override // X.AbstractC21365618cd
    public final void LJIILJJIL(GoodsDisplayTransitAnime$start$4.AnonymousClass2 gifListener) {
        Intrinsics.checkNotNullParameter(gifListener, "gifListener");
        C21366218cj c21366218cj = this.k;
        if (c21366218cj != null) {
            c21366218cj.o = gifListener;
            InterfaceC21355618b1 interfaceC21355618b1 = c21366218cj.n;
            if (interfaceC21355618b1 != null) {
                interfaceC21355618b1.start();
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.ad.spl.goo.but.goo.SplashGoodsButtonContainerView", "com_ss_android_ad_splash_goods_button_goods_SplashGoodsButtonContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return true;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C21366118ci(Context context, C21359518be complianceStyleProviderWrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(complianceStyleProviderWrapper, "complianceStyleProviderWrapper");
        new LinkedHashMap();
        super(context, complianceStyleProviderWrapper);
        this.l = 152;
    }
}
