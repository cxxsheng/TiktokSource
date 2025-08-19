package X;

import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11O3, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11O3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(C19534111Nw gameWsMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(gameWsMessage, "gameWsMessage");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "message_receive_success");
        boolean z = false;
        if (C19533711Ns.LIZ() == 1 || C19533711Ns.LJFF()) {
            z = true;
        }
        jSONObject.putOpt("is_web_socket_group", Boolean.valueOf(z));
        LIZ(jSONObject, gameWsMessage);
        C11OV.LJFF("order_download_by_ws", jSONObject, null);
    }

    public static void LIZIZ(int i, C19534111Nw c19534111Nw) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "query_failed");
        jSONObject.putOpt("query_failed_reason", Integer.valueOf(i));
        LIZ(jSONObject, c19534111Nw);
        C11OV.LJFF("order_download_by_ws_query_game_info", jSONObject, null);
    }

    public static void LIZ(JSONObject jSONObject, C19534111Nw c19534111Nw) throws JSONException {
        jSONObject.putOpt("game_download_is_wifi", Boolean.valueOf(DownloadUtils.isWifi(C11NB.LIZ())));
        jSONObject.putOpt("client_timestamp", Long.valueOf(System.currentTimeMillis()));
        if (c19534111Nw != null) {
            C11O5 c11o5 = c19534111Nw.LIZLLL;
            if (c11o5 != null) {
                String str = c11o5.LIZIZ;
                if (str != null) {
                    jSONObject.putOpt("game_name", str);
                }
                String str2 = c11o5.LIZ;
                if (str2 != null) {
                    jSONObject.putOpt("unified_game_id", str2);
                }
                jSONObject.putOpt("reserve_type", Integer.valueOf(c11o5.LJIIJ));
                String str3 = c11o5.LJIIJJI;
                if (str3 != null) {
                    jSONObject.putOpt("reserve_version_num", str3);
                }
            }
            jSONObject.putOpt("message_state", Integer.valueOf(c19534111Nw.LJFF));
            jSONObject.putOpt("game_wait_sdk_init_status", Integer.valueOf(c19534111Nw.LJI.getV()));
        }
    }

    public static void LIZJ(int i, C19534111Nw c19534111Nw) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("status", "message_error");
        jSONObject.putOpt("message_error_reason", Integer.valueOf(i));
        if (c19534111Nw != null) {
            jSONObject.putOpt("service_id", Integer.valueOf(c19534111Nw.LIZIZ));
            jSONObject.putOpt("method_id", Integer.valueOf(c19534111Nw.LIZJ));
            jSONObject.putOpt("log_id", Long.valueOf(c19534111Nw.LJ));
            LIZ(jSONObject, c19534111Nw);
        }
        C11OV.LJFF("order_download_by_ws", jSONObject, null);
    }
}
