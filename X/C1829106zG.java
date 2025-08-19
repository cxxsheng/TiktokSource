package X;

import Y.ARunnableS342S0100000_3;
import android.view.animation.Animation;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.widget.CountDownView;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import t.TimonTransmit;

/* renamed from: X.06zG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1829106zG implements Observer<Long> {
    public final /* synthetic */ long a;
    public final /* synthetic */ CountDownView b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Long d;
    public final /* synthetic */ CountDownView e;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        CountDownView countDownView = this.e;
        countDownView.getClass();
        TimonTransmit.android_view_View_post(countDownView, new ARunnableS342S0100000_3(countDownView, 42));
        InterfaceC1830106zQ interfaceC1830106zQ = countDownView.d;
        if (interfaceC1830106zQ != null) {
            interfaceC1830106zQ.LIZJ();
        }
        Disposable disposable = countDownView.g;
        if (disposable != null) {
            disposable.dispose();
            countDownView.g = null;
        }
        if (this.c) {
            CountDownView countDownView2 = this.e;
            String strValueOf = String.valueOf(System.currentTimeMillis() - this.d.longValue());
            countDownView2.getClass();
            CountDownView.LIZ("livesdk_live_room_countdown_duration", strValueOf);
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.e.g = disposable;
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        CountDownView countDownView = this.e;
        countDownView.getClass();
        TimonTransmit.android_view_View_post(countDownView, new ARunnableS342S0100000_3(countDownView, 42));
        InterfaceC1830106zQ interfaceC1830106zQ = countDownView.d;
        if (interfaceC1830106zQ != null) {
            interfaceC1830106zQ.LIZJ();
        }
        Disposable disposable = countDownView.g;
        if (disposable != null) {
            disposable.dispose();
            countDownView.g = null;
        }
    }

    @Override // io.reactivex.Observer
    public final void onNext(Long l) {
        CharSequence text;
        Long l2 = l;
        this.e.b.setText(String.valueOf(l2));
        if (this.e.f) {
            if (l2.equals(Long.valueOf(this.a))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("倒计时");
                sb.append((Object) this.e.b.getText());
                text = StringBuilderCache.release(sb);
            } else {
                text = this.e.b.getText();
            }
            this.b.setContentDescription(text);
            this.e.b.setContentDescription(text);
            LiveAccessibilityHelper.LJFF(this.b, text);
        }
        if (l2.longValue() < 2) {
            this.e.a.setAnimationListener(new Animation.AnimationListener() { // from class: X.06zM
                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public final void onAnimationEnd(Animation animation) {
                    this.a.e.setVisibility(8);
                }
            });
        }
        this.e.a.reset();
        CountDownView countDownView = this.e;
        countDownView.b.startAnimation(countDownView.a);
    }

    public C1829106zG(CountDownView countDownView, long j, CountDownView countDownView2, boolean z, Long l) {
        this.e = countDownView;
        this.a = j;
        this.b = countDownView2;
        this.c = z;
        this.d = l;
    }
}
