package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.dynamicstrategy.api.IDynamicStrategyContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PublicScreenSpeedConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591560rPT extends BaseTimingUpdater<C2007307mu> {
    public final C1592540rR3 LIZJ;
    public final InterfaceC1591330rP6 LIZLLL;
    public final int LJ;
    public final PublicScreenSpeedConfig LJFF;
    public final Disposable LJI;
    public C0AY0 LJII;

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final long LIZIZ() {
        return this.LJII.LIZ;
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final void LJ() {
        super.LJ();
        Disposable disposable = this.LJI;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.publicscreen.api.BaseTimingUpdater
    public final void LIZ() {
        C2007307mu c2007307mu = new C2007307mu(this.LJII.LIZIZ);
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC1591580rPV) it.next()).LIZ(c2007307mu);
        }
    }

    public C1591560rPT(DataCenter dataCenter, C1592540rR3 config, C1591140rOn speedListener) {
        PropertyOwner<C1594080rTX> propertyOwnerZK0;
        Observable observableLIZJ;
        Observable observableLJ;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IDynamicStrategyContext> interfaceC1702406epDb;
        IDynamicStrategyContext value;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(speedListener, "speedListener");
        this.LIZJ = config;
        this.LIZLLL = speedListener;
        this.LJ = 2;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        Disposable disposableSubscribe = null;
        if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(dataCenter, 0L)) != null && (interfaceC1702406epDb = roomDataContext.db()) != null && (value = interfaceC1702406epDb.getValue()) != null) {
            propertyOwnerZK0 = value.ZK0("public_screen_speed_strategy");
        } else {
            propertyOwnerZK0 = null;
        }
        PublicScreenSpeedConfig publicScreenSpeedConfigLJI = C1592520rR1.LJI((IRoom) dataCenter.get("data_room"));
        this.LJFF = publicScreenSpeedConfigLJI;
        if (propertyOwnerZK0 != null && (observableLIZJ = C0PBC.LIZJ(propertyOwnerZK0)) != null && (observableLJ = RxUtilKt.LJ(observableLIZJ)) != null) {
            disposableSubscribe = observableLJ.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 848), 377));
        }
        this.LJI = disposableSubscribe;
        C0AY0 c0ay0LJII = C1592520rR1.LJII(config, -1, publicScreenSpeedConfigLJI);
        this.LJII = c0ay0LJII;
        C1591040rOd.LIZJ(c0ay0LJII.LIZIZ, c0ay0LJII.LIZLLL, c0ay0LJII.LIZ);
        C0AY0 c0ay0 = this.LJII;
        speedListener.LIZ(c0ay0.LIZLLL, c0ay0.LIZ);
    }
}
