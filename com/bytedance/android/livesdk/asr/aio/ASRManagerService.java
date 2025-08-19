package com.bytedance.android.livesdk.asr.aio;

import X.C07VH;
import X.C0QFQ;
import X.C1E4P;
import X.C21248617yr;
import X.C468180IHl;
import X.InterfaceC1651160sxb;
import X.InterfaceC21221217uR;
import X.InterfaceC21248317yo;
import com.bytedance.android.livesdk.asr.ASRResult;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.android.livesdk.asr.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import java.util.Timer;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.concurrent.TimersKt;
import kotlin.jvm.internal.AFLambdaS408S0000000_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ASRManagerService implements InterfaceC1651160sxb, C07VH {
    public final C468180IHl a;
    public final Lazy b;
    public BehaviorSubject<InterfaceC21221217uR> c;
    public PthreadTimer d;
    public Timer e;
    public String f;
    public boolean g;
    public final AtomicBoolean h;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final GiftSpeechSdkManager LIZIZ() {
        return (GiftSpeechSdkManager) this.b.getValue();
    }

    @Override // X.C07VH
    public final void onStop() {
        stopASREngine();
        LIZ();
        LIZIZ().LIZIZ();
    }

    public final void LIZ() {
        this.a.a.clear();
        BehaviorSubject<InterfaceC21221217uR> behaviorSubject = this.c;
        if (behaviorSubject != null) {
            behaviorSubject.onComplete();
        }
        this.c = null;
    }

    @Override // X.InterfaceC1651160sxb
    public final void stopASREngine() {
        this.g = false;
        C468180IHl c468180IHl = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("final result ");
        sb.append(this.f);
        c468180IHl.LIZJ("stopASREngine", StringBuilderCache.release(sb));
        LIZIZ().LIZLLL();
        LIZIZ().LJII();
        PthreadTimer pthreadTimer = this.d;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        this.d = null;
        Timer timer = this.e;
        if (timer != null) {
            timer.cancel();
        }
        this.e = null;
    }

    @Override // X.InterfaceC1651160sxb
    public final void updateASRHotWords(List<String> hotWordsList) {
        Intrinsics.checkNotNullParameter(hotWordsList, "hotWordsList");
        LIZIZ().LJIIIZ(hotWordsList);
    }

    public ASRManagerService(C468180IHl giftASREventTracker) {
        Intrinsics.checkNotNullParameter(giftASREventTracker, "giftASREventTracker");
        this.a = giftASREventTracker;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 80));
        this.h = new AtomicBoolean(true);
    }

    @Override // X.InterfaceC1651160sxb
    public final Observable<InterfaceC21221217uR> startASREngine(List<String> hotWordsList) {
        Intrinsics.checkNotNullParameter(hotWordsList, "hotWordsList");
        if (this.g) {
            BehaviorSubject<InterfaceC21221217uR> behaviorSubject = this.c;
            if (behaviorSubject == null) {
                Observable<InterfaceC21221217uR> observableEmpty = Observable.empty();
                Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
                return observableEmpty;
            }
            return behaviorSubject;
        }
        this.g = true;
        if (this.c != null) {
            LIZ();
        }
        C1E4P c1e4p = null;
        this.f = null;
        this.c = BehaviorSubject.create();
        GiftSpeechSdkManager giftSpeechSdkManagerLIZIZ = LIZIZ();
        if (this.c != null) {
            c1e4p = new C1E4P() { // from class: com.bytedance.android.livesdk.asr.aio.ASRManagerService$createSpeechSdkListener$1
                @Override // X.C1E4P
                public final void LJI() {
                }

                @Override // X.C1E4P
                public final void LIZ(int i) {
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        interfaceC21221217uR.setText("");
                        interfaceC21221217uR.setStatusCode(i);
                        interfaceC21221217uR.setStep("startEngine");
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                }

                @Override // X.C1E4P
                public final void LIZIZ(String reqId) {
                    Intrinsics.checkNotNullParameter(reqId, "reqId");
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        interfaceC21221217uR.setText("");
                        interfaceC21221217uR.setStatusCode(0L);
                        interfaceC21221217uR.setStep("startEngine");
                        interfaceC21221217uR.setReqId(reqId);
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                }

                @Override // X.C1E4P
                public final void LJ(int i) {
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        interfaceC21221217uR.setText("");
                        interfaceC21221217uR.setStatusCode(i);
                        interfaceC21221217uR.setStep("setupEngine");
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                }

                @Override // X.C1E4P
                public final void LJFF(String reqId) {
                    Intrinsics.checkNotNullParameter(reqId, "reqId");
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        String str = this.LIZ.f;
                        if (str == null) {
                            str = "";
                        }
                        interfaceC21221217uR.setText(str);
                        interfaceC21221217uR.setStatusCode(0L);
                        interfaceC21221217uR.setStep("stopEngine");
                        interfaceC21221217uR.setReqId(reqId);
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                    this.LIZ.LIZ();
                }

                @Override // X.C1E4P
                public final void LIZJ(ASRResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    final ASRManagerService aSRManagerService = this.LIZ;
                    String strJoinToString$default = null;
                    if (aSRManagerService.e == null) {
                        long jLJI = C0QFQ.LIZ().LJI();
                        Timer timer = TimersKt.timer(null, false);
                        timer.schedule(new TransmitTimerTask() { // from class: X.18MT
                            public CallbackRunnable _d_p;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    StackCarrier.replay(this);
                                    aSRManagerService.h.set(true);
                                } finally {
                                    StackCarrier.restore(this);
                                }
                            }
                        }, 0L, jLJI);
                        aSRManagerService.e = timer;
                    }
                    List<ASRResult.Result> result2 = result.getResult();
                    if (result2 != null) {
                        strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(result2, null, null, null, 0, null, AFLambdaS408S0000000_49.get$arr$(21), 31, null);
                    }
                    ASRManagerService aSRManagerService2 = this.LIZ;
                    aSRManagerService2.f = strJoinToString$default;
                    if (!aSRManagerService2.h.get()) {
                        return;
                    }
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        if (strJoinToString$default == null) {
                            strJoinToString$default = "";
                        }
                        interfaceC21221217uR.setText(strJoinToString$default);
                        interfaceC21221217uR.setStatusCode(0L);
                        interfaceC21221217uR.setStep("asrResult");
                        interfaceC21221217uR.setReqId(result.getReqId());
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                    this.LIZ.h.set(false);
                }

                @Override // X.C1E4P
                public final void LIZLLL(ASRResult result) {
                    Intrinsics.checkNotNullParameter(result, "result");
                    C468180IHl c468180IHl = this.LIZ.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error code received ");
                    sb.append(result.getErrorCode());
                    c468180IHl.LIZIZ("onError", StringBuilderCache.release(sb), null);
                    Observer observer = this.LIZ.c;
                    if (observer != null) {
                        InterfaceC21248317yo interfaceC21248317yoLIZLLL = C21248617yr.LIZLLL(InterfaceC21221217uR.class);
                        InterfaceC21221217uR interfaceC21221217uR = (InterfaceC21221217uR) interfaceC21248317yoLIZLLL;
                        interfaceC21221217uR.setText("");
                        interfaceC21221217uR.setStatusCode(result.getErrorCode());
                        interfaceC21221217uR.setStep("error");
                        interfaceC21221217uR.setErrorMessage(result.getMessage());
                        interfaceC21221217uR.setReqId(result.getReqId());
                        observer.onNext(interfaceC21248317yoLIZLLL);
                    }
                }
            };
        }
        giftSpeechSdkManagerLIZIZ.LJ = c1e4p;
        LIZIZ().LJI();
        PthreadTimer pthreadTimer = this.d;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        PthreadTimer pthreadTimer2 = new PthreadTimer("ASRManagerService");
        this.d = pthreadTimer2;
        pthreadTimer2.schedule(new TransmitTimerTask() { // from class: X.0IHm
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                C468180IHl c468180IHl = this.b.a;
                c468180IHl.getClass();
                LogLevel logLevel = LogLevel.WARNING;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('[');
                sb.append("setupTimeOutTimer");
                sb.append("] ");
                sb.append("ASR Engine timeout！");
                c468180IHl.LIZ(logLevel, StringBuilderCache.release(sb), null);
                this.b.stopASREngine();
            }
        }, C0QFQ.LIZ().LJ());
        LIZIZ().LJIIIZ(hotWordsList);
        BehaviorSubject<InterfaceC21221217uR> behaviorSubject2 = this.c;
        if (behaviorSubject2 == null) {
            Observable<InterfaceC21221217uR> observableEmpty2 = Observable.empty();
            Intrinsics.checkNotNullExpressionValue(observableEmpty2, "empty(...)");
            return observableEmpty2;
        }
        return behaviorSubject2;
    }
}
