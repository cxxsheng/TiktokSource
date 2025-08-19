package X;

import X.InterfaceC1630620sQT;
import com.ss.android.ugc.aweme.socialrelation.async.coroutines.rx2.RxCoverterKt$asFlow$1;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* renamed from: X.0Et8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382950Et8 {
    public static final Flow LIZ(Observable observable) {
        Intrinsics.checkNotNullParameter(observable, "<this>");
        return FlowKt.callbackFlow(new RxCoverterKt$asFlow$1(observable, null));
    }

    public static Observable LIZIZ(final Flow flow) {
        final EmptyCoroutineContext context = EmptyCoroutineContext.INSTANCE;
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.socialrelation.async.coroutines.rx2.RxCoverterKt$asObservable$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<T> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.setCancellable(new InterfaceC1630620sQT(BuildersKt.launch(GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(context), CoroutineStart.ATOMIC, new RxCoverterKt$asObservable$1$job$1(flow, emitter, null))) { // from class: X.0EtA
                    public final Job LIZ;

                    @Override // X.InterfaceC1630620sQT
                    public final void cancel() {
                        Job.DefaultImpls.cancel$default(this.LIZ, (CancellationException) null, 1, (Object) null);
                    }

                    {
                        Intrinsics.checkNotNullParameter(job, "job");
                        this.LIZ = job;
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }
}
