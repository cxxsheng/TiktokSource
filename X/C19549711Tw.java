package X;

import android.net.Uri;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.download.custommade.NewCustomInstallActivity;
import com.bytedance.android.gamecp.business.download.custommade.bean.InstallFailReason;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.IHostLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.net.URLDecoder;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19549711Tw {
    public static final C19549711Tw LIZ = new C19549711Tw();

    public final void onBgInstallFailEvent(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        HostProxy.getHostService().getLogService().logV3("game_install_custom_bg_fail_sys_install_call", eventMap);
    }

    public final void onClickEvent(Map<String, String> map) {
        if (map == null) {
            return;
        }
        HostProxy.getHostService().getLogService().logV3("dygame_technology_track_event", map);
    }

    public final void onPageShowEvent(Map<String, String> map) {
        if (map == null) {
            return;
        }
        map.put("page_name", "install_package_page");
        HostProxy.getHostService().getLogService().logV3("dygame_page_show", map);
    }

    public final void onPrepareResumeEvent(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        HostProxy.getHostService().getLogService().logV3("game_install_custom_prepare_resume", eventMap);
    }

    public final void onSessionCommitInBgEvent(Map<String, String> eventMap) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        HostProxy.getHostService().getLogService().logV3("game_install_custom_session_commit_in_bg", eventMap);
    }

    public final void onEventCustomInstallBeforeCheck(C19545211Sd c19545211Sd) {
        try {
            Map<String, String> mapLIZJ = C19547411Sz.LIZJ(c19545211Sd);
            mapLIZJ.putAll(C19547411Sz.LIZIZ(c19545211Sd));
            HostProxy.getHostService().getLogService().logV3("game_install_custom_before_check", mapLIZJ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.cus15", "oecusins2bech", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void onCustomInstallFailedEvent(Map<String, String> eventMap, InstallFailReason failReason) {
        Intrinsics.checkNotNullParameter(eventMap, "eventMap");
        Intrinsics.checkNotNullParameter(failReason, "failReason");
        IHostLogService logService = HostProxy.getHostService().getLogService();
        eventMap.put("fail_code", String.valueOf(failReason.failureCode));
        logService.logV3("game_install_failed", eventMap);
    }

    public static void LIZ(NewCustomInstallActivity activity, JSONObject extra) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            String strOptString = extra.optString("gamecp_download_url");
            String strOptString2 = extra.optString("g_backup_urls");
            int i = 0;
            if (strOptString2 != null && strOptString2.length() != 0) {
                activity.q.put("g_backup_urls", strOptString2);
                JSONArray jSONArray = new JSONArray(strOptString2);
                if (jSONArray.length() <= 0) {
                    return;
                }
                activity.q.put("gamecp_download_url", strOptString);
                String query = Uri.parse(URLDecoder.decode(strOptString, "UTF-8")).getQuery();
                int length = jSONArray.length();
                while (true) {
                    if (i >= length) {
                        str = ProfileManager.VERSION;
                        break;
                    } else {
                        if (!Intrinsics.areEqual(Uri.parse(URLDecoder.decode(jSONArray.get(i).toString(), "UTF-8")).getQuery(), query)) {
                            str = "0";
                            break;
                        }
                        i++;
                    }
                }
                activity.q.put("backup_url_params_correct", str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.cus.cus15", "bubacupurlep", "java/lang/Exception", ProfileManager.VERSION);
            GameCPLogger.LIZ("CustomInstaller", "buildBackUpUrlsEventParams exception: " + e);
        }
    }
}
