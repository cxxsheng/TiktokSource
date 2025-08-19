package X;

import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import Y.AObjectS123S0000000_30;
import Y.AObjectS323S0100000_32;
import Y.AObjectS43S0110000_32;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.core.utils.rxutils.RxCompatKt;
import com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sMq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1628370sMq implements InterfaceC1641580si9, InterfaceC1628400sMt {
    public static final Observable<IMessage> e = ObservableCompat.LIZ.never();
    public final BehaviorSubject<AbstractC1443570nYm<InterfaceC1628180sMX>> a;
    public final BehaviorSubject<AbstractC1443570nYm<InterfaceC1628430sMw>> b;
    public final HashMap<String, Observable<? extends InterfaceC1638720sdX>> c;
    public final HashMap<String, Observable<? extends Object>> d;

    public void onStart() {
    }

    public void onStop() {
    }

    public C1628370sMq() {
        C1443580nYn c1443580nYn = C1443580nYn.LIZ;
        BehaviorSubject<AbstractC1443570nYm<InterfaceC1628180sMX>> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c1443580nYn);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.a = behaviorSubjectCreateDefault;
        BehaviorSubject<AbstractC1443570nYm<InterfaceC1628430sMw>> behaviorSubjectCreateDefault2 = BehaviorSubject.createDefault(c1443580nYn);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault2, "createDefault(...)");
        this.b = behaviorSubjectCreateDefault2;
        this.c = new HashMap<>();
        this.d = new HashMap<>();
    }

    @Override // X.InterfaceC1641580si9
    public final Observable X40() {
        IPreviewSyncDataType iPreviewSyncDataType = new IPreviewSyncDataType() { // from class: X.0sMv
            public final String a = "AudienceGiftSyncData";
            public final Class<?> b = Object.class;

            @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
            public final Class<?> getDataClass() {
                return this.b;
            }

            @Override // com.bytedance.android.livesdkapi.depend.message.wrds.IPreviewSyncDataType
            public final String getSyncKey() {
                return this.a;
            }
        };
        HashMap<String, Observable<? extends Object>> map = this.d;
        Observable<? extends Object> observableSwitchMap = map.get("AudienceGiftSyncData");
        if (observableSwitchMap == null) {
            observableSwitchMap = this.b.switchMap(new AFunctionS464S0100000_32((Object) new AObjectS323S0100000_32(iPreviewSyncDataType, 2), 6));
            Intrinsics.checkNotNullExpressionValue(observableSwitchMap, "switchMap(...)");
            map.put("AudienceGiftSyncData", observableSwitchMap);
        }
        Intrinsics.checkNotNull(observableSwitchMap, "null cannot be cast to non-null type io.reactivex.Observable<T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.observeWrds>");
        return observableSwitchMap;
    }

    @Override // X.InterfaceC1628400sMt
    public final void EH(Function1<? super InterfaceC1628180sMX, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ(this.a, action);
    }

    @Override // X.InterfaceC1628400sMt
    public final void VS(Function1<? super InterfaceC1628430sMw, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZ(this.b, action);
    }

    @Override // X.InterfaceC1641580si9
    public final void addInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        EH(new AObjectS323S0100000_32(interceptor, 1));
    }

    @Override // X.InterfaceC1641580si9, X.InterfaceC1641590siA
    public final void n6(InterfaceC1638720sdX message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        EH(new AObjectS43S0110000_32(message, z, 0));
    }

    public static void LIZ(BehaviorSubject behaviorSubject, Function1 function1) {
        Object objLIZIZ;
        AbstractC1443570nYm abstractC1443570nYm = (AbstractC1443570nYm) behaviorSubject.getValue();
        if (abstractC1443570nYm != null && (objLIZIZ = C1579790r6U.LIZIZ(abstractC1443570nYm)) != null) {
            function1.invoke(objLIZIZ);
        } else {
            if (behaviorSubject.hasComplete() || behaviorSubject.hasThrowable()) {
                return;
            }
            final AObjectS123S0000000_30 aObjectS123S0000000_30 = new AObjectS123S0000000_30(1);
            behaviorSubject.filter(new Predicate() { // from class: X.0oTe
                @Override // io.reactivex.functions.Predicate
                public final boolean test(Object p0) {
                    Function1 function12 = aObjectS123S0000000_30;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    return ((Boolean) function12.invoke(p0)).booleanValue();
                }
            }).take(1L).subscribe(new AConsumerS119S0100000_32((Object) new AObjectS323S0100000_32(function1, 3), 58));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1628450sMy
    public final <T extends InterfaceC1638720sdX> Observable<T> i91(C0AHR<T> desc, final boolean z, final String str) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        HashMap<String, Observable<? extends InterfaceC1638720sdX>> map = this.c;
        String name = desc.getName();
        Object objSwitchMap = map.get(name);
        if (objSwitchMap == null) {
            final String name2 = desc.getName();
            final Class<T> type = desc.getType().getType();
            objSwitchMap = this.a.switchMap(new AFunctionS464S0100000_32((Object) new Function1() { // from class: X.0sMr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    final Class cls = type;
                    final boolean z2 = z;
                    final String str2 = name2;
                    final String str3 = str;
                    AbstractC1443570nYm optional = (AbstractC1443570nYm) obj;
                    Intrinsics.checkNotNullParameter(optional, "optional");
                    final InterfaceC1628180sMX interfaceC1628180sMX = (InterfaceC1628180sMX) C1579790r6U.LIZIZ(optional);
                    if (interfaceC1628180sMX != null) {
                        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: X.0sMZ
                            @Override // io.reactivex.ObservableOnSubscribe
                            public final void subscribe(final ObservableEmitter emitter) {
                                final OnMessageListener onMessageListener;
                                final Class cls2 = cls;
                                boolean z3 = z2;
                                final InterfaceC1628180sMX interfaceC1628180sMX2 = interfaceC1628180sMX;
                                final String str4 = str2;
                                String str5 = str3;
                                Intrinsics.checkNotNullParameter(emitter, "emitter");
                                if (InterfaceC21248217yn.class.isAssignableFrom(cls2)) {
                                    onMessageListener = new OnMessageListener() { // from class: X.04WW
                                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                        public final void onMessage(IMessage iMessage) {
                                            ObservableEmitter observableEmitter = emitter;
                                            Class cls3 = cls2;
                                            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<*>");
                                            Object objCallCastToWithoutTypeChecking = ModelUtilsKt.callCastToWithoutTypeChecking((FlexModel) iMessage, cls3);
                                            Intrinsics.checkNotNull(objCallCastToWithoutTypeChecking, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.createMessageObservable");
                                            observableEmitter.onNext(objCallCastToWithoutTypeChecking);
                                        }
                                    };
                                } else {
                                    onMessageListener = new OnMessageListener() { // from class: X.04WX
                                        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                                        public final void onMessage(IMessage iMessage) {
                                            ObservableEmitter observableEmitter = emitter;
                                            Intrinsics.checkNotNull(iMessage, "null cannot be cast to non-null type T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.createMessageObservable");
                                            observableEmitter.onNext(iMessage);
                                        }
                                    };
                                }
                                emitter.setCancellable(new InterfaceC1630620sQT() { // from class: X.0sMa
                                    @Override // X.InterfaceC1630620sQT
                                    public final void cancel() {
                                        interfaceC1628180sMX2.removeMessageListener(str4, onMessageListener);
                                    }
                                });
                                if (z3) {
                                    interfaceC1628180sMX2.addWRDSMessageListener(str4, onMessageListener, str5);
                                } else {
                                    interfaceC1628180sMX2.addMessageListener(str4, onMessageListener);
                                }
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
                        return RxCompatKt.LIZLLL(observableCreate);
                    }
                    Observable<IMessage> observable = C1628370sMq.e;
                    Intrinsics.checkNotNull(observable, "null cannot be cast to non-null type io.reactivex.Observable<T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.createMessageObservable>");
                    return observable;
                }
            }, 7));
            Intrinsics.checkNotNullExpressionValue(objSwitchMap, "switchMap(...)");
            map.put(name, objSwitchMap);
        }
        Intrinsics.checkNotNull(objSwitchMap, "null cannot be cast to non-null type io.reactivex.Observable<T of com.bytedance.android.live.revenue.platform.room.impl.BaseRoomMessageService.observe>");
        return (Observable) objSwitchMap;
    }
}
