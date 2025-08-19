package com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater;

import X.AbstractC1589960rMt;
import X.C0AY0;
import X.C0PBC;
import X.C1589820rMf;
import X.C1590770rOC;
import X.C1590800rOF;
import X.C1591570rPU;
import X.C1591590rPW;
import X.C1592520rR1;
import X.C1592540rR3;
import X.C1594080rTX;
import X.C1594250rTo;
import X.C1602680rhP;
import X.InterfaceC1583400rCJ;
import X.InterfaceC1590060rN3;
import X.InterfaceC1591810rPs;
import X.InterfaceC1602690rhQ;
import X.InterfaceC1602710rhS;
import X.InterfaceC1602720rhT;
import X.InterfaceC1702406ep;
import Y.AConsumerS119S0100000_32;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.TextMessageTracer;
import com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DynamicSpeedMessageUpdaterV2 extends AbstractC1589960rMt {
    public final C1592540rR3 LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public InterfaceC1590060rN3 LJFF;
    public final InterfaceC1591810rPs LJI;
    public final PropertyOwner<C1594080rTX> LJII;
    public Disposable LJIIIIZZ;
    public final PublicScreenSpeedConfig LJIIIZ;
    public C0AY0 LJIIJ;
    public C0AY0 LJIIJJI;
    public C0AY0 LJIIL;
    public final C1590800rOF LJIILIIL;
    public final Boolean LJIILJJIL;
    public Disposable LJIILL;
    public C1591590rPW LJIILLIIL;
    public final C1591570rPU LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public int LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public int LJJ;

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final long LIZIZ() {
        if (!this.LIZLLL && this.LJIJ < this.LJIJI) {
            return this.LJIILIIL.LIZLLL();
        }
        return this.LJIIL.LIZ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final void LJ() {
        super.LJ();
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.LJIILL;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x008c  */
    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r6 = this;
            boolean r0 = r6.LIZLLL
            r3 = 0
            r5 = 1
            r2 = 2
            if (r0 != 0) goto L8c
            int r0 = r6.LJIJJ
            if (r0 <= 0) goto L45
            r6.LJJ = r2
            r6.LJIJJ = r3
            X.0rNB r4 = new X.0rNB
            r4.<init>(r0, r0, r3)
            r4.LIZLLL = r5
        L16:
            int r2 = r6.LJIL
            if (r2 <= 0) goto L2a
            int r0 = r4.LIZIZ
            int r0 = r2 - r0
            if (r0 >= 0) goto L42
            X.0rNB r1 = new X.0rNB
            int r0 = r4.LIZJ
            r1.<init>(r2, r2, r0)
            r6.LJIL = r3
            r4 = r1
        L2a:
            java.util.List<X.0rPV<T>> r0 = r6.LIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L32:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r1.next()
            X.0rPV r0 = (X.InterfaceC1591580rPV) r0
            r0.LIZ(r4)
            goto L32
        L42:
            r6.LJIL = r0
            goto L2a
        L45:
            int r1 = r6.LJIJ
            int r0 = r6.LJIJI
            if (r1 >= r0) goto L63
            r6.LJJ = r2
            int r0 = r1 + 1
            r6.LJIJ = r0
            X.0rNB r4 = new X.0rNB
            X.0rOF r0 = r6.LJIILIIL
            int r1 = r0.LIZJ()
            X.0rOF r0 = r6.LJIILIIL
            int r0 = r0.LIZJ()
            r4.<init>(r1, r0, r3)
            goto L16
        L63:
            int r0 = r6.LJIL
            if (r0 != 0) goto L7a
            int r1 = r6.LJIJJLI
            if (r1 <= 0) goto L7a
            r6.LJJ = r2
            r0 = -1
            r6.LJIL = r0
            r6.LJIJJLI = r0
            X.0rNB r4 = new X.0rNB
            r4.<init>(r1, r1, r3)
            r4.LIZLLL = r5
            goto L16
        L7a:
            int r0 = r6.LJJ
            if (r0 >= r2) goto L8c
            int r0 = r0 + 1
            r6.LJJ = r0
            X.0rNB r4 = new X.0rNB
            X.0AY0 r0 = r6.LJIIL
            int r0 = r0.LIZIZ
            r4.<init>(r0, r0, r3)
            goto L16
        L8c:
            X.0rNB r4 = new X.0rNB
            X.0AY0 r0 = r6.LJIIL
            int r2 = r0.LIZIZ
            int r1 = r2 + r2
            int r0 = r0.LIZJ
            r4.<init>(r1, r2, r0)
            goto L16
        L9b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.interactivity.publicscreen.strategy.updater.DynamicSpeedMessageUpdaterV2.LIZ():void");
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final void LIZLLL() {
        Disposable disposableSubscribe;
        Object obj;
        InterfaceC1583400rCJ interfaceC1583400rCJ;
        InterfaceC1702406ep<InterfaceC1602690rhQ> interfaceC1702406epJk1;
        InterfaceC1602690rhQ value;
        InterfaceC1602720rhT<C1591590rPW> interfaceC1602720rhTLJII;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epNa;
        Observable observableLIZJ;
        Observable observableLJ;
        super.LIZLLL();
        Disposable disposable = this.LJIIIIZZ;
        if (disposable != null) {
            disposable.dispose();
        }
        PropertyOwner<C1594080rTX> propertyOwner = this.LJII;
        Disposable disposableLIZ = null;
        if (propertyOwner != null && (observableLIZJ = C0PBC.LIZJ(propertyOwner)) != null && (observableLJ = RxUtilKt.LJ(observableLIZJ)) != null) {
            disposableSubscribe = observableLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 851), 378));
        } else {
            disposableSubscribe = null;
        }
        this.LJIIIIZZ = disposableSubscribe;
        if (this.LJIILJJIL.booleanValue()) {
            Disposable disposable2 = this.LJIILL;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            InterfaceC1591810rPs interfaceC1591810rPs = this.LJI;
            if (interfaceC1591810rPs != null && (interfaceC1702406epNa = interfaceC1591810rPs.Na()) != null) {
                obj = (ViewModel) interfaceC1702406epNa.getValue();
            } else {
                obj = null;
            }
            if ((obj instanceof InterfaceC1583400rCJ) && (interfaceC1583400rCJ = (InterfaceC1583400rCJ) obj) != null && (interfaceC1702406epJk1 = interfaceC1583400rCJ.jk1()) != null && (value = interfaceC1702406epJk1.getValue()) != null && (interfaceC1602720rhTLJII = value.LJII()) != null) {
                disposableLIZ = C1602680rhP.LIZ(interfaceC1602720rhTLJII, this.LJIIZILJ);
            }
            this.LJIILL = disposableLIZ;
        }
        InterfaceC1590060rN3 interfaceC1590060rN3 = this.LJFF;
        if (interfaceC1590060rN3 != null) {
            C0AY0 c0ay0 = this.LJIIL;
            ((C1589820rMf) interfaceC1590060rN3).LIZ(c0ay0.LIZLLL, c0ay0.LIZ);
        }
    }

    public final void LJFF(C0AY0 c0ay0) {
        this.LJIIL = c0ay0;
        TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("speed updateInterval:");
        sb.append(this.LJIIL.LIZ);
        sb.append(",scrollSpeed:");
        sb.append(this.LJIIL.LIZLLL);
        TextMessageTracer.LJJIFFI(StringBuilderCache.release(sb));
        InterfaceC1590060rN3 interfaceC1590060rN3 = this.LJFF;
        if (interfaceC1590060rN3 != null) {
            C0AY0 c0ay02 = this.LJIIL;
            ((C1589820rMf) interfaceC1590060rN3).LIZ(c0ay02.LIZLLL, c0ay02.LIZ);
        }
    }

    /* JADX WARN: Type inference failed for: r0v19, types: [X.0rPU] */
    public DynamicSpeedMessageUpdaterV2(IRoom iRoom, C1592540rR3 config, boolean z) {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epDb;
        IDynamicStrategyContext value;
        long roomId;
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZJ = config;
        this.LIZLLL = z;
        this.LJ = 2;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        PropertyOwner<C1594080rTX> propertyOwnerZK0 = null;
        if (iRoomContextService != null) {
            if (iRoom != null) {
                roomId = iRoom.getRoomId();
            } else {
                roomId = 0;
            }
            roomDataContext = iRoomContextService.getRoomDataContext(null, roomId);
        } else {
            roomDataContext = null;
        }
        this.LJI = roomDataContext;
        IRoomContextService iRoomContextService2 = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService2 != null) {
            InterfaceC1591810rPs roomDataContext2 = iRoomContextService2.getRoomDataContext(null, iRoom != null ? iRoom.getRoomId() : 0L);
            if (roomDataContext2 != null && (interfaceC1702406epDb = roomDataContext2.db()) != null && (value = interfaceC1702406epDb.getValue()) != null) {
                propertyOwnerZK0 = value.ZK0("public_screen_speed_strategy");
            }
        }
        this.LJII = propertyOwnerZK0;
        PublicScreenSpeedConfig publicScreenSpeedConfigLJI = C1592520rR1.LJI(iRoom);
        this.LJIIIZ = publicScreenSpeedConfigLJI;
        C0AY0 c0ay0LJII = C1592520rR1.LJII(config, -1, publicScreenSpeedConfigLJI);
        this.LJIIJ = c0ay0LJII;
        this.LJIIL = c0ay0LJII;
        this.LJIILIIL = C1590770rOC.LIZ.getValue();
        this.LJIILJJIL = C1594250rTo.LIZ.getValue();
        this.LJIILLIIL = new C1591590rPW(0);
        this.LJIIZILJ = new InterfaceC1602710rhS<C1591590rPW>() { // from class: X.0rPU
            @Override // X.InterfaceC1602710rhS
            public final void LIZ(InterfaceC1591640rPb interfaceC1591640rPb) {
                C0AY0 c0ay0;
                C0AY0 c0ay02;
                C1591590rPW newConfig = (C1591590rPW) interfaceC1591640rPb;
                Intrinsics.checkNotNullParameter(newConfig, "newConfig");
                DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV2 = this.LIZ;
                dynamicSpeedMessageUpdaterV2.LJIILLIIL = newConfig;
                if (newConfig.LIZ > 0) {
                    TextMessageTracer textMessageTracer = TextMessageTracer.LIZ;
                    TextMessageTracer.LJJIFFI("trigger degrade, use degrade speed config");
                    DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV22 = this.LIZ;
                    DynamicSpeedMessageUpdaterV2 dynamicSpeedMessageUpdaterV23 = this.LIZ;
                    int i = dynamicSpeedMessageUpdaterV23.LJIILLIIL.LIZ;
                    dynamicSpeedMessageUpdaterV22.LJIIJJI = new C0AY0(1000L, i, i, 750);
                    if (!dynamicSpeedMessageUpdaterV23.LJIILJJIL.booleanValue() || (c0ay02 = dynamicSpeedMessageUpdaterV23.LJIIJJI) == null) {
                        c0ay02 = dynamicSpeedMessageUpdaterV23.LJIIJ;
                    }
                    dynamicSpeedMessageUpdaterV23.LJFF(c0ay02);
                    return;
                }
                dynamicSpeedMessageUpdaterV2.LJIIJJI = null;
                if (!dynamicSpeedMessageUpdaterV2.LJIILJJIL.booleanValue() || (c0ay0 = dynamicSpeedMessageUpdaterV2.LJIIJJI) == null) {
                    c0ay0 = dynamicSpeedMessageUpdaterV2.LJIIJ;
                }
                dynamicSpeedMessageUpdaterV2.LJFF(c0ay0);
            }
        };
        this.LJIJJLI = -1;
        this.LJIL = -1;
    }
}
