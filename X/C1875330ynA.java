package X;

import Y.AConsumerS124S0100000_37;
import Y.AOSubscribeS778S0100000_37;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ynA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1875330ynA {
    public final InterfaceC1875320yn9 LIZ;
    public final ArrayList<String> LIZIZ;
    public volatile BehaviorSubject<String> LIZJ;

    public final void LIZ() {
        if (!this.LIZ.LJ(this.LIZIZ)) {
            C1874860ymP.LIZ("algorithm_model_manager ", "awaitAlgorithmModel[]");
            LIZIZ();
            BehaviorSubject<String> behaviorSubject = this.LIZJ;
            if (behaviorSubject == null) {
                Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                behaviorSubject = null;
            }
            behaviorSubject.blockingFirst();
        }
    }

    public final void LIZJ() {
        C1874860ymP.LIZ("algorithm_model_manager ", "fetch algorithm model config refresh start");
        Observable.create(new AOSubscribeS778S0100000_37(this, 1)).retry(3L).observeOn(C1875470ynO.LIZ()).subscribe(new AConsumerS124S0100000_37(this, 21), new AConsumerS124S0100000_37(this, 22));
    }

    public final void LIZIZ() {
        synchronized (this) {
            if (this.LIZJ != null) {
                BehaviorSubject<String> behaviorSubject = this.LIZJ;
                BehaviorSubject<String> behaviorSubject2 = null;
                if (behaviorSubject == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                    behaviorSubject = null;
                }
                if (!behaviorSubject.hasThrowable()) {
                    BehaviorSubject<String> behaviorSubject3 = this.LIZJ;
                    if (behaviorSubject3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("configFinish");
                    } else {
                        behaviorSubject2 = behaviorSubject3;
                    }
                    if (behaviorSubject2.hasValue() && !this.LIZ.LJ(this.LIZIZ)) {
                    }
                }
            }
            BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
            Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
            this.LIZJ = behaviorSubjectCreate;
            LIZJ();
        }
    }

    public C1875330ynA(InterfaceC1094830eUI epDependAlgorithmModelList, InterfaceC1875320yn9 epDependModelEpEffectPlatformFetchModel) {
        Intrinsics.checkNotNullParameter(epDependAlgorithmModelList, "epDependAlgorithmModelList");
        Intrinsics.checkNotNullParameter(epDependModelEpEffectPlatformFetchModel, "epDependModelEpEffectPlatformFetchModel");
        this.LIZ = epDependModelEpEffectPlatformFetchModel;
        this.LIZIZ = epDependAlgorithmModelList.LIZIZ();
    }
}
