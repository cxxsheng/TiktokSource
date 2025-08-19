package X;

import Y.ARunnableS344S0100000_6;
import android.os.Looper;
import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Azi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public class HandlerC285110Azi extends TransmitHandler implements GenericLifecycleObserver {
    public final LifecycleOwner r;

    public HandlerC285110Azi(LifecycleOwner lifecycleOwner) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.r = lifecycleOwner;
        ARunnableS344S0100000_6 aRunnableS344S0100000_6 = new ARunnableS344S0100000_6(this, 23);
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            post(aRunnableS344S0100000_6);
        } else {
            aRunnableS344S0100000_6.run();
        }
    }

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (C276570Alw.LIZ[event.ordinal()] == 1) {
            QmiHandler.removeCallbacksAndMessages2(this, null);
            ARunnableS344S0100000_6 aRunnableS344S0100000_6 = new ARunnableS344S0100000_6(this, 24);
            if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                post(aRunnableS344S0100000_6);
            } else {
                aRunnableS344S0100000_6.run();
            }
        }
    }
}
