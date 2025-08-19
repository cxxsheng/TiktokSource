package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.singlecreation.SingleCreationIgnoreTag;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

@SingleCreationIgnoreTag
/* renamed from: X.0UpT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class HandlerC788360UpT extends TransmitHandler implements ByteXGenericLifecycleObserver {
    public LifecycleOwner r;
    public boolean s;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            destroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        this.s = true;
        QmiHandler.removeCallbacksAndMessages2(this, null);
        this.r = null;
    }

    public HandlerC788360UpT(LifecycleOwner lifecycleOwner) {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.s = false;
        this.r = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
