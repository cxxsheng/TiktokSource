package X;

import Y.ACallableS418S0100000_31;
import bolts.Task;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.ss.android.ugc.aweme.commercialize.ab.FeedAdLynxRenderStrategyAB;
import com.ss.android.ugc.aweme.commercialize.utils.FeedAdLynxOptScene;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0qLk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1550810qLk {
    @JvmStatic
    public static boolean LIZ(String str, FeedAdLynxOptScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (str == null || (!StringsKt__StringsJVMKt.startsWith$default(str, "aweme://lynxview", false, 2, null) && !StringsKt__StringsJVMKt.startsWith$default(str, "sslocal://lynxview", false, 2, null))) {
            return false;
        }
        switch (C1557020qVl.LIZ[scene.ordinal()]) {
            case 1:
                return FeedAdLynxRenderStrategyAB.LIZ(0, 4);
            case 2:
                return FeedAdLynxRenderStrategyAB.LIZ(3, 4);
            case 3:
                return FeedAdLynxRenderStrategyAB.LIZ(18, 4);
            case 4:
                return FeedAdLynxRenderStrategyAB.LIZ(6, 4);
            case 5:
                return FeedAdLynxRenderStrategyAB.LIZ(9, 4);
            case 6:
                return FeedAdLynxRenderStrategyAB.LIZ(12, 4);
            case 7:
                return FeedAdLynxRenderStrategyAB.LIZ(15, 4);
            default:
                return false;
        }
    }

    @JvmStatic
    public static void LIZIZ(String str, FeedAdLynxOptScene scene, Function0 load) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(load, "load");
        if (LIZ(str, scene)) {
            Task.callInBackground(new ACallableS418S0100000_31(load, 22));
        } else {
            load.invoke();
            BulletLogger.INSTANCE.onLog("LoadUri Sync", LogLevel.D);
        }
    }
}
