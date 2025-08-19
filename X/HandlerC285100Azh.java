package X;

import Y.ARunnableS344S0100000_6;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;

/* renamed from: X.0Azh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class HandlerC285100Azh extends HandlerC285110Azi {
    public boolean s;

    public HandlerC285100Azh(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
    }

    public final void LJI(Runnable runnable) {
        if (!this.s) {
            post(runnable);
        }
    }

    @Override // X.HandlerC285110Azi, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (C276540Alt.LIZ[event.ordinal()] == 1) {
            QmiHandler.removeCallbacksAndMessages2(this, null);
            ARunnableS344S0100000_6 aRunnableS344S0100000_6 = new ARunnableS344S0100000_6(this, 24);
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                post(aRunnableS344S0100000_6);
            } else {
                aRunnableS344S0100000_6.run();
            }
            this.s = true;
        }
    }
}
