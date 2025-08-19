package com.bytedance.android.live.revlink.link.infra.rtcbiz;

import X.C07VH;
import X.C17AR;
import X.C20864816e3;
import X.C20881316gi;
import X.C20881416gj;
import X.C20900316jm;
import X.C20914716m6;
import X.C20923916na;
import X.C20934316pG;
import X.C20939316q4;
import X.C20940816qJ;
import X.C21223317um;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1641590siA;
import X.InterfaceC20873516fS;
import X.InterfaceC20878716gI;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20920216mz;
import X.InterfaceC20923716nY;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS67S1200000_43;
import com.bytedance.android.live.revlink.impl.model.BizType;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.livesdk.link.model.ILinkMicBattleMessage;
import com.bytedance.android.livesdk.link.model.ILinkMicInfo;
import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.android.livesdk.link.model.ILinkerReplyContent;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicBattleMessageBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.ExceptionsKt__ExceptionsKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RTCAdvanceManagerService extends C20914716m6 implements C07VH, InterfaceC20873516fS {
    public final InterfaceC20901816k1 a;
    public final InterfaceC20923716nY b;
    public final InterfaceC20896516jA c;
    public final InterfaceC20878716gI d;
    public final InterfaceC1641590siA e;
    public final NextLiveData<Long> f;
    public Disposable g;
    public final CompositeDisposable h;
    public long i;
    public final C20881416gj j;

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.h.clear();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.b.LJLILLLLZI(this);
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.tG0(1, this.j);
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ2 = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ2 != null) {
            interfaceC20920216mzLIZJ2.tG0(7, this.j);
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        if (!C20864816e3.LIZ()) {
            return;
        }
        DisposableKt.bind(C17AR.LIZLLL(this.c.LJ(), new AnonymousClass1(this)), this.h);
        this.b.LLIZ(this);
        InterfaceC20920216mz interfaceC20920216mzLIZJ = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ != null) {
            interfaceC20920216mzLIZJ.gx0(1, this.j);
        }
        InterfaceC20920216mz interfaceC20920216mzLIZJ2 = C20900316jm.LIZJ(this);
        if (interfaceC20920216mzLIZJ2 != null) {
            interfaceC20920216mzLIZJ2.gx0(7, this.j);
        }
        DisposableKt.bind(this.e.i91(C2482809hP.LIZJ(C2482709hO.LJFF), false, null).subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 415)), this.h);
    }

    /* renamed from: com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService$onStart$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<String, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, RTCAdvanceManagerService.class, "onRTCDataChanged", "onRTCDataChanged(Ljava/lang/String;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            Object objCreateFailure;
            RTCAdvanceManagerService rTCAdvanceManagerService = (RTCAdvanceManagerService) this.receiver;
            rTCAdvanceManagerService.getClass();
            if (C20940816qJ.LIZ.LIZIZ() && str != null) {
                if (!StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "pk_rts_key", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "pk_rtc_sei_key", false, 2, (Object) null)) {
                    return;
                }
                try {
                    rTCAdvanceManagerService.LJIILL(IPKLinkBizDataService.OpenBattleSource.SEIAck.getSource(), new JSONObject(str));
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.inf1.rtcbiz.RTCAdvanceManagerService", "onRTCDataChanged", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("parse rtc sei error: ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                C21223317um.LIZJ(4, "PkAdvanceManager", StringBuilderCache.release(sb), null);
            }
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService$onStart$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<ILinkMicBattleMessageBridge, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, RTCAdvanceManagerService.class, "onLinkMicBattleMsg", "onLinkMicBattleMsg(Lcom/bytedance/android/livesdk/link/model/bridge/ILinkMicBattleMessageBridge;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ILinkMicBattleMessageBridge iLinkMicBattleMessageBridge) {
            invoke2(iLinkMicBattleMessageBridge);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ILinkMicBattleMessageBridge p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            RTCAdvanceManagerService rTCAdvanceManagerService = (RTCAdvanceManagerService) this.receiver;
            rTCAdvanceManagerService.getClass();
            p0.castTo(ILinkMicBattleMessage.class);
            Disposable disposable = rTCAdvanceManagerService.g;
            if (disposable != null) {
                disposable.dispose();
            }
            C21223317um.LIZJ(4, "RTCAdvanceManagerService", "resetStatus", null);
        }
    }

    @Override // X.C20914716m6, X.InterfaceC20991816yX
    public final void LLIIIILZ(String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            LJIILL(IPKLinkBizDataService.OpenBattleSource.RTSAck.getSource(), new JSONObject(message));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.inf1.rtcbiz.RTCAdvanceManagerService", "onUserMessageReceivedOutsideRoom", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public final void LJIILL(String str, JSONObject jSONObject) {
        Object objCreateFailure;
        JSONObject jSONObject2;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("receive ");
            sb.append(str);
            sb.append("  ");
            sb.append(jSONObject);
            sb.append(' ');
            sb.append(this.d.Za());
            C21223317um.LIZJ(4, "RTCAdvanceManagerService", StringBuilderCache.release(sb), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rev.lin.inf1.rtcbiz.RTCAdvanceManagerService", "handleReplyMsgAck", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!jSONObject.has("pk_rts_key") && !jSONObject.has("pk_rtc_sei_key")) {
            return;
        }
        if (jSONObject.has("pk_rts_key")) {
            jSONObject2 = jSONObject.optJSONObject("pk_rts_key");
        } else {
            jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "pk_rtc_sei_key");
        }
        if (jSONObject2 == null) {
            return;
        }
        long jOptLong = jSONObject2.optLong("channel_id");
        int iOptInt = jSONObject2.optInt("status");
        if (jOptLong == this.d.Za() && iOptInt == 1) {
            this.f.setValue(Long.valueOf(jOptLong));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C20923916na c20923916naJ = this.a.J();
                c20923916naJ.getClass();
                JSONObject jSONObject3 = new JSONObject();
                C20881316gi.LIZLLL(jSONObject3, "throwable", ExceptionsKt__ExceptionsKt.stackTraceToString(thM1869exceptionOrNullimpl));
                C20939316q4 c20939316q4LJIILL = c20923916naJ.LJIILL();
                if (c20939316q4LJIILL != null) {
                    c20939316q4LJIILL.LJJJJJ("rtc_sei_parse_failure", jSONObject3, false);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.16gj] */
    public RTCAdvanceManagerService(RTCBizManagerService bizManagerService, InterfaceC20901816k1 linkInstanceService, InterfaceC20923716nY anchorRtcManager, InterfaceC20896516jA linkInternalDataSet, InterfaceC20878716gI revLinkHostService, InterfaceC1641590siA messageManagerService) {
        Intrinsics.checkNotNullParameter(bizManagerService, "bizManagerService");
        Intrinsics.checkNotNullParameter(linkInstanceService, "linkInstanceService");
        Intrinsics.checkNotNullParameter(anchorRtcManager, "anchorRtcManager");
        Intrinsics.checkNotNullParameter(linkInternalDataSet, "linkInternalDataSet");
        Intrinsics.checkNotNullParameter(revLinkHostService, "revLinkHostService");
        Intrinsics.checkNotNullParameter(messageManagerService, "messageManagerService");
        this.a = linkInstanceService;
        this.b = anchorRtcManager;
        this.c = linkInternalDataSet;
        this.d = revLinkHostService;
        this.e = messageManagerService;
        NextLiveData<Long> nextLiveData = new NextLiveData<>();
        nextLiveData.setValue(0L);
        this.f = nextLiveData;
        this.h = new CompositeDisposable();
        this.i = -3L;
        this.j = new C20934316pG() { // from class: X.16gj
            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void LLILZLL(C20986916xk params) {
                Intrinsics.checkNotNullParameter(params, "params");
                this.a.f.setValue(0L);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void dd(int i, ILinkerMessage linkerMessage, AbstractC20957716t2 abstractC20957716t2) {
                Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
                this.a.f.setValue(0L);
            }

            @Override // X.C20934316pG, X.InterfaceC20957316sy
            public final void xd(int i, ILinkerMessage _linkerMessage, AbstractC20957716t2 abstractC20957716t2) throws JSONException {
                ILinkerReplyContent reply;
                ILinkMicInfo toLinkmicInfo;
                String string;
                ILinkMicInfo fromLinkmicInfo;
                String interactIdStr;
                ILinkerReplyContent reply2;
                ILinkMicInfo toLinkmicInfo2;
                Intrinsics.checkNotNullParameter(_linkerMessage, "_linkerMessage");
                ILinkerMessage iLinkerMessage = (ILinkerMessage) _linkerMessage.castTo(ILinkerMessage.class);
                ILinkerReplyContent reply3 = iLinkerMessage.getReply();
                Integer numValueOf = null;
                if (reply3 != null) {
                    numValueOf = Integer.valueOf(reply3.getToBizType());
                }
                int iOrdinal = BizType.PK.ordinal();
                if (numValueOf == null || numValueOf.intValue() != iOrdinal) {
                    int iOrdinal2 = BizType.OpenGame.ordinal();
                    if (numValueOf == null || numValueOf.intValue() != iOrdinal2) {
                        return;
                    }
                }
                ILinkerReplyContent reply4 = iLinkerMessage.getReply();
                if (reply4 != null && ((int) reply4.getReplyStatus()) == 1) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("ts", System.currentTimeMillis());
                    jSONObject.put("channel_id", this.a.d.Za());
                    jSONObject.put("status", 1);
                    Disposable disposable = this.a.g;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    C20951916s6 c20951916s6 = C20951916s6.LIZ;
                    c20951916s6.getClass();
                    int iIntValue = ((Number) C20951916s6.LJIILLIIL.getValue(c20951916s6, C20951916s6.LIZIZ[14])).intValue();
                    ILinkerReplyContent reply5 = iLinkerMessage.getReply();
                    if (reply5 == null || (fromLinkmicInfo = reply5.getFromLinkmicInfo()) == null || (interactIdStr = fromLinkmicInfo.getInteractIdStr()) == null || interactIdStr.length() == 0 ? (reply = iLinkerMessage.getReply()) == null || (toLinkmicInfo = reply.getToLinkmicInfo()) == null || (string = Long.valueOf(toLinkmicInfo.getInteractId()).toString()) == null : (reply2 = iLinkerMessage.getReply()) == null || (toLinkmicInfo2 = reply2.getToLinkmicInfo()) == null || (string = toLinkmicInfo2.getInteractIdStr()) == null) {
                        string = "";
                    }
                    RTCAdvanceManagerService rTCAdvanceManagerService = this.a;
                    Scheduler schedulerComputation = Schedulers.computation();
                    Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
                    Observable<Long> observableInterval = Observable.interval(0, iIntValue, TimeUnit.MILLISECONDS, schedulerComputation);
                    Intrinsics.checkNotNullExpressionValue(observableInterval, "interval(startDelayMilli….MILLISECONDS, scheduler)");
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                    rTCAdvanceManagerService.g = observableInterval.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS67S1200000_43(jSONObject, string, this.a, 3), 416));
                }
            }
        };
    }
}
