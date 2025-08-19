package Y;

import X.AbstractC21124617er;
import X.C1418360mu7;
import X.C21093317Zo;
import X.C21124917eu;
import X.C21125017ev;
import X.C21129317fc;
import X.C21129417fd;
import X.C21142817hn;
import X.C21161317km;
import X.C21170117mC;
import X.C21175017mz;
import X.C21182817oF;
import X.InterfaceC210086172z;
import X.InterfaceC21124217en;
import X.InterfaceC21125117ew;
import X.InterfaceC21126117f6;
import X.InterfaceC21162017kt;
import X.InterfaceC21185817oj;
import X.InterfaceC921800ZzD;
import android.content.Context;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceBusinessScene;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceGiftSource;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceKey;
import com.bytedance.android.live.recharge.exchange.trace.ExchangeTraceScene;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.revenue.platform.schema.api.UIHandleStatus;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.Uris;
import io.reactivex.SingleEmitter;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes39.dex */
public class AObjectS2S0600000_43 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS2S0600000_43 aObjectS2S0600000_43, Object obj) {
        AbstractC21124617er abstractC21124617er = (AbstractC21124617er) aObjectS2S0600000_43.l0;
        AioCallContext aioCallContext = (AioCallContext) aObjectS2S0600000_43.l1;
        SingleEmitter singleEmitter = (SingleEmitter) aObjectS2S0600000_43.l2;
        InterfaceC21125117ew interfaceC21125117ew = (InterfaceC21125117ew) aObjectS2S0600000_43.l3;
        BehaviorSubject behaviorSubject = (BehaviorSubject) aObjectS2S0600000_43.l4;
        InterfaceC21126117f6 interfaceC21126117f6 = (InterfaceC21126117f6) aObjectS2S0600000_43.l5;
        String str = (String) obj;
        InterfaceC210086172z interfaceC210086172z = abstractC21124617er.a;
        Object obj2 = aioCallContext.get(C21093317Zo.LIZ.LIZ());
        Intrinsics.checkNotNull(obj2);
        Uris uris = Uris.INSTANCE;
        Intrinsics.checkNotNull(str);
        C21142817hn c21142817hnW7 = interfaceC210086172z.W7((Context) obj2, uris.parse(str), new AObjectS179S0300000_43(behaviorSubject, abstractC21124617er, interfaceC21125117ew, 14));
        if (c21142817hnW7 != null) {
            abstractC21124617er.b.put(interfaceC21125117ew.getId(), new C21125017ev(behaviorSubject, c21142817hnW7));
            c21142817hnW7.CQ(new AObjectS159S0300000_43(abstractC21124617er, interfaceC21125117ew, interfaceC21126117f6, 9));
        } else {
            abstractC21124617er.b.put(interfaceC21125117ew.getId(), new C21125017ev(behaviorSubject, null));
            behaviorSubject.onNext(AbstractC21124617er.LIZ(UIHandleStatus.HybridStatus.HybridStatusType.LOAD_FAILED, "hybrid dialog is null"));
        }
        singleEmitter.onSuccess(interfaceC21125117ew);
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS2S0600000_43 aObjectS2S0600000_43, Object obj) {
        C21129317fc c21129317fc = (C21129317fc) aObjectS2S0600000_43.l0;
        C21129417fd c21129417fd = (C21129417fd) aObjectS2S0600000_43.l1;
        Function1 function1 = (Function1) aObjectS2S0600000_43.l2;
        Function1 function12 = (Function1) aObjectS2S0600000_43.l3;
        Function0 function0 = (Function0) aObjectS2S0600000_43.l4;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aObjectS2S0600000_43.l5;
        InterfaceC21124217en jsDriver = (InterfaceC21124217en) obj;
        Intrinsics.checkNotNullParameter(jsDriver, "jsDriver");
        RxUtilKt.LIZIZ(jsDriver.LIZIZ(C21129317fc.LIZJ(c21129417fd, c21129317fc.LJIIIIZZ), c21129317fc.LIZ, c21129317fc.LJII).LIZ.subscribe(new AConsumerS130S0100000_43(function1, 911), new AConsumerS130S0100000_43(function12, 912), new AActionS602S0100000_43(function0, 56)), compositeDisposable);
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS2S0600000_43 aObjectS2S0600000_43, Object obj) {
        long jLongValue;
        C21182817oF c21182817oF = (C21182817oF) aObjectS2S0600000_43.l0;
        CallContext callContext = (CallContext) aObjectS2S0600000_43.l1;
        ExchangeType exchangeType = (ExchangeType) aObjectS2S0600000_43.l2;
        IImageModel iImageModel = (IImageModel) aObjectS2S0600000_43.l3;
        final C21175017mz c21175017mz = (C21175017mz) aObjectS2S0600000_43.l4;
        final Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS2S0600000_43.l5;
        Long l = (Long) obj;
        Long lLIZ = c21182817oF.LIZ();
        if (lLIZ != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        Intrinsics.checkNotNull(l);
        final long jLongValue2 = jLongValue - l.longValue();
        InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21162017kt.class);
        Intrinsics.checkNotNull(service);
        InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) service;
        if (interfaceC21162017kt.LJII(jLongValue2)) {
            InterfaceC21185817oj interfaceC21185817oj = new InterfaceC21185817oj() { // from class: X.17m8
                @Override // X.InterfaceC21185817oj
                public final void LIZIZ() {
                    finishWithResult(new C1418360mu7(4, null));
                }

                @Override // X.InterfaceC21185817oj
                public final void LIZJ() {
                    finishWithResult(new C1418360mu7(2, null));
                }

                @Override // X.InterfaceC21185817oj
                public final void LIZ(Throwable th) {
                    finishWithResult(new C1418360mu7(3, th));
                }

                @Override // X.InterfaceC21185817oj
                public final void LIZLLL(InterfaceC1645410soK interfaceC1645410soK) {
                    String str;
                    C21175017mz c21175017mz2 = c21175017mz;
                    ExchangeTraceGiftSource exchangeTraceGiftSource = objectRef.element;
                    long j = jLongValue2;
                    c21175017mz2.getClass();
                    ExchangeTraceKey exchangeTraceKey = ExchangeTraceKey.KEY_IS_COMBINE_EXCHANGE;
                    if (C21167617ln.LIZLLL()) {
                        str = ProfileManager.VERSION;
                    } else {
                        str = "0";
                    }
                    C17Q6.LIZIZ(exchangeTraceKey, str);
                    C17Q6.LIZIZ(ExchangeTraceKey.KEY_GIFT_SOURCE, exchangeTraceGiftSource.getValue());
                    C17Q6.LIZIZ(ExchangeTraceKey.KEY_GIFT_SHOW_FROM, "IncomeExchangeDialog JSB");
                    C17Q6.LIZIZ(ExchangeTraceKey.KEY_DIAMOND_COUNT, String.valueOf(j));
                    C17Q6.LIZIZ(ExchangeTraceKey.KEY_BUSINESS_SCENE, String.valueOf(ExchangeTraceBusinessScene.EXCHANGE_BUSINESS_SCENE_DIAMOND.getValue()));
                    C17Q6.LIZIZ(ExchangeTraceKey.KEY_EXCHANGE_SCENE, String.valueOf(ExchangeTraceScene.EXCHANGE_SCENE_EXCHANGE_DIALOG.getValue()));
                    C17Q6.LIZ();
                    finishWithResult(new C1418360mu7(1, null));
                }
            };
            Context context = callContext.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC21162017kt.LIZ(new C21170117mC(context, exchangeType, jLongValue2, interfaceC21185817oj, iImageModel));
        } else {
            c21175017mz.finishWithResult(new C1418360mu7(2, null));
        }
        return Unit.INSTANCE;
    }

    public AObjectS2S0600000_43(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
        this.l3 = obj4;
        this.l4 = obj5;
        this.l5 = obj6;
    }

    public AObjectS2S0600000_43(AbstractC21124617er abstractC21124617er, AioCallContext aioCallContext, C21124917eu c21124917eu, SingleEmitter singleEmitter, InterfaceC21125117ew interfaceC21125117ew, BehaviorSubject behaviorSubject, InterfaceC21126117f6 interfaceC21126117f6, int i) {
        this.$t = i;
        this.l0 = abstractC21124617er;
        this.l1 = aioCallContext;
        this.l2 = singleEmitter;
        this.l3 = interfaceC21125117ew;
        this.l4 = behaviorSubject;
        this.l5 = interfaceC21126117f6;
    }
}
