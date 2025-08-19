package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.ScreenUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Vc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20572115Vc extends FrameLayout {
    public final C1886380z4z a;
    public final ViewGroup b;
    public ECVideoPlayerView c;
    public final SimpleDraweeView d;
    public final SimpleDraweeView e;
    public final ImageView f;
    public Function3<? super Long, ? super Long, ? super Long, Unit> g;
    public Function1<? super Boolean, Unit> h;
    public int i;
    public int j;

    public final SimpleDraweeView getBlurView() {
        return this.d;
    }

    public final SimpleDraweeView getCoverView() {
        return this.e;
    }

    public final C1886380z4z getImageCallerContext() {
        return this.a;
    }

    public final ImageView getPlayingIcon() {
        return this.f;
    }

    public final ViewGroup getVideoContainer() {
        return this.b;
    }

    public final ECVideoPlayerView getVideoPlayerView() {
        return this.c;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ECVideoPlayerView eCVideoPlayerView = this.c;
        if (eCVideoPlayerView != null) {
            eCVideoPlayerView.stop();
        }
    }

    public final void setVideoPlayerView(ECVideoPlayerView eCVideoPlayerView) {
        this.c = eCVideoPlayerView;
    }

    public final void setPlayListener(Function1<? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.h = listener;
    }

    public final void setPlayProgressListener(Function3<? super Long, ? super Long, ? super Long, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.g = listener;
    }

    public final void setCloseTop(boolean z) {
        if (z) {
            LIZ(-C357840Dtj.LIZIZ(8));
        } else {
            LIZ(C357840Dtj.LIZIZ(Integer.valueOf(this.j)));
        }
    }

    public final void LIZ(int i) {
        FrameLayout.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
            layoutParams2.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.e, layoutParams2);
        }
        ViewGroup.LayoutParams layoutParams4 = this.b.getLayoutParams();
        if ((layoutParams4 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams4) != null) {
            layoutParams.topMargin = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.b, layoutParams);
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.inf91", "com_bytedance_android_shopping_infeed_weights_InFeedProductBannerVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVideoLayout(C15WD item) {
        int iIntValue;
        int iIntValue2;
        int iFloatValue;
        Float f;
        Integer numLIZ;
        Integer numLIZLLL;
        Intrinsics.checkNotNullParameter(item, "item");
        C15WC c15wc = item.LIZLLL;
        if (c15wc != null && (numLIZLLL = c15wc.LIZLLL()) != null) {
            iIntValue = numLIZLLL.intValue();
        } else {
            iIntValue = 0;
        }
        C15WC c15wc2 = item.LIZLLL;
        if (c15wc2 != null && (numLIZ = c15wc2.LIZ()) != null) {
            iIntValue2 = numLIZ.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (this.i == 0) {
            this.i = ScreenUtils.getScreenWidth2Dp();
        }
        if (1 <= iIntValue && iIntValue < iIntValue2) {
            Object objLIZLLL = C357840Dtj.LIZLLL(Integer.valueOf(ScreenUtils.getStatusBarHeightNew()));
            if ((objLIZLLL instanceof Float) && (f = (Float) objLIZLLL) != null && f.floatValue() > 0.0f) {
                iFloatValue = ((int) f.floatValue()) + 44;
            } else {
                iFloatValue = 88;
            }
            this.j = iFloatValue;
            try {
                ViewGroup.LayoutParams layoutParams = this.e.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = C357840Dtj.LIZIZ(Float.valueOf((this.i * iIntValue2) / iIntValue));
                }
                ViewGroup.LayoutParams layoutParams2 = this.b.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = C357840Dtj.LIZIZ(Float.valueOf((this.i * iIntValue2) / iIntValue));
                    return;
                }
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.inf8.wei.inf91", "sevilay", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "";
                }
                ECExceptionMonitor.ensureNotReachHere(message);
                return;
            }
        }
        this.j = 138;
        ViewGroup.LayoutParams layoutParams3 = this.e.getLayoutParams();
        if (layoutParams3 != null) {
            layoutParams3.height = C357840Dtj.LIZIZ(Integer.valueOf(this.i));
        }
        ViewGroup.LayoutParams layoutParams4 = this.b.getLayoutParams();
        if (layoutParams4 != null) {
            layoutParams4.height = C357840Dtj.LIZIZ(Integer.valueOf(this.i));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20572115Vc(Context context, C1886380z4z c1886380z4z) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1886380z4z;
        this.j = 138;
        FrameLayout.inflate(context, R.layout.__res_0x7f0d3448, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b1v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.djl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.e = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zd1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.b = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ph0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
    }
}
