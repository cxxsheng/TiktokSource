package com.bytedance.android.livesdk.chatroom.replay.enter.preload;

import X.AbstractC2306981FBt;
import X.C2306991FBu;
import X.C2307001FBv;
import X.C2307041FBz;
import X.C268890AYy;
import X.HandlerC2306931FBo;
import X.HandlerC2306951FBq;
import X.InterfaceC2306941FBp;
import X.InterfaceC2306961FBr;
import X.InterfaceC2307021FBx;
import Y.AConsumerS137S0100000_50;
import android.os.Looper;
import android.os.Message;
import com.bytedance.android.livesdk.chatroom.replay.enter.preload.BasePreLoadExecutor;
import com.bytedance.android.livesdk.chatroom.replay_api.model.IReplayPreLoadRequest;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IReplayPreLoadExecutor;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttvideoengine.TTVideoEngine;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS94S0201000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BasePreLoadExecutor implements IReplayPreLoadExecutor {
    public final InterfaceC2306961FBr LIZ;
    public final InterfaceC2306941FBp LIZIZ;
    public final String LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public HandlerC2306931FBo LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public final HashMap<Long, C2306991FBu> LJIIIIZZ;
    public final C2307001FBv LJIIIZ;
    public final AtomicInteger LJIIJ;
    public final Set<Integer> LJIIJJI;

    public abstract boolean LIZ(long j);

    public final HandlerC2306951FBq LIZIZ() {
        return (HandlerC2306951FBq) this.LJI.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IReplayPreLoadExecutor
    public final void release() {
        Message messageObtainMessage;
        HandlerC2306931FBo handlerC2306931FBo;
        HandlerC2306931FBo handlerC2306931FBo2 = this.LJ;
        if (handlerC2306931FBo2 != null && (messageObtainMessage = handlerC2306931FBo2.obtainMessage(5)) != null && (handlerC2306931FBo = this.LJ) != null) {
            AsyncStackHandler.sendMessageAtFrontOfQueue(handlerC2306931FBo, messageObtainMessage);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dd, code lost:
    
        if (r12 >= 0) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x010b, code lost:
    
        if (r6 < 2001) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:48:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.enter.preload.BasePreLoadExecutor.LIZJ():void");
    }

    @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IReplayPreLoadExecutor
    public final <T extends IReplayPreLoadRequest> int preLoad(T request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (this.LJII) {
            return -3;
        }
        AbstractC2306981FBt<? extends C2307041FBz> abstractC2306981FBtLJFF = this.LIZ.LJFF(request);
        if (abstractC2306981FBtLJFF == null) {
            return -1;
        }
        if (!abstractC2306981FBtLJFF.LIZ(request)) {
            return -2;
        }
        Observable<ReplayVideoInfoApi.EpisodeInfoResponseData> observableLIZIZ = abstractC2306981FBtLJFF.LIZIZ(request);
        if (observableLIZIZ == null) {
            return 0;
        }
        if (this.LIZLLL == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(this.LIZJ);
            this.LIZLLL = pthreadHandlerThreadV2;
            ThreadMethodProxy.start(pthreadHandlerThreadV2);
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = this.LIZLLL;
        final Looper looper = null;
        if (pthreadHandlerThreadV22 != null && pthreadHandlerThreadV22.getLooper() != null && this.LJ == null) {
            PthreadHandlerThreadV2 pthreadHandlerThreadV23 = this.LIZLLL;
            if (pthreadHandlerThreadV23 != null) {
                looper = pthreadHandlerThreadV23.getLooper();
            }
            Intrinsics.checkNotNull(looper);
            TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.1FBo
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        LJI(message);
                    } finally {
                        StackCarrier.restore();
                    }
                }

                public final void LJI(Message msg) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV24;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    BasePreLoadExecutor basePreLoadExecutor = this.r;
                    basePreLoadExecutor.getClass();
                    int i = msg.what;
                    if (i != 1) {
                        if (i != 2 && i != 3 && i != 4) {
                            if (i == 5) {
                                basePreLoadExecutor.LJII = true;
                                Message messageObtainMessage = basePreLoadExecutor.LIZIZ().obtainMessage(101, basePreLoadExecutor);
                                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                                basePreLoadExecutor.LIZIZ().sendMessage(messageObtainMessage);
                                HandlerC2306931FBo handlerC2306931FBo = basePreLoadExecutor.LJ;
                                if (handlerC2306931FBo != null) {
                                    QmiHandler.removeCallbacksAndMessages2(handlerC2306931FBo, null);
                                }
                                Collection<C2306991FBu> collectionValues = basePreLoadExecutor.LJIIIIZZ.values();
                                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                Iterator<T> it = collectionValues.iterator();
                                while (it.hasNext()) {
                                    String str = ((C2306991FBu) it.next()).LIZLLL;
                                    if (str != null) {
                                        TTVideoEngine.cancelPreloadTaskByVideoId(str);
                                    }
                                }
                                basePreLoadExecutor.LJIIIIZZ.clear();
                                basePreLoadExecutor.LIZIZ.clear();
                                PthreadHandlerThreadV2 pthreadHandlerThreadV25 = basePreLoadExecutor.LIZLLL;
                                if (pthreadHandlerThreadV25 != null && pthreadHandlerThreadV25.getLooper() != null && (pthreadHandlerThreadV24 = basePreLoadExecutor.LIZLLL) != null) {
                                    pthreadHandlerThreadV24.quit();
                                }
                                basePreLoadExecutor.LJ = null;
                                basePreLoadExecutor.LIZLLL = null;
                                return;
                            }
                            return;
                        }
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Long");
                        long jLongValue = ((Long) obj).longValue();
                        if (!basePreLoadExecutor.LJII) {
                            if (i != 2) {
                                if (i != 3) {
                                    if (basePreLoadExecutor.LJIIIIZZ.containsKey(Long.valueOf(jLongValue))) {
                                        basePreLoadExecutor.LJIIIIZZ.remove(Long.valueOf(jLongValue));
                                    }
                                    basePreLoadExecutor.LIZJ();
                                    return;
                                } else {
                                    if (basePreLoadExecutor.LJIIIIZZ.containsKey(Long.valueOf(jLongValue))) {
                                        basePreLoadExecutor.LJIIIIZZ.remove(Long.valueOf(jLongValue));
                                    }
                                    basePreLoadExecutor.LIZJ();
                                    return;
                                }
                            }
                            if (basePreLoadExecutor.LJIIIIZZ.containsKey(Long.valueOf(jLongValue))) {
                                basePreLoadExecutor.LJIIIIZZ.remove(Long.valueOf(jLongValue));
                            }
                            Message messageObtainMessage2 = basePreLoadExecutor.LIZIZ().obtainMessage(102, Long.valueOf(jLongValue));
                            Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
                            basePreLoadExecutor.LIZIZ().sendMessage(messageObtainMessage2);
                            basePreLoadExecutor.LIZJ();
                            return;
                        }
                        return;
                    }
                    Object obj2 = msg.obj;
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Pair<com.bytedance.android.livesdk.chatroom.replay_api.utils.ReplayPreLoadRequest, kotlin.collections.List<com.bytedance.android.livesdkapi.depend.model.live.episode.Episode>>");
                    Pair pair = (Pair) obj2;
                    int i2 = msg.arg1;
                    Object first = pair.getFirst();
                    List<? extends Episode> list = (List) pair.getSecond();
                    Message messageObtainMessage3 = basePreLoadExecutor.LIZIZ().obtainMessage(100, new Pair(first, list));
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage3, "obtainMessage(...)");
                    basePreLoadExecutor.LIZIZ().sendMessage(messageObtainMessage3);
                    if (!basePreLoadExecutor.LJIIJJI.contains(Integer.valueOf(i2))) {
                        basePreLoadExecutor.LIZIZ.LIZJ(list);
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            ((Map) basePreLoadExecutor.LJFF.getValue()).put(Long.valueOf(((Episode) it2.next()).getId()), first);
                            basePreLoadExecutor.LIZJ();
                        }
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "BasePreLoadExecutor_initWorkerThread");
            this.LJ = (HandlerC2306931FBo) transmitHandler;
        }
        int iIncrementAndGet = this.LJIIJ.incrementAndGet();
        observableLIZIZ.observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS94S0201000_50(this, (BasePreLoadExecutor) request, iIncrementAndGet, 4), 7), new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, 43), 7));
        return iIncrementAndGet;
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1FBv] */
    public BasePreLoadExecutor(InterfaceC2306961FBr preLoadCallback, C268890AYy preLoadDataSource) {
        Intrinsics.checkNotNullParameter(preLoadCallback, "preLoadCallback");
        Intrinsics.checkNotNullParameter(preLoadDataSource, "preLoadDataSource");
        this.LIZ = preLoadCallback;
        this.LIZIZ = preLoadDataSource;
        this.LIZJ = "SimplePreLoadExecutor";
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(16));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 64));
        this.LJIIIIZZ = new HashMap<>();
        this.LJIIIZ = new InterfaceC2307021FBx() { // from class: X.1FBv
            @Override // X.InterfaceC2307021FBx
            public final void LIZ(long j) {
                Message messageObtainMessage;
                HandlerC2306931FBo handlerC2306931FBo;
                HandlerC2306931FBo handlerC2306931FBo2 = this.LIZ.LJ;
                if (handlerC2306931FBo2 != null && (messageObtainMessage = handlerC2306931FBo2.obtainMessage(4, Long.valueOf(j))) != null && (handlerC2306931FBo = this.LIZ.LJ) != null) {
                    handlerC2306931FBo.sendMessage(messageObtainMessage);
                }
            }

            @Override // X.InterfaceC2307021FBx
            public final void LIZIZ(long j) {
                Message messageObtainMessage;
                HandlerC2306931FBo handlerC2306931FBo;
                HandlerC2306931FBo handlerC2306931FBo2 = this.LIZ.LJ;
                if (handlerC2306931FBo2 != null && (messageObtainMessage = handlerC2306931FBo2.obtainMessage(3, Long.valueOf(j))) != null && (handlerC2306931FBo = this.LIZ.LJ) != null) {
                    handlerC2306931FBo.sendMessage(messageObtainMessage);
                }
            }

            @Override // X.InterfaceC2307021FBx
            public final void onSucceed(long j) {
                Message messageObtainMessage;
                HandlerC2306931FBo handlerC2306931FBo;
                HandlerC2306931FBo handlerC2306931FBo2 = this.LIZ.LJ;
                if (handlerC2306931FBo2 != null && (messageObtainMessage = handlerC2306931FBo2.obtainMessage(2, Long.valueOf(j))) != null && (handlerC2306931FBo = this.LIZ.LJ) != null) {
                    handlerC2306931FBo.sendMessage(messageObtainMessage);
                }
            }
        };
        this.LJIIJ = new AtomicInteger();
        this.LJIIJJI = new LinkedHashSet();
    }
}
