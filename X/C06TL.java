package X;

import Y.AConsumerS91S0100000_3;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06TL, reason: invalid class name */
/* loaded from: classes34.dex */
public class C06TL implements InterfaceC1551305vY {
    public Disposable LIZ;
    public final PublishSubject LIZIZ;
    public final PublishSubject LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1551305vY
    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1551305vY
    public final PublishSubject LIZJ() {
        return this.LIZJ;
    }

    public C06TL() {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = publishSubjectCreate;
    }

    @Override // X.InterfaceC1551305vY
    public final void release() {
        Disposable disposable = this.LIZ;
        if (disposable != null && (!disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LIZ = null;
        this.LIZLLL = false;
    }

    public final PublishSubject LIZLLL(long j, TimeUnit unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.LIZLLL = true;
        Disposable disposable = this.LIZ;
        if (disposable != null && (true ^ disposable.isDisposed())) {
            disposable.dispose();
        }
        this.LIZ = Observable.timer(j, unit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, CameraPositionSearchWaitTime.DEFAULT), 109));
        return this.LIZJ;
    }
}
