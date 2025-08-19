package com.bytedance.android.live.broadcast.effect;

import X.C063U;
import X.C16005068i;
import X.C2359291HGy;
import X.C638390OuA;
import X.C638410OuC;
import X.C638670Ouc;
import X.InterfaceC1433370nIK;
import X.InterfaceC1433380nIL;
import X.InterfaceC1435770nMC;
import X.InterfaceC1449320ni3;
import X.InterfaceC638660Oub;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS846S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class EffectHostLiveService implements InterfaceC1433380nIL {
    public long LJFF;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 13));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS846S0100000_15(this, 12));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(3));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(4));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(5));
    public String LJI = "";
    public final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(2));

    @Override // X.InterfaceC1433380nIL
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC1433380nIL
    public final InterfaceC1433370nIK LIZIZ() {
        return (InterfaceC1433370nIK) this.LJ.getValue();
    }

    @Override // X.InterfaceC1433380nIL
    public final InterfaceC1435770nMC LJ() {
        return (C638390OuA) this.LIZIZ.getValue();
    }

    @Override // X.InterfaceC1433380nIL
    public final InterfaceC1449320ni3 LJFF() {
        return (C638410OuC) this.LIZ.getValue();
    }

    @Override // X.InterfaceC1433380nIL
    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        RxBus.LIZJ().LIZ(new C063U(msg));
    }

    @Override // X.InterfaceC1433380nIL
    public final void LIZ(boolean z) {
        boolean zLIZIZ;
        InterfaceC638660Oub interfaceC638660Oub = (InterfaceC638660Oub) this.LJII.getValue();
        if (interfaceC638660Oub != null) {
            interfaceC638660Oub.LIZ(this.LJFF, z);
        }
        InterfaceC638660Oub interfaceC638660Oub2 = (InterfaceC638660Oub) this.LJII.getValue();
        boolean zLIZJ = false;
        if (interfaceC638660Oub2 != null) {
            zLIZIZ = interfaceC638660Oub2.LIZIZ();
        } else {
            zLIZIZ = false;
        }
        InterfaceC638660Oub interfaceC638660Oub3 = (InterfaceC638660Oub) this.LJII.getValue();
        if (interfaceC638660Oub3 != null) {
            zLIZJ = interfaceC638660Oub3.LIZJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("post liveCommerceEffectEvent, unUsedEffect: ");
        sb.append(zLIZIZ);
        sb.append(", commerceNoFilter: ");
        sb.append(zLIZJ);
        ALogger.d("COMMODITY_NO_FILTER", StringBuilderCache.release(sb));
        RxBus.LIZJ().LIZ(new C638670Ouc());
    }

    @Override // X.InterfaceC1433380nIL
    public final void sendLog(String eventName, HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(map, "map");
        if (map.get("event_page") == null) {
            map.put("event_page", this.LJI);
        }
        C2359291HGy.LIZLLL().sendLog(eventName, map, Room.class, new RemoveStagingFlagLog(), C16005068i.class);
    }
}
