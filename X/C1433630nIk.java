package X;

import Y.AConsumerS117S0100000_30;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gesture.EffectGestureDetectorV2;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nIk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1433630nIk extends C1433640nIl {
    public Disposable b;
    public C1449300ni1 c;
    public EffectGestureDetectorV2 d;

    @Override // X.C1433640nIl, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1433640nIl
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.isDisposed();
        }
        Disposable disposable2 = this.b;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    @Override // X.C1433640nIl
    public final void onCreate() {
        super.onCreate();
        this.b = RxBus.LIZJ().LIZIZ(C1449380ni9.class).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 849), 372));
        FragmentActivity fragmentActivity = this.a;
        LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
        this.d = new EffectGestureDetectorV2(fragmentActivity, liveEffectContextFactoryDelegate$Type);
        this.c = new C1449300ni1(liveEffectContextFactoryDelegate$Type);
    }

    public final void onEvent(C1449380ni9 c1449380ni9) {
        C1449300ni1 c1449300ni1 = this.c;
        if (c1449300ni1 != null) {
            c1449300ni1.onEvent(c1449380ni9);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1433630nIk(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        activity.getLifecycle().addObserver(this);
    }
}
