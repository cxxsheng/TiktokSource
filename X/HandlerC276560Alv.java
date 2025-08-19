package X;

import androidx.lifecycle.GenericLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.0Alv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class HandlerC276560Alv extends TransmitHandler implements GenericLifecycleObserver {
    public final LifecycleOwner r;

    public HandlerC276560Alv(LifecycleOwner lifecycleOwner) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.r = lifecycleOwner;
        if (lifecycleOwner != null) {
            lifecycleOwner.getLifecycle().addObserver(this);
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (C276550Alu.LIZ[event.ordinal()] == 1) {
            QmiHandler.removeCallbacksAndMessages2(this, null);
            LifecycleOwner lifecycleOwner2 = this.r;
            if (lifecycleOwner2 != null) {
                lifecycleOwner2.getLifecycle().removeObserver(this);
            }
        }
    }
}
