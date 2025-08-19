package X;

import Y.AFunctionS446S0100000_13;
import com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Miu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C580450Miu extends MonitorPipeLine<C580410Miq, C580440Mit> {
    public static final C580450Miu LIZ = new C580450Miu();

    @Override // com.ss.android.ugc.aweme.im.sdk.share.pipeline.factory.tools.monitor.MonitorPipeLine
    public final Observable<C580440Mit> LIZLLL(C580410Miq c580410Miq, C1847130y3g shareContext) {
        C580410Miq newMergeFakeMsgData = c580410Miq;
        Intrinsics.checkNotNullParameter(newMergeFakeMsgData, "newMergeFakeMsgData");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        Observable<C580440Mit> observableOnErrorResumeNext = Observable.just(1).flatMap(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(newMergeFakeMsgData, 530), 31)).map(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(newMergeFakeMsgData, 531), 31)).subscribeOn(Schedulers.io()).onErrorResumeNext(new AFunctionS446S0100000_13(new ALambdaS897S0100000_13(newMergeFakeMsgData, 532), 31));
        Intrinsics.checkNotNullExpressionValue(observableOnErrorResumeNext, "onErrorResumeNext(...)");
        return observableOnErrorResumeNext;
    }
}
