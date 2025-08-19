package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02jH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C710802jH {
    public static final String[] LIZ = {"/files/awcn_strategy/pushservice/", "/files/live_kv/", "/files/effect/", "/files/music/", "/files/logs/", "/files/ALOG/", "/cache/runnableCache/", "/files/robust/", "/files/tt_file_st/", "/cache/feedCache/", "/files/leakcanary/", "/cache/ttnet_storage/", "/files/MiPushLog/", "/cache/ttnet_storage/", "/cache/cjpayWebData/", "/cache/webviewbytedance_com.ss.android.ugc.aweme:miniapp0/", "/cache/awemeCache/", "/files/font/", "/files/npth/", "/files/.msdata/", "/files/.dynamic/", "/files/a/", "/cache/WebView/", "/files/webview_bytedance/", "/cache/webviewbytedance_com.ss.android.ugc.aweme/", "/files/.patchs/", "/files/.envelope/", "/files/.emitter/", "/files/.umeng/", "/files/.bak/", "/files/.pre_download/", "/files/.imprint/", "/app_webviewbytedance_com.ss.android.ugc.aweme:miniapp0/", "/app_webview_com.ss.android.ugc.aweme:miniapp0/", "/cache/webview_com.ss.android.ugc.aweme:miniapp0/", "/app_webviewbytedance_com.ss.android.ugc.aweme/", "/app_sslcache/", "/lib-main/", "/splashCache/", "/awemeSplashCache/", "/app_SGLib/", "/app_assets/", "/small_emoji_res/", "/system_emoji_res/", "/files/draft/", "/files/rhea/", "/files/speed_ml/", "/files/filters/", "/files/extract_shot/", "/files/effectmodel/", "/files/extract_custom_sticker/", "/covode/", "/app_webviewbytedance_ttwebview_bytedance_com.ss.android.ugc.aweme/", "/app_hws_webview_com.ss.android.ugc.aweme:miniapp0/", "/app_hws_webview/", "/files/Pictures/CJPayImageLoader/", "/cache/Universal_activity/", "/files/audio-effect/", "/files/mvtheme/", "/files/origin_sound/", "/files/ve_frame_cache2/", "/files/hdr_filter/", "/files/hianalytics/", "/files/cprf/", "/cache/g-house/", "/cache/luna_cache/", "/cache/feed-cold-cache/", "/files/offline-active-mode/"};
    public static final String[] LIZIZ = {"/files/plugins/", "/cache/Universal_activity/", "/cache/picture/", "/files/appbrand/", "/files/apm6/", "/files/apm6_sdk/", "/app_webview/", "/cache/cachev2/"};
    public static final String[] LIZJ = {"/files/offlineX/", "/files/offline/", "/files/live_sdk_gecko/"};

    public static HashMap<String, Integer> LIZ(HashMap<String, Integer> map) {
        int i;
        if (map == null) {
            return null;
        }
        HashMap<String, Integer> map2 = new HashMap<>();
        HashSet hashSet = new HashSet(Arrays.asList("loaderFactory", "mdlDownload", "mdlManual", "mdlUpload", "netCache"));
        int iIntValue = 0;
        int iIntValue2 = 0;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            String key = entry.getKey();
            Integer value = entry.getValue();
            if (value == null || !key.startsWith("/files/keva/repo/") || value.intValue() >= 100) {
                String[] strArrSplit = key.split("/");
                int length = strArrSplit.length;
                if (key.startsWith("/cache/cachev2")) {
                    if (key.equals("/cache/cachev2")) {
                        iIntValue = value.intValue();
                        map2.put(key, value);
                    } else if (length == 4 && hashSet.contains(strArrSplit[3])) {
                        iIntValue2 += value.intValue();
                        map2.put(key, value);
                    }
                } else {
                    for (String str : LIZJ) {
                        if (key.startsWith(str) && (length == 4 || length == 5)) {
                            map2.put(key, value);
                            break;
                        }
                    }
                    String[] strArr = LIZIZ;
                    int length2 = strArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 < length2) {
                            if (!key.startsWith(strArr[i2]) || length == 4) {
                                i2++;
                            }
                        } else {
                            String[] strArr2 = LIZ;
                            int length3 = strArr2.length;
                            int i3 = 0;
                            while (true) {
                                if (i3 < length3) {
                                    if (!key.startsWith(strArr2[i3])) {
                                        i3++;
                                    }
                                } else {
                                    map2.put(key, map.get(key));
                                    break;
                                }
                            }
                        }
                    }
                }
            }
        }
        if (iIntValue > 0 && (i = iIntValue - iIntValue2) > 0) {
            map2.put("/cache/cachev2/mdl", Integer.valueOf(i));
        }
        return map2;
    }

    public static HashMap<String, Long> LIZIZ(Context context) throws IOException {
        HashMap mapLIZLLL = LIZLLL(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent());
        HashMap mapLIZLLL2 = LIZLLL(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "").getParent());
        HashMap<String, Long> map = new HashMap<>();
        if (mapLIZLLL != null) {
            for (Map.Entry entry : mapLIZLLL.entrySet()) {
                String strRelease = "internal";
                if (!"DiskTotal".equals(entry.getKey())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("internal");
                    sb.append((String) entry.getKey());
                    strRelease = StringBuilderCache.release(sb);
                }
                map.put(strRelease, Long.valueOf(((Integer) entry.getValue()).intValue()));
            }
            mapLIZLLL.clear();
        }
        if (mapLIZLLL2 != null) {
            for (Map.Entry entry2 : mapLIZLLL2.entrySet()) {
                String strRelease2 = "external";
                if (!"DiskTotal".equals(entry2.getKey())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("external");
                    sb2.append((String) entry2.getKey());
                    strRelease2 = StringBuilderCache.release(sb2);
                }
                map.put(strRelease2, Long.valueOf(((Integer) entry2.getValue()).intValue()));
            }
            mapLIZLLL2.clear();
        }
        return map;
    }

    public static JSONObject LIZJ(Context context) throws JSONException {
        String strC;
        HashMap mapLIZLLL;
        JSONObject jSONObject = new JSONObject();
        HashMap<String, Integer> mapLIZ = LIZ(LIZLLL(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent()));
        HashMap<String, Integer> mapLIZ2 = LIZ(LIZLLL(4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "").getParent()));
        if (mapLIZ != null) {
            try {
                for (Map.Entry<String, Integer> entry : mapLIZ.entrySet()) {
                    new StringBuilder();
                    jSONObject.put(O.C("internal", entry.getKey()), entry.getValue());
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.aw.sto1.dis4.dis9", "gdis3sta10", "org/json/JSONException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "du_error");
            }
        }
        if (mapLIZ2 != null) {
            for (Map.Entry<String, Integer> entry2 : mapLIZ2.entrySet()) {
                new StringBuilder();
                jSONObject.put(O.C("external", entry2.getKey()), entry2.getValue());
            }
        }
        Map<String, String> map = C3308019z.LIZ;
        SettingsManager settingsManager = SettingsManager.getInstance();
        Map<String, String> map2 = C3308019z.LIZ;
        Map map3 = (Map) settingsManager.getValueSafely("disk_usage_deep_path", Map.class, map2);
        Objects.requireNonNull(map3);
        if (!map3.isEmpty()) {
            for (Map.Entry entry3 : ((Map) SettingsManager.getInstance().getValueSafely("disk_usage_deep_path", Map.class, map2)).entrySet()) {
                if (((String) entry3.getKey()).startsWith("internal")) {
                    new StringBuilder();
                    strC = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getParent(), ((String) entry3.getKey()).substring(8));
                } else if (((String) entry3.getKey()).startsWith("external")) {
                    new StringBuilder();
                    strC = O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, "").getParent(), ((String) entry3.getKey()).substring(8));
                } else {
                    strC = null;
                }
                if (!TextUtils.isEmpty(strC) && (mapLIZLLL = LIZLLL(Integer.parseInt((String) entry3.getValue()), strC)) != null) {
                    for (Map.Entry entry4 : mapLIZLLL.entrySet()) {
                        new StringBuilder();
                        jSONObject.put(O.C((String) entry3.getKey(), (String) entry4.getKey()), entry4.getValue());
                    }
                }
            }
        }
        return jSONObject;
    }

    public static HashMap LIZLLL(int i, String str) throws IOException {
        BufferedReader bufferedReader;
        HashMap map = new HashMap();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("du -a -d ");
            sb.append(i);
            sb.append(" ");
            sb.append(str);
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        String[] strArrSplit = line.split("\t");
                        if (strArrSplit.length == 2) {
                            String strReplace = strArrSplit[1].replace(str, "");
                            if (TextUtils.isEmpty(strReplace)) {
                                strReplace = "DiskTotal";
                            }
                            map.put(strReplace, Integer.valueOf(strArrSplit[0]));
                        }
                    } else {
                        bufferedReader.close();
                        try {
                            bufferedReader.close();
                            return map;
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.aw.sto1.dis4.dis9", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                            return map;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    try {
                        CatcherTrace.reportThrowable(th, "c.aw.sto1.dis4.dis9", "gori1si", "java/lang/Throwable", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(th, "du_error");
                        try {
                            bufferedReader.close();
                            return null;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.aw.sto1.dis4.dis9", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                            return null;
                        }
                    } catch (Throwable th2) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.aw.sto1.dis4.dis9", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                            throw th2;
                        }
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }
}
