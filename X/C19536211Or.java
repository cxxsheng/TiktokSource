package X;

import O.O;
import Y.ARunnableS42S1000000_39;
import Y.ARunnableS52S1100000_39;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.GameResDownloaderNew$subscribe$1;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Or, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19536211Or {
    public static volatile C19536211Or LJI;
    public C11XF LIZ;
    public final TransmitHandler LIZIZ;
    public final Map<String, C11UI> LIZJ;
    public final Map<String, GResourceDownloadFinishInfo> LIZLLL;
    public final Map<String, Map<Integer, InterfaceC19536711Ow>> LJ;
    public final Map<String, C19536111Oq> LJFF;

    public static C19536211Or LJIIJ() {
        if (LJI == null) {
            synchronized (C19536211Or.class) {
                if (LJI == null) {
                    LJI = new C19536211Or();
                }
            }
        }
        return LJI;
    }

    public C19536211Or() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameFileDownloader_<init>_mHandler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = new ConcurrentHashMap();
        this.LIZLLL = new ConcurrentHashMap();
        this.LJ = new ConcurrentHashMap();
        this.LJFF = new ConcurrentHashMap();
    }

    public final void LJIIZILJ() {
        if (this.LIZ == null) {
            C11XF c11xf = new C11PC().LIZ;
            c11xf.LIZ = "game_res";
            c11xf.LIZIZ = "game_res";
            c11xf.LJIIJ = true;
            c11xf.LJIIIZ = false;
            this.LIZ = c11xf;
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).getAll();
        if (all != null && all.size() != 0) {
            try {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    JSONObject jSONObject = new JSONObject(String.valueOf(it.next().getValue()));
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = LJIJI(jSONObject);
                    if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null) {
                        String downloadUrl = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getDownloadUrl();
                        int token = gResourceDownloadFinishInfoLJIJI.getToken();
                        int downloadStatus = gResourceDownloadFinishInfoLJIJI.getDownloadStatus();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init 保存的资源文件 url：");
                        sb.append(downloadUrl);
                        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
                        if (downloadStatus != 4) {
                            continue;
                        } else if (((C19536111Oq) ((ConcurrentHashMap) this.LJFF).get(downloadUrl)) == null) {
                            C11LO.LIZ("GFileDownloader", "init 初始化发现有下载中的任务, 再次触发下载");
                            LJIJJ(downloadUrl, jSONObject, token, null);
                            this.LIZIZ.postDelayed(new ARunnableS52S1100000_39(this, downloadUrl, 1), 300L);
                        } else {
                            return;
                        }
                    }
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "ininn", "java/lang/Throwable", ProfileManager.VERSION);
                C11LO.LIZIZ("GFileDownloader", "init e:", th);
                return;
            }
        }
        C11LO.LIZ("GFileDownloader", "init sp 为空 没有保存的下载信息");
    }

    public final Map<Integer, InterfaceC19536711Ow> LJIILIIL(String str) {
        if (((ConcurrentHashMap) this.LJ).get(str) != null) {
            return (Map) ((ConcurrentHashMap) this.LJ).get(str);
        }
        return new ConcurrentHashMap();
    }

    public static int LJIIL(C11PW c11pw) {
        try {
            long j = c11pw.LIZJ;
            if (j > 0) {
                int i = (int) ((c11pw.LJIIIZ * 100) / j);
                if (i < 0) {
                    return 0;
                }
                return i;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "gper8", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return 0;
    }

    public final int LJIIIZ(JSONObject jSONObject) {
        int downloadStatus = 0;
        if (jSONObject == null) {
            C11LO.LIZ("GFileDownloader", "getDownloadStatus params 为空返回默认值");
            return 0;
        }
        GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJII = LJII(jSONObject.optString("md5"));
        if (gResourceDownloadFinishInfoLJII != null) {
            downloadStatus = gResourceDownloadFinishInfoLJII.getDownloadStatus();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getDownloadStatus downloadStatus = ");
        sb.append(downloadStatus);
        C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb));
        return downloadStatus;
    }

    public static GResourceDownloadFinishInfo LJIJI(JSONObject jSONObject) {
        long jOptLong = jSONObject.optLong("size");
        String strOptString = jSONObject.optString("md5");
        String strOptString2 = jSONObject.optString("game_id");
        String strOptString3 = jSONObject.optString("save_path");
        String strOptString4 = jSONObject.optString("pkg");
        String strOptString5 = jSONObject.optString("download_url");
        int iOptInt = jSONObject.optInt("download_status", 0);
        int iOptInt2 = jSONObject.optInt("type");
        String strOptString6 = jSONObject.optString(Constants.PACKAGE_NAME);
        String strOptString7 = jSONObject.optString("game_name");
        boolean zOptBoolean = jSONObject.optBoolean("only_wifi");
        int iOptInt3 = jSONObject.optInt("token");
        String strOptString8 = jSONObject.optString("start_toast");
        return new GResourceDownloadFinishInfo(iOptInt2, strOptString3, strOptString2, iOptInt, new GResourceDownloadInfo(strOptString, Long.valueOf(jOptLong), strOptString4, strOptString5, null, strOptString8), strOptString6, strOptString7, zOptBoolean, iOptInt3, jSONObject.optString("user_id"));
    }

    public static C11UI LJFF(JSONObject jSONObject) throws JSONException {
        long jAbs;
        C11LO.LIZ("GFileDownloader", "createDownloadModel params = " + jSONObject);
        if (jSONObject == null) {
            C11LO.LIZ("GFileDownloader", "createDownloadModel params is null");
            return null;
        }
        jSONObject.optInt("type");
        jSONObject.optString("md5");
        String strOptString = jSONObject.optString("pkg");
        String strOptString2 = jSONObject.optString("pkg_name");
        String strOptString3 = jSONObject.optString("save_path");
        String strOptString4 = jSONObject.optString("game_name");
        boolean zOptBoolean = jSONObject.optBoolean("only_wifi");
        String strOptString5 = jSONObject.optString("download_url");
        String strOptString6 = jSONObject.optString("start_toast");
        JSONObject jSONObjectLIZ = C11LQ.LIZ();
        try {
            jSONObject.putOpt("product_type", "live_union");
            jSONObject.putOpt("pre_download_game_res", 1);
            jSONObjectLIZ.putOpt("cancel_pause_optimise_disable_game_live", 1);
            jSONObjectLIZ.putOpt("pause_optimise_switch", 0);
            boolean z = !TextUtils.isEmpty(strOptString6);
            C11P8 c11p8 = new C11P8();
            C11UI c11ui = c11p8.LIZ;
            c11ui.LJJIIJ = "";
            c11ui.LJIJJLI = strOptString3;
            if (TextUtils.isEmpty(strOptString5)) {
                jAbs = 0;
            } else {
                jAbs = Math.abs(strOptString5.hashCode());
            }
            C11UI c11ui2 = c11p8.LIZ;
            c11ui2.LIZ = jAbs;
            c11ui2.LJIIJ = strOptString5;
            c11ui2.LJFF = strOptString2;
            c11ui2.LJIILIIL = strOptString4;
            c11ui2.LJIL = strOptString;
            c11ui2.LJJI = 90;
            c11ui2.LJIILJJIL = "application/vnd.android.package-archive";
            c11ui2.LJIIIZ = jSONObject;
            c11ui2.LJIJJ = jSONObjectLIZ;
            c11ui2.LJJIJ = "game_promote_download";
            c11ui2.LJJIJIL = 8;
            c11ui2.LJIJ = false;
            c11ui2.LJIJI = zOptBoolean;
            c11ui2.LJIILLIIL = z;
            c11ui2.LJIIZILJ = false;
            long jCurrentTimeMillis = System.currentTimeMillis();
            C11UI c11ui3 = c11p8.LIZ;
            c11ui3.LJJIZ = jCurrentTimeMillis;
            if (z) {
                c11ui3.LJJIIZI = strOptString6;
            }
            return c11ui3;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "cdowmod", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static JSONObject LJI(GResourceDownloadFinishInfo gResourceDownloadFinishInfo) {
        JSONObject jSONObject = new JSONObject();
        try {
            GResourceDownloadInfo downloadInfo = gResourceDownloadFinishInfo.getDownloadInfo();
            if (downloadInfo != null) {
                jSONObject.put("md5", downloadInfo.getMd5());
                jSONObject.put("game_id", gResourceDownloadFinishInfo.getGameId());
                jSONObject.put("size", downloadInfo.getSize());
                jSONObject.put("save_path", gResourceDownloadFinishInfo.getPath());
                jSONObject.put("pkg", downloadInfo.getPkgFileName());
                jSONObject.put("download_url", downloadInfo.getDownloadUrl());
                jSONObject.put("download_status", gResourceDownloadFinishInfo.getDownloadStatus());
                jSONObject.put("type", gResourceDownloadFinishInfo.getDownloadFromType());
                jSONObject.put(Constants.PACKAGE_NAME, gResourceDownloadFinishInfo.getGamePackageName());
                jSONObject.put("game_name", gResourceDownloadFinishInfo.getGameName());
                jSONObject.put("only_wifi", gResourceDownloadFinishInfo.getOnlyWifi());
                jSONObject.put("token", gResourceDownloadFinishInfo.getToken());
                jSONObject.put("start_toast", downloadInfo.getStartToastMsg());
                jSONObject.put("user_id", gResourceDownloadFinishInfo.getUserId());
                return jSONObject;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "dowinf7j", "java/lang/Throwable", ProfileManager.VERSION);
            C11LO.LIZIZ("GFileDownloader", "downloadInfo2Json 失败: ", th);
        }
        return jSONObject;
    }

    public final GResourceDownloadFinishInfo LJII(String str) {
        C11LO.LIZ("GFileDownloader", O.C("getDownloadInfo md5 = ", str));
        if (TextUtils.isEmpty(str)) {
            C11LO.LIZ("GFileDownloader", "getDownloadInfo md5 is null or empty");
            return null;
        }
        GResourceDownloadFinishInfo gResourceDownloadFinishInfo = (GResourceDownloadFinishInfo) ((ConcurrentHashMap) this.LIZLLL).get(str);
        if (gResourceDownloadFinishInfo != null) {
            return gResourceDownloadFinishInfo;
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).getAll();
        if (all != null && all.size() != 0) {
            try {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = LJIJI(new JSONObject(String.valueOf(it.next().getValue())));
                    String md5 = "";
                    if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null && !TextUtils.isEmpty(gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getMd5())) {
                        md5 = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getMd5();
                    }
                    if (!TextUtils.isEmpty(md5)) {
                        ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIJI);
                        if (str.equals(md5)) {
                            C11LO.LIZ("GFileDownloader", "getDownloadInfo sp 返回成功");
                            return gResourceDownloadFinishInfoLJIJI;
                        }
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "gdowi", "java/lang/Throwable", ProfileManager.VERSION);
                C11LO.LIZIZ("GFileDownloader", "getDownloadInfo exception:", th);
            }
            return null;
        }
        C11LO.LIZ("GFileDownloader", "getDownloadInfo 内存为空, sp 也为空, 返回为空");
        return null;
    }

    public final GResourceDownloadFinishInfo LJIIIIZZ(String str) {
        String md5;
        C11LO.LIZ("GFileDownloader", O.C("getDownloadInfoByFileName fileName = ", str));
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).getAll();
        if (all != null && all.size() != 0) {
            try {
                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                while (it.hasNext()) {
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = LJIJI(new JSONObject(String.valueOf(it.next().getValue())));
                    String pkgFileName = "";
                    if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() == null) {
                        md5 = "";
                    } else {
                        md5 = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getMd5();
                    }
                    if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null) {
                        pkgFileName = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getPkgFileName();
                    }
                    if (!TextUtils.isEmpty(md5)) {
                        ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIJI);
                    }
                    if (str.equals(pkgFileName)) {
                        C11LO.LIZ("GFileDownloader", "getDownloadInfoByFileName sp 返回成功");
                        return gResourceDownloadFinishInfoLJIJI;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "gdowibfina", "java/lang/Throwable", ProfileManager.VERSION);
                C11LO.LIZIZ("GFileDownloader", "getDownloadInfoByFileName exception:", th);
            }
            return null;
        }
        C11LO.LIZ("GFileDownloader", "getDownloadInfoByFileName 内存为空, sp 也为空, 返回为空");
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00da, code lost:
    
        if ((r1 instanceof java.lang.Boolean) == false) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00dc, code lost:
    
        r1 = (java.lang.Boolean) r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00de, code lost:
    
        if (r1 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e4, code lost:
    
        if (r1.booleanValue() == false) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b1 A[Catch: all -> 0x00f3, TryCatch #0 {all -> 0x00f3, blocks: (B:26:0x00a7, B:28:0x00b1, B:29:0x00bc, B:31:0x00c2, B:33:0x00d8, B:35:0x00dc, B:37:0x00e0), top: B:44:0x00a7 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZ(org.json.JSONObject r18) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536211Or.LIZ(org.json.JSONObject):boolean");
    }

    public final void LIZLLL(String str, JSONObject jSONObject) {
        LJIJJ(str, jSONObject, 0, null);
        this.LIZIZ.postDelayed(new ARunnableS42S1000000_39(str, 1), 300L);
    }

    public static void LJJ(int i, String str) {
        if (i == -3) {
            if (!TextUtils.isEmpty(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("《");
                sb.append(str);
                sb.append("》");
                str = StringBuilderCache.release(sb);
            }
            Context contextLIZ = C11NV.LIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("资源已下载完成，上线后更快畅玩");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(contextLIZ, StringBuilderCache.release(sb2), 1));
        }
    }

    public final void LIZJ(JSONObject jSONObject, GameResDownloaderNew$subscribe$1 gameResDownloaderNew$subscribe$1) {
        if (jSONObject == null) {
            C11LO.LIZ("GFileDownloader", "bind 异常: params 为空");
            return;
        }
        int iOptInt = jSONObject.optInt("token");
        String strOptString = jSONObject.optString("download_url");
        if (!LJ(jSONObject, gameResDownloaderNew$subscribe$1, 1)) {
            C11LO.LIZ("GFileDownloader", "bind 已经下载过资源, 无需再次下载");
        } else {
            LJIJJ(strOptString, jSONObject, iOptInt, gameResDownloaderNew$subscribe$1);
        }
    }

    public static Pair LJIILLIIL(String str, List list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() != 0 && !TextUtils.isEmpty(str)) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str2);
                sb.append(str);
                if (new File(StringBuilderCache.release(sb)).exists()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("hasFileExist 其他路径有文件, otherPath = ");
                    sb2.append(str2);
                    C11LO.LIZ("GFileDownloader", StringBuilderCache.release(sb2));
                    return new Pair(Boolean.TRUE, str2);
                }
            }
            return new Pair(Boolean.FALSE, null);
        }
        C11LO.LIZ("GFileDownloader", "hasFileExist 其他路径没有资源文件存在");
        return new Pair(Boolean.FALSE, null);
    }

    public static void LJIL(GResourceDownloadFinishInfo gResourceDownloadFinishInfo, boolean z) {
        if (gResourceDownloadFinishInfo.getDownloadInfo() == null) {
            return;
        }
        String pkgFileName = gResourceDownloadFinishInfo.getDownloadInfo().getPkgFileName();
        String downloadUrl = gResourceDownloadFinishInfo.getDownloadInfo().getDownloadUrl();
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(downloadUrl)) {
            map.put("download_url", downloadUrl);
        }
        if (!TextUtils.isEmpty(pkgFileName)) {
            map.put("file_name", pkgFileName);
        }
        String md5 = gResourceDownloadFinishInfo.getDownloadInfo().getMd5();
        if (!TextUtils.isEmpty(md5)) {
            map.put("md5", md5);
        }
        if (!TextUtils.isEmpty(gResourceDownloadFinishInfo.getGameId())) {
            map.put("game_id", gResourceDownloadFinishInfo.getGameId());
        }
        if (z) {
            map.put("expired_type", "game_query");
        } else {
            map.put("expired_type", "game_delete");
        }
        C11P0.LIZIZ(map);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004c A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005c A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b A[Catch: all -> 0x0083, TryCatch #0 {all -> 0x0083, blocks: (B:6:0x0007, B:8:0x0019, B:10:0x0027, B:12:0x002d, B:22:0x0071, B:15:0x0048, B:17:0x004c, B:18:0x0052, B:20:0x005c, B:21:0x0066, B:23:0x007b, B:13:0x0040), top: B:29:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.util.Map<java.lang.Integer, X.InterfaceC19536711Ow> r7, X.C11PW r8) {
        /*
            r6 = this;
            if (r8 == 0) goto L96
            org.json.JSONObject r0 = r8.LJIIJJI
            if (r0 == 0) goto L96
            r4 = -3
            LJIILJJIL(r7, r8, r4)     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r1 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = "md5"
            java.lang.String r5 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
            boolean r0 = android.text.TextUtils.isEmpty(r5)     // Catch: java.lang.Throwable -> L83
            r3 = 0
            if (r0 == 0) goto L40
            org.json.JSONObject r1 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = "file_name"
            java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo r1 = r6.LJIIIIZZ(r0)     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L48
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r1.getDownloadInfo()     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L48
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r1.getDownloadInfo()     // Catch: java.lang.Throwable -> L83
            java.lang.String r5 = r0.getMd5()     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r0 = LJI(r1)     // Catch: java.lang.Throwable -> L83
            r8.LJIIJJI = r0     // Catch: java.lang.Throwable -> L83
            int r0 = r1.getDownloadStatus()     // Catch: java.lang.Throwable -> L83
            goto L46
        L40:
            org.json.JSONObject r0 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            int r0 = r6.LJIIIZ(r0)     // Catch: java.lang.Throwable -> L83
        L46:
            if (r0 == r4) goto L71
        L48:
            org.json.JSONObject r1 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            if (r1 == 0) goto L7f
            java.lang.String r0 = "game_name"
            java.lang.String r2 = r1.optString(r0)     // Catch: java.lang.Throwable -> L83
        L52:
            android.os.Looper r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()     // Catch: java.lang.Throwable -> L83
            android.os.Looper r0 = android.os.Looper.myLooper()     // Catch: java.lang.Throwable -> L83
            if (r1 == r0) goto L7b
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r6.LIZIZ     // Catch: java.lang.Throwable -> L83
            X.11Oy r0 = new X.11Oy     // Catch: java.lang.Throwable -> L83
            r0.<init>()     // Catch: java.lang.Throwable -> L83
            r1.post(r0)     // Catch: java.lang.Throwable -> L83
        L66:
            java.lang.String r1 = "pre_download_finish"
            org.json.JSONObject r0 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)     // Catch: java.lang.Throwable -> L83
            X.C11P0.LIZ(r3, r1, r0)     // Catch: java.lang.Throwable -> L83
        L71:
            r6.LJJI(r5, r4, r8)     // Catch: java.lang.Throwable -> L83
            org.json.JSONObject r1 = r8.LJIIJJI     // Catch: java.lang.Throwable -> L83
            r0 = 1
            X.C11NI.LIZIZ(r1, r0)     // Catch: java.lang.Throwable -> L83
            goto L82
        L7b:
            LJJ(r4, r2)     // Catch: java.lang.Throwable -> L83
            goto L66
        L7f:
            java.lang.String r2 = ""
            goto L52
        L82:
            return
        L83:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader"
            java.lang.String r2 = "hdowfin1"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "GFileDownloader"
            java.lang.String r0 = "onDownloadFinishCallback exception = "
            X.C11LO.LIZIZ(r1, r0, r4)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536211Or.LJIILL(java.util.Map, X.11PW):void");
    }

    public static void LJIJ(int i, int i2, Map map) {
        C11PW c11pw = new C11PW();
        c11pw.LJ = "";
        c11pw.LJIIIIZZ = i2;
        c11pw.LJFF = i;
        LJIILJJIL(map, c11pw, -1);
    }

    public final void LIZIZ(int i, String str, GameResDownloaderNew$subscribe$1 gameResDownloaderNew$subscribe$1) {
        if (gameResDownloaderNew$subscribe$1 == null) {
            return;
        }
        Map concurrentHashMap = (Map) ((ConcurrentHashMap) this.LJ).get(str);
        if (concurrentHashMap == null) {
            concurrentHashMap = new ConcurrentHashMap();
            ((ConcurrentHashMap) this.LJ).put(str, concurrentHashMap);
        }
        concurrentHashMap.put(Integer.valueOf(i), gameResDownloaderNew$subscribe$1);
    }

    public final C19536111Oq LJIIJJI(int i, String str, GameResDownloaderNew$subscribe$1 gameResDownloaderNew$subscribe$1) {
        C19536111Oq c19536111Oq = (C19536111Oq) ((ConcurrentHashMap) this.LJFF).get(str);
        if (c19536111Oq == null) {
            c19536111Oq = new C19536111Oq(this);
            ((ConcurrentHashMap) this.LJFF).put(str, c19536111Oq);
        }
        if (gameResDownloaderNew$subscribe$1 != null) {
            ((ConcurrentHashMap) c19536111Oq.LIZ).put(Integer.valueOf(i), gameResDownloaderNew$subscribe$1);
        }
        return c19536111Oq;
    }

    public static void LJIILJJIL(Map map, C11PW c11pw, int i) {
        Iterator it = map.entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC19536711Ow interfaceC19536711Ow = (InterfaceC19536711Ow) ((Map.Entry) it.next()).getValue();
            if (interfaceC19536711Ow != null) {
                if (i != -3) {
                    if (i != -2) {
                        if (i != -1) {
                            if (i == 4) {
                                interfaceC19536711Ow.LJI(c11pw, LJIIL(c11pw));
                            }
                        } else {
                            interfaceC19536711Ow.LIZIZ(c11pw);
                        }
                    } else {
                        interfaceC19536711Ow.LJ(c11pw, LJIIL(c11pw));
                    }
                } else {
                    interfaceC19536711Ow.LJIIIIZZ(c11pw);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIJJLI(org.json.JSONObject r6, com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo r7, boolean r8) {
        /*
            r5 = this;
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            r2 = 0
            if (r0 == 0) goto Ld9
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r1 = r0.getDownloadUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L16
            return r2
        L16:
            r5.LIZLLL(r1, r6)
            java.lang.String r4 = "/"
            if (r8 == 0) goto La6
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = ".apk.tp"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto L72
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto L72
        L50:
            r2 = 1
        L51:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "removeTaskAndFile "
            r1.append(r0)
            if (r2 == 0) goto L6f
            java.lang.String r0 = r3.getAbsolutePath()
        L60:
            r1.append(r0)
            java.lang.String r0 = " removeSuc:"
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r2
        L6f:
            java.lang.String r0 = ""
            goto L60
        L72:
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = ".tp"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto Ld6
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto Ld6
            goto L50
        La6:
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getPath()
            r1.append(r0)
            r1.append(r4)
            com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo r0 = r7.getDownloadInfo()
            java.lang.String r0 = r0.getPkgFileName()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.<init>(r0)
            boolean r0 = r3.exists()
            if (r0 == 0) goto Ld6
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r3)
            if (r0 == 0) goto Ld6
            goto L50
        Ld6:
            r3 = 0
            goto L51
        Ld9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536211Or.LJIJJLI(org.json.JSONObject, com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo, boolean):boolean");
    }

    public final void LJJI(String str, int i, C11PW c11pw) {
        JSONObject jSONObject;
        C11LO.LIZ("GFileDownloader", "updateGameResInfo 更新游戏资源下载状态 md5 = " + str + ", downloadStatus = " + i);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (((ConcurrentHashMap) this.LIZLLL).size() == 0) {
            Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).getAll();
            if (all != null && all.size() != 0) {
                try {
                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                    while (it.hasNext()) {
                        GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = LJIJI(new JSONObject(String.valueOf(it.next().getValue())));
                        String md5 = "";
                        if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null) {
                            md5 = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getMd5();
                        }
                        if (!TextUtils.isEmpty(md5)) {
                            ((ConcurrentHashMap) this.LIZLLL).put(md5, gResourceDownloadFinishInfoLJIJI);
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "ugares4i", "java/lang/Throwable", ProfileManager.VERSION);
                    C11LO.LIZIZ("GFileDownloader", "updateGameResInfo 更新内存中游戏资源下载状态失败: ", th);
                }
            } else {
                C11LO.LIZ("GFileDownloader", "updateGameResInfo 内存为空, sp 也为空, 不进行更新");
                return;
            }
        }
        for (String str2 : ((ConcurrentHashMap) this.LIZLLL).keySet()) {
            GResourceDownloadFinishInfo gResourceDownloadFinishInfo = (GResourceDownloadFinishInfo) ((ConcurrentHashMap) this.LIZLLL).get(str2);
            if (str2.equals(str) && gResourceDownloadFinishInfo != null && i != gResourceDownloadFinishInfo.getDownloadStatus()) {
                int downloadStatus = gResourceDownloadFinishInfo.getDownloadStatus();
                if (c11pw != null && (jSONObject = c11pw.LJIIJJI) != null) {
                    if (downloadStatus == -2 && i == 4) {
                        C11P0.LIZ(c11pw.LJFF, "pre_click_continue", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                } else {
                    C11LO.LIZ("GFileDownloader", "handleContinueEvent shortInfo 为空 不上报继续下载埋点");
                }
                gResourceDownloadFinishInfo.setDownloadStatus(i);
                ((ConcurrentHashMap) this.LIZLLL).put(str, gResourceDownloadFinishInfo);
                C11NI.LIZLLL(str, LJI(gResourceDownloadFinishInfo));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x01e8, code lost:
    
        r1 = new java.util.ArrayList();
        r1.add(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01f1, code lost:
    
        if (r14 != (-3)) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01ff, code lost:
    
        if (((java.lang.Boolean) LJIILLIIL(r15, r1).first).booleanValue() == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x023f, code lost:
    
        LIZIZ(r10, r2, r22);
        X.C11LO.LIZ("GFileDownloader", "checkAction 抖音已下载资源文件, downloadUrl = " + r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0258, code lost:
    
        if (r23 != 2) goto L91;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x025a, code lost:
    
        LJIJ(1, 0, LJIILIIL(r2));
        X.C11P0.LIZ(1, "pre_fail_start", com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r21));
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x026a, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x026b, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(org.json.JSONObject r21, com.bytedance.android.gamecp.business.GameResDownloaderNew$subscribe$1 r22, int r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 621
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19536211Or.LJ(org.json.JSONObject, com.bytedance.android.gamecp.business.GameResDownloaderNew$subscribe$1, int):boolean");
    }

    public final void LJIJJ(String str, JSONObject jSONObject, int i, GameResDownloaderNew$subscribe$1 gameResDownloaderNew$subscribe$1) {
        final C11UI c11uiLJFF = (C11UI) ((ConcurrentHashMap) this.LIZJ).get(str);
        if (c11uiLJFF == null && (c11uiLJFF = LJFF(jSONObject)) != null) {
            ((ConcurrentHashMap) this.LIZJ).put(str, c11uiLJFF);
        }
        final C19536111Oq c19536111OqLJIIJJI = LJIIJJI(i, str, gameResDownloaderNew$subscribe$1);
        final C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11NV.LIZ());
        final int iHashCode = hashCode();
        c19550511UeLIZLLL.getClass();
        C11UO.LIZ(new Runnable() { // from class: X.11Ov
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws NoSuchAlgorithmException {
                c19550511UeLIZLLL.LIZIZ.LIZIZ(null, iHashCode, c19536111OqLJIIJJI, c11uiLJFF);
            }
        });
    }
}
