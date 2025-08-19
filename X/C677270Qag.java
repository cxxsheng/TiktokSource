package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qag, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677270Qag extends FrameLayout {
    public LottieAnimationView a;
    public DuxTextView b;
    public InterfaceC677280Qah c;

    public final InterfaceC677280Qah getAnimationCallBack() {
        return this.c;
    }

    public final LottieAnimationView getAnimationView() {
        return this.a;
    }

    public final DuxTextView getTextView() {
        return this.b;
    }

    public final void setAnimationCallBack(InterfaceC677280Qah interfaceC677280Qah) {
        this.c = interfaceC677280Qah;
    }

    public final void setAnimationView(LottieAnimationView lottieAnimationView) {
        this.a = lottieAnimationView;
    }

    public final void setTextView(DuxTextView duxTextView) {
        this.b = duxTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C677270Qag(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3540, this, true);
        this.a = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zl8);
        this.b = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zl__res_0x7f0aa704);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-1, -1));
        setVisibility(8);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        InterfaceC677280Qah interfaceC677280Qah;
        if (motionEvent != null && motionEvent.getAction() == 0 && (interfaceC677280Qah = this.c) != null) {
            interfaceC677280Qah.onTouchDown();
        }
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.ph.de.sli.ui.PinchGuideView", "com_bytedance_ies_ugc_aweme_photos_detail_slides_ui_PinchGuideView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
