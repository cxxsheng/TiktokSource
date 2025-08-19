package X;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.base.widget.round.BackgroundDrawable;
import com.bytedance.android.ui.base.widget.round.RoundLinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS281S0300000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DLg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C341770DLg extends RoundLinearLayout {
    public final Lazy c;
    public final Lazy d;

    private final TextView getLongPressDescView() {
        return (TextView) this.d.getValue();
    }

    public final LottieAnimationView getLottieView() {
        return (LottieAnimationView) this.c.getValue();
    }

    @Override // com.bytedance.android.ui.base.widget.round.RoundLinearLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.f.w.ges.GestureView", "com_bytedance_android_shopping_feed_widget_gesture_GestureView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C341770DLg(final Context context, C340290DFo c340290DFo) {
        BackgroundDrawable backgroundDrawable;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS281S0300000_7(context, this, c340290DFo, 34));
        this.d = LazyKt__LazyJVMKt.lazy(new Function0<TextView>() { // from class: com.bytedance.android.shopping.feed.widget.gesture.GestureView$longPressDescView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextView invoke() {
                Typeface typefaceCreate;
                TextView textView = new TextView(context);
                Context context2 = context;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, new ViewGroup.LayoutParams(-2, -2));
                textView.setGravity(17);
                textView.setIncludeFontPadding(false);
                textView.setText(context2.getString(R.string.__res_0x7f1127ed));
                textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060b07));
                textView.setTextSize(15.0f);
                if (Build.VERSION.SDK_INT >= 28) {
                    typefaceCreate = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
                } else {
                    typefaceCreate = Typeface.DEFAULT_BOLD;
                }
                textView.setTypeface(typefaceCreate);
                return textView;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
        setOrientation(1);
        C337470D4s.LJI(this, true, 16.0f, 16.0f, 16.0f, 16.0f);
        setGravity(17);
        addView(getLottieView());
        addView(getLongPressDescView());
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060b06);
        Drawable background = getBackground();
        if ((background instanceof BackgroundDrawable) && (backgroundDrawable = (BackgroundDrawable) background) != null) {
            backgroundDrawable.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
            backgroundDrawable.invalidate();
        }
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GestureView_<init>");
        transmitHandler.postDelayed(new Runnable() { // from class: X.0DLh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.getLottieView() != null && this.a.getLottieView().isAnimating()) {
                    this.a.getLottieView().cancelAnimation();
                }
            }
        }, PageSessionHandleDelay.DEFAULT);
    }
}
