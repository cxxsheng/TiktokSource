package X;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11O2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11O2 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(C19534011Nv gameWsMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(gameWsMessage, "gameWsMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "message_receive_success");
        boolean z = false;
        if (C19533811Nt.LIZ() == 1 || C19533811Nt.LJI()) {
            z = true;
        }
        jSONObject.putOpt("is_web_socket_group", Boolean.valueOf(z));
        LIZ(jSONObject, gameWsMessage);
        C11OW.LJFF("order_download_by_ws", jSONObject, null);
    }

    public static void LIZIZ(int i, C19534011Nv c19534011Nv) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "query_failed");
        jSONObject.putOpt("query_failed_reason", Integer.valueOf(i));
        LIZ(jSONObject, c19534011Nv);
        C11OW.LJFF("order_download_by_ws_query_game_info", jSONObject, null);
    }

    public static void LIZ(JSONObject jSONObject, C19534011Nv c19534011Nv) throws JSONException {
        jSONObject.putOpt("game_download_is_wifi", Boolean.valueOf(DownloadUtils.isWifi(C11NV.LIZ())));
        jSONObject.putOpt("client_timestamp", Long.valueOf(System.currentTimeMillis()));
        if (c19534011Nv != null) {
            C11O4 c11o4 = c19534011Nv.LIZLLL;
            if (c11o4 != null) {
                String str = c11o4.LIZIZ;
                if (str != null) {
                    jSONObject.putOpt("game_name", str);
                }
                String str2 = c11o4.LIZ;
                if (str2 != null) {
                    jSONObject.putOpt("unified_game_id", str2);
                }
                jSONObject.putOpt("reserve_type", Integer.valueOf(c11o4.LJIIJ));
                String str3 = c11o4.LJIIJJI;
                if (str3 != null) {
                    jSONObject.putOpt("reserve_version_num", str3);
                }
            }
            jSONObject.putOpt("message_state", Integer.valueOf(c19534011Nv.LJFF));
            jSONObject.putOpt("game_wait_sdk_init_status", Integer.valueOf(c19534011Nv.LJI.getV()));
        }
    }

    public static void LIZJ(int i, C19534011Nv c19534011Nv) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "message_error");
        jSONObject.putOpt("message_error_reason", Integer.valueOf(i));
        if (c19534011Nv != null) {
            jSONObject.putOpt("service_id", Integer.valueOf(c19534011Nv.LIZIZ));
            jSONObject.putOpt("method_id", Integer.valueOf(c19534011Nv.LIZJ));
            jSONObject.putOpt("log_id", Long.valueOf(c19534011Nv.LJ));
            LIZ(jSONObject, c19534011Nv);
        }
        C11OW.LJFF("order_download_by_ws", jSONObject, null);
    }
}
