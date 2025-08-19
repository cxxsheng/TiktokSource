package X;

import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11YS, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YS {
    public static final String LIZ = C11YS.class.getSimpleName();
    public static final ArrayList<String> LIZIZ = new ArrayList<>();

    public static HttpHeader LJII() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", "enable");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInsideHelper", "getRedirectPartialUrlHeader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new HttpHeader("extra_ttnet_save_redirect_partial_url", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static HttpHeader LJIIIZ() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "enable");
            jSONObject.put("query", "append");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.do.add1.DownloadInsideHelper", "getRedirectUrlHeader", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new HttpHeader("extra_ttnet_save_redirect_partial_url", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static void LJIILLIIL() {
        C1303280juV.LIZ.getClass();
        C19555011Vx.LJ(true, true, "open_web_null");
        final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11YW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                if (interfaceC19564511Zo2 != null) {
                    interfaceC19564511Zo2.LIZ(10, C11XO.LIZ(), null, "资源信息获取不全[001]", 0);
                }
            }
        });
    }

    public static boolean LJIILIIL(C11UM c11um) {
        if (c11um != null && c11um.getModelType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(C11UM c11um) {
        if (c11um == null) {
            return false;
        }
        if (c11um.getCallScene() <= 0 && !c11um.isAd() && TextUtils.isEmpty(c11um.getComplianceData())) {
            return false;
        }
        return true;
    }

    public static String LJI(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optString("game_name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInsideHelper", "getGameNameFromExtra", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "get game name error");
                return null;
            }
        }
        return null;
    }

    public static boolean LJIILL(C11UM c11um) {
        if (c11um.isAd() && (c11um instanceof C11UI) && c11um.getModelType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ(C11UI c11ui) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (!LJIILJJIL(c11ui)) {
            return false;
        }
        if (C11X4.LJIIL(c11ui).optInt("enable_game_union_custom_executor", 0) != 1 && (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("enable_game_union_custom_executor", 0) != 1)) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL(C11XA c11xa) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (!LJIILJJIL(c11xa.LIZ)) {
            return false;
        }
        if ((DownloadSetting.obtain(c11xa.LJFF).optInt("enable_download_task_queue", 0) != 1 && (c11pa == null || c11pa.getTTDownloaderAdSettings().optInt("enable_download_task_queue", 0) != 1)) || !LIZJ(c11xa.LIZ)) {
            return false;
        }
        return true;
    }

    public static int LJIIL(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optJSONObject("dygame_info").optJSONObject("fresh_extra").optInt("is_action_manually", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.DownloadInsideHelper", "isActionManuallyInGameUnion", "java/lang/Exception", ProfileManager.VERSION);
                C1303280juV.LIZ.monitorException(true, true, e, "get game id error");
            }
        }
        return 1;
    }

    public static boolean LJIILJJIL(C11UM c11um) {
        if (c11um != null && c11um.getExtra() != null && TextUtils.equals(c11um.getExtra().optString("product_type"), "live_union")) {
            if (c11um.getCallScene() == 8 || c11um.getCallScene() == 9 || c11um.getCallScene() == 10) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean LJIJJ(C11XA c11xa) {
        C11UI c11ui;
        if (c11xa != null && (c11ui = c11xa.LIZ) != null && !TextUtils.isEmpty(c11ui.LJFF) && !TextUtils.isEmpty(c11xa.LIZ.LJIIJ) && c11xa.LIZJ.LIZLLL) {
            return true;
        }
        return false;
    }

    public static Object LJFF(C11XA c11xa) {
        InterfaceC19558011Xb interfaceC19558011Xb = C11XO.LJIIJJI;
        if (interfaceC19558011Xb != null && c11xa != null) {
            C11UI c11ui = c11xa.LIZ;
            if (c11ui != null) {
                if (c11ui.LJJIJIL == 8) {
                    return interfaceC19558011Xb.LIZJ(c11xa.LIZJ, c11xa.LIZIZ, c11ui);
                }
                int i = c11ui.LJJIJIL;
                if (i != 8 && (i > 0 || c11ui.LIZJ || !TextUtils.isEmpty(c11ui.getComplianceData()))) {
                    return C11XO.LJIIJJI.LIZIZ();
                }
            }
            return C11XO.LJIIJJI.LIZ(c11xa.LIZJ, c11xa.LIZIZ, c11xa.LIZ);
        }
        return null;
    }

    public static void LJIIZILJ(C11XA c11xa, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(c11xa.LJJLIIIJLLLLLLLZ);
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (sb.length() > 0) {
            c11xa.LJJLIIIJLLLLLLLZ = sb.substring(0, sb.length() - 1);
        }
    }

    public static int LJIJ(AppTaskBuilder appTaskBuilder, String str) {
        int savePathRedirectedCode;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(appTaskBuilder.getDownloadSetting());
        JSONObject jSONObjectOptJSONObject = downloadSettingObtain.optJSONObject("download_dir");
        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("dir_name"))) {
            String strCreateFileName = AppDownloadUtils.createFileName(appTaskBuilder, true);
            String name = appTaskBuilder.getName();
            if (TextUtils.isEmpty(name)) {
                name = strCreateFileName;
            }
            String savePath = appTaskBuilder.getSavePath();
            DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(appTaskBuilder.getContext(), str);
            if (appDownloadInfo != null) {
                if (appDownloadInfo.isSavePathRedirected()) {
                    if (DownloadFileUtils.isScopedStorage() && DownloadFileUtils.isMediaUri(appDownloadInfo.getSavePath()) && DownloadFileUtils.checkUriInsert(appDownloadInfo.getSavePath())) {
                        appTaskBuilder.savePath(appDownloadInfo.getSavePath());
                    } else {
                        appTaskBuilder.savePath(LJIIIIZZ(appTaskBuilder.getSavePath(), name, strCreateFileName, downloadSettingObtain));
                    }
                    try {
                        appTaskBuilder.downloadSetting(new JSONObject(appDownloadInfo.getDownloadSettingString()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.do.add1.DownloadInsideHelper", "redirectSavePathIfPossible", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    savePathRedirectedCode = 0;
                } else {
                    return 8;
                }
            } else if ("application/vnd.android.package-archive".equalsIgnoreCase(AppDownloader.getInstance().getMimeType(strCreateFileName, appTaskBuilder.getMimeType()))) {
                savePathRedirectedCode = AhUtils.getSavePathRedirectedCode(downloadSettingObtain);
                if (savePathRedirectedCode == 0) {
                    appTaskBuilder.savePath(LJIIIIZZ(appTaskBuilder.getSavePath(), name, strCreateFileName, downloadSettingObtain));
                } else {
                    return savePathRedirectedCode;
                }
            } else {
                return 9;
            }
            if (DownloadFileUtils.isMediaUri(savePath)) {
                try {
                    if (!savePath.equals(appTaskBuilder.getSavePath())) {
                        DownloadFileUtils.deleteUri(Uri.parse(savePath));
                        return savePathRedirectedCode;
                    }
                    return savePathRedirectedCode;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.do.add1.DownloadInsideHelper", "redirectSavePathIfPossible", "java/lang/Throwable", ProfileManager.VERSION);
                    return savePathRedirectedCode;
                }
            }
            return savePathRedirectedCode;
        }
        return -1;
    }

    public static void LJIJJLI(C11XA c11xa, C12VK c12vk, JSONObject jSONObject) {
        C11W1.LJ(LIZ, "upgradeIntentForTaoBao", "进入淘宝调起特殊能力适配逻辑, 针对融合后的包名与url调起场景");
        c12vk.LJIILJJIL = 805339136;
        C19531211Mt.LIZ.getClass();
        AdEventHandler.LJIILLIIL(c11xa, "bdal_taobao_applink_opt_sign", jSONObject);
    }

    public static String LJ(C11XA c11xa, String str, boolean z) {
        C11UI c11ui = c11xa.LIZ;
        String str2 = c11ui.LJIIJ;
        String validName = c11ui.LJIL;
        String str3 = c11ui.LJIILIIL;
        if (TextUtils.isEmpty(validName)) {
            validName = AppDownloadUtils.getValidName(str2, str3, str, z);
        }
        if (validName.length() > 255) {
            return validName.substring(validName.length() - 255);
        }
        return validName;
    }

    public static void LJIJI(C11XA c11xa, DownloadInfo downloadInfo, JSONObject jSONObject) {
        JSONObject jSONObject2;
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("report_download_cancel", 1) == 1) {
            if (jSONObject != null) {
                C19531211Mt.LIZ.getClass();
                AdEventHandler.LJ(downloadInfo, jSONObject, false);
                return;
            }
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            if (c11xa != null) {
                jSONObject2 = c11xa.LJJLJ;
            } else {
                jSONObject2 = new JSONObject();
            }
            adEventHandler.getClass();
            AdEventHandler.LJ(downloadInfo, jSONObject2, true);
            return;
        }
        AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
        BaseException baseException = new BaseException(1012, "");
        adEventHandler2.getClass();
        AdEventHandler.LJI(downloadInfo, baseException);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(com.ss.android.socialbase.downloader.model.DownloadInfo r6, X.C11XA r7, X.C11YZ r8, int r9) {
        /*
            boolean r0 = r6.isOnlyWifi()
            r2 = 1
            if (r0 == 0) goto L38
            com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler.updateNetworkStatus()
            boolean r0 = com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler.isWifi()
            if (r0 != 0) goto L38
            r1 = 1
        L11:
            if (r7 == 0) goto L3a
            r0 = -1
            if (r9 != r0) goto L3a
            if (r1 == 0) goto L3a
            boolean r0 = r7.LJJLI
            if (r0 == 0) goto L3a
            X.11XE r0 = r7.LIZJ
            boolean r0 = r0.LJIILL
            if (r0 == 0) goto L3a
            org.json.JSONObject r1 = X.C11XO.LIZIZ()
            java.lang.String r0 = "enable_not_recreate_native_data_for_no_wifi_failed"
            int r0 = r1.optInt(r0, r2)
            if (r0 != r2) goto L3a
            java.lang.String r2 = X.C11YS.LIZ
            java.lang.String r1 = "sendEventWithNewDownloader"
            java.lang.String r0 = "游戏联运埋点优化需求,针对无wifi的错误码不重新创建NativeDownloadModel"
            X.C11W1.LJ(r2, r1, r0)
            return
        L38:
            r1 = 0
            goto L11
        L3a:
            X.11UL r5 = X.C11MF.LIZ
            X.11XA r4 = new X.11XA
            X.11XA r0 = r8.LIZIZ
            X.11UI r3 = r0.LIZ
            X.11XF r2 = r0.LIZIZ
            X.11XE r1 = r0.LIZJ
            int r0 = r6.getId()
            r4.<init>(r3, r2, r1, r0)
            r5.LJIIJJI(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YS.LJIIJJI(com.ss.android.socialbase.downloader.model.DownloadInfo, X.11XA, X.11YZ, int):void");
    }

    public static String LJIIIIZZ(String str, String str2, String str3, DownloadSetting downloadSetting) throws Throwable {
        if (TextUtils.isEmpty(str) || DownloadFileUtils.isMediaUri(str)) {
            str = AppDownloadUtils.getAppDownloadPath();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObjectOptJSONObject = downloadSetting.optJSONObject("download_dir");
        if (Build.VERSION.SDK_INT >= 29) {
            if (jSONObjectOptJSONObject.optInt("save_location", 1) == 0) {
                boolean zLIZ = C11ZL.LIZ();
                if (DownloadFileUtils.isScopedStorage() || zLIZ) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(Environment.DIRECTORY_DOWNLOADS);
                    sb2.append(str4);
                    sb2.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
                    Uri uriAtLeastQ = DownloadFileUtils.getUriAtLeastQ(MediaStore.Downloads.EXTERNAL_CONTENT_URI, StringBuilderCache.release(sb2), str3, "application/vnd.android.package-archive");
                    if (uriAtLeastQ != null) {
                        return uriAtLeastQ.toString();
                    }
                    return strRelease;
                }
                return strRelease;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(C11XO.LIZ(), Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
            sb3.append(str4);
            sb3.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    /* JADX WARN: Code restructure failed: missing block: B:144:0x0141, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(X.C11XA r16, boolean r17, final com.ss.android.socialbase.appdownloader.AppTaskBuilder r18, org.json.JSONObject r19) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YS.LIZ(X.11XA, boolean, com.ss.android.socialbase.appdownloader.AppTaskBuilder, org.json.JSONObject):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f2 A[PHI: r0 r10 r11 r12
      0x00f2: PHI (r0v49 char) = (r0v48 char), (r0v89 char) binds: [B:54:0x015d, B:37:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r10v3 X.11XA) = (r10v2 X.11XA), (r10v0 X.11XA) binds: [B:54:0x015d, B:37:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r11v2 X.11XA) = (r11v1 X.11XA), (r11v4 X.11XA) binds: [B:54:0x015d, B:37:0x00b5] A[DONT_GENERATE, DONT_INLINE]
      0x00f2: PHI (r12v2 boolean) = (r12v1 boolean), (r12v5 boolean) binds: [B:54:0x015d, B:37:0x00b5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0164 A[Catch: Exception -> 0x0221, TRY_ENTER, TryCatch #2 {Exception -> 0x0221, blocks: (B:61:0x016c, B:65:0x017a, B:67:0x018b, B:58:0x0164, B:66:0x0182), top: B:93:0x00f9 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x016c A[Catch: Exception -> 0x0221, TryCatch #2 {Exception -> 0x0221, blocks: (B:61:0x016c, B:65:0x017a, B:67:0x018b, B:58:0x0164, B:66:0x0182), top: B:93:0x00f9 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJ(X.C11XA r14, com.ss.android.socialbase.downloader.model.DownloadInfo r15, boolean r16, org.json.JSONObject r17, X.C11UM r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YS.LJIIJ(X.11XA, com.ss.android.socialbase.downloader.model.DownloadInfo, boolean, org.json.JSONObject, X.11UM):void");
    }
}
