package com.bytedance.android.live.profit.scoreboard;

import X.AbstractC21088517Xs;
import X.C07VH;
import X.C0ZPF;
import X.C0ZW8;
import X.C1466790oAE;
import X.C1466810oAG;
import X.C1474540oMj;
import X.C1474700oMz;
import X.C1474790oN8;
import X.C17Y0;
import X.C21088217Xp;
import X.C21088317Xq;
import X.C21223317um;
import X.C346701Gc;
import X.InterfaceC1474600oMp;
import X.InterfaceC1642330sjM;
import X.InterfaceC21087517Xi;
import X.InterfaceC21088117Xo;
import X.InterfaceC21088917Xw;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.content.Context;
import android.view.ViewGroup;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.functions.Action;
import io.reactivex.subjects.PublishSubject;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS28S1100100_43;
import kotlin.jvm.internal.ALambdaS40S0000100_43;
import kotlin.jvm.internal.ALambdaS49S0100100_22;
import kotlin.jvm.internal.ALambdaS614S0200000_38;
import kotlin.jvm.internal.ALambdaS619S0200000_43;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS980S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;

/* loaded from: classes39.dex */
public final class ScoreboardExternalServiceFacade implements C07VH, InterfaceC1474600oMp, C0ZW8 {
    public static final /* synthetic */ int e = 0;
    public final HashMap<Long, ScoreboardExternalServiceImpl> a = new HashMap<>();
    public final PublishSubject<InterfaceC21087517Xi> b;
    public final PublishSubject<InterfaceC21087517Xi> c;
    public final PublishSubject<Pair<Long, C0ZPF>> d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public final ScoreboardExternalServiceImpl LIZ() {
        Collection<ScoreboardExternalServiceImpl> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        return (ScoreboardExternalServiceImpl) CollectionsKt___CollectionsKt.firstOrNull(collectionValues);
    }

    public static final class ScoreboardExternalServiceImpl implements C07VH, InterfaceC1474600oMp {
        public final ScoreboardExternalServiceFacade a;
        public final InterfaceC1642330sjM b;
        public final InterfaceC21088917Xw c;
        public final InterfaceC21088117Xo d;
        public final ScoreboardApiClient e;
        public final C17Y0 f;
        public final CompositeDisposable g;
        public long h;
        public Long i;
        public final Lazy j;

        @Override // X.C07VH
        public final void onStop() {
            ScoreboardExternalServiceFacade scoreboardExternalServiceFacade = this.a;
            long j = this.h;
            scoreboardExternalServiceFacade.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("detachImpl ");
            sb.append(j);
            sb.append(' ');
            sb.append(this);
            C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
            if (scoreboardExternalServiceFacade.a.get(Long.valueOf(j)) == this) {
                scoreboardExternalServiceFacade.a.remove(Long.valueOf(j));
            }
            this.g.dispose();
        }

