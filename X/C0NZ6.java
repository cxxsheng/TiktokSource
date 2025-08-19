package X;

import Y.AUListenerS199S0100000_14;
import android.animation.ValueAnimator;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.shopping.api.IVideoZoomController;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0NZ6, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NZ6 implements ByteXGenericLifecycleObserver {
    public final int a;
    public final boolean b = false;
    public ValueAnimator c;
    public boolean d;
    public final IVideoZoomController e;
    public ValueAnimator f;
    public int g;
    public ValueAnimator h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        ValueAnimator valueAnimator = this.h;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.g, 0);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(this, 17));
        this.h = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (!this.d) {
            this.d = true;
            if (this.b) {
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "ECStoreAwemeFeedVideoZoomController_onResume");
                transmitHandler.post(new Runnable() { // from class: X.0NZ7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ();
                    }
                });
                return;
            }
            LIZ();
        }
    }

    public final void LIZ() {
        ValueAnimator valueAnimator = this.c;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            return;
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, this.a);
        valueAnimatorOfInt.setDuration(150L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS199S0100000_14(this, 15));
        this.c = valueAnimatorOfInt;
        valueAnimatorOfInt.start();
    }

    public final void LIZIZ(int i) {
        int i2 = this.a;
        if (i <= i2 && i >= 0) {
            this.g = i;
            IVideoZoomController iVideoZoomController = this.e;
            if (iVideoZoomController != null) {
                iVideoZoomController.zoomVideo(i, i2);
            }
        }
    }

    public C0NZ6(int i, int i2) {
        this.a = i;
        this.e = C347540Dd7.LIZ.get(Integer.valueOf(i2));
    }
}
