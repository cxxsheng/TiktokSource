package X;

import Y.AConsumerS109S0100000_22;
import com.bytedance.android.livesdkapi.depend.message.SubscribeRequest;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusOpt;
import com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0aQI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class CallableC938590aQI<V> implements Callable {
    public final /* synthetic */ CheckLiveStateService a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ String c;
    public final /* synthetic */ SubscribeRequest d;

    public CallableC938590aQI(CheckLiveStateService checkLiveStateService, boolean z, String str, SubscribeRequest subscribeRequest) {
        this.a = checkLiveStateService;
        this.b = z;
        this.c = str;
        this.d = subscribeRequest;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Disposable disposable = this.a.q;
        if (disposable != null) {
            disposable.dispose();
        }
        long jLJIIJ = CheckLiveStatusOpt.LIZIZ().LJIIJ();
        CheckLiveStateService checkLiveStateService = this.a;
        Observable<Long> observableInterval = Observable.interval(jLJIIJ, jLJIIJ, TimeUnit.SECONDS, Schedulers.io());
        final CheckLiveStateService checkLiveStateService2 = this.a;
        final boolean z = this.b;
        final String str = this.c;
        final SubscribeRequest subscribeRequest = this.d;
        checkLiveStateService.q = observableInterval.subscribe(new AConsumerS109S0100000_22((Function1) new Function1<Long, Unit>() { // from class: com.ss.android.ugc.aweme.live.feedpage.CheckLiveStateService$startDowngradeTimer$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                CheckLiveStateService checkLiveStateService3 = checkLiveStateService2;
                if (checkLiveStateService3.e && z) {
                    Disposable disposable2 = checkLiveStateService3.q;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    checkLiveStateService2.q = null;
                } else {
                    checkLiveStateService3.LJIILL(str, subscribeRequest, "http_polling");
                }
                return Unit.INSTANCE;
            }
        }, 225));
        return Unit.INSTANCE;
    }
}
