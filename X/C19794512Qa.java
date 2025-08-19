package X;

import com.ss.android.ugc.aweme.app.launch.register.DeviceIdChangedRegisterKt;
import com.ss.android.ugc.aweme.hamlet.impl.model.WorldMetaData;
import com.ss.android.ugc.aweme.hamlet.impl.test.DebugHelper;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Qa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19794512Qa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        String apkVersion;
        boolean zLIZJ;
        boolean zLIZLLL;
        WorldMetaData worldMetaData;
        Pair[] pairArr = new Pair[11];
        String str = DeviceIdChangedRegisterKt.LIZ;
        if (str == null) {
            str = "";
        }
        pairArr[0] = TuplesKt.to("did", str);
        String lowerCase = C1223300hpV.LIZIZ().getEnv().name().toLowerCase();
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        pairArr[1] = TuplesKt.to("env", lowerCase);
        pairArr[2] = TuplesKt.to("lane", C1223300hpV.LIZIZ().LIZIZ());
        pairArr[3] = TuplesKt.to("platform", "android");
        pairArr[4] = TuplesKt.to("engine_type", C12R8.LIZLLL().getValue());
        C12QU c12qu = WorldActivityManager.LIZJ;
        if (c12qu != null && (worldMetaData = c12qu.LIZIZ) != null) {
            apkVersion = worldMetaData.getApkVersion();
        } else {
            apkVersion = null;
        }
        pairArr[5] = TuplesKt.to("engine_version", apkVersion);
        pairArr[6] = TuplesKt.to("host_version_code", Long.valueOf(C840820Wrt.LIZ().getVersionCode()));
        pairArr[7] = TuplesKt.to("host_version_name", C840820Wrt.LIZ().getVersionName());
        pairArr[8] = TuplesKt.to("host_app_id", Integer.valueOf(C840820Wrt.LIZIZ()));
        if (DebugHelper.LIZ()) {
            zLIZJ = DebugHelper.LJIIIZ;
        } else {
            zLIZJ = C12QM.LIZ().LIZJ();
        }
        pairArr[9] = TuplesKt.to("enableUnityLog", Boolean.valueOf(zLIZJ));
        if (DebugHelper.LIZ()) {
            zLIZLLL = DebugHelper.LJIIJ;
        } else {
            zLIZLLL = C12QM.LIZ().LIZLLL();
        }
        pairArr[10] = TuplesKt.to("enableLogAgent", Boolean.valueOf(zLIZLLL));
        VBridgeManager.call(VBridgeManager.TUNNEL_UNITY, "setEnvInfo", MapsKt__MapsKt.mapOf(pairArr), null);
        WorldTechMonitor.enterRoomFlow(0, "set_envInfo_dy", null);
    }
}
