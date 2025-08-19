package X;

import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11dL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19586411dL {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (!Intrinsics.areEqual(key, "route") && !Intrinsics.areEqual(key, "location") && !Intrinsics.areEqual(key, "biz_type") && !Intrinsics.areEqual(key, "promote_scene") && !Intrinsics.areEqual(key, "promote_scene_sub") && !Intrinsics.areEqual(key, "traffic_source") && !Intrinsics.areEqual(key, "enter_method") && !Intrinsics.areEqual(key, "action_type") && !Intrinsics.areEqual(key, "traffic_extra") && !Intrinsics.areEqual(key, "creator_id") && !Intrinsics.areEqual(key, "content_id") && !Intrinsics.areEqual(key, "official_enter_from") && !Intrinsics.areEqual(key, "module_name") && !Intrinsics.areEqual(key, "page") && !Intrinsics.areEqual(key, "enter_from") && !Intrinsics.areEqual(key, "ad_params")) {
            return false;
        }
        return true;
    }

    public static void LIZIZ(Map map, Map map2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGameDetailCertId location: ");
        sb.append((String) null);
        GameCPLogger.LIZJ("RouteOutCertDataHelper", StringBuilderCache.release(sb));
        try {
            GameCPLogger.LIZJ("RouteOutCertDataHelper", "notifyRouteOutCertIdOnceCommon certId: 1026220034, params: " + map + ", bizMatchData: " + map2);
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertIdOnce("1026220034", map, map2);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.gam3.se.ut.GameCPRouteOutCertDataHelper", "notifyRouteOutCertIdOnceCommon", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
