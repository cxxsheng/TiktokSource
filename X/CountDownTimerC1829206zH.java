package X;

import android.os.CountDownTimer;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import t.TimonTransmit;

/* renamed from: X.06zH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class CountDownTimerC1829206zH extends CountDownTimer {
    public boolean LIZ;
    public final /* synthetic */ Long LIZIZ;
    public final /* synthetic */ CountDownView LIZJ;
    public AsyncContext _async_context;

    @Override // android.os.CountDownTimer
    public final void onFinish() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            TimonTransmit.android_view_View_post(this.LIZJ, new Runnable() { // from class: X.06zK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewGroup viewGroup = (ViewGroup) this.a.LIZJ.getParent();
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a.LIZJ);
                    }
                }
            });
            InterfaceC1830106zQ interfaceC1830106zQ = this.LIZJ.d;
            if (interfaceC1830106zQ != null) {
                interfaceC1830106zQ.LIZJ();
            }
            CountDownView countDownView = this.LIZJ;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.LIZIZ.longValue());
            countDownView.getClass();
            CountDownView.LIZ("livesdk_live_room_countdown_duration", strValueOf);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.os.CountDownTimer
    public final void onTick(long j) {
        CharSequence text;
        long j2 = j / 1000;
        this.LIZJ.b.setText(String.valueOf(j2));
        CountDownView countDownView = this.LIZJ;
        if (countDownView.f) {
            if (this.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("倒计时");
                sb.append((Object) this.LIZJ.b.getText());
                text = StringBuilderCache.release(sb);
            } else {
                text = countDownView.b.getText();
            }
            this.LIZ = false;
            LiveAccessibilityHelper.LJFF(this.LIZJ.b, text);
        }
        if (j2 < 2) {
            this.LIZJ.a.setAnimationListener(new AnimationAnimationListenerC1829806zN(this));
        }
        this.LIZJ.a.reset();
        CountDownView countDownView2 = this.LIZJ;
        countDownView2.b.startAnimation(countDownView2.a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CountDownTimerC1829206zH(CountDownView countDownView, long j, Long l) {
        super(j, 1000L);
        this.LIZJ = countDownView;
        this.LIZIZ = l;
        this.LIZ = true;
    }
}
