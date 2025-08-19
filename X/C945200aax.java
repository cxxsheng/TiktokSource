package X;

import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Observer;

/* renamed from: X.0aax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945200aax extends Observable<Object> {
    public final View a;

    public C945200aax(View view) {
        this.a = view;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Object> observer) {
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected to be called on the main thread but was ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            observer.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        ViewOnClickListenerC2225608h1 viewOnClickListenerC2225608h1 = new ViewOnClickListenerC2225608h1(this.a, observer);
        observer.onSubscribe(viewOnClickListenerC2225608h1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, viewOnClickListenerC2225608h1);
    }
}
