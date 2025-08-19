package com.bytedance.android.live.profit.lottery;

import X.AbstractC21079817Uj;
import X.C1628260sMf;
import X.C1628270sMg;
import X.C1758800vlD;
import X.C17UY;
import X.C17UZ;
import X.C21072017Rj;
import X.C21072517Ro;
import X.C21073517Ry;
import X.C21079217Ud;
import X.C21079317Ue;
import X.C21079417Uf;
import X.C2481609hD;
import X.C776930USy;
import X.InterfaceC1628320sMl;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641580si9;
import X.InterfaceC1642330sjM;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.lottery.LotteryTraceMonitor;
import com.bytedance.android.livesdk.message.model.ILotteryEventMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class LotteryIMDataSource implements Disposable {
    public final CompositeDisposable a;
    public final InterfaceC1628320sMl b;
    public final InterfaceC1642330sjM c;
    public final PublishSubject<AbstractC21079817Uj> d;
    public final PublishSubject e;
    public final PublishSubject<C1758800vlD> f;
    public final PublishSubject g;
    public final PublishSubject<C776930USy> h;
    public final PublishSubject i;
    public final PublishSubject<C17UZ> j;
    public final PublishSubject k;
    public final BehaviorSubject<C21072017Rj> l;

    /* renamed from: m, reason: collision with root package name */
    public final BehaviorSubject f6049m;
    public final Function1<InterfaceC1638720sdX, Unit> n;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        this.a.dispose();
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return this.a.isDisposed();
    }

    public final void LIZ(ILotteryEventMessage iLotteryEventMessage, long j) {
        Object objValueOf;
        Object objValueOf2;
        Object objValueOf3;
        Object objValueOf4;
        Object objValueOf5;
        AbstractC21079817Uj c21079417Uf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("time = ");
        sb.append(System.currentTimeMillis());
        ALogger.i("HOT_LOTTERY", StringBuilderCache.release(sb));
        LotteryTraceMonitor.EventName eventName = LotteryTraceMonitor.EventName.lottery_init_im;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lotterystatus = ");
        String str = "";
        if (iLotteryEventMessage == null) {
            objValueOf = "";
        } else {
            objValueOf = Integer.valueOf(iLotteryEventMessage.getLotteryStatus());
        }
        sb2.append(objValueOf);
        sb2.append(" starttime = ");
        if (iLotteryEventMessage == null) {
            objValueOf2 = "";
        } else {
            objValueOf2 = Long.valueOf(iLotteryEventMessage.getLotteryStartTime());
        }
        sb2.append(objValueOf2);
        sb2.append(" CurrentTime = ");
        if (iLotteryEventMessage == null) {
            objValueOf3 = "";
        } else {
            objValueOf3 = Long.valueOf(iLotteryEventMessage.getLotteryCurrentTime());
        }
        sb2.append(objValueOf3);
        sb2.append(" drawtime = ");
        if (iLotteryEventMessage == null) {
            objValueOf4 = "";
        } else {
            objValueOf4 = Long.valueOf(iLotteryEventMessage.getLotteryDrawTime());
        }
        sb2.append(objValueOf4);
        sb2.append(" lotteryid = ");
        if (iLotteryEventMessage == null) {
            objValueOf5 = "";
        } else {
            objValueOf5 = Long.valueOf(iLotteryEventMessage.getLotteryId());
        }
        sb2.append(objValueOf5);
        LotteryTraceMonitor.LIZ(eventName, StringBuilderCache.release(sb2));
        int lotteryStatus = iLotteryEventMessage.getLotteryStatus();
        if (lotteryStatus != 1) {
            if (lotteryStatus != 2) {
                if (lotteryStatus != 3) {
                    if (lotteryStatus == 5) {
                        C21072517Ro c21072517RoLIZ = C17UY.LIZ(iLotteryEventMessage, j, this.c);
                        String lotteryRulePageScheme = iLotteryEventMessage.getLotteryRulePageScheme();
                        if (lotteryRulePageScheme == null) {
                            lotteryRulePageScheme = "";
                        }
                        String lotteryAuditFailureReason = iLotteryEventMessage.getLotteryAuditFailureReason();
                        if (lotteryAuditFailureReason != null) {
                            str = lotteryAuditFailureReason;
                        }
                        c21079417Uf = new C21079217Ud(c21072517RoLIZ, new C21073517Ry(lotteryRulePageScheme, str));
                    } else {
                        return;
                    }
                } else {
                    c21079417Uf = new AbstractC21079817Uj(C17UY.LIZ(iLotteryEventMessage, j, this.c)) { // from class: X.17Uh
                        public final C21072517Ro LIZ;

                        @Override // X.AbstractC21079817Uj
                        public final C21072517Ro LIZ() {
                            return this.LIZ;
                        }

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("LotteryIMDataSource$LocalLotteryEvent$LotteryCanceled:%s", this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(info, "info");
                            this.LIZ = info;
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C21079617Uh)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C21079617Uh) obj).LIZ}, new Object[]{this.LIZ});
                        }
                    };
                }
            } else {
                c21079417Uf = new C21079317Ue(C17UY.LIZ(iLotteryEventMessage, j, this.c));
            }
        } else {
            c21079417Uf = new C21079417Uf(C17UY.LIZ(iLotteryEventMessage, j, this.c));
        }
        this.d.onNext(c21079417Uf);
    }

    public LotteryIMDataSource(InterfaceC1641580si9 messageService, CompositeDisposable cd, InterfaceC1628320sMl wrdsService, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(cd, "cd");
        Intrinsics.checkNotNullParameter(wrdsService, "wrdsService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = cd;
        this.b = wrdsService;
        this.c = roomDataService;
        PublishSubject<AbstractC21079817Uj> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.d = publishSubjectCreate;
        this.e = publishSubjectCreate;
        PublishSubject<C1758800vlD> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.f = publishSubjectCreate2;
        this.g = publishSubjectCreate2;
        PublishSubject<C776930USy> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.h = publishSubjectCreate3;
        this.i = publishSubjectCreate3;
        PublishSubject<C17UZ> publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.j = publishSubjectCreate4;
        this.k = publishSubjectCreate4;
        BehaviorSubject<C21072017Rj> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.l = behaviorSubjectCreate;
        this.f6049m = behaviorSubjectCreate;
        ALambdaS927S0100000_43 aLambdaS927S0100000_43 = new ALambdaS927S0100000_43(this, 161);
        this.n = aLambdaS927S0100000_43;
        messageService.addInterceptor(new IInterceptor() { // from class: X.17Rz
            @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
            public final boolean onMessage(IMessage iMessage) {
                if (!(iMessage instanceof ILotteryEventMessage) || C21071917Ri.LJ().LIZ == 1) {
                    return false;
                }
                return true;
            }
        });
        C2481609hD.LIZIZ.getClass();
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJJI, false, null).subscribe(new AConsumerS130S0100000_43((Function1) aLambdaS927S0100000_43, NitaOptAB.OPEN_ALL)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJJIFFI, false, null).subscribe(new AConsumerS130S0100000_43((Function1) aLambdaS927S0100000_43, NitaOptAB.OPEN_ALL)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJJII, false, null).subscribe(new AConsumerS130S0100000_43((Function1) aLambdaS927S0100000_43, NitaOptAB.OPEN_ALL)), cd);
        RxUtilKt.LIZIZ(messageService.i91(C2481609hD.LJJIII, false, null).subscribe(new AConsumerS130S0100000_43((Function1) aLambdaS927S0100000_43, NitaOptAB.OPEN_ALL)), cd);
        cd.add(Disposables.LIZ(new AActionS602S0100000_43(this, 8)));
        C1628260sMf c1628260sMf = ((C1628270sMg) wrdsService.hH0(AFLambdaS330S0000000_32.get$arr$(21))).LIZLLL;
        KProperty<Object> property = C1628270sMg.LJ[0];
        c1628260sMf.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        RxUtilKt.LIZIZ(c1628260sMf.LIZ().LIZ().subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 162), NitaOptAB.OPEN_ALL)), cd);
    }
}
