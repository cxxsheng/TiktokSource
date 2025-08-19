package X;

import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lwZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381440lwZ extends C1381450lwa {
    public final LifecycleOwner a;
    public long b;
    public boolean c;
    public long d;
    public Disposable e;
    public boolean f;
    public final MutableLiveData<Face2FaceResponse> g;
    public final MutableLiveData<Throwable> h;
    public final MutableLiveData<Integer> i;
    public final CompositeDisposable j;
    public C1376890lpE k;
    public final List<C1361530lQS> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3292m;
    public boolean n;

    @Override // X.C1381450lwa, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1381450lwa
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
    }

    @Override // X.C1381450lwa
    public final void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        this.a.getLifecycle().removeObserver(this);
        this.j.clear();
    }

    @Override // X.C1381450lwa
    public final void onResume() {
        super.onResume();
        this.f = true;
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        this.e = null;
        Disposable disposableSubscribe = Observable.interval(0L, 500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 316), 54), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(269), 54));
        this.e = disposableSubscribe;
        C03WC.LIZ(disposableSubscribe, this.j);
    }

    public C1381440lwZ(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        this.b = 1000L;
        this.f = true;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new CompositeDisposable();
        this.l = new ArrayList();
    }
}
