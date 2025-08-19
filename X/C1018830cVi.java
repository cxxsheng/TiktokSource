package X;

import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.TranslateAnimation;
import android.widget.FrameLayout;
import android.widget.ViewSwitcher;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0cVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1018830cVi extends FrameLayout {
    public final ViewSwitcher a;
    public final DuxTextView b;
    public final SmartImageView c;
    public final DuxTextView d;
    public final SmartImageView e;
    public List<C958580awX> f;
    public int g;
    public final HandlerC1018840cVj h;

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(this.h, null);
    }

    public final int LIZ(int i) {
        int size;
        List<C958580awX> list = this.f;
        int size2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (i >= size) {
            List<C958580awX> list2 = this.f;
            if (list2 != null) {
                size2 = list2.size();
            }
            return i - size2;
        }
        return i;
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.headimage.v.poi198.MarqueePointView", "com_bytedance_locallife_pdp_headimage_view_point_MarqueePointView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setVO(List<C958580awX> list) {
        int size;
        C958580awX c958580awX;
        if (list != null && list.size() > 0) {
            if (list != null) {
                size = list.size();
            } else {
                size = 0;
            }
            if (size == 1) {
                setVisibility(0);
                if (list != null && (c958580awX = list.get(0)) != null) {
                    LIZIZ(this.c, this.b, c958580awX);
                    return;
                }
                return;
            }
            setVisibility(0);
            this.f = list;
            HandlerC1018840cVj handlerC1018840cVj = this.h;
            Message messageObtain = Message.obtain();
            messageObtain.what = 1;
            handlerC1018840cVj.sendMessage(messageObtain);
            return;
        }
        setVisibility(8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1018830cVi(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0cVj
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int i;
                int i2;
                C958580awX c958580awX;
                C958580awX c958580awX2;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    final C1018830cVi c1018830cVi = this.r;
                    if (c1018830cVi.a.getDisplayedChild() == 0) {
                        i2 = c1018830cVi.g;
                        i = i2 + 1;
                    } else {
                        i = c1018830cVi.g;
                        i2 = i + 1;
                    }
                    List<C958580awX> list = c1018830cVi.f;
                    if (list != null && (c958580awX2 = list.get(c1018830cVi.LIZ(i2))) != null) {
                        C1018830cVi.LIZIZ(c1018830cVi.c, c1018830cVi.b, c958580awX2);
                    }
                    List<C958580awX> list2 = c1018830cVi.f;
                    if (list2 != null && (c958580awX = list2.get(c1018830cVi.LIZ(i))) != null) {
                        C1018830cVi.LIZIZ(c1018830cVi.e, c1018830cVi.d, c958580awX);
                    }
                    TimonTransmit.android_view_View_post(c1018830cVi, new Runnable() { // from class: X.0cVk
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c1018830cVi.a.showNext();
                            C1018830cVi c1018830cVi2 = c1018830cVi;
                            c1018830cVi2.g = c1018830cVi2.LIZ(c1018830cVi2.g + 1);
                        }
                    });
                    Message messageObtain = Message.obtain();
                    messageObtain.what = 1;
                    sendMessageDelayed(messageObtain, 2000L);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "MarqueePointView_<init>_animationHandler");
        this.h = (HandlerC1018840cVj) transmitHandler;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d21a1, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4sr_res_0x7f0ac79d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.view_switcher)");
        ViewSwitcher viewSwitcher = (ViewSwitcher) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = viewSwitcher;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.isq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.first_text)");
        this.b = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xk5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.second_text)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.irv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.first_image)");
        this.c = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xkb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.second_image)");
        this.e = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        TranslateAnimation translateAnimation = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 1.0f, 2, 0.0f);
        translateAnimation.setDuration(500L);
        viewSwitcher.setInAnimation(translateAnimation);
        TranslateAnimation translateAnimation2 = new TranslateAnimation(0, 0.0f, 0, 0.0f, 2, 0.0f, 2, -1.0f);
        translateAnimation2.setDuration(500L);
        viewSwitcher.setOutAnimation(translateAnimation2);
    }

    public static void LIZIZ(SmartImageView imageView, DuxTextView textView, C958580awX vo) {
        Intrinsics.checkNotNullParameter(imageView, "imageView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(vo, "vo");
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) vo.LIZ());
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.cornersRadius(C1906080zal.LIZIZ(7));
        lightenImageRequestBuilderLoad.circle(builder.build());
        lightenImageRequestBuilderLoad.into(imageView);
        lightenImageRequestBuilderLoad.display();
        textView.setText(vo.LIZIZ());
    }
}
