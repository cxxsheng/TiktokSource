package com.bytedance.android.live.revlink.impl.pk.vm.linkout;

import X.AbstractC20930516oe;
import X.AbstractC20947716rQ;
import X.AbstractC20949316rg;
import X.C0AHR;
import X.C1627510sLS;
import X.C17G4;
import X.C20903316kG;
import X.C20947616rP;
import X.C20947816rR;
import X.C20947916rS;
import X.C20949416rh;
import X.C20949516ri;
import X.C20958016t5;
import X.C20982316x0;
import X.C21000716zy;
import X.C21198317qk;
import X.C2482709hO;
import X.C2482809hP;
import X.InterfaceC1487320ohL;
import X.InterfaceC1638720sdX;
import X.InterfaceC1641590siA;
import X.InterfaceC1644100smD;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import X.InterfaceC20912116lg;
import X.InterfaceC20949216rf;
import X.InterfaceC21248217yn;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.revenue.model.extension.IRoomLinkExt;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.livesdk.link.model.IBattleReserveInviteMessage;
import com.bytedance.android.livesdk.link.model.IBattleReserveReplyMessage;
import com.bytedance.android.livesdk.link.model.IBattleReserveReserveSettleMessage;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveInviteMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReplyMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.IBattleReserveReserveSettleMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkReserveBattleDataContext extends C1627510sLS implements InterfaceC20949216rf {
    public final InterfaceC1487320ohL b;
    public final InterfaceC1641590siA c;
    public final InterfaceC20896516jA d;
    public final InterfaceC1644100smD e;
    public final InterfaceC20901816k1 f;
    public final CompositeDisposable g;
    public final IRoom h;
    public final C17G4 i;
    public final MutableLiveData<AbstractC20949316rg> j;
    public final MutableLiveData<IBattleReserveReserveSettleMessage> k;
    public final MutableLiveData<IBattleReserveInviteMessage> l;

    @Override // X.InterfaceC20949216rf
    public final MutableLiveData LA() {
        return this.j;
    }

    public final boolean Zk1() {
        C20982316x0 c20982316x0B0;
        C20903316kG c20903316kGLLLIIII;
        AbstractC20947716rQ abstractC20947716rQZf;
        IRoomLinkExt iRoomLinkExt;
        NextLiveData<Integer> nextLiveDataON;
        InterfaceC20896516jA interfaceC20896516jA = this.d;
        Integer value = null;
        if (interfaceC20896516jA != null && (nextLiveDataON = interfaceC20896516jA.ON()) != null) {
            value = nextLiveDataON.getValue();
        }
        if (value != null && (value.intValue() == 1 || value.intValue() == 2)) {
            return false;
        }
        InterfaceC1644100smD interfaceC1644100smD = this.e;
        if ((interfaceC1644100smD != null && interfaceC1644100smD.ch()) || !C21000716zy.LIZ.LJIIJ()) {
            return false;
        }
        IRoom iRoom = this.h;
        if (iRoom != null && (iRoomLinkExt = (IRoomLinkExt) iRoom.castTo(IRoomLinkExt.class)) != null && iRoomLinkExt.getMosaicStatus() == 1) {
            return false;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.f;
        if (interfaceC20901816k1 != null && (c20903316kGLLLIIII = interfaceC20901816k1.LLLIIII()) != null) {
            IPKLinkBizDataService iPKLinkBizDataServiceLJIIIZ = c20903316kGLLLIIII.LJIIIZ();
            if (iPKLinkBizDataServiceLJIIIZ == null || (abstractC20947716rQZf = iPKLinkBizDataServiceLJIIIZ.zf()) == null) {
                abstractC20947716rQZf = C20947616rP.LIZIZ;
            }
            if ((abstractC20947716rQZf instanceof C20947916rS) || (abstractC20947716rQZf instanceof C20947816rR)) {
                return false;
            }
        }
        if (Intrinsics.areEqual(this.j.getValue(), C20949516ri.LIZ)) {
            return false;
        }
        InterfaceC20901816k1 interfaceC20901816k12 = this.f;
        if (interfaceC20901816k12 == null || (c20982316x0B0 = interfaceC20901816k12.b0()) == null || !c20982316x0B0.LJI) {
            return true;
        }
        return false;
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, PkReserveBattleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkReserveBattleDataContext) this.receiver).al1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext$3, reason: invalid class name */
    public /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass3(Object obj) {
            super(1, obj, PkReserveBattleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkReserveBattleDataContext) this.receiver).al1(interfaceC1638720sdX);
        }
    }

    /* renamed from: com.bytedance.android.live.revlink.impl.pk.vm.linkout.PkReserveBattleDataContext$4, reason: invalid class name */
    public /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function1<InterfaceC1638720sdX, Unit> {
        public AnonymousClass4(Object obj) {
            super(1, obj, PkReserveBattleDataContext.class, "onMessage", "onMessage(Lcom/bytedance/live/kmp/message/KmpImMessage;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1638720sdX interfaceC1638720sdX) {
            invoke2(interfaceC1638720sdX);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(InterfaceC1638720sdX interfaceC1638720sdX) {
            ((PkReserveBattleDataContext) this.receiver).al1(interfaceC1638720sdX);
        }
    }

    public final void al1(InterfaceC1638720sdX interfaceC1638720sdX) {
        InterfaceC20912116lg interfaceC20912116lgU1;
        LiveData<AbstractC20930516oe> liveDataN61;
        AbstractC20930516oe value;
        if (interfaceC1638720sdX instanceof IBattleReserveReplyMessageBridge) {
            C21198317qk.LIZIZ(((IBattleReserveReplyMessage) ((FlexModel) interfaceC1638720sdX).castTo(IBattleReserveReplyMessage.class)).getToast(), 0);
            return;
        }
        if (interfaceC1638720sdX instanceof IBattleReserveReserveSettleMessageBridge) {
            if (!Zk1()) {
                return;
            }
            InterfaceC21248217yn interfaceC21248217ynCastTo = ((FlexModel) interfaceC1638720sdX).castTo(IBattleReserveReserveSettleMessage.class);
            this.j.setValue(C20949516ri.LIZ);
            this.k.setValue(interfaceC21248217ynCastTo);
            return;
        }
        if (!(interfaceC1638720sdX instanceof IBattleReserveInviteMessageBridge) || !Zk1()) {
            return;
        }
        InterfaceC20901816k1 interfaceC20901816k1 = this.f;
        if (interfaceC20901816k1 != null && (interfaceC20912116lgU1 = interfaceC20901816k1.U1()) != null && (liveDataN61 = interfaceC20912116lgU1.n61()) != null && (value = liveDataN61.getValue()) != null && (value instanceof C20958016t5)) {
            return;
        }
        InterfaceC21248217yn interfaceC21248217ynCastTo2 = ((FlexModel) interfaceC1638720sdX).castTo(IBattleReserveInviteMessage.class);
        this.j.setValue(C20949516ri.LIZ);
        this.l.setValue(interfaceC21248217ynCastTo2);
    }

    public PkReserveBattleDataContext(InterfaceC1487320ohL interfaceC1487320ohL, InterfaceC1641590siA interfaceC1641590siA, InterfaceC20896516jA interfaceC20896516jA, InterfaceC1644100smD interfaceC1644100smD, InterfaceC20901816k1 interfaceC20901816k1) {
        C17G4 roomContext;
        Disposable disposableSubscribe;
        Disposable disposableSubscribe2;
        Disposable disposableSubscribe3;
        this.b = interfaceC1487320ohL;
        this.c = interfaceC1641590siA;
        this.d = interfaceC20896516jA;
        this.e = interfaceC1644100smD;
        this.f = interfaceC20901816k1;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.g = compositeDisposable;
        if (interfaceC1487320ohL != null) {
            roomContext = interfaceC1487320ohL.getRoomContext();
        } else {
            roomContext = null;
        }
        this.i = roomContext;
        MutableLiveData<AbstractC20949316rg> mutableLiveData = new MutableLiveData<>();
        this.j = mutableLiveData;
        this.k = new MutableLiveData<>();
        this.l = new MutableLiveData<>();
        DisposableKt.bind(Yk1().subscribe(new AActionS602S0100000_43(this, 47)), compositeDisposable);
        this.h = (IRoom) (roomContext != null ? roomContext.sF0() : null);
        if (interfaceC1641590siA != null) {
            C2482709hO c2482709hO = C2482709hO.LJFF;
            Lazy lazy = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO, "<this>");
            Observable observableI91 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIJLIJ.getValue(), false, null);
            if (observableI91 != null && (disposableSubscribe3 = observableI91.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass2(this), 843))) != null) {
                DisposableKt.bind(disposableSubscribe3, compositeDisposable);
            }
            C2482709hO c2482709hO2 = C2482709hO.LJFF;
            Lazy lazy2 = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO2, "<this>");
            Observable observableI912 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIL.getValue(), false, null);
            if (observableI912 != null && (disposableSubscribe2 = observableI912.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass3(this), 847))) != null) {
                DisposableKt.bind(disposableSubscribe2, compositeDisposable);
            }
            C2482709hO c2482709hO3 = C2482709hO.LJFF;
            Lazy lazy3 = C2482809hP.LIZ;
            Intrinsics.checkNotNullParameter(c2482709hO3, "<this>");
            Observable observableI913 = interfaceC1641590siA.i91((C0AHR) C2482809hP.LJJIJL.getValue(), false, null);
            if (observableI913 != null && (disposableSubscribe = observableI913.subscribe(new AConsumerS130S0100000_43((Function1) new AnonymousClass4(this), 849))) != null) {
                DisposableKt.bind(disposableSubscribe, compositeDisposable);
            }
        }
        mutableLiveData.setValue(C20949416rh.LIZ);
    }
}
