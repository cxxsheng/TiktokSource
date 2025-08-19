package com.bytedance.android.gamecp.business.download;

import X.C11R6;
import X.C11TQ;
import X.C1278770jGy;
import X.C1921320zzL;
import X.C19541211Qp;
import X.C19541311Qq;
import X.C19545211Sd;
import X.C19545511Sg;
import X.C19545711Si;
import X.C19546011Sl;
import X.C19548811Tn;
import X.C19776212Iz;
import X.C1EWE;
import X.C406330Fpk;
import X.C646030PFm;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.utils.NetworkUtils;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameData;
import com.bytedance.android.gamecp.host_api.model.toolbar.RoomGameDataChannelConfig;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadInfoFactory {
    public static final DownloadInfoFactory LIZ = new DownloadInfoFactory();
    public static final AtomicInteger LIZIZ = new AtomicInteger(1);
    public static final TokenCert LIZJ = TokenCert.Companion.with("bpea-live_game_download_network");
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(2));

    public static int LJFF() {
        AtomicInteger atomicInteger;
        int i;
        int i2;
        do {
            atomicInteger = LIZIZ;
            i = atomicInteger.get();
            i2 = i + 1;
            if (i2 > 16777215) {
                i2 = 1;
            }
        } while (!atomicInteger.compareAndSet(i, i2));
        return i;
    }

    public static String LJIIIIZZ(JsonElement jsonElement) {
        Object asString;
        Object obj = null;
        if (jsonElement == null) {
            asString = null;
        } else {
            try {
                asString = jsonElement.getAsString();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow2", "optstr", "java/lang/Throwable", ProfileManager.VERSION);
                asString = ResultKt.createFailure(th);
                Result.m1866constructorimpl(asString);
            }
        }
        Result.m1866constructorimpl(asString);
        if (!Result.m1872isFailureimpl(asString)) {
            obj = asString;
        }
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static HashMap LJI(String jsonString) {
        JsonObject asJsonObject;
        String string;
        Intrinsics.checkNotNullParameter(jsonString, "jsonString");
        HashMap map = new HashMap();
        try {
            JsonElement jsonElement = C19776212Iz.LIZLLL.parse(jsonString);
            Unit unit = null;
            if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                if (!(!asJsonObject.isJsonNull())) {
                    asJsonObject = null;
                }
                if (asJsonObject != null) {
                    for (String str : asJsonObject.keySet()) {
                        JsonElement jsonElement2 = asJsonObject.get(str);
                        if (jsonElement2 != null) {
                            if (jsonElement2.isJsonPrimitive()) {
                                string = jsonElement2.getAsString();
                            } else {
                                string = jsonElement2.toString();
                            }
                            map.put(str, string);
                        }
                    }
                    unit = Unit.INSTANCE;
                }
            }
            Result.m1866constructorimpl(unit);
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow2", "jstrthasma", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return map;
        }
    }

    public static Map LJIIJ(String str) {
        boolean z;
        Object obj;
        JsonObject asJsonObject;
        String string;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        Object obj2 = null;
        if (z) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            JsonElement jsonElement = C19776212Iz.LIZLLL.parse(str);
            if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
                if (!(true ^ asJsonObject.isJsonNull())) {
                    asJsonObject = null;
                }
                if (asJsonObject != null) {
                    for (String str2 : asJsonObject.keySet()) {
                        JsonElement jsonElement2 = asJsonObject.get(str2);
                        if (jsonElement2 != null) {
                            if (jsonElement2.isJsonPrimitive()) {
                                string = jsonElement2.getAsString();
                            } else {
                                string = jsonElement2.toString();
                            }
                            linkedHashMap.put(str2, string);
                        }
                    }
                }
            }
            Result.m1866constructorimpl(linkedHashMap);
            obj = linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow2", "tmut1ma", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (Map) obj2;
    }

    public static C19545211Sd LJIIIZ(JSONObject jSONObject) {
        boolean z;
        boolean z2;
        String str = "";
        if (jSONObject == null) {
            return null;
        }
        C19545211Sd c19545211Sd = new C19545211Sd();
        c19545211Sd.LJJJJZ = jSONObject.optLong("id");
        String strOptString = jSONObject.optString("name");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        c19545211Sd.LJJJJZI = strOptString;
        String strOptString2 = jSONObject.optString("icon");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        c19545211Sd.LJJJLIIL = strOptString2;
        String strOptString3 = jSONObject.optString("download_url");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        c19545211Sd.LJJJLL = strOptString3;
        c19545211Sd.LJJLIIIJ = jSONObject.optDouble("package_size");
        c19545211Sd.LJJLIIIJILLIZJL = jSONObject.optInt("version_code");
        c19545211Sd.LJJLIIIJJI = jSONObject.optString("version_name");
        c19545211Sd.LJJLIIIJJIZ = jSONObject.optString("pkg_name");
        jSONObject.optLong("file_length");
        c19545211Sd.LJJLIIIJL = jSONObject.optString("ttmd5");
        c19545211Sd.LJJLIIIJLJLI = jSONObject.optString(MiPushMessage.KEY_EXTRA);
        c19545211Sd.LJJLIIIJLLLLLLLZ = jSONObject.optString("task_group");
        c19545211Sd.LJIJI = Integer.valueOf(LJFF());
        c19545211Sd.LJIJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (jSONObject.optInt("need_wifi") == 1) {
            z = true;
        } else {
            z = false;
        }
        c19545211Sd.LJJZZI = z;
        try {
            String str2 = c19545211Sd.LJJLIIIJLJLI;
            if (str2 == null) {
                str2 = "";
            }
            JSONObject jSONObject2 = new JSONObject(str2);
            if (jSONObject2.optInt("is_anchor", 0) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            c19545211Sd.LJIIIZ = z2;
            c19545211Sd.LJIIL = jSONObject2.optInt("promote_scene", 0);
            c19545211Sd.LJII = jSONObject2.optString("from_author_id", "");
            int i = c19545211Sd.LJIIL;
            if (i == 1) {
                c19545211Sd.LJIIZILJ = jSONObject2.optString("from_group_id");
            } else if (i == 0) {
                c19545211Sd.LJIIIIZZ = jSONObject2.optString("from_group_id");
            }
            c19545211Sd.LJJIZ = Integer.valueOf(jSONObject2.optInt("biz_type_int", 0));
            c19545211Sd.LJIILIIL = jSONObject2.optString("enter_from", "");
            c19545211Sd.LJIILJJIL = jSONObject2.optString("enter_from_host", "");
            c19545211Sd.LJJJJJ = jSONObject2.optString("promote_instance_id", "");
            String strOptString4 = jSONObject.optString("gamecp_reserve_id");
            if (strOptString4 == null) {
                strOptString4 = "";
            }
            c19545211Sd.LJJJJIZL = strOptString4;
            if (TextUtils.isEmpty(strOptString4)) {
                String strOptString5 = jSONObject2.optString("gamecp_reserve_id");
                if (strOptString5 == null) {
                    strOptString5 = "";
                }
                c19545211Sd.LJJJJIZL = strOptString5;
            }
            String strOptString6 = jSONObject2.optString("micro_download_url");
            Intrinsics.checkNotNullExpressionValue(strOptString6, "optString(...)");
            c19545211Sd.LJJJZ = strOptString6;
            String strOptString7 = jSONObject2.optString("gamecp_download_url");
            Intrinsics.checkNotNullExpressionValue(strOptString7, "optString(...)");
            c19545211Sd.LJJJLZIJ = strOptString7;
            String strOptString8 = jSONObject2.optString("compressed_download_url");
            Intrinsics.checkNotNullExpressionValue(strOptString8, "optString(...)");
            c19545211Sd.LJJL = strOptString8;
            String strOptString9 = jSONObject2.optString("patch_download_url");
            Intrinsics.checkNotNullExpressionValue(strOptString9, "optString(...)");
            c19545211Sd.LJJLI = strOptString9;
            String strOptString10 = jSONObject2.optString("local_apk_md5");
            Intrinsics.checkNotNullExpressionValue(strOptString10, "optString(...)");
            c19545211Sd.LJJLIIIIJ = strOptString10;
            c19545211Sd.LJIILLIIL = jSONObject2.optInt("from_order", 0);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow2", "padowi", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            GameCPLogger.LIZIZ("DownloadInfoFactory", str);
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game_promote_info");
        if (jSONObjectOptJSONObject != null) {
            c19545211Sd.LJIIJ = jSONObjectOptJSONObject.optString("business_game_id");
            String strOptString11 = jSONObjectOptJSONObject.optString("tags");
            if (strOptString11 != null) {
                c19545211Sd.LJIIJJI = StringsKt__StringsKt.split$default((CharSequence) strOptString11, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            }
        }
        c19545211Sd.LIZJ(jSONObject);
        return c19545211Sd;
    }

    public static JSONObject LIZJ(C19545211Sd c19545211Sd) throws JSONException {
        String str;
        boolean z;
        int i;
        Object objOptString;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        long j;
        JSONObject jSONObject = new JSONObject();
        if (c19545211Sd != null) {
            try {
                HashMap map = new HashMap();
                if (c19545211Sd.LIZJ.isEmpty()) {
                    GamecpTracker gamecpTracker = GamecpTracker.LIZ;
                    GamecpTracker.LIZLLL(map);
                } else {
                    map.putAll(C11TQ.LIZIZ(c19545211Sd.LIZJ));
                }
                GamePromoteTrack.LIZJ(map);
                C11TQ.LIZJ(c19545211Sd);
                map.putAll(c19545211Sd.LIZIZ);
                JSONObject jSONObject2 = new JSONObject();
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str2 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (str2.length() > 0) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        if (z5 && value != null) {
                            jSONObject2.put(str2, value);
                        }
                    }
                }
                Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("enter_from", c19545211Sd.LJIILIIL);
                jSONObject3.put("is_action_manually", c19545211Sd.LJLJJI);
                if (C1278770jGy.LIZJ(appContext, c19545211Sd.LJJLIIIJJIZ)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                jSONObject3.put("is_installed", str);
                jSONObject2.put("fresh_extra", jSONObject3);
                jSONObject2.put("enter_from", c19545211Sd.LJIILIIL);
                String ownerUserId = c19545211Sd.LJII;
                if (ownerUserId != null && ownerUserId.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                String strOptString = null;
                if (z) {
                    Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                    if (roomLIZJ != null) {
                        ownerUserId = roomLIZJ.getOwnerUserId();
                    } else {
                        ownerUserId = null;
                    }
                }
                jSONObject2.put("anchor_open_id", ownerUserId);
                jSONObject2.put("package_size", c19545211Sd.LJJLIIIJ);
                jSONObject2.put("network_type_new", NetworkUtils.LIZ(NetworkUtils.LIZIZ(appContext, LIZJ)));
                jSONObject.put("dygame_info", jSONObject2);
                Object objOptString2 = jSONObject2.optString("biz_type");
                jSONObject.put("biz_type", objOptString2);
                jSONObject.put("gamecp_biz_type", objOptString2);
                jSONObject.put("fresh_extra", jSONObject3);
                jSONObject.put("anchor_open_id", ownerUserId);
                jSONObject.put("game_id", c19545211Sd.LJJJJZ);
                jSONObject.put("unified_game_id", c19545211Sd.LJIIJ);
                jSONObject.put("game_name", c19545211Sd.LJJJJZI);
                jSONObject.put("package_size", c19545211Sd.LJJLIIIJ);
                jSONObject.put("gamecp_package_size", c19545211Sd.LJJLIIIJ);
                jSONObject.put("pkg_name", c19545211Sd.LJJLIIIJJIZ);
                jSONObject.put(Constants.PACKAGE_NAME, c19545211Sd.LJJLIIIJJIZ);
                if (c19545211Sd.LJIIIZ) {
                    i = 1;
                } else {
                    i = 0;
                }
                jSONObject.put("is_anchor", i);
                jSONObject.put("from_author_id", c19545211Sd.LJII);
                jSONObject.put("enter_from", c19545211Sd.LJIILIIL);
                jSONObject.put("enter_from_host", c19545211Sd.LJIILJJIL);
                jSONObject.put("request_log_id", c19545211Sd.LJJJJJL);
                jSONObject.put("is_auto_download", c19545211Sd.LJIILL);
                jSONObject.put("page", c19545211Sd.LJFF);
                jSONObject.put("download_start_from", c19545211Sd.LJI);
                jSONObject.put("show_type", c19545211Sd.LJJIJLIJ);
                jSONObject.put("promote_scene", c19545211Sd.LJIIL);
                if (c19545211Sd.LJIIL == 1) {
                    jSONObject.put("from_group_id", c19545211Sd.LJIIZILJ);
                } else {
                    jSONObject.put("from_group_id", c19545211Sd.LJIIIIZZ);
                }
                jSONObject.put("biz_type_int", c19545211Sd.LJJIZ);
                jSONObject.put("promote_instance_id", c19545211Sd.LJJJJJ);
                if (C19548811Tn.LIZJ()) {
                    jSONObject.put("sdktype", "gpsdk");
                    HostProxy.getHostService().getLogService().LJJL();
                }
                Map<String, String> map2 = c19545211Sd.LJJJI;
                if (map2 != null) {
                    Intrinsics.checkNotNull(map2);
                    if (!map2.isEmpty()) {
                        Map<String, String> map3 = c19545211Sd.LJJJI;
                        Intrinsics.checkNotNull(map3);
                        for (Map.Entry<String, String> entry2 : map3.entrySet()) {
                            String key = entry2.getKey();
                            Object value2 = entry2.getValue();
                            if (key.length() > 0) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                            if (z4 && value2 != null) {
                                jSONObject.put(key, value2);
                            }
                        }
                    }
                }
                jSONObject.put("anchor_id", c19545211Sd.LJII);
                jSONObject.put("room_id", c19545211Sd.LJIIIIZZ);
                jSONObject.put("enter_from_merge", c19545211Sd.LJIJJ);
                jSONObject.put("enter_method", c19545211Sd.LJIJJLI);
                jSONObject.put("request_id", c19545211Sd.LJIL);
                jSONObject.put("action_type", c19545211Sd.LJJ);
                jSONObject.put("trace_id", c19545211Sd.LJJIII);
                int i2 = c19545211Sd.LJIIL;
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            jSONObject.put("ad_plan_id", c19545211Sd.LJJIFFI);
                            jSONObject.put("launch_from", c19545211Sd.LJJIIJ);
                            jSONObject.put("location", c19545211Sd.LJJIIJZLJL);
                            jSONObject.put(Scene.SCENE_SERVICE, c19545211Sd.LJJIIZ);
                            jSONObject.put("official_enter_from", c19545211Sd.LJJIIZI);
                        }
                    } else {
                        jSONObject.put("is_from_ad", c19545211Sd.LJJII);
                        jSONObject.put("ad_plan_id", c19545211Sd.LJJIFFI);
                        if (!c19545211Sd.LJJLJ) {
                            jSONObject.put("enter_from", c19545211Sd.LJIJJ);
                        }
                    }
                } else {
                    jSONObject.put("is_other_channel", c19545211Sd.LJJI);
                    jSONObject.put("ad_plan_id", c19545211Sd.LJJIFFI);
                }
                jSONObject.put("from_order", c19545211Sd.LJIILLIIL);
                jSONObject.put("gamecp_version_name", c19545211Sd.LJJLIIIJJI);
                jSONObject.put("gamecp_version_code", c19545211Sd.LJJLIIIJILLIZJL);
                jSONObject.put("gamecp_icon_url", c19545211Sd.LJJJLIIL);
                jSONObject.put("micro_download_url", c19545211Sd.LJJJZ);
                jSONObject.put("compressed_download_url", c19545211Sd.LJJL);
                jSONObject.put("air_uncompress_auto_test", 0);
                if (UtilsKt.LIZIZ(c19545211Sd.LJJJLZIJ)) {
                    jSONObject.put("gamecp_download_url", c19545211Sd.LJJJLZIJ);
                } else {
                    String str3 = c19545211Sd.LJIJ;
                    if (str3 != null) {
                        objOptString = new JSONObject(str3).optString("origin_download_url");
                    } else {
                        objOptString = null;
                    }
                    jSONObject.put("gamecp_download_url", objOptString);
                }
                String str4 = c19545211Sd.LJJLI;
                if (str4.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    String str5 = c19545211Sd.LJIJ;
                    if (str5 != null) {
                        strOptString = new JSONObject(str5).optString("patch_download_url");
                    }
                    str4 = strOptString;
                }
                jSONObject.put("patch_download_url", str4);
                if (UtilsKt.LIZIZ(str4) && Intrinsics.areEqual(str4, c19545211Sd.LJJJLL)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("设置增量更新参数：is_patch_update ");
                sb.append(z3);
                GameCPLogger.LIZ("game-promote", StringBuilderCache.release(sb));
                jSONObject.put("is_patch_update", z3);
                AirCompressManager airCompressManager = AirCompressManager.LIZ;
                jSONObject.put("local_apk_md5", AirCompressManager.LJIILIIL(c19545211Sd.LJIIJ));
                jSONObject.put("local_version_code", AirCompressManager.LJIILJJIL(c19545211Sd.LJIIJ));
                jSONObject.put("gamecp_task_group", c19545211Sd.LJJLIIIJLLLLLLLZ);
                jSONObject.put("gamecp_reserve_id", c19545211Sd.LJJJJIZL);
                jSONObject.put("game_only_wifi", c19545211Sd.LJJZZI);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow2", "buex", "org/json/JSONException", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
                return jSONObject;
            }
        }
        jSONObject.put("product_type", "live_union");
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            j = iGameCPService.j();
        } else {
            j = 0;
        }
        jSONObject.put("live_time", j * 1000);
        jSONObject.put("params_for_special", "game_platform");
        jSONObject.put("target_app_id", "2210");
        jSONObject.put("app_type", "2");
        jSONObject.put("from_source", "game_union_promotion");
        return jSONObject;
    }

    public static JSONObject LIZLLL(C19545211Sd c19545211Sd) throws JSONException {
        String str;
        boolean z;
        JSONObject jSONObject;
        String str2;
        JSONObject jSONObject2;
        long j;
        String str3;
        String strJoinToString$default;
        String str4;
        boolean z2;
        String str5;
        String str6;
        String str7;
        boolean z3;
        boolean z4;
        String str8;
        List<String> list;
        String str9;
        int i;
        String str10;
        JSONObject jSONObject3 = new JSONObject();
        String str11 = null;
        if (c19545211Sd != null) {
            try {
                str = c19545211Sd.LJIJ;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow2", "bup", "org/json/JSONException", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
                return jSONObject3;
            }
        } else {
            str = null;
        }
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (c19545211Sd != null) {
                str10 = c19545211Sd.LJIJ;
            } else {
                str10 = null;
            }
            jSONObject = new JSONObject(str10);
        } else {
            jSONObject = new JSONObject();
        }
        if (c19545211Sd != null) {
            jSONObject.put("token", c19545211Sd.LJIJI);
            if (c19545211Sd.LJJZZI) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("need_wifi", i);
            jSONObject.put("enter_from", c19545211Sd.LJIILIIL);
            jSONObject.put("show_type", ProfileManager.VERSION);
            jSONObject.put("developer_name", c19545211Sd.LJJJJL);
            jSONObject.put("permission_url", c19545211Sd.LJJJJLI);
            jSONObject.put("policy_url", c19545211Sd.LJJJJLL);
            jSONObject.put("version_name", c19545211Sd.LJJLIIIJJI);
        }
        Integer value = C11R6.LIZ.getValue();
        if (value != null && value.intValue() == 1) {
            jSONObject.put("enable_click_start_opt", true);
        }
        jSONObject.put("sup_multi_cdn_abtest", C406330Fpk.LIZ.getValue().getStrategy());
        jSONObject.put("biz_type", "live_union");
        jSONObject.put("force", ProfileManager.VERSION);
        if (c19545211Sd == null || (str2 = c19545211Sd.LJJIJ) == null) {
            str2 = "";
        }
        jSONObject.put("open_url", str2);
        if (!TextUtils.isEmpty(jSONObject.optString(MiPushMessage.KEY_EXTRA))) {
            jSONObject2 = new JSONObject(jSONObject.optString(MiPushMessage.KEY_EXTRA));
        } else {
            jSONObject2 = new JSONObject();
        }
        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
        if (iGameCPService != null) {
            j = iGameCPService.j();
        } else {
            j = 0;
        }
        jSONObject2.put("live_time", 1000 * j);
        jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
        if (c19545211Sd != null && (str9 = c19545211Sd.LJJLIIJ) != null) {
            if (!(!StringsKt__StringsKt.isBlank(str9))) {
                str9 = null;
            }
            if (str9 != null) {
                jSONObject.put("event_tag", str9);
            }
        }
        jSONObject.put("throttle_net_speed", C19545711Si.LIZ.getValue().LIZIZ());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("game_promote_info");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        if (c19545211Sd != null) {
            str3 = c19545211Sd.LJIIJ;
        } else {
            str3 = null;
        }
        jSONObjectOptJSONObject.put("business_game_id", str3);
        if (c19545211Sd != null && (list = c19545211Sd.LJIIJJI) != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        jSONObjectOptJSONObject.put("tags", strJoinToString$default);
        jSONObject.put("game_promote_info", jSONObjectOptJSONObject);
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_settings");
        if (jSONObjectOptJSONObject2 == null) {
            jSONObjectOptJSONObject2 = new JSONObject();
        }
        String value2 = C19541211Qp.LIZ.getValue();
        if (!TextUtils.isEmpty(value2)) {
            JSONObject jSONObject4 = new JSONObject(value2);
            if (jSONObject4.optInt("check_task_group_expire", -1) == -1) {
                jSONObject4.put("check_task_group_expire", 0);
            }
            LJII(jSONObject4, jSONObjectOptJSONObject2);
        }
        if (c19545211Sd == null) {
            str4 = null;
        } else {
            str4 = c19545211Sd.LJIILIIL;
        }
        if (Intrinsics.areEqual(str4, "cloud_game") && jSONObjectOptJSONObject2.optBoolean("cloud_game_use_ttnet", true)) {
            jSONObjectOptJSONObject2.put("net_lib_strategy", 5);
        }
        C19545511Sg value3 = new SettingKey<C19545511Sg>() { // from class: X.11Sh
            {
                new C19545511Sg(false, 0, "lf3-apk-channel.bytesmanager.com");
                new C19545511Sg(false, 0, "lf3-apk-channel.bytesmanager.com");
            }
        }.getValue();
        if (value3 != null && value3.LIZIZ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (value3.LIZ().length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                if (c19545211Sd != null && (str8 = c19545211Sd.LJJJLL) != null && StringsKt__StringsKt.contains$default((CharSequence) str8, (CharSequence) value3.LIZ(), false, 2, (Object) null)) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                if (z4) {
                    int iLIZLLL = value3.LIZLLL();
                    if (iLIZLLL != 1) {
                        if (iLIZLLL != 2) {
                            if (iLIZLLL == 3) {
                                jSONObjectOptJSONObject2.put("ttnet_proto_type", 3);
                            }
                        } else {
                            jSONObjectOptJSONObject2.put("ttnet_proto_type", 1);
                        }
                    } else {
                        jSONObjectOptJSONObject2.put("ttnet_proto_type", 2);
                    }
                }
            }
        }
        Boolean value4 = C19541311Qq.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        jSONObjectOptJSONObject2.put("live_download_get_install_status_parse_package_info", value4.booleanValue());
        Integer num = (Integer) LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(num, "<get-liveDownloadAdFixLocalInfo>(...)");
        jSONObjectOptJSONObject2.put("live_download_ad_fix_local_info", num.intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadInfoFactory.buildParams() GAMECP_DOWNLOAD_PAUSE_ABTEST.value=");
        C1921320zzL c1921320zzL = C1921320zzL.LIZ;
        sb.append(c1921320zzL.getValue());
        GameCPLogger.LIZJ("download_pause_dialog", StringBuilderCache.release(sb));
        Integer value5 = c1921320zzL.getValue();
        if (value5 != null && value5.intValue() == 1) {
            jSONObjectOptJSONObject2.put("cancel_pause_optimise_disable_game_live", 1);
            jSONObjectOptJSONObject2.put("pause_optimise_switch", 0);
        }
        jSONObject.put("download_settings", jSONObjectOptJSONObject2);
        jSONObject.put("auto_install", 1);
        if (c19545211Sd != null && c19545211Sd.LIZIZ() && c19545211Sd.LJLIIIL != 0) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("creative_id", c19545211Sd.LJLIIIL);
            jSONObject5.put("log_extra", c19545211Sd.LJLIIL);
            JSONArray jSONArray = c19545211Sd.LJLJI;
            if (jSONArray != null) {
                jSONObject5.put("click_track_url_list", jSONArray);
            }
            jSONObject5.put("ad_tag", c19545211Sd.LJLIL);
            jSONObject5.put("ad_refer", c19545211Sd.LJLILLLLZI);
            jSONObject.put("ad_info", jSONObject5);
            jSONObject.put("is_ad", 1);
            if (GameCpTargetUtils.isXg()) {
                jSONObject.put("log_extra", c19545211Sd.LJLIIL);
            }
        }
        if (c19545211Sd != null) {
            str5 = c19545211Sd.LJJLIIIJLLLLLLLZ;
        } else {
            str5 = null;
        }
        jSONObject.put("task_group", str5);
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        if (c19545211Sd != null) {
            str6 = c19545211Sd.LJIIJ;
        } else {
            str6 = null;
        }
        if (AirCompressManager.LJJIIZ(str6)) {
            if (c19545211Sd == null) {
                str7 = null;
            } else {
                str7 = c19545211Sd.LJJJLZIJ;
            }
            if (UtilsKt.LIZIZ(str7)) {
                if (c19545211Sd != null) {
                    str11 = c19545211Sd.LJJJLZIJ;
                }
                jSONObject.put("download_url", str11);
            }
        }
        jSONObject3.put("action_type", "0");
        jSONObject3.put("download_info", jSONObject);
        return jSONObject3;
    }

    public static void LJII(JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys != null) {
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!jSONObject2.has(next)) {
                        jSONObject2.put(next, jSONObject.opt(next));
                    }
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.dow2", "merjsonob", "org/json/JSONException", ProfileManager.VERSION);
                    GameCPLogger.LIZIZ("", String.valueOf(e.getMessage()));
                    return;
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:5:0x0009  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(X.C19545211Sd r1, java.lang.String r2) {
        /*
            if (r2 == 0) goto L9
            int r0 = r2.hashCode()
            switch(r0) {
                case -1810363835: goto Le;
                case -1037813091: goto L17;
                case -371454415: goto L20;
                case -323668849: goto L2c;
                case -195606640: goto L37;
                case 276814054: goto L42;
                case 726863280: goto L4e;
                default: goto L9;
            }
        L9:
            java.lang.String r0 = "recommend_page_game"
        Lb:
            r1.LJLILLLLZI = r0
            return
        Le:
            java.lang.String r0 = "platform_benefit_detail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4b
            goto L9
        L17:
            java.lang.String r0 = "strategy_detail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L29
            goto L9
        L20:
            java.lang.String r0 = "comment_detail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L29
            goto L9
        L29:
            java.lang.String r0 = "landing_page_detail"
            goto Lb
        L2c:
            java.lang.String r0 = "comp_activity_page"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r0 = "landing_page_banner"
            goto Lb
        L37:
            java.lang.String r0 = "game_ad"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r0 = "card_download_button"
            goto Lb
        L42:
            java.lang.String r0 = "game_benefit_detail"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4b
            goto L9
        L4b:
            java.lang.String r0 = "landing_page_welfare"
            goto Lb
        L4e:
            java.lang.String r0 = "promote_detail"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L9
            java.lang.String r0 = "landing_page"
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadInfoFactory.LJ(X.11Sd, java.lang.String):void");
    }

    public final C19545211Sd LIZ(JsonObject params, JsonObject jsonObject) {
        Object objCreateFailure;
        int iLJFF;
        int iIntValue;
        JsonElement jsonElement;
        long jLongValue;
        int iIntValue2;
        String asString;
        Unit unit;
        JsonElement jsonElement2;
        JsonObject asJsonObject;
        String string;
        JsonElement jsonElement3;
        JsonObject asJsonObject2;
        String string2;
        JsonElement jsonElement4;
        JsonObject asJsonObject3;
        String string3;
        RoomGameData roomGameData;
        RoomGameDataChannelConfig roomGameDataChannelConfig;
        String gameId;
        String str;
        String strLJIIIIZZ;
        Intrinsics.checkNotNullParameter(params, "params");
        String strLJIIIIZZ2 = LJIIIIZZ(params.get("gameId"));
        try {
            objCreateFailure = (List) C19776212Iz.LIZJ.fromJson(LJIIIIZZ(params.get("tags")), new TypeToken<List<? extends String>>() { // from class: X.01ij
            }.getType());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.do.dow2", "budowi", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        List arrayList = (List) objCreateFailure;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        boolean zAreEqual = Intrinsics.areEqual(LJIIIIZZ(params.get("isAnchor")), ProfileManager.VERSION);
        String strLJIIIIZZ3 = LJIIIIZZ(params.get("packageAnchorId"));
        String strLJIIIIZZ4 = LJIIIIZZ(params.get("roomId"));
        String strLJIIIIZZ5 = LJIIIIZZ(params.get("page"));
        String strLJIIIIZZ6 = LJIIIIZZ(params.get("startPage"));
        String strLJIIIIZZ7 = LJIIIIZZ(params.get("downloadExtra"));
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(LJIIIIZZ(params.get("token")));
        if (intOrNull != null) {
            iLJFF = intOrNull.intValue();
        } else {
            iLJFF = LJFF();
        }
        String strLJIIIIZZ8 = LJIIIIZZ(params.get("eventTag"));
        Integer intOrNull2 = StringsKt__StringNumberConversionsKt.toIntOrNull(LJIIIIZZ(params.get(Scene.SCENE_SERVICE)));
        if (intOrNull2 != null) {
            iIntValue = intOrNull2.intValue();
        } else {
            iIntValue = 0;
        }
        String strLJIIIIZZ9 = LJIIIIZZ(params.get("videoId"));
        String strLJIIIIZZ10 = LJIIIIZZ(params.get("giftPackExtra"));
        String strLJIIIIZZ11 = LJIIIIZZ(params.get("attributionId"));
        Map mapLJIIJ = LJIIJ(LJIIIIZZ(params.get("logExtra")));
        String strLJIIIIZZ12 = LJIIIIZZ(params.get("gameAdShowType"));
        String strLJIIIIZZ13 = LJIIIIZZ(params.get("ifPromoteIcon"));
        if (jsonObject != null) {
            jsonElement = jsonObject.get("gamecp_from_host_app");
        } else {
            jsonElement = null;
        }
        String strLJIIIIZZ14 = LJIIIIZZ(jsonElement);
        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(LJIIIIZZ(params.get("support_platforms")));
        if (longOrNull != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 2;
        }
        C19545211Sd c19545211SdLIZIZ = LIZIZ(this, strLJIIIIZZ2, arrayList, zAreEqual, strLJIIIIZZ3, strLJIIIIZZ4, strLJIIIIZZ5, strLJIIIIZZ6, strLJIIIIZZ7, Integer.valueOf(iLJFF), strLJIIIIZZ8, iIntValue, strLJIIIIZZ9, strLJIIIIZZ12, strLJIIIIZZ10, mapLJIIJ, strLJIIIIZZ11, null, null, strLJIIIIZZ14, Long.valueOf(jLongValue), strLJIIIIZZ13, null, null, null, null, null, null, LJIIIIZZ(params.get("promoteInstanceId")), StringsKt__StringNumberConversionsKt.toIntOrNull(LJIIIIZZ(params.get("dataConnectionEnable"))), LJIIIIZZ(params.get("reportParams")), LJIIIIZZ(params.get("cloudGameId")), null, -672989184, 19);
        String str2 = c19545211SdLIZIZ.LJFF;
        if (str2 != null && StringsKt__StringsKt.isBlank(str2)) {
            c19545211SdLIZIZ.LJFF = "h5_detail";
        }
        Integer intOrNull3 = StringsKt__StringNumberConversionsKt.toIntOrNull(LJIIIIZZ(params.get("downloadStatus")));
        if (intOrNull3 != null) {
            iIntValue2 = intOrNull3.intValue();
        } else {
            iIntValue2 = 0;
        }
        c19545211SdLIZIZ.LJJZZIII = iIntValue2;
        c19545211SdLIZIZ.LJ = Intrinsics.areEqual(LJIIIIZZ(params.get("monitorLinkUseParamsPassing")), "true");
        JsonElement jsonElement5 = params.get("enterFrom");
        if (jsonElement5 != null && (strLJIIIIZZ = LJIIIIZZ(jsonElement5)) != null && strLJIIIIZZ.length() > 0) {
            c19545211SdLIZIZ.LJIILIIL = strLJIIIIZZ;
            c19545211SdLIZIZ.LJJLJ = true;
        }
        String strLJIIIIZZ15 = LJIIIIZZ(params.get("forbidRequestDownloadInfo"));
        if (UtilsKt.LIZIZ(strLJIIIIZZ15) && strLJIIIIZZ15 != null) {
            c19545211SdLIZIZ.LJJLIL = Intrinsics.areEqual(strLJIIIIZZ15, ProfileManager.VERSION);
        }
        String strLJIIIIZZ16 = LJIIIIZZ(params.get("enterFromMerge"));
        if (UtilsKt.LIZIZ(strLJIIIIZZ16) && strLJIIIIZZ16 != null) {
            c19545211SdLIZIZ.LJIJJ = strLJIIIIZZ16;
        }
        String strLJIIIIZZ17 = LJIIIIZZ(params.get("enterFromHost"));
        if (UtilsKt.LIZIZ(strLJIIIIZZ17) && strLJIIIIZZ17 != null && ((str = c19545211SdLIZIZ.LJIILJJIL) == null || str.length() == 0)) {
            c19545211SdLIZIZ.LJIILJJIL = strLJIIIIZZ17;
        }
        String str3 = c19545211SdLIZIZ.LJIILJJIL;
        if (str3 == null || str3.length() == 0) {
            c19545211SdLIZIZ.LJIILJJIL = c19545211SdLIZIZ.LJIILIIL;
        }
        String strLJIIIIZZ18 = LJIIIIZZ(params.get("adRefer"));
        if (UtilsKt.LIZIZ(strLJIIIIZZ18) && strLJIIIIZZ18 != null) {
            c19545211SdLIZIZ.LJLILLLLZI = strLJIIIIZZ18;
        }
        if (c19545211SdLIZIZ.LJJIJIIJIL == null) {
            if (!TextUtils.isEmpty(LJIIIIZZ(params.get("dataChannelGameId")))) {
                c19545211SdLIZIZ.LJJIJL = 1;
                C19546011Sl c19546011Sl = new C19546011Sl(null);
                c19546011Sl.LIZIZ(LJIIIIZZ(params.get("dataChannelGameId")));
                c19545211SdLIZIZ.LJJIJIIJIL = c19546011Sl;
            } else {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ != null && (roomGameData = roomLIZJ.getRoomGameData()) != null && (roomGameDataChannelConfig = roomGameData.getRoomGameDataChannelConfig()) != null && (gameId = roomGameDataChannelConfig.getGameId()) != null && gameId.length() > 0) {
                    c19545211SdLIZIZ.LJJIJL = 1;
                    C19546011Sl c19546011Sl2 = new C19546011Sl(null);
                    c19546011Sl2.LIZIZ(gameId);
                    c19545211SdLIZIZ.LJJIJIIJIL = c19546011Sl2;
                }
            }
        }
        try {
            String strLJIIIIZZ19 = LJIIIIZZ(params.get("monitorLinkInfo"));
            if (strLJIIIIZZ19.length() > 0 && (jsonElement4 = C19776212Iz.LIZLLL.parse(strLJIIIIZZ19)) != null && (asJsonObject3 = jsonElement4.getAsJsonObject()) != null && (!asJsonObject3.isJsonNull())) {
                for (String str4 : asJsonObject3.keySet()) {
                    JsonElement jsonElement6 = asJsonObject3.get(str4);
                    if (jsonElement6 != null) {
                        HashMap<String, String> map = c19545211SdLIZIZ.LIZLLL;
                        if (jsonElement6.isJsonPrimitive()) {
                            string3 = jsonElement6.getAsString();
                        } else {
                            string3 = jsonElement6.toString();
                        }
                        map.put(str4, string3);
                    }
                }
            }
            if (params.has("reportParams")) {
                String strLJIIIIZZ20 = LJIIIIZZ(params.get("reportParams"));
                if (TextUtils.isEmpty(strLJIIIIZZ20)) {
                    strLJIIIIZZ20 = params.get("reportParams").toString();
                    Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ20, "toString(...)");
                }
                if (strLJIIIIZZ20.length() > 0 && (jsonElement3 = C19776212Iz.LIZLLL.parse(strLJIIIIZZ20)) != null && (asJsonObject2 = jsonElement3.getAsJsonObject()) != null && (!asJsonObject2.isJsonNull())) {
                    for (String str5 : asJsonObject2.keySet()) {
                        JsonElement jsonElement7 = asJsonObject2.get(str5);
                        if (jsonElement7 != null) {
                            HashMap<String, String> map2 = c19545211SdLIZIZ.LIZJ;
                            if (jsonElement7.isJsonPrimitive()) {
                                string2 = jsonElement7.getAsString();
                            } else {
                                string2 = jsonElement7.toString();
                            }
                            map2.put(str5, string2);
                        }
                    }
                }
            }
            String strLJIIIIZZ21 = LJIIIIZZ(params.get("viewTrackInfo"));
            if (strLJIIIIZZ21.length() > 0 && (jsonElement2 = C19776212Iz.LIZLLL.parse(strLJIIIIZZ21)) != null && (asJsonObject = jsonElement2.getAsJsonObject()) != null && (!asJsonObject.isJsonNull())) {
                for (String str6 : asJsonObject.keySet()) {
                    JsonElement jsonElement8 = asJsonObject.get(str6);
                    if (jsonElement8 != null) {
                        HashMap<String, String> map3 = c19545211SdLIZIZ.LIZIZ;
                        if (jsonElement8.isJsonPrimitive()) {
                            string = jsonElement8.getAsString();
                        } else {
                            string = jsonElement8.toString();
                        }
                        map3.put(str6, string);
                    }
                }
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.g.bu.do.dow2", "budowi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        if (jsonObject != null) {
            if (c19545211SdLIZIZ.LJJJI == null) {
                c19545211SdLIZIZ.LJJJI = new LinkedHashMap();
            }
            Map<String, String> map4 = c19545211SdLIZIZ.LJJJI;
            if (map4 != null) {
                for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                    String key = entry.getKey();
                    JsonElement value = entry.getValue();
                    if (value != null) {
                        asString = value.getAsString();
                    } else {
                        asString = null;
                    }
                    map4.put(key, asString);
                }
            }
        }
        C1EWE.LIZIZ(4, "GamePromoteDownload", "buildDownloadInfo " + c19545211SdLIZIZ);
        return c19545211SdLIZIZ;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x03ef A[Catch: Exception -> 0x0400, TryCatch #0 {Exception -> 0x0400, blocks: (B:207:0x035d, B:209:0x03ef, B:210:0x03f5), top: B:264:0x035d }] */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0456  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0493  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x04a1  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x04f5  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x04a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C19545211Sd LIZIZ(com.bytedance.android.gamecp.business.download.DownloadInfoFactory r36, java.lang.String r37, java.util.List r38, boolean r39, java.lang.String r40, java.lang.String r41, java.lang.String r42, java.lang.String r43, java.lang.String r44, java.lang.Integer r45, java.lang.String r46, int r47, java.lang.String r48, java.lang.String r49, java.lang.String r50, java.util.Map r51, java.lang.String r52, java.lang.String r53, java.lang.String r54, java.lang.String r55, java.lang.Long r56, java.lang.String r57, X.C19546011Sl r58, java.lang.String r59, java.lang.String r60, java.lang.String r61, java.lang.String r62, java.lang.String r63, java.lang.String r64, java.lang.Integer r65, java.lang.String r66, java.lang.String r67, java.lang.String r68, int r69, int r70) {
        /*
            Method dump skipped, instructions count: 1275
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadInfoFactory.LIZIZ(com.bytedance.android.gamecp.business.download.DownloadInfoFactory, java.lang.String, java.util.List, boolean, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, int, java.lang.String, java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Long, java.lang.String, X.11Sl, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.Integer, java.lang.String, java.lang.String, java.lang.String, int, int):X.11Sd");
    }
}
