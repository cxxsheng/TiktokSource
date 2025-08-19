package X;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11YZ, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11YZ {
    public long LIZ;
    public C11XA LIZIZ;
    public final JSONObject LIZJ = new JSONObject();
    public boolean LIZLLL = false;
    public C11ZH LJ;
    public C935030aKY LJFF;

    public final void LJI() {
        if (this.LJ == null) {
            this.LJ = new C11ZH(this);
        }
    }

    public final void LJIIJ(long j) {
        this.LIZ = j;
        C11XA c11xaLJFF = C11MF.LIZ.LJFF(j);
        this.LIZIZ = c11xaLJFF;
        if (c11xaLJFF == null || c11xaLJFF.LIZLLL()) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "setAdId ModelBox notValid");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(com.ss.android.socialbase.downloader.model.DownloadInfo r12) throws org.json.JSONException {
        /*
            r11 = this;
            X.11XA r0 = r11.LIZIZ
            X.11UI r0 = r0.LIZ
            boolean r0 = X.C11YS.LJIILL(r0)
            if (r0 == 0) goto L3a
            boolean r0 = r11.LIZLLL
            if (r0 != 0) goto L3a
            r2 = 1
            if (r12 == 0) goto L3b
            java.lang.String r1 = r12.getTargetFilePath()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L3b
            java.io.File r0 = new java.io.File
            r0.<init>(r1)
            boolean r0 = r0.exists()
            if (r0 == 0) goto L3b
            r1 = 1
        L27:
            com.bytedance.android.gamecp.download.event.AdEventHandler r0 = X.C19531211Mt.LIZ
            java.lang.String r4 = "file_status"
            X.11XA r9 = r11.LIZIZ
            r3 = 0
            long r6 = (long) r1
            r8 = 0
            r0.getClass()
            r5 = r3
            r10 = r8
            com.bytedance.android.gamecp.download.event.AdEventHandler.LIZIZ(r3, r4, r5, r6, r8, r9, r10)
            r11.LIZLLL = r2
        L3a:
            return
        L3b:
            r1 = 2
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YZ.LJIIIIZZ(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    public final String LIZIZ(C11XA c11xa) {
        try {
            C11UI c11ui = this.LIZIZ.LIZ;
            if ((c11ui.LIZJ || C11YS.LJIILIIL(c11ui)) && !DownloadFileUtils.isScopedStorage() && (C11X4.LJIILIIL(c11xa).optInt("fix_download_save_path_error", 0) == 0 || Build.VERSION.SDK_INT < 29)) {
                return DownloadDirUtils.getDefaultExtPublicPath();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.dow38", "getDefaultSavePath", "java/lang/Exception", ProfileManager.VERSION);
        }
        C11PA c11pa = (C11PA) C19565611Zz.LIZ(C11PA.class);
        if (this.LIZIZ.LIZ.LIZJ && c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_business_download_file", 0) == 1) {
            String strLIZ = C19554211Vp.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                return strLIZ;
            }
        }
        return DownloadDirUtils.getDefaultExtPrivatePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.socialbase.downloader.model.DownloadInfo r7) throws org.json.JSONException {
        /*
            r6 = this;
            X.11UL r0 = X.C11MF.LIZ
            X.11XA r5 = r0.LJI(r7)
            r4 = 1
            r3 = 0
            if (r7 == 0) goto L49
            boolean r0 = r7.isOnlyWifi()
            if (r0 == 0) goto L45
            com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler.updateNetworkStatus()
            boolean r0 = com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler.isWifi()
            if (r0 != 0) goto L45
            r1 = 1
        L1a:
            if (r5 == 0) goto L49
            boolean r0 = r5.LJJLI
            if (r0 == 0) goto L49
            X.11XE r0 = r5.LIZJ
            boolean r0 = r0.LJIILL
            if (r0 == 0) goto L49
            if (r1 == 0) goto L49
            java.lang.String r2 = "联运场景在unbind的时机发送click_start埋点,可能存在1013问题"
            java.lang.String r1 = "DownloadHelper"
            java.lang.String r0 = "sendClickStartWhenUnbind"
            X.C11W1.LJ(r1, r0, r2)
            X.0aKY r0 = r6.LJFF
            if (r0 != 0) goto L3c
            X.0aKY r0 = new X.0aKY
            r0.<init>()
            r6.LJFF = r0
        L3c:
            java.util.concurrent.atomic.AtomicBoolean r0 = r5.LJJII
            r0.compareAndSet(r3, r4)
        L41:
            r6.LIZ(r7, r4)
            return
        L45:
            r1 = 0
            if (r7 == 0) goto L49
            goto L1a
        L49:
            r4 = 0
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YZ.LJII(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    public final String LIZLLL(DownloadSetting downloadSetting) throws Throwable {
        boolean z;
        int i;
        String str;
        DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(C11XO.LIZ(), this.LIZIZ.LIZ.LJIIJ);
        if (!TextUtils.isEmpty(this.LIZIZ.LIZ.LJIJJLI)) {
            if (!DownloadFileUtils.isScopedStorage() || (!DownloadFileUtils.isMediaUri(this.LIZIZ.LIZ.LJIJJLI) && !DownloadFileUtils.isFilePathInExternalPublicDir(this.LIZIZ.LIZ.LJIJJLI))) {
                return this.LIZIZ.LIZ.LJIJJLI;
            }
            if (DownloadFileUtils.checkUriInsert(this.LIZIZ.LIZ.LJIJJLI)) {
                return this.LIZIZ.LIZ.LJIJJLI;
            }
        }
        if (!DownloadFileUtils.isScopedStorage() && !C11ZL.LIZ()) {
            z = false;
        } else {
            z = true;
        }
        String defaultExtPrivatePath = DownloadDirUtils.getDefaultExtPrivatePath();
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        C11PA c11pa = (C11PA) C19565611Zz.LIZIZ(C11PA.class);
        if (this.LIZIZ.LIZ.LIZJ && c11pa != null && c11pa.getTTDownloaderAdSettings().optInt("enable_business_download_file", 0) == 1) {
            String strLIZ = C19554211Vp.LIZ();
            if (!TextUtils.isEmpty(strLIZ)) {
                defaultExtPrivatePath = strLIZ;
            }
        }
        C11UI c11ui = this.LIZIZ.LIZ;
        String validName = AppDownloadUtils.getValidName(c11ui.LJIIJ, c11ui.LJIL, c11ui.LJIILJJIL);
        if (appDownloadInfo != null && !TextUtils.isEmpty(appDownloadInfo.getSavePath())) {
            if (C11X4.LJIILIIL(this.LIZIZ).optInt("fix_existed_download_save_path_error", 0) == 1 && !DownloadFileUtils.checkUriInsert(appDownloadInfo.getSavePath()) && Build.VERSION.SDK_INT >= 29 && DownloadFileUtils.isFilePathInExternalPublicDir(appDownloadInfo.getSavePath())) {
                JSONObject jSONObject = new JSONObject();
                Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(appDownloadInfo.getId(), false);
                String strLIZIZ = LIZIZ(this.LIZIZ);
                C11ZL.LJJIIJ(jSONObject, "existed_invalid_download_save_path", appDownloadInfo.getSavePath());
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                C11XA c11xa = this.LIZIZ;
                adEventHandler.getClass();
                AdEventHandler.LJIILLIIL(c11xa, "bdal_do_delete_invalid_download_task", jSONObject);
                return strLIZIZ;
            }
            String savePath = appDownloadInfo.getSavePath();
            if (Build.VERSION.SDK_INT >= 29 && z && DownloadFileUtils.isMediaUri(savePath)) {
                if (DownloadFileUtils.checkUriInsert(savePath)) {
                    return savePath;
                }
                Uri uri = MediaStore.Downloads.EXTERNAL_CONTENT_URI;
                String str2 = Environment.DIRECTORY_DOWNLOADS;
                C11UI c11ui2 = this.LIZIZ.LIZ;
                if (!TextUtils.isEmpty(c11ui2.LJIILJJIL)) {
                    str = c11ui2.LJIILJJIL;
                } else {
                    str = "application/vnd.android.package-archive";
                }
                Uri uriAtLeastQ = DownloadFileUtils.getUriAtLeastQ(uri, str2, validName, str);
                if (uriAtLeastQ != null) {
                    return uriAtLeastQ.toString();
                }
            } else {
                if (z || savePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                    return savePath;
                }
                try {
                    if (!TextUtils.isEmpty(defaultExtPrivatePath)) {
                        if (savePath.startsWith(defaultExtPrivatePath)) {
                            return savePath;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.dow38", "getFileSavePath", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(appDownloadInfo.getId());
        }
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        try {
            jSONObject2.putOpt("ttdownloader_code", Integer.valueOf(i));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.do.add1.dow38", "getFileSavePath", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
        C11XA c11xa2 = this.LIZIZ;
        adEventHandler2.getClass();
        AdEventHandler.LJIILJJIL(0, c11xa2, "label_external_permission", jSONObject2);
        String strLIZIZ2 = LIZIZ(this.LIZIZ);
        int iOptInt = downloadSetting.optInt("external_storage_permission_path_type", 0);
        if (iOptInt != 0) {
            if (iOptInt == 4 || (!z && iOptInt == 2)) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C11XO.LIZ());
                if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdirs();
                }
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
                }
            } else if ((iOptInt == 3 || (!z && iOptInt == 1)) && !TextUtils.isEmpty(defaultExtPrivatePath)) {
                return defaultExtPrivatePath;
            }
        }
        return strLIZIZ2;
    }

    public static boolean LJ(C11XE c11xe, C11WT c11wt) {
        if ((c11xe != null && c11xe.LIZIZ == 2) || c11wt.LIZLLL == 1) {
            return true;
        }
        return false;
    }

    public static <T> List<T> LIZJ(Class<T> cls, Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (cls.isInstance(obj)) {
                    arrayList.add(cls.cast(obj));
                } else if (obj instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) obj;
                    if (cls.isInstance(softReference.get())) {
                        arrayList.add(cls.cast(softReference.get()));
                    }
                }
            }
        }
        return arrayList;
    }

    public final void LIZ(DownloadInfo downloadInfo, boolean z) throws JSONException {
        C11UI c11ui;
        C11ZH c11zh = this.LJ;
        if (c11zh != null) {
            final C11YZ c11yz = c11zh.LIZ;
            c11yz.getClass();
            AdEventHandler adEventHandler = C19531211Mt.LIZ;
            long j = c11yz.LIZ;
            adEventHandler.getClass();
            AdEventHandler.LJIIIIZZ(j, 2, downloadInfo, z);
            if (downloadInfo != null) {
                boolean z2 = true;
                if (DownloadSetting.obtain(downloadInfo.getId()).optInt("delay_start_download_toast", 1) == 1) {
                    if (downloadInfo.isIgnoreInterceptor() || downloadInfo.getInterceptFlag() != 0) {
                        z2 = false;
                    }
                    C19567811aL c19567811aL = C19565611Zz.LIZ;
                    final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
                    if (z2 && (c11ui = c11yz.LIZIZ.LIZ) != null && c11ui.LJIILLIIL && !TextUtils.isEmpty(c11ui.LJJIIZI)) {
                        C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11Vj
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (interfaceC19564511Zo != null && !TextUtils.isEmpty(this.b.LIZIZ.LIZ.LJJIIZI)) {
                                    InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                                    Context contextLIZ = C11XO.LIZ();
                                    C11UI c11ui2 = this.b.LIZIZ.LIZ;
                                    interfaceC19564511Zo2.LIZ(2, contextLIZ, c11ui2, c11ui2.LJJIIZI, 1);
                                }
                            }
                        });
                    }
                }
            }
            this.LJ = null;
        }
    }

    public final void LJIIIZ(DownloadInfo downloadInfo, boolean z) throws JSONException {
        if (this.LIZIZ.LIZ != null && downloadInfo != null && downloadInfo.getId() != 0) {
            int status = downloadInfo.getStatus();
            if (status != -1 && status != -4) {
                if (C11YS.LJIILL(this.LIZIZ.LIZ)) {
                    AdEventHandler adEventHandler = C19531211Mt.LIZ;
                    long j = this.LIZ;
                    adEventHandler.getClass();
                    AdEventHandler.LIZLLL(j, 2);
                } else if (z) {
                    C11ZR.LIZ().getClass();
                    if (DownloadSetting.obtainGlobal().optInt("click_event_switch", 0) == 2 && (status == -2 || status == -3)) {
                        AdEventHandler adEventHandler2 = C19531211Mt.LIZ;
                        long j2 = this.LIZ;
                        adEventHandler2.getClass();
                        AdEventHandler.LIZLLL(j2, 2);
                    }
                }
            } else {
                AdEventHandler adEventHandler3 = C19531211Mt.LIZ;
                long j3 = this.LIZ;
                adEventHandler3.getClass();
                AdEventHandler.LIZLLL(j3, 2);
            }
            C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
            switch (status) {
                case DownloadStatus.CANCELED /* -4 */:
                case -1:
                    LJI();
                    C11YS.LJIIJJI(downloadInfo, c11xaLJI, this, status);
                    break;
                case -3:
                    if (C11ZL.LJJIFFI(this.LIZIZ.LIZ)) {
                        C1303280juV.LIZ.getClass();
                        C19555011Vx.LJFF("SUCCESSED isInstalledApp");
                        break;
                    } else {
                        AdEventHandler adEventHandler4 = C19531211Mt.LIZ;
                        long j4 = this.LIZ;
                        adEventHandler4.getClass();
                        AdEventHandler.LJIIIIZZ(j4, 5, downloadInfo, false);
                        if (z) {
                            C11ZR.LIZ().getClass();
                            if (C11ZR.LIZJ() && !C11ZR.LIZ().LIZIZ(this.LIZ, this.LIZIZ.LIZ.LJ)) {
                                AdEventHandler.LIZLLL(this.LIZ, 2);
                                break;
                            }
                        }
                    }
                    break;
                case -2:
                    AdEventHandler adEventHandler5 = C19531211Mt.LIZ;
                    long j5 = this.LIZ;
                    adEventHandler5.getClass();
                    AdEventHandler.LJIIIIZZ(j5, 4, downloadInfo, false);
                    if (z) {
                        C11ZR.LIZ().getClass();
                        if (C11ZR.LIZJ() && !C11ZR.LIZ().LIZIZ(this.LIZ, this.LIZIZ.LIZ.LJ)) {
                            AdEventHandler.LIZLLL(this.LIZ, 2);
                            break;
                        }
                    }
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    AdEventHandler adEventHandler6 = C19531211Mt.LIZ;
                    long j6 = this.LIZ;
                    adEventHandler6.getClass();
                    AdEventHandler.LJIIIIZZ(j6, 3, downloadInfo, false);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x03f8  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0442  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x044c  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0452  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0381  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIJJI(android.content.Context r22, X.C19562511Yu r23) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1133
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C11YZ.LJIIJJI(android.content.Context, X.11Yu):int");
    }

    public static void LJFF(DownloadInfo downloadInfo, C11PW c11pw, List list, C19563311Zc c19563311Zc) throws JSONException {
        boolean z;
        int curBytes;
        boolean z2;
        boolean z3;
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.isEmpty()) {
            return;
        }
        if (downloadInfo != null && c11pw != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.do.add1.dow38", "refreshUIFromDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (downloadInfo.getTotalBytes() > 0) {
                curBytes = (int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes());
                if (curBytes < 0) {
                    curBytes = 0;
                }
            } else {
                curBytes = 0;
            }
            c11pw.LIZIZ(downloadInfo);
            if (C11YT.LIZ((int) c11pw.LIZ)) {
                c11pw.LIZLLL = C11YT.LIZIZ((int) c11pw.LIZ, c11pw.LIZLLL, c11pw.LIZJ);
            }
            C11XA c11xaLJI = C11MF.LIZ.LJI(downloadInfo);
            if (c11xaLJI != null) {
                c11pw.LIZ(c11xaLJI);
            }
            if (c19563311Zc != null && c19563311Zc.LIZ == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) it.next();
                switch (downloadInfo.getStatus()) {
                    case DownloadStatus.CANCELED /* -4 */:
                    case 0:
                        if (z2) {
                            c11pw.LIZIZ = -3;
                            interfaceC19536711Ow.LIZJ(c11pw);
                            break;
                        } else {
                            if (c19563311Zc != null && c19563311Zc.LIZ()) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            interfaceC19536711Ow.LJFF(z3);
                            break;
                        }
                        break;
                    case -3:
                        if (z2) {
                            interfaceC19536711Ow.LIZJ(c11pw);
                            break;
                        } else {
                            interfaceC19536711Ow.LJIIIIZZ(c11pw);
                            break;
                        }
                    case -2:
                        if (z2) {
                            interfaceC19536711Ow.LIZJ(c11pw);
                            break;
                        } else {
                            interfaceC19536711Ow.LJ(c11pw, C11YT.LIZJ(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                            if (c11xaLJI != null && downloadInfo.isPauseByNotification()) {
                                c11xaLJI.LJJIZ = 1;
                                boolean zLIZLLL = C11YS.LIZLLL(c11xaLJI);
                                downloadInfo.setPauseByNotification(false);
                                if (!zLIZLLL) {
                                    break;
                                } else {
                                    C11YR.LJ().getClass();
                                    C11YR.LJIIJ(c11xaLJI);
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        break;
                    case -1:
                        interfaceC19536711Ow.LIZIZ(c11pw);
                        if (c11xaLJI != null && C11YS.LIZLLL(c11xaLJI) && c11xaLJI.LJJIZ != 0) {
                            C11YR.LJ().getClass();
                            C11YR.LJIIIIZZ(c11xaLJI);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                        if (c11xaLJI != null && downloadInfo.getStatus() != 4 && C11YS.LIZLLL(c11xaLJI) && c11xaLJI.LJJIZ != 0) {
                            C11YR.LJ().getClass();
                            C11YR.LJII(c11xaLJI);
                        }
                        interfaceC19536711Ow.LJI(c11pw, C11YT.LIZJ(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                        break;
                    case 11:
                        if (interfaceC19536711Ow instanceof C11PT) {
                            ((C11PT) interfaceC19536711Ow).onWaitingDownloadCompleteHandler(downloadInfo);
                            break;
                        } else {
                            interfaceC19536711Ow.LJI(c11pw, C11YT.LIZJ(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                            break;
                        }
                }
            }
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            InterfaceC19536711Ow interfaceC19536711Ow2 = (InterfaceC19536711Ow) it2.next();
            if (c19563311Zc != null && c19563311Zc.LIZ()) {
                z = true;
            } else {
                z = false;
            }
            interfaceC19536711Ow2.LJFF(z);
        }
    }
}
