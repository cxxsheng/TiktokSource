package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver;

import X.C1646450sq0;
import X.C1646900sqj;
import X.C1647150sr8;
import X.C1647210srE;
import X.C1647430sra;
import X.C1650630swk;
import X.InterfaceC1642330sjM;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;

/* loaded from: classes27.dex */
public final class GiftReceiverSwitchHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(141));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(142));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(143));

    public static boolean LIZIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }

    public static boolean LIZ() {
        Object objLJFF;
        int iLIZJ;
        boolean z;
        InterfaceC1642330sjM interfaceC1642330sjMLJIIIZ;
        IRoom room;
        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
        if (giftScopeLIZIZ != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647430sra.class);
        } else {
            objLJFF = null;
        }
        C1647430sra c1647430sra = (C1647430sra) objLJFF;
        if (c1647430sra != null) {
            iLIZJ = c1647430sra.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C1647150sr8.LIZ(iLIZJ, 4) && !C1647150sr8.LIZ(iLIZJ, 1024) && (C1647150sr8.LIZ(iLIZJ, 2) || C1647150sr8.LIZ(iLIZJ, 8) || ((interfaceC1642330sjMLJIIIZ = GiftUtilsKt.LJIIIZ()) != null && (room = interfaceC1642330sjMLJIIIZ.k6()) != null && C1647210srE.LIZLLL(room)))) {
            z = true;
        } else {
            z = false;
        }
        if (!((C1646900sqj) C1646450sq0.LJJLIIIIJ.getValue(null, C1646450sq0.LIZ[58])).LIZ() || !z) {
            return false;
        }
        return true;
    }
}
