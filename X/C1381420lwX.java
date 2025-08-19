package X;

import Y.AConsumerS116S0100000_29;
import Y.AObjectS508S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.face2face.net.Face2FaceResponse;
import com.ss.android.ugc.aweme.location.LocationResult;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lwX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381420lwX extends C1381450lwa {
    public final LifecycleOwner a;
    public final Function0<LocationResult> b;
    public long c;
    public boolean d;
    public long e;
    public Disposable f;
    public boolean g;
    public final MutableLiveData<Face2FaceResponse> h;
    public final MutableLiveData<Throwable> i;
    public final MutableLiveData<Integer> j;
    public final CompositeDisposable k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public C1376890lpE f3291m;
    public final List<C1361530lQS> n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;

    @Override // X.C1381450lwa, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1381450lwa
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
    }

    @Override // X.C1381450lwa
    public final void onDestroy() {
        super.onDestroy();
        this.a.getLifecycle().removeObserver(this);
        this.k.clear();
    }

    @Override // X.C1381450lwa
    public final void onResume() {
        super.onResume();
        this.g = true;
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f = null;
        Disposable disposableSubscribe = Observable.interval(0L, 500L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 327), 55), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(270), 55));
        this.f = disposableSubscribe;
        C03WC.LIZ(disposableSubscribe, this.k);
    }

    public C1381420lwX(LifecycleOwner lifecycleOwner, AObjectS508S0100000_29 locationProvider) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        this.a = lifecycleOwner;
        this.b = locationProvider;
        this.c = 1000L;
        this.g = true;
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = new CompositeDisposable();
        this.l = C358901Ku.LIZ();
        this.n = new ArrayList();
        this.r = true;
    }
}
