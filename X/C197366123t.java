package X;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.123t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197366123t {
    public static CloudGameStartParam LIZ(Bundle bundle, String str) {
        CloudGameStartParam cloudGameStartParamLIZIZ;
        IGameCpCloudGameService cloudGameService;
        Object objCreateFailure;
        String strValueOf = "";
        Object obj = null;
        try {
            strValueOf = String.valueOf(Uri.parse(str).getQueryParameter("cloud_game_info"));
            cloudGameStartParamLIZIZ = LIZIZ(str, new JSONObject(strValueOf), bundle);
        } catch (Exception e) {
            e = e;
            cloudGameStartParamLIZIZ = null;
        }
        try {
            try {
                objCreateFailure = (Map) C19776212Iz.LIZJ.fromJson(String.valueOf(Uri.parse(str).getQueryParameter("extra_to_game")), new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sl
                }.getType());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.mo.clo19", "bu", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            Map extra2GameParams = (Map) obj;
            if (extra2GameParams == null) {
                extra2GameParams = MapsKt__MapsKt.emptyMap();
            }
            Intrinsics.checkNotNullParameter(extra2GameParams, "extra2GameParams");
            for (Map.Entry entry : extra2GameParams.entrySet()) {
                cloudGameStartParamLIZIZ.LJ(entry.getValue(), (String) entry.getKey());
            }
            cloudGameStartParamLIZIZ.LJ("android", "os_type");
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.b.g.cl.mo.clo19", "bu", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("启动参数解析异常: ");
            sb.append(e);
            C197347123a.LIZ("CloudGameStartParam", StringBuilderCache.release(sb));
            ToastUtil.LIZIZ("启动失败", 0);
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (cloudGameService = iGameCPService.getCloudGameService()) != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("params_error ");
                sb2.append(e);
                sb2.append(", cloudGameInfo:");
                sb2.append(strValueOf);
                cloudGameService.monitorEvent(0L, "", "ttlive_cg_launch_fail", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", String.valueOf(CloudGameCloseStatus.FAIL.getStatus())), TuplesKt.to("error_msg", StringBuilderCache.release(sb2))));
            }
            if (cloudGameStartParamLIZIZ != null) {
                cloudGameStartParamLIZIZ.LIZ = str;
            }
            return cloudGameStartParamLIZIZ;
        }
        cloudGameStartParamLIZIZ.LIZ = str;
        return cloudGameStartParamLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0340  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0383 A[LOOP:1: B:121:0x037d->B:123:0x0383, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x059a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x05cf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam LIZIZ(java.lang.String r62, org.json.JSONObject r63, android.os.Bundle r64) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C197366123t.LIZIZ(java.lang.String, org.json.JSONObject, android.os.Bundle):com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam");
    }
}
