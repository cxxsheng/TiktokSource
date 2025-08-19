package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07dq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1951107dq {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            return interfaceC1951207drLJI.bW0();
        }
        return 0;
    }

    public static C1463530o4y LIZJ(long j, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        List<C1463530o4y> list = (List) dataCenter.get("data_broadcast_game_list", (String) null);
        if (list != null && !list.isEmpty()) {
            for (C1463530o4y c1463530o4y : list) {
                C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
                if (c1464280o6BLIZ != null && c1464280o6BLIZ.LJIILL() == j) {
                    return c1463530o4y;
                }
            }
        }
        return null;
    }

    public static C1463530o4y LIZLLL(DataCenter dataCenter, String appid) {
        String strLIZIZ;
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        List<C1463530o4y> list = (List) dataCenter.get("data_broadcast_new_game_list", (String) null);
        if (list != null && !list.isEmpty()) {
            for (C1463530o4y c1463530o4y : list) {
                C1464280o6B c1464280o6BLIZ = c1463530o4y.LIZ();
                if (c1464280o6BLIZ != null) {
                    strLIZIZ = c1464280o6BLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (Intrinsics.areEqual(strLIZIZ, appid)) {
                    return c1463530o4y;
                }
            }
        }
        return null;
    }

    public static boolean LIZIZ(int i, int i2, List supportLiveScene) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(supportLiveScene, "supportLiveScene");
        if (i == 10) {
            return false;
        }
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            numValueOf = Integer.valueOf(interfaceC1951207drLJI.BH(i2, i));
        } else {
            numValueOf = null;
        }
        return supportLiveScene.contains(numValueOf);
    }
}
