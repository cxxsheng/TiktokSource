package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.socialbase.downloader.depend.AbsNotificationClickCallback;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11ZN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11ZN extends AbsNotificationClickCallback {
    public static final C11ZN a = new C11ZN();

    @Override // com.ss.android.socialbase.downloader.depend.AbsNotificationClickCallback, com.ss.android.socialbase.downloader.depend.IBizCallback
    public final String getMonitorScene() {
        return "game_promote_download";
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public final boolean onClickWhenSuccess(DownloadInfo downloadInfo) {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    public final boolean onClickWhenInstalled(DownloadInfo downloadInfo) {
        JSONArray jSONArrayOptJSONArray;
        if (downloadInfo == null) {
            return false;
        }
        C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
        if (c11xaLJI != null) {
            C11W1.LJ("GameDownloadNotificationClickCallbackImpl", "onClickWhenInstalled", "通知栏调起,命中调起融合实验");
            C11ZO c11zo = C19559211Xn.LIZ;
            String packageName = downloadInfo.getPackageName();
            Context contextLIZ = C11XO.LIZ();
            c11zo.getClass();
            C11ZO.LIZLLL(c11xaLJI, 2, packageName, contextLIZ);
        } else {
            String packageName2 = downloadInfo.getPackageName();
            Context contextLIZ2 = C11XO.LIZ();
            C11W1.LJ(C19563711Zg.LIZ, "tryOpenMarket", "包名调起外部接口,命中优化场景");
            C19559211Xn.LIZ.getClass();
            C11W1.LJ(C11ZO.LIZ, "tryOpenByPackage", "执行外部接口的包名调起逻辑");
            new C11ZM();
            if (!TextUtils.isEmpty(packageName2)) {
                if (contextLIZ2 == null) {
                    contextLIZ2 = C11XO.LIZ();
                }
                JSONObject jSONObject = new JSONObject();
                C11ZL.LJJIIJ(jSONObject, "ttdownloader", 1);
                C11ZL.LJJIIJ(jSONObject, "applink_source", "by_package_outside");
                if (C11ZL.LJJI(contextLIZ2, packageName2)) {
                    C12VK c12vkLIZJ = C11ZQ.LIZJ(null, packageName2);
                    C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
                    if (c11pa != null) {
                        jSONArrayOptJSONArray = c11pa.getTTDownloaderAdSettings().optJSONArray("special_applink_package_name_white_list");
                    } else {
                        jSONArrayOptJSONArray = null;
                    }
                    if (C11X4.LJII(jSONArrayOptJSONArray, packageName2, false) && C11X4.LJFF(null)) {
                        JSONObject jSONObject2 = new JSONObject();
                        C11ZL.LJJIIJ(jSONObject2, "taobao_applink_opt_scene", 9);
                        C11YS.LJIJJLI(null, c12vkLIZJ, jSONObject2);
                    }
                    AppLinkEventConfig appLinkEventConfigLIZIZ = C11ZQ.LIZIZ(null, jSONObject);
                    try {
                        C19808412Vj.LIZ.getClass();
                        int i = C19808412Vj.LIZJ(c12vkLIZJ, appLinkEventConfigLIZIZ, null, null).LIZ;
                        AppLinkResult.Type.Companion.getClass();
                        if (i == 1) {
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.do.applink.AdInstalledAppOpenProcessor", "realDoOpenByPackage", "java/lang/Exception", ProfileManager.VERSION);
                        C1303280juV.LIZ.monitorException(false, true, e, "包名调起过程中抛出异常");
                        C11ZL.LJJIIJ(jSONObject, "open_package_name_applink_exception", 1);
                        C11ZL.LJJIIJ(jSONObject, "open_package_name_applink_exception_msg", e.getMessage());
                    }
                }
            }
        }
        DownloadNotificationManager.getInstance().cancelNotification(downloadInfo.getId());
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a4  */
    @Override // com.ss.android.socialbase.downloader.depend.INotificationClickCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onClickWhenUnSuccess(com.ss.android.socialbase.downloader.model.DownloadInfo r11) {
        /*
            r10 = this;
            r7 = 0
            if (r11 == 0) goto La7
            int r0 = r11.getId()
            com.ss.android.socialbase.downloader.setting.DownloadSetting r6 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtain(r0)
            java.lang.String r0 = "notification_opt_2"
            int r0 = r6.optInt(r0)
            r5 = 1
            if (r0 != r5) goto L3b
            int r1 = r11.getStatus()
            r0 = -2
            if (r1 != r0) goto L3a
            com.ss.android.socialbase.appdownloader.AppDownloader r0 = com.ss.android.socialbase.appdownloader.AppDownloader.getInstance()
            com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler r2 = r0.getAppDownloadEventHandler()
            android.content.Context r0 = X.C11XO.LIZ()
            com.ss.android.socialbase.downloader.downloader.Downloader r1 = com.ss.android.socialbase.downloader.downloader.Downloader.getInstance(r0)
            int r0 = r11.getId()
            com.ss.android.socialbase.downloader.depend.IDownloadNotificationEventListener r1 = r1.getDownloadNotificationEventListener(r0)
            android.content.Context r0 = X.C11XO.LIZ()
            com.ss.android.socialbase.appdownloader.DownloadHandlerService.handleActionClickWithoutType(r0, r11, r2, r1)
        L3a:
            return r5
        L3b:
            X.11ZN r0 = X.C11ZN.a
            r0.getClass()
            java.lang.Class<X.11Yw> r0 = X.InterfaceC19562711Yw.class
            java.lang.Object r9 = X.C19565611Zz.LIZIZ(r0)
            X.11Yw r9 = (X.InterfaceC19562711Yw) r9
            if (r9 == 0) goto La4
            X.11UL r0 = X.C11MF.LIZ
            X.11XA r0 = r0.LJI(r11)
            r8 = 0
            if (r0 == 0) goto L7e
            X.11UI r0 = r0.LIZ
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L7e
            int r0 = r11.getId()
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = com.ss.android.socialbase.downloader.setting.DownloadSetting.obtain(r0)
            java.lang.String r0 = "ad_notification_jump_url"
            java.lang.String r8 = r1.optString(r0, r8)
        L67:
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto La4
            android.content.Context r0 = X.C11XO.LIZ()
            boolean r1 = r9.openUrl(r0, r8)
        L75:
            java.lang.String r0 = "disable_delete_dialog"
            int r0 = r6.optInt(r0, r7)
            if (r0 == r5) goto La6
            return r1
        L7e:
            java.lang.String r2 = r11.getExtra()     // Catch: java.lang.Exception -> L94
            boolean r0 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Exception -> L94
            if (r0 != 0) goto L67
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L94
            r1.<init>(r2)     // Catch: java.lang.Exception -> L94
            java.lang.String r0 = "notification_jump_url"
            java.lang.String r8 = r1.optString(r0, r8)     // Catch: java.lang.Exception -> L94
            goto L67
        L94:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.do.add1.DownloadInsideHelper"
            java.lang.String r2 = "getNotificationJumpUrl"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            goto L67
        La4:
            r1 = 0
            goto L75
        La6:
            return r5
        La7:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11ZN.onClickWhenUnSuccess(com.ss.android.socialbase.downloader.model.DownloadInfo):boolean");
    }
}
