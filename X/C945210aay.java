package X;

import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposables;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945210aay extends Observable<Unit> {
    public final View a;

    public C945210aay(View view) {
        this.a = view;
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super Unit> observer) {
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            observer.onSubscribe(Disposables.empty());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Expected to be called on the main thread but was ");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb.append(threadCurrentThread.getName());
            observer.onError(new IllegalStateException(StringBuilderCache.release(sb)));
            return;
        }
        ViewOnClickListenerC2225508h0 viewOnClickListenerC2225508h0 = new ViewOnClickListenerC2225508h0(this.a, observer);
        observer.onSubscribe(viewOnClickListenerC2225508h0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, viewOnClickListenerC2225508h0);
    }
}
