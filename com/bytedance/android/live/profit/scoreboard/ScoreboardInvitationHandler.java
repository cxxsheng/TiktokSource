package com.bytedance.android.live.profit.scoreboard;

import X.C07VH;
import X.C17Y0;
import X.C17Y1;
import X.C21223317um;
import X.InterfaceC1642330sjM;
import X.InterfaceC21088717Xu;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.scoreboard.ScoreboardInvitationHandler;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class ScoreboardInvitationHandler implements C07VH {
    public final InterfaceC1642330sjM a;
    public final C17Y0 b;
    public final InterfaceC21088717Xu c;
    public final ScoreboardApiClient d;
    public final ScoreboardEventTracker e;
    public final CompositeDisposable f;

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.b.LIZLLL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 246), 138)), this.f);
        RxUtilKt.LIZIZ(this.b.LIZJ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 247), 138)), this.f);
        RxUtilKt.LIZIZ(this.b.LIZIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 248), 138)), this.f);
        RxUtilKt.LIZIZ(this.b.LJIILJJIL().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 250), 138)), this.f);
    }

    public final void LIZ(final C17Y1 c17y1, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("respondToInvitation roundId = ");
        sb.append(c17y1.getRoundId());
        sb.append(", accept = ");
        sb.append(z);
        C21223317um.LIZLLL("ScoreboardInvitationHandler", StringBuilderCache.release(sb));
        ScoreboardApiClient scoreboardApiClient = this.d;
        String miniAppId = c17y1.getMiniAppId();
        long roundId = c17y1.getRoundId();
        scoreboardApiClient.getClass();
        Intrinsics.checkNotNullParameter(miniAppId, "miniAppId");
        Completable completableIgnoreElement = scoreboardApiClient.LIZ().gameRoundAccept(miniAppId, scoreboardApiClient.a.k6().getId(), roundId, z).ignoreElement();
        Intrinsics.checkNotNullExpressionValue(completableIgnoreElement, "ignoreElement(...)");
        RxUtilKt.LIZIZ(RxUtilKt.observeOnUi(completableIgnoreElement).subscribe(new Action() { // from class: X.17YA
            @Override // io.reactivex.functions.Action
            public final void run() {
                C21223317um.LIZLLL("ScoreboardInvitationHandler", "acceptRound succeeded");
            }
        }, new AConsumerS130S0100000_43((Function1) AFLambdaS390S0000000_32.get$arr$(33), 138)), this.f);
        if (z) {
            this.c.hidePlugin(true);
            Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: X.17Xv
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v4, types: [X.0sek] */
                @Override // io.reactivex.CompletableOnSubscribe
                public final void subscribe(final CompletableEmitter emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    ScoreboardInvitationHandler scoreboardInvitationHandler = this.LIZ;
                    scoreboardInvitationHandler.c.ss(scoreboardInvitationHandler.a.getContext(), c17y1.getMiniAppId(), new InterfaceC1464920o7D() { // from class: X.0sek
                        @Override // X.InterfaceC1464920o7D
                        public final void onSuccess() {
                            C21223317um.LIZLLL("ScoreboardInvitationHandler", "loadGame succeeded");
                            emitter.onComplete();
                        }

                        @Override // X.InterfaceC1464920o7D
                        public final void onFailure(Throwable throwable) {
                            Intrinsics.checkNotNullParameter(throwable, "throwable");
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("loadGame failed: ");
                            sb2.append(throwable);
                            C21223317um.LIZJ(4, "ScoreboardInvitationHandler", StringBuilderCache.release(sb2), null);
                            emitter.tryOnError(throwable);
                        }
                    });
                }
            });
            Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
            ScoreboardApiClient scoreboardApiClient2 = this.d;
            String miniAppId2 = c17y1.getMiniAppId();
            long roundId2 = c17y1.getRoundId();
            scoreboardApiClient2.getClass();
            Intrinsics.checkNotNullParameter(miniAppId2, "miniAppId");
            Completable completableIgnoreElement2 = scoreboardApiClient2.LIZ().gameRoundReady(miniAppId2, scoreboardApiClient2.a.k6().getId(), roundId2).ignoreElement();
            Intrinsics.checkNotNullExpressionValue(completableIgnoreElement2, "ignoreElement(...)");
            RxUtilKt.LIZIZ(completableCreate.andThen(RxUtilKt.observeOnUi(completableIgnoreElement2)).doOnError(new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(78), 138)).subscribe(new Action() { // from class: X.17YB
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C21223317um.LIZLLL("ScoreboardInvitationHandler", "readyForRound succeeded");
                }
            }, new AConsumerS130S0100000_43((Function1) AFLambdaS390S0000000_32.get$arr$(34), 138)), this.f);
        }
    }

    public ScoreboardInvitationHandler(InterfaceC1642330sjM roomDataService, C17Y0 repository, InterfaceC21088717Xu gameService, ScoreboardApiClient apiClient, ScoreboardEventTracker eventTracker) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(gameService, "gameService");
        Intrinsics.checkNotNullParameter(apiClient, "apiClient");
        Intrinsics.checkNotNullParameter(eventTracker, "eventTracker");
        this.a = roomDataService;
        this.b = repository;
        this.c = gameService;
        this.d = apiClient;
        this.e = eventTracker;
        this.f = new CompositeDisposable();
    }
}
