package X;

import Y.AConsumerS125S0100000_38;
import Y.AConsumerS92S0100000_4;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.userservice.UserService;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.102K, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C102K implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public Disposable b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public C102K(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        lifecycleOwner.getLifecycle().addObserver(this);
    }

    public final void LIZ(final String str, final String str2, final Consumer<BaseResponse> onNext, final Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (str == null || str2 == null) {
            return;
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = UserService.LJJLIIIJ().LJIIJJI(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38(onNext, 129), new Consumer() { // from class: X.102o
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                final Throwable th = (Throwable) obj;
                if (th != null) {
                    final Consumer<Throwable> consumer = onError;
                    final C102K c102k = this;
                    final String str3 = str;
                    final String str4 = str2;
                    final Consumer<BaseResponse> consumer2 = onNext;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null) {
                        if (!TwiceVerifyManager.LIZIZ().LIZ(currentActivity, new Exception(th), new SingleObserver<String>() { // from class: X.102n
                            @Override // io.reactivex.SingleObserver
                            public final void onSubscribe(Disposable d) {
                                Intrinsics.checkNotNullParameter(d, "d");
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onError(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                consumer.accept(th);
                            }

                            @Override // io.reactivex.SingleObserver
                            public final void onSuccess(String t2) {
                                Intrinsics.checkNotNullParameter(t2, "t");
                                c102k.LIZ(str3, str4, consumer2, consumer);
                            }
                        })) {
                            consumer.accept(th);
                        }
                    }
                }
            }
        });
    }

    public final void LIZIZ(String str, String str2, Consumer<BaseResponse> onNext, Consumer<Throwable> onError) {
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        Intrinsics.checkNotNullParameter(onError, "onError");
        if (str == null || str2 == null) {
            return;
        }
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b = UserService.LJJLIIIJ().removeHtsFollower(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38(onNext, 130), new AConsumerS92S0100000_4(onError, 39));
    }
}
