package com.bytedance.android.live.profit.scoreboard;

import X.AbstractC1443570nYm;
import X.C07VH;
import X.C1579790r6U;
import X.C1629580sOn;
import X.C17Y0;
import X.C17Y5;
import X.C21089017Xx;
import X.C21089117Xy;
import X.C21223317um;
import X.InterfaceC1642330sjM;
import X.InterfaceC21087517Xi;
import X.InterfaceC21088917Xw;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Maybe;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS168S1100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScoreboardMatchManager implements C07VH, InterfaceC21088917Xw {
    public final C17Y0 a;
    public final ScoreboardApiClient b;
    public final InterfaceC1642330sjM c;
    public final CompositeDisposable d;
    public boolean e;
    public C21089017Xx f;
    public final PublishSubject<AbstractC1443570nYm<InterfaceC21087517Xi>> g;
    public final PublishSubject h;

    @Override // X.InterfaceC21088917Xw
    public final C21089017Xx LIZ() {
        return this.f;
    }

    @Override // X.InterfaceC21088917Xw
    public final PublishSubject LIZIZ() {
        return this.h;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.g.onComplete();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.a.LJIIZILJ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 252), 139)), this.d);
        RxUtilKt.LIZIZ(this.a.LIZIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 253), 139)), this.d);
        RxUtilKt.LIZIZ(this.a.LIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 254), 139)), this.d);
    }

    public final void LJFF(C21089017Xx c21089017Xx) {
        this.f = c21089017Xx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current round is ");
        sb.append(c21089017Xx);
        C21223317um.LIZLLL("ScoreboardMatchManager", StringBuilderCache.release(sb));
        this.g.onNext(C1579790r6U.LIZ(c21089017Xx));
    }

    @Override // X.InterfaceC21088917Xw
    public final void LIZJ(String miniAppId) {
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        if (!this.e) {
            ScoreboardApiClient scoreboardApiClient = this.b;
            scoreboardApiClient.getClass();
            Single singleLJFF = RxUtilKt.LJFF(scoreboardApiClient.LIZ().getCounterInfo(miniAppId, scoreboardApiClient.a.k6().getId(), 0L));
            final AFLambdaS402S0000000_43 aFLambdaS402S0000000_43 = AFLambdaS402S0000000_43.get$arr$(75);
            Maybe maybeFilter = singleLJFF.filter(new Predicate(aFLambdaS402S0000000_43) { // from class: X.17Y7
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_43, "function");
                    this.a = aFLambdaS402S0000000_43;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            final AFLambdaS402S0000000_43 aFLambdaS402S0000000_432 = AFLambdaS402S0000000_43.get$arr$(76);
            Predicate predicate = new Predicate(aFLambdaS402S0000000_432) { // from class: X.17Y7
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS402S0000000_432, "function");
                    this.a = aFLambdaS402S0000000_432;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            };
            maybeFilter.getClass();
            ObjectHelper.requireNonNull(predicate, "predicate is null");
            Maybe<R> map = new C1629580sOn(maybeFilter, predicate).map(new AFunctionS475S0100000_43((Function1) new ALambdaS168S1100000_43(scoreboardApiClient, miniAppId, 1), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LIZIZ(RxUtilKt.subscribeOnErrorTrace(map, "ScoreboardMatchManager", new ALambdaS927S0100000_43(this, 251)), this.d);
        }
    }

    public final void LIZLLL(C21089117Xy c21089117Xy) {
        this.e = true;
        C21089017Xx c21089017Xx = this.f;
        if (c21089017Xx != null && !c21089017Xx.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("finish previous round ");
            sb.append(c21089017Xx);
            C21223317um.LIZLLL("ScoreboardMatchManager", StringBuilderCache.release(sb));
            c21089017Xx.LJ(-1L, c21089117Xy.LIZJ);
            LJFF(null);
        }
        C17Y5 c17y5 = c21089117Xy.LIZ;
        LJFF(new C21089017Xx(this, c17y5.getMiniAppId(), c17y5.getRoundId(), this.c.k6().getId(), c21089117Xy.LIZIZ, c21089117Xy.LIZJ, c21089117Xy.LIZLLL, c21089117Xy.LJ, c21089117Xy.LJFF));
    }

    public ScoreboardMatchManager(C17Y0 repository, ScoreboardApiClient apiClient, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = repository;
        this.b = apiClient;
        this.c = roomDataService;
        this.d = new CompositeDisposable();
        PublishSubject<AbstractC1443570nYm<InterfaceC21087517Xi>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.g = publishSubjectCreate;
        this.h = publishSubjectCreate;
    }
}
