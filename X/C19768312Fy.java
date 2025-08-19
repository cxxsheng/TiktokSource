package X;

import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.android.base.runtime.depend.IAppLogDepend;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Fy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19768312Fy {
    public static final /* synthetic */ int LIZ = 0;

    public static JSONObject LIZ() {
        String str;
        C19766412Ff c19766412Ff;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        jSONObject.put("ad_extra_data", LIZLLL());
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        if (c1881290ywm != null && (c19766412Ff = c1881290ywm.LIZ) != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        return jSONObject;
    }

    public static JSONObject LIZLLL() throws JSONException {
        String str;
        JSONObject jSONObject = new JSONObject();
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        String str2 = null;
        if (c19766412Ff != null) {
            str = c19766412Ff.LIZJ;
        } else {
            str = null;
        }
        jSONObject.put("creative_id", String.valueOf(str));
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 != null) {
            str2 = c19766412Ff2.LIZ;
        }
        jSONObject.put("game_id", String.valueOf(str2));
        jSONObject.put("enter_source", c1881290ywm.LIZIZ);
        return jSONObject;
    }

    public static Map LIZIZ() {
        String str;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        String str2 = null;
        if (c19766412Ff != null) {
            str = c19766412Ff.LIZJ;
        } else {
            str = null;
        }
        linkedHashMap.put("creative_id", String.valueOf(str));
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 != null) {
            str2 = c19766412Ff2.LIZ;
        }
        linkedHashMap.put("game_id", String.valueOf(str2));
        boolean zNeedCloudGameUIPreload = ProfileServiceImpl.LIZ().needCloudGameUIPreload();
        String str3 = ProfileManager.VERSION;
        if (!zNeedCloudGameUIPreload) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("ui_preload", obj);
        if (!ABManager.getInstance().getBooleanValue(true, "show_refactor_container", 31744, false)) {
            str3 = "0";
        }
        linkedHashMap.put("is_refactor", str3);
        return linkedHashMap;
    }

    public static void LJIIIZ() throws JSONException {
        String str;
        String str2;
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_over", LIZIZ());
        }
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        jSONObject.put("ad_extra_data", LIZLLL());
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str2 = c19766412Ff2.LIZJ) == null) {
            str2 = "0";
        }
        c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_xplayer_over", jSONObject, str2, null);
    }

    public static String LIZJ(Context context) {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null && iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.ss.android.ugc.aweme.plugin.xground.player")) {
            if (context != null) {
                if (NetworkUtils.isNetworkAvailable(context) && NetworkUtils.getNetworkType(context).getValue() >= NetworkUtils.NetworkType.WIFI.getValue()) {
                    return "-1002";
                }
                return "-1004";
            }
            return "-1002";
        }
        return "-1003";
    }

    public static void LJII(String clickSource, String buttonText) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(clickSource, "clickSource");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        int iHashCode = buttonText.hashCode();
        if (iHashCode != 0) {
            if (iHashCode != 656082) {
                if (iHashCode != 957666010 || !buttonText.equals("立即下载")) {
                    return;
                }
            } else if (!buttonText.equals("下载")) {
                return;
            }
        } else if (!buttonText.equals("")) {
            return;
        }
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_inner_download", LIZIZ());
        }
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        JSONObject jSONObjectLIZLLL = LIZLLL();
        jSONObjectLIZLLL.put("click_source", clickSource);
        jSONObject.put("ad_extra_data", jSONObjectLIZLLL);
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str2 = c19766412Ff2.LIZJ) == null) {
            str2 = "0";
        }
        c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_xplayer_download", jSONObject, str2, null);
    }

    public static void LJIIIIZZ(long j, long j2) {
        String str;
        String str2;
        Map<String, String> mapLIZIZ = LIZIZ();
        long j3 = j - j2;
        mapLIZIZ.put("load_duration", String.valueOf(j3));
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_load_success", mapLIZIZ);
        }
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        JSONObject jSONObjectLIZLLL = LIZLLL();
        jSONObjectLIZLLL.put("load_duration", String.valueOf(j3));
        jSONObject.put("ad_extra_data", jSONObjectLIZLLL);
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str2 = c19766412Ff2.LIZJ) == null) {
            str2 = "0";
        }
        c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_load_success", jSONObject, str2, null);
    }

    public static void LJI(String businessErrorCode, String sdkErrorCode, String logId) throws JSONException {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(businessErrorCode, "businessErrorCode");
        Intrinsics.checkNotNullParameter(sdkErrorCode, "sdkErrorCode");
        Intrinsics.checkNotNullParameter(logId, "logId");
        Map<String, String> mapLIZIZ = LIZIZ();
        mapLIZIZ.put("business_error_code", businessErrorCode);
        mapLIZIZ.put("x_error_code", sdkErrorCode);
        mapLIZIZ.put("log_id", logId);
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_fallback", mapLIZIZ);
        }
        StringBuilder sb = new StringBuilder("business_error_code");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(": ");
        sb2.append(businessErrorCode);
        sb.append(StringBuilderCache.release(sb2));
        sb.append("x_error_code");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(": ");
        sb3.append(sdkErrorCode);
        sb.append(StringBuilderCache.release(sb3));
        sb.append("log_id");
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(": ");
        sb4.append(logId);
        sb.append(StringBuilderCache.release(sb4));
        sb.append("game_id");
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(": ");
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        String str3 = null;
        if (c19766412Ff != null) {
            str = c19766412Ff.LIZ;
        } else {
            str = null;
        }
        sb5.append(str);
        sb.append(StringBuilderCache.release(sb5));
        AdALogHelper.LIZJ("xplayer_fallback", sb.toString());
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        JSONObject jSONObjectLIZLLL = LIZLLL();
        jSONObjectLIZLLL.put("business_error_code", businessErrorCode);
        jSONObjectLIZLLL.put("x_error_code", sdkErrorCode);
        jSONObjectLIZLLL.put("log_id", logId);
        jSONObject.put("ad_extra_data", jSONObjectLIZLLL);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 != null) {
            str3 = c19766412Ff2.LJFF;
        }
        jSONObject.put("log_extra", str3);
        C19766412Ff c19766412Ff3 = c1881290ywm.LIZ;
        if (c19766412Ff3 == null || (str2 = c19766412Ff3.LIZJ) == null) {
            str2 = "0";
        }
        c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_xplayer_fallback", jSONObject, str2, null);
    }

    public static void LJFF(int i, int i2, long j, String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendExitPrimaryClickEvent, creativeId:");
        sb.append(str);
        sb.append(", status:");
        sb.append(i);
        sb.append(", initStatus:");
        sb.append(i2);
        sb.append(", firstFrameTime:");
        sb.append(j);
        ALog.i("XPlayerMobHelper", StringBuilderCache.release(sb));
        if (str != null) {
            JSONObject jSONObjectLIZ = LIZ();
            jSONObjectLIZ.put("download_status", i);
            jSONObjectLIZ.put("init_status", i2);
            jSONObjectLIZ.put("stay_duration", (System.currentTimeMillis() - j) / 1000);
            C19718311yc.LIZ.onV1Event("landing_ad", "cloudgame_track_exit_primary_click", jSONObjectLIZ, str, null);
        }
    }

    public static void LJ(int i, long j, long j2, int i2, long j3) throws JSONException {
        String strValueOf;
        String str;
        String str2;
        Map<String, String> mapLIZIZ = LIZIZ();
        long j4 = j - j2;
        mapLIZIZ.put("stay_duration", String.valueOf(j4));
        String strValueOf2 = GeckoXAdapter.INVALID_BUCKET_ID;
        if (j3 == -1) {
            strValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
        } else {
            strValueOf = String.valueOf(j - j3);
        }
        mapLIZIZ.put("play_duration", strValueOf);
        mapLIZIZ.put("init_status", String.valueOf(i));
        mapLIZIZ.put("load_status", String.valueOf(i2));
        IAppLogDepend iAppLogDepend = C1544500qBZ.LIZIZ;
        if (iAppLogDepend != null) {
            iAppLogDepend.onEventV3Map("xplayer_exit", mapLIZIZ);
        }
        String strValueOf3 = String.valueOf(j4);
        C1556780qVN c1556780qVN = C19718311yc.LIZ;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("refer", "xplay");
        JSONObject jSONObjectLIZLLL = LIZLLL();
        jSONObjectLIZLLL.put("stay_duration", strValueOf3);
        if (j3 != -1) {
            strValueOf2 = String.valueOf(j - j3);
        }
        jSONObjectLIZLLL.put("play_duration", strValueOf2);
        jSONObjectLIZLLL.put("init_status", String.valueOf(i));
        jSONObjectLIZLLL.put("load_status", String.valueOf(i2));
        if (strValueOf3.length() > 12) {
            jSONObjectLIZLLL.put("is_valid", ProfileManager.VERSION);
        }
        jSONObject.put("ad_extra_data", jSONObjectLIZLLL);
        C1881290ywm c1881290ywm = C1881280ywl.LIZ;
        C19766412Ff c19766412Ff = c1881290ywm.LIZ;
        if (c19766412Ff != null) {
            str = c19766412Ff.LJFF;
        } else {
            str = null;
        }
        jSONObject.put("log_extra", str);
        C19766412Ff c19766412Ff2 = c1881290ywm.LIZ;
        if (c19766412Ff2 == null || (str2 = c19766412Ff2.LIZJ) == null) {
            str2 = "0";
        }
        c1556780qVN.onV1Event("embeded_ad", "cloudgame_track_xplayer_exit", jSONObject, str2, null);
    }
}
