package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.IGameCPBridge;
import com.bytedance.gamecenter.base.order.OrderConstant$RESERVE_TYPE;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OQ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OQ {
    public static boolean LIZIZ(C11OS c11os) {
        try {
            String strLIZ = c11os.LIZ();
            String strLIZIZ = c11os.LIZIZ();
            if (!LIZLLL(strLIZ, true, c11os)) {
                if (!LIZLLL(strLIZIZ, false, c11os)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap5", "can1ord", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
            return false;
        }
    }

    public static boolean LIZ(C11OP c11op) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        if (!c11op.LJFF() && all != null && (all.containsKey(c11op.LIZLLL()) || all.containsKey(c11op.getKey()))) {
            return false;
        }
        c11op.orderTime = System.currentTimeMillis();
        sharedPreferences.edit().putString(c11op.getKey(), c11op.toString()).apply();
        C11OV.LJIIIZ(c11op, "add_order_download", null);
        return true;
    }

    public static int LIZJ(C11OY c11oy) {
        if (ToolUtils.isInstalledApp(c11oy.LJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOrderDownloadCheck: orderId = ");
            sb.append(c11oy.LIZIZ);
            sb.append(",has isInstalledApp");
            StringBuilderCache.release(sb);
            return 2;
        }
        if (TTDownloader.inst(C11NB.LIZ()).isStarted(c11oy.LJFF.getDownloadUrl())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doOrderDownloadCheck: orderId = ");
            sb2.append(c11oy.LIZIZ);
            sb2.append(",has start Download");
            StringBuilderCache.release(sb2);
            return 3;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("doOrderDownloadCheck: orderId = ");
        sb3.append(c11oy.LIZIZ);
        sb3.append(",reserveType=");
        sb3.append(c11oy.LJ());
        StringBuilderCache.release(sb3);
        if (c11oy.LJ()) {
            IGameCPBridge iGameCPBridge = GameCenterBase.LJIIIIZZ().LJI;
            if (iGameCPBridge != null && iGameCPBridge.LIZ(c11oy.LJII)) {
                return 6;
            }
            ArrayList arrayList = new ArrayList();
            List<DownloadModel> downloadingTask = TTDownloader.inst(C11NB.LIZ()).getDownloadingTask();
            if (downloadingTask != null) {
                arrayList.addAll(downloadingTask);
            }
            List<DownloadModel> downloadPauseTask = TTDownloader.inst(C11NB.LIZ()).getDownloadPauseTask();
            if (downloadPauseTask != null) {
                arrayList.addAll(downloadPauseTask);
            }
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    DownloadModel downloadModel = (DownloadModel) it.next();
                    if (downloadModel != null && downloadModel.getExtra() != null && c11oy.LJFF.getExtra().optString("unified_game_id", "").equals(downloadModel.getExtra().optString("unified_game_id", ""))) {
                        if (c11oy.LJFF.getVersionCode() <= downloadModel.getVersionCode()) {
                            return 3;
                        }
                        JSONObject extra = downloadModel.getExtra();
                        if (extra != null && extra.optInt("reserve_type", OrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) == OrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
                            TTDownloader.inst(C11NB.LIZ()).cancel(downloadModel.getDownloadUrl());
                        }
                        return 1;
                    }
                }
            }
        }
        return 1;
    }

    public static boolean LIZLLL(String str, boolean z, C11OS c11os) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_g_order_download", 0);
        if (!sharedPreferences.contains(str)) {
            return false;
        }
        C11OP c11opLIZIZ = C11OP.LIZIZ(String.valueOf(sharedPreferences.getString(str, "")));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("game_name", c11opLIZIZ.LIZLLL);
            jSONObject.putOpt("game_id", c11opLIZIZ.orderId);
            jSONObject.putOpt("is_new_order_data", Boolean.valueOf(z));
            jSONObject.putOpt("reserve_type", Integer.valueOf(c11os.LJ));
            jSONObject.putOpt("promote_scene", Integer.valueOf(c11os.LIZJ));
            jSONObject.putOpt("client_timestamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.gam1.ba.ord.gap5", "gcan1ordext1j", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
        }
        C11OV.LJFF("game_cancel_order", jSONObject, null);
        sharedPreferences.edit().remove(str).apply();
        return true;
    }
}
