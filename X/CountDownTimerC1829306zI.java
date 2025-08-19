package X;

import android.os.CountDownTimer;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import t.TimonTransmit;

/* renamed from: X.06zI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class CountDownTimerC1829306zI extends CountDownTimer {
    public boolean LIZ;
    public final /* synthetic */ CountDownView LIZIZ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            TimonTransmit.android_view_View_post(this.LIZIZ, new Runnable() { // from class: X.06zJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup = (ViewGroup) this.a.LIZIZ.getParent();
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a.LIZIZ);
                    }
                }
            });
            InterfaceC1830106zQ interfaceC1830106zQ = this.LIZIZ.d;
            if (interfaceC1830106zQ != null) {
                interfaceC1830106zQ.LIZJ();
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        CharSequence text;
        long j2 = j / 1000;
        this.LIZIZ.b.setText(String.valueOf(j2));
        CountDownView countDownView = this.LIZIZ;
        if (countDownView.f) {
            if (this.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("倒计时");
                sb.append((Object) this.LIZIZ.b.getText());
                text = StringBuilderCache.release(sb);
            } else {
                text = countDownView.b.getText();
            }
            this.LIZ = false;
            LiveAccessibilityHelper.LJFF(this.LIZIZ.b, text);
        }
        if (j2 < 2) {
            this.LIZIZ.a.setAnimationListener(new Animation.AnimationListener() { // from class: X.06zL
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a.LIZIZ.setVisibility(8);
                }
            });
        }
        this.LIZIZ.a.reset();
        CountDownView countDownView2 = this.LIZIZ;
        countDownView2.b.startAnimation(countDownView2.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC1829306zI(CountDownView countDownView, long j) {
        super(j, 1000L);
        this.LIZIZ = countDownView;
        this.LIZ = true;
    }
}
