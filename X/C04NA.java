package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.LivePlatformPlayerManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: X.04NA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04NA {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Long l, Map map) {
        String str;
        if (l != null) {
            long jLongValue = l.longValue();
            if (map == null || (str = (String) map.get("rtc_anchor_ab_server_mix_opt")) == null) {
                str = "";
            }
            if (str.length() > 0) {
                try {
                    boolean zOptBoolean = new JSONObject(str).optBoolean("rtc_enable_server_mix_switch_opt");
                    ILivePlayerClient iLivePlayerClientCurPlayer = LivePlatformPlayerManager.curPlayer(jLongValue, false);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkPlayerRollbackConfig ");
                    sb.append(str);
                    sb.append(' ');
                    sb.append(iLivePlayerClientCurPlayer);
                    ALogger.i("AnchorAbConfigHelper", StringBuilderCache.release(sb));
                    if (zOptBoolean && iLivePlayerClientCurPlayer != null) {
                        iLivePlayerClientCurPlayer.setEnablePtsRollback(true);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.anc105", "chplarol2con", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("server_mix_opt_parse error", e.getMessage());
                }
            }
        }
    }
}
