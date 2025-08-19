package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.bridge.IPreRTCLinkUserInfo;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16hz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889216hz implements InterfaceC20888816hv {
    public final InterfaceC20900716jq a;
    public final String b;
    public final CompositeDisposable c;
    public Disposable d;
    public Map<Long, ? extends IPreRTCLinkUserInfo> e;

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAnchorComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.b;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
        this.c.clear();
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
    }

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
        InterfaceC1162704Zy<Map<Long, IPreRTCLinkUserInfo>> interfaceC1162704ZyAl1;
        Observable<AbstractC1443570nYm<Map<Long, IPreRTCLinkUserInfo>>> observableOnValueChanged;
        Disposable disposableSubscribe;
        C20937516pm c20937516pmLLLLLZ = this.a.LLLLLZ();
        if (c20937516pmLLLLLZ != null && (interfaceC1162704ZyAl1 = c20937516pmLLLLLZ.al1()) != null && (observableOnValueChanged = interfaceC1162704ZyAl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 273), 533))) != null) {
            DisposableKt.bind(disposableSubscribe, this.c);
        }
        LIZ();
    }

    public final void LIZ() {
        Disposable disposable = this.d;
        if (disposable != null) {
            disposable.dispose();
        }
        this.d = null;
        C20956516sq c20956516sq = C20956516sq.LIZ;
        c20956516sq.getClass();
        long jIntValue = ((Number) C20956516sq.LJIIIZ.getValue(c20956516sq, C20956516sq.LIZIZ[7])).intValue();
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(jIntValue, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.d = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 274), 534));
    }

    public C20889216hz(InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = "FrameMonitorComponent";
        this.c = new CompositeDisposable();
        this.e = MapsKt__MapsKt.emptyMap();
    }
}
