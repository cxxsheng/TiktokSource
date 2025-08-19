package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.socialbase.appdownloader.depend.IAppInstallMonitorListener;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.11Sz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19547411Sz implements IAppInstallMonitorListener {
    public static final C19547411Sz LIZ = new C19547411Sz();
    public static final C11T9 LIZIZ = new C11T9();
    public static final List<String> LIZJ = new ArrayList();

    public static Map LIZ() {
        PackageManager packageManager;
        String string;
        PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CopyOnWriteArrayList<String> copyOnWriteArrayList = C0IPS.LIZ;
        Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
        CopyOnWriteArrayList<String> copyOnWriteArrayList2 = C0IPS.LIZ;
        boolean z = !copyOnWriteArrayList2.isEmpty();
        String str = ProfileManager.VERSION;
        if (z) {
            string = copyOnWriteArrayList2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            if (appContext != null) {
                packageManager = appContext.getPackageManager();
            } else {
                packageManager = null;
            }
            Iterator it = ArrayIteratorKt.iterator(RomUtils.PACKAGE_INSTALLERS);
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (packageManager != null) {
                    try {
                        packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str2, 0);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ins8.ins26", "gpacins15li", "java/lang/Exception", ProfileManager.VERSION);
                    }
                } else {
                    packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = null;
                }
                if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                    C0IPS.LIZ.add(str2);
                }
            }
            string = C0IPS.LIZ.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        linkedHashMap.put("installer_list", string);
        String sysPackageInstaller = RomUtils.getSysPackageInstaller(HostProxy.getHostService().getHostContext().getAppContext());
        if (sysPackageInstaller == null) {
            sysPackageInstaller = "";
        }
        linkedHashMap.put("installer_used", sysPackageInstaller);
        if (!C11TX.LIZ()) {
            str = "0";
        }
        linkedHashMap.put("is_app_foreground", str);
        return linkedHashMap;
    }

    public static Map LIZIZ(C19545211Sd c19545211Sd) {
        Map mapLIZ = LIZ();
        if (c19545211Sd != null) {
            boolean z = C19597111f4.LIZ;
            mapLIZ.putAll(C19597111f4.LIZ(c19545211Sd.LJIIL, c19545211Sd.LJIIIIZZ, c19545211Sd.LJIIZILJ, c19545211Sd.LJIIJ));
        }
        return mapLIZ;
    }

    public static int LJFF(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                String strOptString = jSONObject.optString("promote_scene");
                if (strOptString != null) {
                    return Integer.parseInt(strOptString);
                }
                return -1;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ins7", "gpro6scefex", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public static Map LIZJ(C19545211Sd c19545211Sd) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        Map<String, String> mapLIZJ = C637502Ty.LIZJ(DownloadInfoFactory.LIZLLL(c19545211Sd));
        Intrinsics.checkNotNullExpressionValue(mapLIZJ, "jsonObjectToMap(...)");
        linkedHashMap.putAll(mapLIZJ);
        Map<String, String> mapLIZJ2 = C637502Ty.LIZJ(DownloadInfoFactory.LIZJ(c19545211Sd));
        Intrinsics.checkNotNullExpressionValue(mapLIZJ2, "jsonObjectToMap(...)");
        linkedHashMap.putAll(mapLIZJ2);
        return linkedHashMap;
    }

    public static String LJ(JSONObject jSONObject) {
        String strOptString;
        try {
            String gameIdFromExtra = DownloadInsideHelper.getGameIdFromExtra(jSONObject);
            if (TextUtils.isEmpty(gameIdFromExtra) && (jSONObject == null || (gameIdFromExtra = jSONObject.optString("unified_game_id")) == null)) {
                gameIdFromExtra = "";
            }
            Intrinsics.checkNotNull(gameIdFromExtra);
            return gameIdFromExtra;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ins7", "ggaidfex", "java/lang/Exception", ProfileManager.VERSION);
            if (jSONObject == null || (strOptString = jSONObject.optString("unified_game_id")) == null) {
                return "";
            }
            return strOptString;
        }
    }

    public static String LJI(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String strOptString2;
        String strOptString3 = null;
        if (jSONObject != null) {
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("dygame_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ins7", "groidfex", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObject == null || (strOptString2 = jSONObject.optString("room_id")) == null) {
            if (jSONObject != null) {
                strOptString = jSONObject.optString("from_group_id");
            } else {
                strOptString = null;
            }
            if (strOptString == null) {
                if (jSONObjectOptJSONObject != null) {
                    strOptString3 = jSONObjectOptJSONObject.optString("content_id");
                }
                if (strOptString3 != null) {
                    return strOptString3;
                }
                return "";
            }
            return strOptString;
        }
        return strOptString2;
    }

    public static String LJII(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        String strOptString2 = null;
        if (jSONObject != null) {
            try {
                jSONObjectOptJSONObject = jSONObject.optJSONObject("dygame_info");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.ins7", "gviidfex", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONObjectOptJSONObject = null;
        }
        if (jSONObject == null || (strOptString = jSONObject.optString("from_group_id")) == null) {
            if (jSONObjectOptJSONObject != null) {
                strOptString2 = jSONObjectOptJSONObject.optString("content_id");
            }
            if (strOptString2 != null) {
                return strOptString2;
            }
            return "";
        }
        return strOptString;
    }

    public static Map LIZLLL(C11RP c11rp) {
        Integer numValueOf;
        Long lValueOf;
        String str;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        HashMap map = new HashMap();
        JSONObject jSONObject3 = null;
        if (c11rp != null) {
            numValueOf = Integer.valueOf(c11rp.LJ);
        } else {
            numValueOf = null;
        }
        map.put("call_scene", String.valueOf(numValueOf));
        if (c11rp != null) {
            lValueOf = Long.valueOf(c11rp.LIZ);
        } else {
            lValueOf = null;
        }
        map.put("download_id", String.valueOf(lValueOf));
        String str2 = "";
        if (c11rp == null || (str = c11rp.LJI) == null) {
            str = "";
        }
        map.put("download_url", str);
        if (c11rp != null) {
            jSONObject = c11rp.LJFF;
        } else {
            jSONObject = null;
        }
        String strLJ = LJ(jSONObject);
        if (strLJ == null) {
            strLJ = "";
        }
        map.put("game_id", strLJ);
        if (c11rp != null) {
            jSONObject2 = c11rp.LJFF;
        } else {
            jSONObject2 = null;
        }
        String gameNameFromExtra = DownloadInsideHelper.getGameNameFromExtra(jSONObject2);
        if (gameNameFromExtra != null) {
            str2 = gameNameFromExtra;
        }
        map.put("game_name", str2);
        if (c11rp != null) {
            jSONObject3 = c11rp.LJFF;
        }
        map.putAll(C637502Ty.LIZJ(jSONObject3));
        return map;
    }

    public static void LJIIL(C11RP c11rp) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        if (!C11T0.LIZ.getValue().LIZIZ()) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onInstallBeforeLaunch not enable");
            return;
        }
        GameCPLogger.LIZ("gamecp_InstallChainReporter", "onInstallBeforeLaunch");
        if (c11rp != null) {
            ((ArrayList) LIZJ).add(String.valueOf(c11rp.LIZ));
        }
        Map<String, String> mapLIZ = LIZ();
        mapLIZ.putAll(LIZLLL(c11rp));
        boolean z = C19597111f4.LIZ;
        JSONObject jSONObject4 = null;
        if (c11rp != null) {
            jSONObject = c11rp.LJFF;
        } else {
            jSONObject = null;
        }
        int iLJFF = LJFF(jSONObject);
        if (c11rp != null) {
            jSONObject2 = c11rp.LJFF;
        } else {
            jSONObject2 = null;
        }
        String strLJI = LJI(jSONObject2);
        if (c11rp != null) {
            jSONObject3 = c11rp.LJFF;
        } else {
            jSONObject3 = null;
        }
        String strLJII = LJII(jSONObject3);
        if (c11rp != null) {
            jSONObject4 = c11rp.LJFF;
        }
        mapLIZ.putAll(C19597111f4.LIZ(iLJFF, strLJI, strLJII, LJ(jSONObject4)));
        HostProxy.getHostService().getLogService().logV3("game_install_before_launch", mapLIZ);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppInstallMonitorListener
    public final void onMonitorSend(JSONObject jSONObject) {
        if (!C11T0.LIZ.getValue().LIZIZ()) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onMonitorSend not enable");
            return;
        }
        Map<String, String> mapLIZJ = C637502Ty.LIZJ(jSONObject);
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            HashMap map = (HashMap) mapLIZJ;
            if (map.containsKey(it.next())) {
                Intrinsics.checkNotNull(mapLIZJ);
                map.put("product_type", "live_union");
                it.remove();
                break;
            }
            Intrinsics.checkNotNull(mapLIZJ);
            map.put("product_type", "other");
        }
        ((HashMap) mapLIZJ).putAll(LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMonitorSend statsMap = ");
        sb.append(mapLIZJ);
        GameCPLogger.LIZ("gamecp_InstallChainReporter", StringBuilderCache.release(sb));
        HostProxy.getHostService().getLogService().logV3("game_invoke_install_path", mapLIZJ);
    }

    public static void LJIILIIL(GameDownloadInfo gameDownloadInfo) {
        Integer numValueOf;
        Integer numValueOf2;
        Long lValueOf;
        String downloadUrl;
        JSONObject extra;
        JSONObject extra2;
        JSONObject extra3;
        JSONObject extra4;
        JSONObject extra5;
        JSONObject extra6;
        if (!C11T0.LIZ.getValue().LIZIZ()) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onInstallStartViewIntent not enable");
            return;
        }
        GameCPLogger.LIZ("gamecp_InstallChainReporter", "onInstallStartViewIntent");
        Map<String, String> mapLIZ = LIZ();
        HashMap map = new HashMap();
        JSONObject extra7 = null;
        if (gameDownloadInfo != null) {
            numValueOf = Integer.valueOf(gameDownloadInfo.getFailStatus());
        } else {
            numValueOf = null;
        }
        map.put("auto_install", String.valueOf(numValueOf));
        if (gameDownloadInfo != null) {
            numValueOf2 = Integer.valueOf(gameDownloadInfo.getCallScene());
        } else {
            numValueOf2 = null;
        }
        map.put("call_scene", String.valueOf(numValueOf2));
        if (gameDownloadInfo != null) {
            lValueOf = Long.valueOf(gameDownloadInfo.getDownloadId());
        } else {
            lValueOf = null;
        }
        map.put("download_id", String.valueOf(lValueOf));
        String str = "";
        if (gameDownloadInfo == null || (downloadUrl = gameDownloadInfo.getDownloadUrl()) == null) {
            downloadUrl = "";
        }
        map.put("download_url", downloadUrl);
        if (gameDownloadInfo != null) {
            extra = gameDownloadInfo.getExtra();
        } else {
            extra = null;
        }
        String strLJ = LJ(extra);
        if (strLJ == null) {
            strLJ = "";
        }
        map.put("game_id", strLJ);
        if (gameDownloadInfo != null) {
            extra2 = gameDownloadInfo.getExtra();
        } else {
            extra2 = null;
        }
        String gameNameFromExtra = DownloadInsideHelper.getGameNameFromExtra(extra2);
        if (gameNameFromExtra != null) {
            str = gameNameFromExtra;
        }
        map.put("game_name", str);
        if (gameDownloadInfo != null) {
            extra3 = gameDownloadInfo.getExtra();
        } else {
            extra3 = null;
        }
        map.putAll(C637502Ty.LIZJ(extra3));
        mapLIZ.putAll(map);
        boolean z = C19597111f4.LIZ;
        if (gameDownloadInfo != null) {
            extra4 = gameDownloadInfo.getExtra();
        } else {
            extra4 = null;
        }
        int iLJFF = LJFF(extra4);
        if (gameDownloadInfo != null) {
            extra5 = gameDownloadInfo.getExtra();
        } else {
            extra5 = null;
        }
        String strLJI = LJI(extra5);
        if (gameDownloadInfo != null) {
            extra6 = gameDownloadInfo.getExtra();
        } else {
            extra6 = null;
        }
        String strLJII = LJII(extra6);
        if (gameDownloadInfo != null) {
            extra7 = gameDownloadInfo.getExtra();
        }
        mapLIZ.putAll(C19597111f4.LIZ(iLJFF, strLJI, strLJII, LJ(extra7)));
        HostProxy.getHostService().getLogService().logV3("game_install_start_view_intent", mapLIZ);
    }

    public static void LJIIIIZZ(C11RP c11rp, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (!C11T0.LIZ.getValue().LIZIZ()) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onEventBuildDownloadInfoFail not enable");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEventBuildDownloadInfoFail: ");
        sb.append(msg);
        GameCPLogger.LIZ("gamecp_InstallChainReporter", StringBuilderCache.release(sb));
        Map<String, String> mapLIZLLL = LIZLLL(c11rp);
        ((HashMap) mapLIZLLL).put("build_msg", msg);
        HostProxy.getHostService().getLogService().logV3("game_build_download_info", mapLIZLLL);
    }

    public static void LJIIJ(String str, C19545211Sd c19545211Sd, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1500ms后触发是否调起安装成功检测.. launchSuc: ");
        sb.append(str);
        GameCPLogger.LIZ("gamecp_InstallChainReporter", StringBuilderCache.release(sb));
        Map<String, String> mapLIZJ = LIZJ(c19545211Sd);
        mapLIZJ.put("game_launch_suc", str);
        mapLIZJ.put("top_ac", str2);
        mapLIZJ.putAll(LIZIZ(c19545211Sd));
        HostProxy.getHostService().getLogService().logV3("game_install_launch_suc", mapLIZJ);
    }

    public static void LJIIJJI(C19545211Sd c19545211Sd, String status, Map extra) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Map<String, String> mapLIZJ = LIZJ(c19545211Sd);
        mapLIZJ.putAll(LIZIZ(c19545211Sd));
        mapLIZJ.putAll(extra);
        mapLIZJ.put("install_status", status);
        HostProxy.getHostService().getLogService().logV3("game_after_jump_install", mapLIZJ);
    }

    public static void LJIIIZ(C11RP c11rp, boolean z, boolean z2, boolean z3) {
        String str;
        String str2;
        if (!C11T0.LIZ.getValue().LIZIZ()) {
            GameCPLogger.LIZ("gamecp_InstallChainReporter", "onEventCloudInterceptInstall not enable");
            return;
        }
        Map<String, String> mapLIZ = LIZ();
        String str3 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        mapLIZ.put("is_intercept", str);
        if (!z2) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        mapLIZ.put("is_cloud_show", str2);
        if (!z3) {
            str3 = "0";
        }
        mapLIZ.put("user_exec_install", str3);
        mapLIZ.putAll(LIZLLL(c11rp));
        HostProxy.getHostService().getLogService().logV3("game_install_cloud_intercept", mapLIZ);
    }
}
