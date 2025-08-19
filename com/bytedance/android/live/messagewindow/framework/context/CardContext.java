package com.bytedance.android.live.messagewindow.framework.context;

import X.AbstractC1625090sHY;
import X.C07YC;
import X.C1616760s47;
import X.C1623620sFB;
import X.C1623850sFY;
import X.C1623890sFc;
import X.C1623920sFf;
import X.C1624460sGX;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1591810rPs;
import X.InterfaceC1623860sFZ;
import X.InterfaceC1623880sFb;
import X.InterfaceC1623900sFd;
import X.InterfaceC1623990sFm;
import X.InterfaceC1625290sHs;
import X.InterfaceC1625470sIA;
import X.InterfaceC1626060sJ7;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition;
import com.bytedance.android.live.room.api.messagewindow.service.IPlatformCardService;
import com.bytedance.android.live.room.api.messagewindow.state.MsgWindowState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class CardContext extends C1627510sLS implements InterfaceC1623860sFZ {
    public static final C1623850sFY o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public final C1627510sLS b;
    public final DataCenter c;
    public final InterfaceC1591810rPs d;
    public final InterfaceC1623990sFm e;
    public final C1623920sFf f;
    public final Map<MsgWindowPosition, InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB>> g;
    public final InterfaceC1625470sIA h;
    public final InterfaceC1623900sFd i;
    public final C951570alE j;
    public final Map<MsgWindowPosition, InterfaceC1625290sHs<AbstractC1625090sHY>> k;
    public final Map<MsgWindowPosition, MsgWindowState<InterfaceC1625290sHs<AbstractC1625090sHY>>> l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f6012m;
    public final CompositeDisposable n;

    @Override // X.InterfaceC1625280sHr
    public final C1623920sFf GW0() {
        return this.f;
    }

    @Override // X.InterfaceC1623980sFl
    public final InterfaceC1623990sFm LJJIJIIJI() {
        return this.e;
    }

    @Override // X.InterfaceC1623860sFZ
    public final C1623920sFf Ud() {
        return this.f;
    }

    @Override // X.InterfaceC1623980sFl
    public final DataCenter getDataCenter() {
        return this.c;
    }

    @Override // X.InterfaceC1623980sFl
    public final InterfaceC1591810rPs getRoomContext() {
        return this.d;
    }

    @Override // X.InterfaceC1625280sHr
    public final InterfaceC1623900sFd monitor() {
        return this.i;
    }

    @Override // X.InterfaceC1625280sHr
    public final CompositeDisposable pr0() {
        return this.f6012m;
    }

    @Override // X.InterfaceC1625280sHr
    public final InterfaceC1625470sIA scheduler() {
        return this.h;
    }

    @Override // X.InterfaceC1623860sFZ
    public final InterfaceC1702406ep<InterfaceC1626060sJ7> wa() {
        return (InterfaceC1702406ep) this.j.LIZ(this, p[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CardContext.class, "commonCardContext", "getCommonCardContext()Lcom/bytedance/live/datacontext/IConstantNullable;", 0);
        Reflection.property1(propertyReference1Impl);
        p = new KProperty[]{propertyReference1Impl};
        o = new C1623850sFY();
    }

    @Override // X.InterfaceC1623860sFZ, X.InterfaceC1625280sHr
    public final InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> Ni(MsgWindowPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFb = this.g.get(position);
        if (interfaceC1623880sFb == null) {
            IPlatformCardService.Companion.getClass();
            IPlatformCardService iPlatformCardServiceLIZ = C1623890sFc.LIZ();
            if (iPlatformCardServiceLIZ != null) {
                C1623920sFf c1623920sFf = this.f;
                Intrinsics.checkNotNull(c1623920sFf, "null cannot be cast to non-null type com.bytedance.android.live.messagewindow.framework.state.CardStateDispatcher");
                return iPlatformCardServiceLIZ.newRecordManager(c1623920sFf.LIZIZ);
            }
            return null;
        }
        return interfaceC1623880sFb;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ea  */
    @Override // X.InterfaceC1625280sHr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1625290sHs<X.AbstractC1625090sHY> p81(com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition r10) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.messagewindow.framework.context.CardContext.p81(com.bytedance.android.live.room.api.messagewindow.container.MsgWindowPosition):X.0sHs");
    }

    public final void al1(MsgWindowPosition position, InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHs) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (C1624460sGX.LIZ()) {
            C1616760s47<InterfaceC1625290sHs<AbstractC1625090sHY>> c1616760s47Zk1 = Zk1(position, interfaceC1625290sHs);
            if (c1616760s47Zk1 != null) {
                c1616760s47Zk1.LIZIZ(interfaceC1625290sHs);
                return;
            }
            return;
        }
        this.k.put(position, interfaceC1625290sHs);
    }

    public final C1616760s47<InterfaceC1625290sHs<AbstractC1625090sHY>> Zk1(MsgWindowPosition msgWindowPosition, InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHs) {
        if (C1624460sGX.LIZ()) {
            MsgWindowState<InterfaceC1625290sHs<AbstractC1625090sHY>> c1616760s47 = (MsgWindowState) ((LinkedHashMap) this.l).get(msgWindowPosition);
            if (c1616760s47 == null) {
                c1616760s47 = new C1616760s47<>(interfaceC1625290sHs);
                this.l.put(msgWindowPosition, c1616760s47);
            }
            Intrinsics.checkNotNull(c1616760s47, "null cannot be cast to non-null type com.bytedance.android.live.room.api.messagewindow.state.MsgWindowPublishState<com.bytedance.android.live.room.api.messagewindow.container.IMsgWindowContainer<com.bytedance.android.live.room.api.messagewindow.carrier.AbsCardWindow>>");
            return (C1616760s47) c1616760s47;
        }
        return null;
    }

    public CardContext(DataCenter dataCenter, C1627510sLS roomContextProxy) {
        InterfaceC1623990sFm interfaceC1623990sFmNewCardManager;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNewRecordManager;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNewRecordManager2;
        InterfaceC1623880sFb<AbstractC1625090sHY, C1623620sFB> interfaceC1623880sFbNewRecordManager3;
        InterfaceC1625470sIA interfaceC1625470sIANewCardScheduler;
        Intrinsics.checkNotNullParameter(roomContextProxy, "roomContextProxy");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.b = roomContextProxy;
        this.c = dataCenter;
        this.d = ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(roomContextProxy);
        IPlatformCardService.Companion.getClass();
        IPlatformCardService iPlatformCardServiceLIZ = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ != null) {
            interfaceC1623990sFmNewCardManager = iPlatformCardServiceLIZ.newCardManager(this);
        } else {
            interfaceC1623990sFmNewCardManager = null;
        }
        this.e = interfaceC1623990sFmNewCardManager;
        C1623920sFf c1623920sFf = new C1623920sFf();
        this.f = c1623920sFf;
        Pair[] pairArr = new Pair[3];
        MsgWindowPosition msgWindowPosition = MsgWindowPosition.BOTTOM_RIGHT;
        IPlatformCardService iPlatformCardServiceLIZ2 = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ2 != null) {
            Intrinsics.checkNotNull(c1623920sFf, "null cannot be cast to non-null type com.bytedance.android.live.messagewindow.framework.state.CardStateDispatcher");
            interfaceC1623880sFbNewRecordManager = iPlatformCardServiceLIZ2.newRecordManager(c1623920sFf.LIZIZ);
        } else {
            interfaceC1623880sFbNewRecordManager = null;
        }
        pairArr[0] = TuplesKt.to(msgWindowPosition, interfaceC1623880sFbNewRecordManager);
        MsgWindowPosition msgWindowPosition2 = MsgWindowPosition.TOP_LEFT;
        IPlatformCardService iPlatformCardServiceLIZ3 = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ3 != null) {
            Intrinsics.checkNotNull(c1623920sFf, "null cannot be cast to non-null type com.bytedance.android.live.messagewindow.framework.state.CardStateDispatcher");
            interfaceC1623880sFbNewRecordManager2 = iPlatformCardServiceLIZ3.newRecordManager(c1623920sFf.LIZIZ);
        } else {
            interfaceC1623880sFbNewRecordManager2 = null;
        }
        pairArr[1] = TuplesKt.to(msgWindowPosition2, interfaceC1623880sFbNewRecordManager2);
        MsgWindowPosition msgWindowPosition3 = MsgWindowPosition.TOP_RIGHT;
        IPlatformCardService iPlatformCardServiceLIZ4 = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ4 != null) {
            Intrinsics.checkNotNull(c1623920sFf, "null cannot be cast to non-null type com.bytedance.android.live.messagewindow.framework.state.CardStateDispatcher");
            interfaceC1623880sFbNewRecordManager3 = iPlatformCardServiceLIZ4.newRecordManager(c1623920sFf.LIZIZ);
        } else {
            interfaceC1623880sFbNewRecordManager3 = null;
        }
        pairArr[2] = TuplesKt.to(msgWindowPosition3, interfaceC1623880sFbNewRecordManager3);
        this.g = MapsKt__MapsKt.mutableMapOf(pairArr);
        IPlatformCardService iPlatformCardServiceLIZ5 = C1623890sFc.LIZ();
        if (iPlatformCardServiceLIZ5 != null) {
            interfaceC1625470sIANewCardScheduler = iPlatformCardServiceLIZ5.newCardScheduler(this);
        } else {
            interfaceC1625470sIANewCardScheduler = null;
        }
        this.h = interfaceC1625470sIANewCardScheduler;
        IPlatformCardService iPlatformCardServiceLIZ6 = C1623890sFc.LIZ();
        this.i = iPlatformCardServiceLIZ6 != null ? iPlatformCardServiceLIZ6.cardMonitor() : null;
        this.j = ConstantKt.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(327));
        this.k = new LinkedHashMap();
        this.l = new LinkedHashMap();
        this.f6012m = new CompositeDisposable();
        this.n = new CompositeDisposable();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v15, types: [T, io.reactivex.disposables.Disposable] */
    @Override // X.InterfaceC1625280sHr
    public final Disposable wK0(MsgWindowPosition position, Function1<? super InterfaceC1625290sHs<AbstractC1625090sHY>, Unit> action) {
        Observable<InterfaceC1625290sHs<AbstractC1625090sHY>> observable;
        Observable<InterfaceC1625290sHs<AbstractC1625090sHY>> observable2;
        ?? Subscribe;
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(action, "action");
        Boolean fixCardAction = C07YC.LIZ;
        Intrinsics.checkNotNullExpressionValue(fixCardAction, "fixCardAction");
        T tSubscribe = 0;
        tSubscribe = 0;
        if (fixCardAction.booleanValue()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP81 = p81(position);
            if (interfaceC1625290sHsP81 != null) {
                action.invoke(interfaceC1625290sHsP81);
                Disposable disposableEmpty = Disposables.empty();
                if (disposableEmpty != null) {
                    return disposableEmpty;
                }
            }
            C1616760s47<InterfaceC1625290sHs<AbstractC1625090sHY>> c1616760s47Zk1 = Zk1(position, null);
            if (c1616760s47Zk1 == null || (observable2 = c1616760s47Zk1.LIZIZ) == null || (Subscribe = observable2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(objectRef, (Ref.ObjectRef<Disposable>) action, (Function1<? super InterfaceC1625290sHs<AbstractC1625090sHY>, Unit>) 9), 29))) == 0) {
                return null;
            }
            objectRef.element = Subscribe;
            return Subscribe;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        C1616760s47<InterfaceC1625290sHs<AbstractC1625090sHY>> c1616760s47Zk12 = Zk1(position, null);
        if (c1616760s47Zk12 != null && (observable = c1616760s47Zk12.LIZIZ) != null) {
            tSubscribe = observable.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(objectRef2, (Ref.ObjectRef<Disposable>) action, (Function1<? super InterfaceC1625290sHs<AbstractC1625090sHY>, Unit>) 10), 29));
        }
        objectRef2.element = tSubscribe;
        InterfaceC1625290sHs<AbstractC1625090sHY> interfaceC1625290sHsP812 = p81(position);
        if (interfaceC1625290sHsP812 != null) {
            action.invoke(interfaceC1625290sHsP812);
            Disposable disposableEmpty2 = Disposables.empty();
            if (disposableEmpty2 != null) {
                return disposableEmpty2;
            }
        }
        return (Disposable) objectRef2.element;
    }
}
