package X;

import com.bytedance.android.livesdk.utils.landscape.FeedAction;
import com.bytedance.android.livesdk.utils.landscape.LandscapeScene;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C281180AtN {
    public static boolean LIZ() {
        if (C1131404Nx.LIZ.getValue().intValue() > 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static C281190AtO LIZLLL() {
        C1627510sLS c1627510sLS = null;
        if (!LIZ()) {
            return null;
        }
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("LandscapeLiveMonitor");
        if (c1627510sLSLJFF instanceof C281190AtO) {
            c1627510sLS = c1627510sLSLJFF;
        }
        return (C281190AtO) c1627510sLS;
    }

    @JvmStatic
    public static void LJ(Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "pair");
        C281190AtO c281190AtOLIZLLL = LIZLLL();
        if (c281190AtOLIZLLL != null) {
            c281190AtOLIZLLL.f = pair;
        }
    }

    @JvmStatic
    public static void LIZIZ(long j) {
        C281190AtO c281190AtOLIZLLL = LIZLLL();
        if (c281190AtOLIZLLL != null && c281190AtOLIZLLL.c != 0) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - c281190AtOLIZLLL.c);
            c281190AtOLIZLLL.c = 0L;
            c281190AtOLIZLLL.i = j;
            c281190AtOLIZLLL.h = c281190AtOLIZLLL.Zk1();
            c281190AtOLIZLLL.bl1(iCurrentTimeMillis, "request_feed");
        }
    }

    @JvmStatic
    public static void LIZJ(FeedAction action) {
        int iZk1;
        Intrinsics.checkNotNullParameter(action, "action");
        C281190AtO c281190AtOLIZLLL = LIZLLL();
        if (c281190AtOLIZLLL != null) {
            LandscapeScene.NONE.getValue();
            int i = C281170AtM.LIZ[action.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    iZk1 = c281190AtOLIZLLL.h;
                    if (c281190AtOLIZLLL.g != FeedAction.PRODUCE) {
                        return;
                    }
                } else {
                    return;
                }
            } else {
                iZk1 = c281190AtOLIZLLL.Zk1();
                FeedAction feedAction = c281190AtOLIZLLL.g;
                if (feedAction != FeedAction.CONSUME && feedAction != FeedAction.NONE) {
                    return;
                }
            }
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("landscape_scene", String.valueOf(iZk1)), TuplesKt.to("action", String.valueOf(action.getValue())));
            Function2<? super String, ? super HashMap<String, String>, Unit> function2 = c281190AtOLIZLLL.j;
            if (function2 != null) {
                function2.invoke("livesdk_landscape_live_feed_action", mapHashMapOf);
            }
            c281190AtOLIZLLL.g = action;
        }
    }
}
