package X;

import Y.AConsumerS116S0100000_29;
import Y.AObjectS37S0000000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.location.LocationCallback;
import com.ss.android.ugc.aweme.location.LocationException;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1381430lwY extends C1381450lwa {
    public final LifecycleOwner a;
    public final Function0<Cert> b;
    public final Function0<Cert> c;
    public final MutableLiveData<LocationResult> d;
    public long e;
    public final boolean f;
    public long g;
    public Disposable h;
    public boolean i;
    public C1381470lwc j;

    @Override // X.C1381450lwa, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1381450lwa
    public final void onDestroy() {
        super.onDestroy();
        this.a.getLifecycle().removeObserver(this);
        this.j = null;
    }

    @Override // X.C1381450lwa
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    public final void LIZ() {
        boolean z;
        if (!ActivityStack.isAppBackGround() && SimpleLocationHelper.Companion.isLocationEnabled()) {
            z = true;
        } else {
            z = false;
        }
        if (!z || !C1381760lx5.LIZIZ()) {
            return;
        }
        this.i = true;
        C15MB.LIZIZ(this.c.invoke(), this.j);
    }

    @Override // X.C1381450lwa
    public final void onCreate() {
        LocationResult locationResultLIZ;
        super.onCreate();
        if (C00DH.LIZ && this.f && !ActivityStack.isAppBackGround() && SimpleLocationHelper.Companion.isLocationEnabled() && (locationResultLIZ = C15MB.LIZ(this.b.invoke())) != null) {
            LIZIZ(locationResultLIZ);
        }
    }

    @Override // X.C1381450lwa
    public final void onResume() {
        super.onResume();
        LIZ();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = Observable.interval(2000L, 1500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 302), 50), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(265), 50));
    }

    public final void LIZIZ(LocationResult locationResult) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fLocationTask syncValue:");
        sb.append(locationResult.getLongitude());
        sb.append(',');
        sb.append(locationResult.getLatitude());
        C780990Uda.LIZ(StringBuilderCache.release(sb));
        this.d.postValue(locationResult);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0lwc] */
    public C1381430lwY(LifecycleOwner lifecycleOwner, AObjectS37S0000000_29 getLocateCacheCert, AObjectS37S0000000_29 locateCert) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(getLocateCacheCert, "getLocateCacheCert");
        Intrinsics.checkNotNullParameter(locateCert, "locateCert");
        this.a = lifecycleOwner;
        this.b = getLocateCacheCert;
        this.c = locateCert;
        this.d = new MutableLiveData<>();
        this.e = 10L;
        this.f = true;
        this.j = new LocationCallback() { // from class: X.0lwc
            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationError(LocationException locationException) {
                Intrinsics.checkNotNullParameter(locationException, "locationException");
                this.a.i = false;
            }

            @Override // com.ss.android.ugc.aweme.location.LocationCallback
            public final void onLocationSuccess(LocationResult locationResult) {
                C1381430lwY c1381430lwY = this.a;
                c1381430lwY.i = false;
                c1381430lwY.g = System.currentTimeMillis();
                if (locationResult != null) {
                    this.a.LIZIZ(locationResult);
                }
            }
        };
    }
}
