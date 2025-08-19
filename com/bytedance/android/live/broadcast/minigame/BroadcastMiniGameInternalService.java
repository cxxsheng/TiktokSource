package com.bytedance.android.live.broadcast.minigame;

import X.C02OF;
import X.C1408570meK;
import X.C1419410mvo;
import X.C1446260nd7;
import X.C1446400ndL;
import X.C1447070neQ;
import X.C1447080neR;
import X.C1447090neS;
import X.C1447100neT;
import X.C1447110neU;
import X.C1447120neV;
import X.C1447150neY;
import X.C1448300ngP;
import X.C1457540nvJ;
import X.C1566205xx;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1417500msj;
import X.InterfaceC1447000neJ;
import X.InterfaceC1447010neK;
import X.InterfaceC1447170nea;
import X.InterfaceC639450Ovs;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.bytedance.android.live.broadcast.api.BroadcastMiniGameApi;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastBaseClient;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostVerify;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.eventbus.LiveRealStartEvent;
import com.bytedance.android.livesdkapi.minigame.AuthorizeCallback;
import com.bytedance.android.livesdkapi.minigame.CanStartLiveCallback;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.IPushStream;
import com.bytedance.android.livesdkapi.minigame.InitLiveSDKCallback;
import com.bytedance.android.livesdkapi.minigame.TwoElementAuthCallback;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class BroadcastMiniGameInternalService implements IBroadcastMiniGameService {
    public MiniGameStartLiveViewModel a;
    public Disposable b;
    public final Context c;
    public final Lazy d;
    public C1448300ngP e;
    public C1457540nvJ f;
    public AudienceModule g;
    public final Lazy h;
    public C1419410mvo i;
    public CanStartLiveCallback j;

    public final MiniGameStartLiveViewModel LIZIZ() {
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = this.a;
        if (miniGameStartLiveViewModel != null) {
            return miniGameStartLiveViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IMessageModule getMessageModule() {
        C1457540nvJ c1457540nvJ = this.f;
        if (c1457540nvJ == null) {
            C1457540nvJ c1457540nvJ2 = new C1457540nvJ(this);
            this.f = c1457540nvJ2;
            return c1457540nvJ2;
        }
        return c1457540nvJ;
    }

    public BroadcastMiniGameInternalService() {
        Context context = ((IHostContext) ServiceManager.LJIIJ(IHostContext.class)).context();
        Intrinsics.checkNotNullExpressionValue(context, "context(...)");
        this.c = context;
        this.d = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(138));
        this.h = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(137));
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IAudienceModule getAudienceModule() {
        AudienceModule audienceModule = this.g;
        if (audienceModule == null) {
            Room value = LIZIZ().getRoom().getValue();
            IMessageModule messageModule = getMessageModule();
            Intrinsics.checkNotNull(messageModule, "null cannot be cast to non-null type com.bytedance.android.live.broadcast.minigame.IMessageManagerProvider");
            AudienceModule audienceModule2 = new AudienceModule(this, value, ((InterfaceC1447170nea) messageModule).LJIIL());
            this.g = audienceModule2;
            return audienceModule2;
        }
        return audienceModule;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void onDestroy() {
        ((CompositeDisposable) this.d.getValue()).clear();
        Disposable disposable = this.b;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModelDisposable");
            disposable = null;
        }
        disposable.dispose();
        C1448300ngP c1448300ngP = this.e;
        if (c1448300ngP != null) {
            Disposable disposable2 = c1448300ngP.LJIIJ;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            InterfaceC639450Ovs interfaceC639450Ovs = c1448300ngP.LIZIZ;
            if (interfaceC639450Ovs != null) {
                interfaceC639450Ovs.release();
            }
            c1448300ngP.LIZIZ = null;
        }
        this.e = null;
        C1457540nvJ c1457540nvJ = this.f;
        if (c1457540nvJ != null) {
            c1457540nvJ.e.stopMessage(true);
            c1457540nvJ.e.release();
            QmiHandler.removeCallbacksAndMessages2(c1457540nvJ.d, null);
        }
        this.f = null;
        this.g = null;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final IPushStream getPushStream() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtGl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        CompositeDisposable compositeDisposable;
        InterfaceC1162204Zt<Room> room;
        Observable<Room> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        CompositeDisposable compositeDisposable2;
        Observable<Message> observableOnValueChanged3;
        Disposable disposableSubscribe3;
        CompositeDisposable compositeDisposable3;
        C1448300ngP c1448300ngP = this.e;
        if (c1448300ngP == null) {
            c1448300ngP = new C1448300ngP(this);
            MiniGameStartLiveViewModel vm = LIZIZ();
            Intrinsics.checkNotNullParameter(vm, "vm");
            c1448300ngP.LIZ = vm;
            InterfaceC1162204Zt<Message> interfaceC1162204ZtCl1 = vm.cl1();
            if (interfaceC1162204ZtCl1 != null && (observableOnValueChanged3 = interfaceC1162204ZtCl1.onValueChanged()) != null && (disposableSubscribe3 = observableOnValueChanged3.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(c1448300ngP, 5), 5))) != null && (compositeDisposable3 = c1448300ngP.LIZJ) != null) {
                compositeDisposable3.add(disposableSubscribe3);
            }
            MiniGameStartLiveViewModel miniGameStartLiveViewModel = c1448300ngP.LIZ;
            if (miniGameStartLiveViewModel != null && (room = miniGameStartLiveViewModel.getRoom()) != null && (observableOnValueChanged2 = room.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS899S0100000_15(c1448300ngP, 30), 5))) != null && (compositeDisposable2 = c1448300ngP.LIZJ) != null) {
                compositeDisposable2.add(disposableSubscribe2);
            }
            MiniGameStartLiveViewModel miniGameStartLiveViewModel2 = c1448300ngP.LIZ;
            if (miniGameStartLiveViewModel2 != null && (interfaceC1162204ZtGl1 = miniGameStartLiveViewModel2.gl1()) != null && (observableOnValueChanged = interfaceC1162204ZtGl1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS914S0100000_30(c1448300ngP, 163), 5))) != null && (compositeDisposable = c1448300ngP.LIZJ) != null) {
                compositeDisposable.add(disposableSubscribe);
            }
            this.e = c1448300ngP;
        }
        return c1448300ngP;
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void canStartLive(CanStartLiveCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        this.j = cb;
        InterfaceC1447010neK interfaceC1447010neK = LIZIZ().f;
        if (interfaceC1447010neK != null) {
            interfaceC1447010neK.process();
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void twoElementAuth(TwoElementAuthCallback cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        Disposable disposableSubscribe = ((BroadcastMiniGameApi) LiveBroadcastBaseClient.LIZ(BroadcastMiniGameApi.class)).idCardVerify("from_small_game").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(cb, 154), 98), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(cb, 155), 98));
        if (disposableSubscribe != null) {
            ((CompositeDisposable) this.d.getValue()).add(disposableSubscribe);
        }
    }

    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void initTTLiveSDK(InitLiveSDKCallback cb) {
        C1446400ndL c1446400ndLLIZJ;
        C1446400ndL c1446400ndLLIZJ2;
        boolean z;
        Intrinsics.checkNotNullParameter(cb, "cb");
        ((IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class)).init();
        Pair pairLIZ = C183P.LIZ(new ALambdaS850S0100000_19(MiniGameStartLiveViewModel.class, (Class<Object>) 19));
        MiniGameStartLiveViewModel miniGameStartLiveViewModel = (MiniGameStartLiveViewModel) pairLIZ.getFirst();
        Intrinsics.checkNotNullParameter(miniGameStartLiveViewModel, "<set-?>");
        this.a = miniGameStartLiveViewModel;
        this.b = (Disposable) pairLIZ.getSecond();
        MiniGameStartLiveViewModel miniGameStartLiveViewModelLIZIZ = LIZIZ();
        Disposable disposableSubscribe = miniGameStartLiveViewModelLIZIZ.bl1().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 152), 98));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        ((CompositeDisposable) this.d.getValue()).add(disposableSubscribe);
        Disposable disposableSubscribe2 = miniGameStartLiveViewModelLIZIZ.getRoom().onValueChanged().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 153), 98));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe2, "subscribe(...)");
        ((CompositeDisposable) this.d.getValue()).add(disposableSubscribe2);
        Context context = this.c;
        MiniGameStartLiveViewModel viewModel = LIZIZ();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        ArrayList arrayList = new ArrayList();
        C1447090neS c1447090neS = new C1447090neS();
        c1447090neS.LIZ = viewModel;
        arrayList.add(c1447090neS);
        C1447100neT c1447100neT = new C1447100neT();
        c1447100neT.LIZ = viewModel;
        arrayList.add(c1447100neT);
        C1447120neV c1447120neV = new C1447120neV();
        c1447120neV.LIZ = viewModel;
        arrayList.add(c1447120neV);
        C1447150neY c1447150neY = new C1447150neY();
        c1447150neY.LIZ = viewModel;
        arrayList.add(c1447150neY);
        InterfaceC1447000neJ interfaceC1447000neJ = miniGameStartLiveViewModelLIZIZ.e;
        C1446400ndL c1446400ndLLIZJ3 = null;
        if (interfaceC1447000neJ != null) {
            c1446400ndLLIZJ = interfaceC1447000neJ.LIZJ(arrayList, new C1446260nd7(context));
        } else {
            c1446400ndLLIZJ = null;
        }
        miniGameStartLiveViewModelLIZIZ.f = c1446400ndLLIZJ;
        ArrayList arrayList2 = new ArrayList();
        C1447080neR c1447080neR = new C1447080neR();
        c1447080neR.LIZ = viewModel;
        arrayList2.add(c1447080neR);
        C1447070neQ c1447070neQ = new C1447070neQ();
        c1447070neQ.LIZ = viewModel;
        arrayList2.add(c1447070neQ);
        InterfaceC1447000neJ interfaceC1447000neJ2 = miniGameStartLiveViewModelLIZIZ.e;
        if (interfaceC1447000neJ2 != null) {
            c1446400ndLLIZJ2 = interfaceC1447000neJ2.LIZJ(arrayList2, new C1446260nd7(context));
        } else {
            c1446400ndLLIZJ2 = null;
        }
        miniGameStartLiveViewModelLIZIZ.g = c1446400ndLLIZJ2;
        ArrayList arrayList3 = new ArrayList();
        C1447110neU c1447110neU = new C1447110neU();
        c1447110neU.LIZ = viewModel;
        arrayList3.add(c1447110neU);
        InterfaceC1447000neJ interfaceC1447000neJ3 = miniGameStartLiveViewModelLIZIZ.e;
        if (interfaceC1447000neJ3 != null) {
            c1446400ndLLIZJ3 = interfaceC1447000neJ3.LIZJ(arrayList3, new C1446260nd7(context));
        }
        miniGameStartLiveViewModelLIZIZ.h = c1446400ndLLIZJ3;
        if (TTLiveService.getLiveService() != null) {
            z = true;
        } else {
            z = false;
        }
        cb.onResult(z);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0mvo] */
    @Override // com.bytedance.android.livesdkapi.minigame.IBroadcastMiniGameService
    public final void authorize(Context appContext, final AuthorizeCallback cb) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(cb, "cb");
        Bundle bundle = new Bundle();
        bundle.putString("live_type", "screen_record");
        bundle.putString("enter_from", "from_small_game");
        Boolean value = C1408570meK.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        bundle.putBoolean("use_new_cert_api", value.booleanValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"cert_id\":\"\",\"hotsoon_certification_status\":0.0,\"now\":");
        sb.append(System.currentTimeMillis());
        sb.append(",\"real_name\":\"\"}");
        String strRelease = StringBuilderCache.release(sb);
        this.i = new InterfaceC1417500msj() { // from class: X.0mvo
            @Override // X.InterfaceC1417500msj
            public final void onCancel() {
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZ() {
                ALogger.i("IStartLiveVerifyCallback", "onStartVerifyPage in mini_game_live");
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZJ(HashMap<String, String> map) {
                ALogger.i("IStartLiveVerifyCallback", "agreeToStartLive in mini_game_live");
                this.LIZ.LIZIZ().fl1().setValue(Boolean.TRUE);
                cb.onResult(true);
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZLLL(C1417240msJ c1417240msJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onLiveVerfifyResult in mini_game_live, isVerified = ");
                sb2.append(Boolean.valueOf(c1417240msJ.LIZ()));
                ALogger.i("IStartLiveVerifyCallback", StringBuilderCache.release(sb2));
                boolean z = true;
                if (!c1417240msJ.LIZ()) {
                    z = false;
                }
                this.LIZ.LIZIZ().fl1().setValue(Boolean.valueOf(z));
                cb.onResult(z);
            }

            @Override // X.InterfaceC1417500msj
            public final void LIZIZ(LiveRealStartEvent liveRealStartEvent) {
                Boolean boolValueOf;
                ALogger.e("IStartLiveVerifyCallback", "onVerifyResult in mini_game_live");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("isVerified = ");
                Boolean boolValueOf2 = null;
                if (liveRealStartEvent != null) {
                    boolValueOf = Boolean.valueOf(liveRealStartEvent.LIZIZ());
                } else {
                    boolValueOf = null;
                }
                sb2.append(boolValueOf);
                sb2.append(", isArtificialVerifySuccess = ");
                if (liveRealStartEvent != null) {
                    boolValueOf2 = Boolean.valueOf(liveRealStartEvent.LIZ());
                }
                sb2.append(boolValueOf2);
                Logger.d("mini_game_live", StringBuilderCache.release(sb2));
                boolean z = true;
                if (liveRealStartEvent == null || (!liveRealStartEvent.LIZIZ() && !liveRealStartEvent.LIZ())) {
                    z = false;
                }
                this.LIZ.LIZIZ().fl1().setValue(Boolean.valueOf(z));
                cb.onResult(z);
            }
        };
        ((IHostVerify) ServiceManager.LJIIJ(IHostVerify.class)).verifyForStartLive(appContext, 109, strRelease, bundle, (InterfaceC1417500msj) C02OF.LIZ(this.i));
    }
}
