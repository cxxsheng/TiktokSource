package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS44S0201000_43;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.livesdk.revenue.message.IRevUplinkClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16tl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20962216tl implements C17IH {
    public final InterfaceC20957416sz LIZ;
    public final CompositeDisposable LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public final IRoom LJ;
    public final C20943016qf LJFF;

    @Override // X.C17IH
    public final void LIZIZ(C20908016l1 leaveParams) {
        Long lValueOf;
        long jLongValue;
        IRoom room;
        Intrinsics.checkNotNullParameter(leaveParams, "leaveParams");
        System.currentTimeMillis();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        long j = leaveParams.LIZ;
        int i = leaveParams.LIZIZ;
        String str = leaveParams.LIZJ;
        int i2 = leaveParams.LJFF;
        InterfaceC20988416xz interfaceC20988416xzLIZ = C20962316tm.LIZ(InterfaceC20988416xz.LIZ);
        if (lValueOf != null) {
            jLongValue = lValueOf.longValue();
        } else {
            jLongValue = 0;
        }
        Observable observableLIZ = ((C20987316xo) interfaceC20988416xzLIZ).LIZ(i, j, i2, jLongValue, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZIZ.add(observableLIZ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, leaveParams, 5), 15), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, leaveParams, 0), 3)));
    }

    @Override // X.C17IH
    public final void LIZJ(C20931516oo finishParams) {
        Long lValueOf;
        IRoom room;
        Intrinsics.checkNotNullParameter(finishParams, "finishParams");
        this.LIZLLL = System.currentTimeMillis();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        Observable<ExtraResponse<Object, Extra>> observableLJ = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LJ(finishParams.LIZ, finishParams.LIZLLL, finishParams.LIZIZ, finishParams.LIZJ, String.valueOf(lValueOf));
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.LIZIZ.add(observableLJ.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, finishParams, 2), 9), new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, finishParams, 4), 12)));
    }

    @Override // X.C17IH
    public final void LIZ(C14P7 joinChannelParams) {
        Observable observableLJII;
        Disposable disposableSubscribe;
        IRevUplinkClient iRevUplinkClient;
        Intrinsics.checkNotNullParameter(joinChannelParams, "joinChannelParams");
        long j = joinChannelParams.LIZ;
        int i = joinChannelParams.LIZJ;
        int i2 = joinChannelParams.LIZIZ;
        int i3 = joinChannelParams.LIZLLL;
        this.LIZJ = System.currentTimeMillis();
        C0QEL c0qel = C0QEL.LIZ;
        c0qel.getClass();
        if (((Boolean) C0QEL.LIZJ.getValue(c0qel, C0QEL.LIZIZ[0])).booleanValue()) {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1648100ssf interfaceC1648100ssf = (InterfaceC1648100ssf) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1648100ssf.class);
            if (interfaceC1648100ssf != null && (iRevUplinkClient = interfaceC1648100ssf.get()) != null) {
                observableLJII = iRevUplinkClient.LIZ(j, i, i2, i3);
            } else {
                return;
            }
        } else {
            observableLJII = ((C20987316xo) C20962316tm.LIZ(InterfaceC20988416xz.LIZ)).LJII(j, i, i2, i3);
        }
        if (observableLJII != null) {
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Observable observableCompose = observableLJII.compose(new C945080aal());
            if (observableCompose != null && (disposableSubscribe = observableCompose.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS44S0201000_43(this, joinChannelParams, i2, 0), 4), new AConsumerS130S0100000_43((Object) new AObjectS44S0201000_43(this, joinChannelParams, i2, 1), 6))) != null) {
                this.LIZIZ.add(disposableSubscribe);
            }
        }
    }

    public C20962216tl(DataCenter dataCenter, C20957016sv c20957016sv) {
        IRoom room;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = c20957016sv;
        this.LIZIZ = new CompositeDisposable();
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM != null) {
            room = interfaceC1642330sjM.k6();
        } else {
            room = null;
        }
        this.LJ = room;
        this.LJFF = new C20943016qf(room);
    }
}
