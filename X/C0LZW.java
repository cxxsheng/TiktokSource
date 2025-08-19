package X;

import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0LZW, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LZW implements ByteXGenericLifecycleObserver {
    public PopupToast a;
    public final TransmitHandler b;
    public final C0LZV c;
    public boolean d;
    public long e;
    public Function1<? super Boolean, Boolean> f;
    public final long g;
    public Activity h;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0LZV] */
    public C0LZW() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AppLinkWechatInterceptHelper_<init>_loopHandler");
        this.b = transmitHandler;
        this.c = new Runnable() { // from class: X.0LZV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view;
                TextView textView;
                String string;
                C0LZW c0lzw = this.a;
                if (!c0lzw.d) {
                    long j = c0lzw.e - 1000;
                    c0lzw.e = j;
                    if (j > 0) {
                        c0lzw.b.postDelayed(c0lzw.c, c0lzw.g);
                        PopupToast popupToast = c0lzw.a;
                        if (popupToast != null && (view = popupToast.LJII) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a17)) != null) {
                            Activity activity = c0lzw.h;
                            if (activity != null) {
                                string = activity.getString(R.string.__res_0x7f113649, Long.valueOf(c0lzw.e / c0lzw.g));
                            } else {
                                string = null;
                            }
                            textView.setText(string);
                            return;
                        }
                        return;
                    }
                    QmiHandler.removeCallbacks2(c0lzw.b, c0lzw.c);
                    PopupToast popupToast2 = c0lzw.a;
                    if (popupToast2 != null) {
                        popupToast2.hidePopupToast();
                    }
                    Function1<? super Boolean, Boolean> function1 = c0lzw.f;
                    if (function1 == null) {
                        return;
                    }
                    function1.invoke(Boolean.FALSE);
                }
            }
        };
        this.g = 1000L;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        this.d = true;
        QmiHandler.removeCallbacks2(this.b, this.c);
        ComponentCallbacks2 componentCallbacks2 = this.h;
        if ((componentCallbacks2 instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) componentCallbacks2) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        PopupToast popupToast = this.a;
        if (popupToast != null) {
            popupToast.onDestroy();
        }
    }
}