        @Override // X.C07VH
        public final void onStart() {
            long id = this.b.getRoom().getId();
            this.h = id;
            ScoreboardExternalServiceFacade scoreboardExternalServiceFacade = this.a;
            scoreboardExternalServiceFacade.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("attachImpl ");
            sb.append(id);
            sb.append(' ');
            sb.append(this);
            C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
            scoreboardExternalServiceFacade.a.put(Long.valueOf(id), this);
            this.c.LIZIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(scoreboardExternalServiceFacade, 244), 136));
            ((Observable) this.j.getValue()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS49S0100100_22(scoreboardExternalServiceFacade, id, 2), 136));
        }

        @Override // X.InterfaceC1474600oMp
        public final void H(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.d.LIZIZ();
        }

        @Override // X.InterfaceC1474600oMp
        public final void LLJL(String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.d.LJIJ();
        }

        @Override // X.InterfaceC1474600oMp
        public final ViewGroup V(Context context, String appId) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(context, "context");
            if (!this.d.LJIJI()) {
                this.d.LIZ();
            }
            return this.d.getContainer();
        }

        @Override // X.InterfaceC1474600oMp
        public final void P0(String appId, long j, C1474790oN8 eventListener) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            throw new UnsupportedOperationException();
        }

        @Override // X.InterfaceC1474600oMp
        public final void LJJLI(String appId, String counterId, C1474700oMz getCounterInfoListener) throws NumberFormatException {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(counterId, "counterId");
            Intrinsics.checkNotNullParameter(getCounterInfoListener, "getCounterInfoListener");
            ScoreboardApiClient scoreboardApiClient = this.e;
            long j = Long.parseLong(counterId);
            scoreboardApiClient.getClass();
            Single<R> map = scoreboardApiClient.LIZ().getCounterInfo(appId, scoreboardApiClient.a.getRoom().getId(), j).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(74), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJFF(map).subscribe(new C21088217Xp(new ALambdaS980S0100000_43(getCounterInfoListener, 43))), this.g);
        }

        @Override // X.InterfaceC1474600oMp
        public final void LLJJIII(String appId, long j, C1474540oMj configListener) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(configListener, "configListener");
            ScoreboardApiClient scoreboardApiClient = this.e;
            scoreboardApiClient.getClass();
            Single<R> map = scoreboardApiClient.LIZ().getCounterConfig(appId, j).map(new AFunctionS475S0100000_43((Function1) new ALambdaS927S0100000_43(scoreboardApiClient, 233), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJFF(map).subscribe(new C21088217Xp(new ALambdaS614S0200000_38(configListener, this, 0))), this.g);
        }

        public ScoreboardExternalServiceImpl(ScoreboardExternalServiceFacade facade, InterfaceC1642330sjM roomDataService, InterfaceC21088917Xw matchManager, InterfaceC21088117Xo bannerController, ScoreboardApiClient apiClient, C17Y0 repository) {
            Intrinsics.checkNotNullParameter(facade, "facade");
            Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
            Intrinsics.checkNotNullParameter(matchManager, "matchManager");
            Intrinsics.checkNotNullParameter(bannerController, "bannerController");
            Intrinsics.checkNotNullParameter(apiClient, "apiClient");
            Intrinsics.checkNotNullParameter(repository, "repository");
            this.a = facade;
            this.b = roomDataService;
            this.c = matchManager;
            this.d = bannerController;
            this.e = apiClient;
            this.f = repository;
            this.g = new CompositeDisposable();
            this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 46));
        }

        @Override // X.InterfaceC1474600oMp
        public final void LJJIIZ(final String appId, LinkMode linkMode, int i, C346701Gc c346701Gc, String prevCounterId, C1466810oAG startScoreCountingListener) throws JSONException {
            final long jLongValue;
            Long l;
            AbstractC21088517Xs abstractC21088517Xs;
            String json;
            Intrinsics.checkNotNullParameter(appId, "appId");
            Intrinsics.checkNotNullParameter(linkMode, "linkMode");
            Intrinsics.checkNotNullParameter(prevCounterId, "prevCounterId");
            Intrinsics.checkNotNullParameter(startScoreCountingListener, "startScoreCountingListener");
            Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(prevCounterId);
            if (longOrNull != null) {
                jLongValue = longOrNull.longValue();
            } else {
                jLongValue = 0;
            }
            if (C1466790oAE.LIZ[linkMode.ordinal()] == 1) {
                l = this.i;
            } else {
                l = 0L;
            }
            if (l == null) {
                startScoreCountingListener.onFailed(-1, "no saved otherRoomId");
                return;
            }
            if (l.longValue() != 0) {
                l.longValue();
                abstractC21088517Xs = new AbstractC21088517Xs(appId, jLongValue) { // from class: X.17Xr
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(jLongValue, appId);
                        Intrinsics.checkNotNullParameter(appId, "miniAppId");
                    }
                };
            } else {
                abstractC21088517Xs = new AbstractC21088517Xs(appId, jLongValue) { // from class: X.17Xt
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(jLongValue, appId);
                        Intrinsics.checkNotNullParameter(appId, "miniAppId");
                    }
                };
            }
            this.f.LJIILJJIL().onNext(abstractC21088517Xs);
            ScoreboardApiClient scoreboardApiClient = this.e;
            long jLongValue2 = l.longValue();
            long j = i;
            if (c346701Gc == null || (json = GsonProtectorUtils.toJson(GsonHelper.get(), c346701Gc)) == null) {
                json = "";
            }
            scoreboardApiClient.getClass();
            Single<R> map = scoreboardApiClient.LIZ().gameRoundStart(appId, scoreboardApiClient.a.getRoom().getId(), jLongValue2, j, json, jLongValue).map(new AFunctionS475S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(77), 33));
            Intrinsics.checkNotNullExpressionValue(map, "map(...)");
            RxUtilKt.LIZIZ(RxUtilKt.LJFF(map).subscribe(new C21088217Xp(new ALambdaS619S0200000_43(abstractC21088517Xs, startScoreCountingListener, 0))), this.g);
        }
    }

    public ScoreboardExternalServiceFacade() {
        PublishSubject<InterfaceC21087517Xi> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.b = publishSubjectCreate;
        PublishSubject<InterfaceC21087517Xi> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.c = publishSubjectCreate2;
        PublishSubject<Pair<Long, C0ZPF>> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.d = publishSubjectCreate3;
    }

    @Override // X.InterfaceC1474600oMp
    public final void H(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCounterWindowView ");
        sb.append(appId);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImplLIZ = LIZ();
        if (scoreboardExternalServiceImplLIZ != null) {
            scoreboardExternalServiceImplLIZ.H(appId);
        }
    }

    @Override // X.C0ZW8
    public final Observable<C0ZPF> LLIZ(long j) {
        Observable observableFilter = this.d;
        if (j != 0) {
            observableFilter = observableFilter.filter(new C21088317Xq(new ALambdaS10S0000100_1(j, 3)));
        }
        Observable<C0ZPF> map = observableFilter.map(new AFunctionS475S0100000_43((Function1) AFLambdaS380S0000000_22.get$arr$(56), 35));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1474600oMp
    public final void LLJL(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("destroyCounterWindowView ");
        sb.append(appId);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImplLIZ = LIZ();
        if (scoreboardExternalServiceImplLIZ != null) {
            scoreboardExternalServiceImplLIZ.LLJL(appId);
        }
    }

    @Override // X.InterfaceC1474600oMp
    public final ViewGroup V(Context context, String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCounterWindowView ");
        sb.append(appId);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImplLIZ = LIZ();
        if (scoreboardExternalServiceImplLIZ != null) {
            return scoreboardExternalServiceImplLIZ.V(context, appId);
        }
        return null;
    }

    @Override // X.InterfaceC1474600oMp
    public final void LJJLI(String appId, String counterId, C1474700oMz getCounterInfoListener) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(counterId, "counterId");
        Intrinsics.checkNotNullParameter(getCounterInfoListener, "getCounterInfoListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCounterRank ");
        sb.append(appId);
        sb.append(' ');
        sb.append(counterId);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImplLIZ = LIZ();
        if (scoreboardExternalServiceImplLIZ == null) {
            getCounterInfoListener.onFailed(-1, "impl not attached");
        } else {
            scoreboardExternalServiceImplLIZ.LJJLI(appId, counterId, getCounterInfoListener);
        }
    }

    @Override // X.InterfaceC1474600oMp
    public final void LLJJIII(String appId, long j, C1474540oMj configListener) throws JSONException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(configListener, "configListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getConfig ");
        sb.append(appId);
        sb.append(' ');
        sb.append(j);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImpl = this.a.get(Long.valueOf(j));
        if (scoreboardExternalServiceImpl == null) {
            configListener.onFailed(-1, "impl not attached");
        } else {
            scoreboardExternalServiceImpl.LLJJIII(appId, j, configListener);
        }
    }

    @Override // X.InterfaceC1474600oMp
    public final void P0(final String appId, final long j, C1474790oN8 eventListener) {
        InterfaceC21088917Xw interfaceC21088917Xw;
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(eventListener, "eventListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("subscribeScoreCountingEvent ");
        sb.append(appId);
        sb.append(' ');
        sb.append(j);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        compositeDisposable.add(Disposables.LIZ(new Action() { // from class: X.0ZRn
            @Override // io.reactivex.functions.Action
            public final void run() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("subscription disposed: ");
                sb2.append(appId);
                sb2.append(' ');
                sb2.append(j);
                C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb2));
            }
        }));
        eventListener.LIZ(compositeDisposable);
        RxUtilKt.LIZIZ(this.b.filter(new C21088317Xq(new ALambdaS40S0000100_43(j, 1))).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS28S1100100_43(appId, j, eventListener, 1), 136)), compositeDisposable);
        RxUtilKt.LIZIZ(this.c.filter(new C21088317Xq(new ALambdaS40S0000100_43(j, 2))).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS28S1100100_43(appId, j, eventListener, 2), 136)), compositeDisposable);
        ScoreboardExternalServiceImpl scoreboardExternalServiceImpl = this.a.get(Long.valueOf(j));
        if (scoreboardExternalServiceImpl != null && (interfaceC21088917Xw = scoreboardExternalServiceImpl.c) != null) {
            interfaceC21088917Xw.LIZJ(appId);
        }
    }

    @Override // X.InterfaceC1474600oMp
    public final void LJJIIZ(String appId, LinkMode linkMode, int i, C346701Gc c346701Gc, String prevCounterId, C1466810oAG startScoreCountingListener) throws JSONException {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(linkMode, "linkMode");
        Intrinsics.checkNotNullParameter(prevCounterId, "prevCounterId");
        Intrinsics.checkNotNullParameter(startScoreCountingListener, "startScoreCountingListener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startScoreCounting ");
        sb.append(appId);
        sb.append(' ');
        sb.append(linkMode);
        sb.append(' ');
        sb.append(i);
        sb.append(' ');
        sb.append(c346701Gc);
        sb.append(' ');
        sb.append(prevCounterId);
        C21223317um.LIZLLL("ScoreboardServiceFacade", StringBuilderCache.release(sb));
        ScoreboardExternalServiceImpl scoreboardExternalServiceImplLIZ = LIZ();
        if (scoreboardExternalServiceImplLIZ == null) {
            startScoreCountingListener.onFailed(-1, "impl not attached");
        } else {
            scoreboardExternalServiceImplLIZ.LJJIIZ(appId, linkMode, i, c346701Gc, prevCounterId, startScoreCountingListener);
        }
    }
}
