package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473250IaO {
    public static long LIZ;
    public static long LIZIZ;
    public static final /* synthetic */ int LIZJ = 0;

    public static void LIZ(BdpAppContext appContext, JSONObject params) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        C473260IaP c473260IaP = new C473260IaP("mp_cloud_game_report_scene", appContext, null, null);
        c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis() - LIZIZ), "tti_time");
        c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis()), "time");
        c473260IaP.LIZ.addKVJsonObject(params);
        c473260IaP.LIZ();
    }

    public static void LIZIZ(BdpAppContext bdpAppContext, boolean z, String errorMsg, String loadType) {
        String str;
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (bdpAppContext == null) {
            BdpLogger.d("XGroundEvent", "reportLoadResult error appContext = null");
            return;
        }
        C473420Iaf c473420IafLIZ = C473420Iaf.LJIIIZ.LIZ();
        if (c473420IafLIZ == null) {
            return;
        }
        if (z) {
            c473420IafLIZ.LJFF("load_success");
            str = "success";
        } else {
            c473420IafLIZ.LJFF("load_fail");
            str = "fail";
        }
        C473260IaP c473260IaP = new C473260IaP("mp_cloud_game_load_result", bdpAppContext, null, null);
        c473260IaP.LIZIZ(Long.valueOf(System.currentTimeMillis() - LIZIZ), "cloud_during");
        c473260IaP.LIZIZ(str, "result_type");
        c473260IaP.LIZIZ(errorMsg, "error_msg");
        c473260IaP.LIZ();
        C473750IbC.LJFF(bdpAppContext, str, c473420IafLIZ.LIZIZ, c473420IafLIZ.LIZ(), c473420IafLIZ.LIZIZ(), c473420IafLIZ.LIZLLL(), errorMsg, c473420IafLIZ.LJIIIIZZ, c473420IafLIZ.LJ());
    }
}
