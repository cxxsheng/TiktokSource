package com.bytedance.android.gamecp.common.download;

import X.C11NN;
import X.C11NO;
import X.C11NP;
import X.C11NQ;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCenterDownloader {
    public static final Function1<String, String> LIZ = AFLambdaS397S0000000_39.get$arr$(142);
    public static final Function2<String, String, Map<String, Object>> LIZIZ = AFLambdaS453S0000000_39.get$arr$(41);
    public static final Function1<Object, Unit> LIZJ = AFLambdaS397S0000000_39.get$arr$(141);
    public static final Function2<Object, String, Unit> LIZLLL = AFLambdaS453S0000000_39.get$arr$(40);
    public static volatile boolean LJ;

    public static void LIZ(Context context, JSONObject params, JSONObject extra) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C11NQ.LIZJ(context);
        LIZIZ(context, params, extra);
        if (C11NN.LIZ(params)) {
            C11NQ.LIZIZ(params);
            C11NQ.LIZ(context, params);
            C11NP c11npLJIIIIZZ = HostProxy.getHostService().getLiveService().LJIIIIZZ();
            if (c11npLJIIIIZZ != null) {
                c11npLJIIIIZZ.action(context, params, extra);
                return;
            }
            return;
        }
        GameCenterBase.LJIIIIZZ().LIZ(context, params, extra);
    }

    public static void LIZJ(int i, DownloadShortInfo downloadShortInfo, C11NO c11no) {
        long j;
        long j2;
        int i2;
        long j3;
        long j4;
        int i3;
        String str;
        boolean z;
        String str2;
        int i4;
        JSONObject jSONObject;
        if (c11no != null) {
            long j5 = -1;
            if (downloadShortInfo != null) {
                j = downloadShortInfo.currentBytes;
                j2 = downloadShortInfo.realCurrentBytes;
                i2 = downloadShortInfo.realPercent;
                j3 = downloadShortInfo.realDownloadTime;
                j4 = downloadShortInfo.totalBytes;
                i3 = downloadShortInfo.failStatus;
            } else {
                j = -1;
                j2 = -1;
                i2 = 0;
                j3 = -1;
                j4 = -1;
                i3 = 0;
            }
            if (downloadShortInfo != null) {
                str = downloadShortInfo.fileName;
                z = downloadShortInfo.onlyWifi;
                j5 = downloadShortInfo.id;
            } else {
                str = null;
                z = false;
            }
            if (downloadShortInfo == null || (str2 = downloadShortInfo.downloadUrl) == null) {
                str2 = "";
            }
            if (downloadShortInfo != null) {
                i4 = downloadShortInfo.callScene;
                jSONObject = downloadShortInfo.extra;
            } else {
                i4 = 0;
                jSONObject = null;
            }
            String str3 = str;
            long j6 = j4;
            c11no.LIZ(new GameDownloadInfo(i, j6, j, j2, j3, str3, i3, z, null, null, j5, str2, i4, i2, jSONObject));
        }
    }

    public static void LIZIZ(Context context, JSONObject jSONObject, JSONObject jSONObject2) {
        boolean z;
        String strOptString;
        Map<String, ?> all;
        Object value;
        boolean z2;
        JSONObject jSONObjectOptJSONObject;
        if (context != null && jSONObject != null) {
            try {
                JSONObject jSONObjectLJI = GameCenterBase.LJIIIIZZ().LJI();
                Intrinsics.checkNotNullExpressionValue(jSONObjectLJI, "getGameCenterSettings(...)");
                if (jSONObjectLJI.optInt("enable_task_group", 1) == 0) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("download_info");
                if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("download_settings")) == null || jSONObjectOptJSONObject.optInt("live_download_ad_fix_local_info") != 1) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    strOptString = jSONObject.optString("task_group");
                } else {
                    JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("download_info");
                    if (jSONObjectOptJSONObject3 != null) {
                        strOptString = jSONObjectOptJSONObject3.optString("task_group");
                    } else {
                        strOptString = null;
                    }
                }
                if (TextUtils.isEmpty(strOptString) || (all = KevaSpAopHook.getSharedPreferences(context, "sp_download_task_info", 0).getAll()) == null) {
                    return;
                }
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "sp_task_info_key_url", 0);
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(context, "sp_task_group_info", 0);
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String string = sharedPreferences.getString(key, "");
                        if (!TextUtils.isEmpty(string)) {
                            key = string;
                        }
                        String string2 = sharedPreferences2.getString(key, "");
                        if (!TextUtils.isEmpty(string2) && TextUtils.equals(string2, strOptString) && (value = entry.getValue()) != null) {
                            try {
                                JSONObject jSONObjectOptJSONObject4 = new JSONObject(value.toString()).optJSONObject("raw_data");
                                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("download_info");
                                boolean zLIZ = C11NN.LIZ(jSONObject);
                                if (jSONObjectOptJSONObject4 == null || jSONObjectOptJSONObject4.optJSONObject("ad_info") == null) {
                                    z2 = false;
                                } else {
                                    z2 = true;
                                }
                                if (zLIZ == z2) {
                                    if (z2) {
                                        jSONObjectOptJSONObject5.put("ad_info", jSONObjectOptJSONObject4.optJSONObject("ad_info"));
                                        return;
                                    }
                                    return;
                                } else {
                                    if (z2) {
                                        jSONObjectOptJSONObject5.put("ad_info", jSONObjectOptJSONObject4.optJSONObject("ad_info"));
                                        if (jSONObject2 != null) {
                                            jSONObject2.put("gamecp_is_ad", 1);
                                            return;
                                        }
                                        return;
                                    }
                                    jSONObjectOptJSONObject5.put("ad_info", (Object) null);
                                    if (jSONObject2 != null) {
                                        jSONObject2.put("gamecp_is_ad", 0);
                                        return;
                                    }
                                    return;
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.com.do.gam40", "htagr", "org/json/JSONException", ProfileManager.VERSION);
                                GameCPLogger.LIZIZ("GameCenterServiceImpl", String.valueOf(e));
                                return;
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.do.gam40", "htagr", "java/lang/Throwable", ProfileManager.VERSION);
                GameCPLogger.LIZIZ("GameCenterServiceImpl", String.valueOf(th));
            }
        }
    }
}
