package X;

import O.O;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadFinishInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* renamed from: X.11Oo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19535911Oo {
    public static final /* synthetic */ int LIZ = 0;

    public static GResourceDownloadFinishInfo LIZ(com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo gResourceDownloadFinishInfo) {
        String md5;
        Long size;
        String pkgFileName;
        String downloadUrl;
        List<String> backupUrl;
        String startToastMsg = null;
        if (gResourceDownloadFinishInfo == null) {
            return null;
        }
        GResourceDownloadInfo downloadInfo = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo != null) {
            md5 = downloadInfo.getMd5();
        } else {
            md5 = null;
        }
        GResourceDownloadInfo downloadInfo2 = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo2 != null) {
            size = downloadInfo2.getSize();
        } else {
            size = null;
        }
        GResourceDownloadInfo downloadInfo3 = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo3 != null) {
            pkgFileName = downloadInfo3.getPkgFileName();
        } else {
            pkgFileName = null;
        }
        GResourceDownloadInfo downloadInfo4 = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo4 != null) {
            downloadUrl = downloadInfo4.getDownloadUrl();
        } else {
            downloadUrl = null;
        }
        GResourceDownloadInfo downloadInfo5 = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo5 != null) {
            backupUrl = downloadInfo5.getBackupUrl();
        } else {
            backupUrl = null;
        }
        GResourceDownloadInfo downloadInfo6 = gResourceDownloadFinishInfo.getDownloadInfo();
        if (downloadInfo6 != null) {
            startToastMsg = downloadInfo6.getStartToastMsg();
        }
        return new GResourceDownloadFinishInfo(gResourceDownloadFinishInfo.getDownloadFromType(), gResourceDownloadFinishInfo.getPath(), gResourceDownloadFinishInfo.getGameId(), gResourceDownloadFinishInfo.getDownloadStatus(), new com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo(md5, size, pkgFileName, downloadUrl, backupUrl, startToastMsg), gResourceDownloadFinishInfo.getGamePackageName(), gResourceDownloadFinishInfo.getGameName(), gResourceDownloadFinishInfo.getOnlyWifi(), gResourceDownloadFinishInfo.getToken(), gResourceDownloadFinishInfo.getUserId());
    }

    public static void LIZIZ(String str) {
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            C19536211Or c19536211OrLJIIJ = C19536211Or.LJIIJ();
            c19536211OrLJIIJ.getClass();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && all.size() != 0 && !TextUtils.isEmpty(str)) {
                try {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        JSONObject jSONObject = new JSONObject(String.valueOf(entry.getValue()));
                        com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = C19536211Or.LJIJI(jSONObject);
                        if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null && str.equals(gResourceDownloadFinishInfoLJIJI.getGamePackageName())) {
                            boolean zLJIJJLI = c19536211OrLJIIJ.LJIJJLI(jSONObject, gResourceDownloadFinishInfoLJIJI, false);
                            ((ConcurrentHashMap) c19536211OrLJIIJ.LIZLLL).remove(jSONObject.optString("md5"));
                            if (zLJIJJLI) {
                                sharedPreferences.edit().remove(entry.getKey()).apply();
                                C19536211Or.LJIL(gResourceDownloadFinishInfoLJIJI, false);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "remalres4dowta", "java/lang/Throwable", ProfileManager.VERSION);
                    C11LO.LIZIZ("GFileDownloader", "removeAllResDownloadTask e:", th);
                    return;
                }
            }
            C11LO.LIZ("GFileDownloader", "getDownloadedInfo 内存为空, sp 也为空, 返回为空");
            return;
        }
        GameCenterBase.LJIIIIZZ().getClass();
        C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
        c19536311OsLJIIIIZZ.getClass();
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0);
        Map<String, ?> all2 = sharedPreferences2.getAll();
        if (all2 != null && all2.size() != 0 && !TextUtils.isEmpty(str)) {
            try {
                for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                    JSONObject jSONObject2 = new JSONObject(String.valueOf(entry2.getValue()));
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = C19536311Os.LJIILLIIL(jSONObject2);
                    if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null && str.equals(gResourceDownloadFinishInfoLJIILLIIL.getGamePackageName())) {
                        boolean zLJIJ = c19536311OsLJIIIIZZ.LJIJ(jSONObject2, gResourceDownloadFinishInfoLJIILLIIL, false);
                        ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LIZLLL).remove(jSONObject2.optString("md5"));
                        if (zLJIJ) {
                            sharedPreferences2.edit().remove(entry2.getKey()).apply();
                            C19536311Os.LJIJI(gResourceDownloadFinishInfoLJIILLIIL, false);
                            return;
                        }
                        return;
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.gam1.ba.pre1.gf", "remalres4dowta", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(List list, boolean z) {
        if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
            C19536211Or c19536211OrLJIIJ = C19536211Or.LJIIJ();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0);
            Map<String, ?> all = sharedPreferences.getAll();
            if (list != null && !list.isEmpty() && all != null && all.size() != 0) {
                try {
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        JSONObject jSONObject = new JSONObject(String.valueOf(entry.getValue()));
                        com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIJI = C19536211Or.LJIJI(jSONObject);
                        if (gResourceDownloadFinishInfoLJIJI.getDownloadInfo() != null) {
                            String pkgFileName = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getPkgFileName();
                            String downloadUrl = gResourceDownloadFinishInfoLJIJI.getDownloadInfo().getDownloadUrl();
                            new StringBuilder();
                            C11LO.LIZ("GFileDownloader", O.C("移除下载任务与文件，fileName：", pkgFileName, ",url:", downloadUrl));
                            if (list.contains(pkgFileName)) {
                                ((ConcurrentHashMap) c19536211OrLJIIJ.LIZLLL).remove(jSONObject.optString("md5"));
                                if (c19536211OrLJIIJ.LJIJJLI(jSONObject, gResourceDownloadFinishInfoLJIJI, z)) {
                                    if (!z) {
                                        sharedPreferences.edit().remove(entry.getKey()).apply();
                                    }
                                    C19536211Or.LJIL(gResourceDownloadFinishInfoLJIJI, z);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "remres4dowtabfinam1", "java/lang/Throwable", ProfileManager.VERSION);
                    C11LO.LIZIZ("GFileDownloader", "removeResDownloadTaskByFileNames e:", th);
                    return;
                }
            }
            C11LO.LIZ("GFileDownloader", "getDownloadedInfo 内存为空, sp 也为空, 返回为空");
            return;
        }
        GameCenterBase.LJIIIIZZ();
        C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
        SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0);
        Map<String, ?> all2 = sharedPreferences2.getAll();
        if (list != null && !list.isEmpty() && all2 != null && all2.size() != 0) {
            try {
                for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                    JSONObject jSONObject2 = new JSONObject(String.valueOf(entry2.getValue()));
                    GResourceDownloadFinishInfo gResourceDownloadFinishInfoLJIILLIIL = C19536311Os.LJIILLIIL(jSONObject2);
                    if (gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo() != null) {
                        String pkgFileName2 = gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getPkgFileName();
                        gResourceDownloadFinishInfoLJIILLIIL.getDownloadInfo().getDownloadUrl();
                        if (list.contains(pkgFileName2)) {
                            boolean zLJIJ = c19536311OsLJIIIIZZ.LJIJ(jSONObject2, gResourceDownloadFinishInfoLJIILLIIL, z);
                            ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LIZLLL).remove(jSONObject2.optString("md5"));
                            if (zLJIJ) {
                                if (!z) {
                                    sharedPreferences2.edit().remove(entry2.getKey()).apply();
                                }
                                C19536311Os.LJIJI(gResourceDownloadFinishInfoLJIILLIIL, z);
                                return;
                            }
                            return;
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.gam1.ba.pre1.gf", "remres4dowtabfinam1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }
}
