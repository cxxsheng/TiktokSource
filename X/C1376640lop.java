package X;

import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.face2face.group.model.EnterF2fParams;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceNotice;
import com.ss.android.ugc.aweme.im.face2face.group.api.Face2FaceUser;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376640lop extends C1376650loq {
    public final LifecycleOwner a;
    public final EnterF2fParams b;
    public final Function0<LocationResult> c;
    public final MutableLiveData<List<Face2FaceUser>> d;
    public final MutableLiveData<Integer> e;
    public final MutableLiveData<Integer> f;
    public final MutableLiveData<List<Face2FaceNotice>> g;
    public String h;
    public String i;
    public long j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f3283m;
    public final CompositeDisposable n;
    public boolean o;
    public C1376850lpA p;
    public boolean q;

    @Override // X.C1376650loq, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C1376650loq
    public final void onPause() {
        super.onPause();
        Disposable disposable = this.f3283m;
        if (disposable != null) {
            disposable.dispose();
        }
        this.f3283m = null;
    }

    @Override // X.C1376650loq
    public final void onDestroy() {
        super.onDestroy();
        this.a.getLifecycle().removeObserver(this);
        this.n.clear();
    }

    @Override // X.C1376650loq
    public final void onResume() {
        super.onResume();
        if (!this.o) {
            Disposable disposable = this.f3283m;
            if (disposable != null) {
                disposable.dispose();
            }
            this.f3283m = null;
            Disposable disposableSubscribe = Observable.interval(0L, 500L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 362), 81), new AConsumerS116S0100000_29((Function1) AFLambdaS356S0000000_4.get$arr$(357), 81));
            this.f3283m = disposableSubscribe;
            C03WC.LIZ(disposableSubscribe, this.n);
        }
    }

    public C1376640lop(LifecycleOwner lifecycleOwner, EnterF2fParams enterF2fParams, Function0<LocationResult> locationProvider) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(enterF2fParams, "enterF2fParams");
        Intrinsics.checkNotNullParameter(locationProvider, "locationProvider");
        this.a = lifecycleOwner;
        this.b = enterF2fParams;
        this.c = locationProvider;
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
        this.f = new MutableLiveData<>();
        this.g = new MutableLiveData<>();
        this.h = "";
        this.i = "";
        this.j = 1000L;
        this.n = new CompositeDisposable();
        this.q = true;
    }

    public final void LIZ(int i, int i2, long j) {
        String str;
        RelationService.INSTANCE.f2fService().f2fService();
        if (C1376750lp0.LIZ.LIZLLL(FetchV3Method.METHOD_GET)) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("api", FetchV3Method.METHOD_GET);
            eventMapBuilderNewBuilder.appendParam("error_code", i);
            eventMapBuilderNewBuilder.appendParam("data_size", i2);
            eventMapBuilderNewBuilder.appendParam("duration", System.currentTimeMillis() - j);
            EnterF2fParams enterF2fParams = this.b;
            if (enterF2fParams != null && enterF2fParams.isWordUiForHLG()) {
                str = "text";
            } else {
                str = "num";
            }
            eventMapBuilderNewBuilder.appendParam("type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("f2f_perf", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterUserFetchModel", "com.ss.android.ugc.aweme.im.face2face.group.model.F2fGroupEnterUserFetchModel", "mobGet", "(IJI)V", "0");
        }
    }
}
