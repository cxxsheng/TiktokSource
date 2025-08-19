package X;

import Y.AConsumerS91S0100000_3;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06YE, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06YE {
    public Disposable LIZ;
    public final PublishSubject LIZIZ;
    public final PublishSubject LIZJ;

    public final void LIZ() {
        Disposable disposable = this.LIZ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
    }

    public C06YE() {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = publishSubjectCreate;
    }

    public final PublishSubject LIZIZ(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start countdown, duration is ");
        sb.append(j);
        ALogger.d("timerTag", StringBuilderCache.release(sb));
        LIZ();
        this.LIZ = Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 101), 49));
        return this.LIZJ;
    }
}
