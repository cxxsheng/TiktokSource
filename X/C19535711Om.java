package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResDownloadFlag;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResStatus;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResType;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceDownloadInfo;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GResourceInfo;
import com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GameResItem;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.android.gamecp.business.orderdownload.order.multistrategy.TriggerType;
import com.bytedance.android.gamecp.business.orderdownload.utils.GameOrderNetworkUtils$NetworkType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11Om, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19535711Om {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C11OX item) {
        boolean z;
        List<GResourceDownloadInfo> downloadList;
        List<GResourceDownloadInfo> downloadList2;
        Intrinsics.checkNotNullParameter(item, "item");
        String str = item.LIZIZ;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && item.LJIIIIZZ > 0) {
            GResourceInfo gResourceInfo = item.LJIIJ;
            if (gResourceInfo != null && (downloadList = gResourceInfo.getDownloadList()) != null && !downloadList.isEmpty()) {
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_order_game_online", 0);
                GResourceInfo gResourceInfo2 = item.LJIIJ;
                if (gResourceInfo2 != null) {
                    GameResItem gameResItem = new GameResItem(item.LJIIIIZZ, gResourceInfo2, false);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    String str2 = item.LIZIZ;
                    String strLIZ = C11ME.LIZ(gameResItem);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleGameOnline save gameResItem:");
                    sb.append(strLIZ);
                    C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb));
                    editorEdit.putString(str2, strLIZ).apply();
                    GResourceInfo resourceInfo = gameResItem.getResourceInfo();
                    if (resourceInfo != null && (downloadList2 = resourceInfo.getDownloadList()) != null && (true ^ downloadList2.isEmpty())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doRemoveResDownloadByResItem 执行清理操作 downloadUrl:");
                        sb2.append(downloadList2.get(0).getDownloadUrl());
                        C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb2));
                        C19536211Or c19536211OrLJIIJ = C19536211Or.LJIIJ();
                        String md5 = downloadList2.get(0).getMd5();
                        String str3 = item.LJFF.LJFF;
                        c19536211OrLJIIJ.getClass();
                        C11LO.LIZ("GFileDownloader", "updateGameResInfo 更新游戏资源下载状态 md5 = " + md5 + ", packageName = " + str3);
                        if (!TextUtils.isEmpty(md5) && !TextUtils.isEmpty(str3)) {
                            Map<String, ?> all = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).getAll();
                            if (all != null && all.size() != 0) {
                                try {
                                    Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                                    while (it.hasNext()) {
                                        JSONObject jSONObject = new JSONObject(String.valueOf(it.next().getValue()));
                                        String strOptString = jSONObject.optString("md5");
                                        if (md5.equals(strOptString)) {
                                            String strOptString2 = jSONObject.optString(Constants.PACKAGE_NAME);
                                            C11LO.LIZ("GFileDownloader", "updateGameResInfo localPackageName = " + strOptString + ", localPackageName = " + strOptString2);
                                            if (!TextUtils.isEmpty(strOptString2)) {
                                                break;
                                            }
                                            jSONObject.putOpt(Constants.PACKAGE_NAME, str3);
                                            ((ConcurrentHashMap) c19536211OrLJIIJ.LIZLLL).put(strOptString, C19536211Or.LJIJI(jSONObject));
                                            C11NI.LIZLLL(md5, jSONObject);
                                        }
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.gameresource.pre1.GameFileDownloader", "ugares4i", "java/lang/Throwable", ProfileManager.VERSION);
                                    C11LO.LIZIZ("GFileDownloader", "updateGameResInfo 更新内存中游戏资源下载状态失败: ", th);
                                }
                            } else {
                                C11LO.LIZ("GFileDownloader", "updateGameResInfo 内存为空, sp 也为空, 不进行更新");
                            }
                        }
                    }
                }
                LJFF(item);
                return;
            }
            C11LO.LIZ("GPreDownloadRes", "handleGameOnline 无资源信息下发，return");
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleGameOnline shelvedTime:");
        sb3.append(item.LJIIIIZZ);
        C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb3));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011d A[Catch: all -> 0x019b, PHI: r3 r4
      0x011d: PHI (r3v4 boolean) = (r3v7 boolean), (r3v8 boolean) binds: [B:31:0x011b, B:27:0x00e7] A[DONT_GENERATE, DONT_INLINE]
      0x011d: PHI (r4v3 java.io.File) = (r4v5 java.io.File), (r4v2 java.io.File) binds: [B:31:0x011b, B:27:0x00e7] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x019b, blocks: (B:15:0x004e, B:16:0x0056, B:18:0x005c, B:20:0x0079, B:22:0x009b, B:24:0x00a5, B:26:0x00e3, B:28:0x00e9, B:30:0x0117, B:33:0x0123, B:36:0x0154, B:38:0x015a, B:32:0x011d), top: B:53:0x004e }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C11OX r13) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19535711Om.LJFF(X.11OX):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0158 A[Catch: all -> 0x01ec, PHI: r8
      0x0158: PHI (r8v4 boolean) = (r8v3 boolean), (r8v7 boolean) binds: [B:30:0x013a, B:32:0x0156] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01ec, blocks: (B:15:0x0067, B:16:0x006f, B:18:0x0075, B:20:0x0092, B:22:0x00b4, B:29:0x0113, B:31:0x013c, B:33:0x0158, B:35:0x0186, B:37:0x01a2, B:39:0x01d0, B:27:0x00f7), top: B:47:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01a2 A[Catch: all -> 0x01ec, PHI: r8
      0x01a2: PHI (r8v5 boolean) = (r8v4 boolean), (r8v6 boolean) binds: [B:34:0x0184, B:36:0x01a0] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x01ec, blocks: (B:15:0x0067, B:16:0x006f, B:18:0x0075, B:20:0x0092, B:22:0x00b4, B:29:0x0113, B:31:0x013c, B:33:0x0158, B:35:0x0186, B:37:0x01a2, B:39:0x01d0, B:27:0x00f7), top: B:47:0x0067 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GameResItem r10) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19535711Om.LJ(com.bytedance.android.gamecp.business.orderdownload.gameresource.preres.GameResItem):boolean");
    }

    public static boolean LIZ(C11OX c11ox, GameCustomOrderItem gameCustomOrderItem) {
        List<String> md5List;
        List<String> md5List2;
        GResourceInfo gResourceInfo = gameCustomOrderItem.LJIILJJIL;
        if (gResourceInfo != null) {
            md5List = gResourceInfo.getMd5List();
        } else {
            md5List = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpdate 本地存储的md5 列表：");
        sb.append(md5List);
        C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb));
        GResourceInfo gResourceInfo2 = c11ox.LJIIJ;
        if (gResourceInfo2 != null && (md5List2 = gResourceInfo2.getMd5List()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("下发的md5 列表：");
            sb2.append(md5List);
            C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb2));
            for (Object obj : md5List2) {
                if (md5List != null && !md5List.contains(obj)) {
                    C11LO.LIZ("GPreDownloadRes", "checkUpdate true 文件更新，重新下载");
                    return true;
                }
            }
        }
        C11LO.LIZ("GPreDownloadRes", "checkUpdate true 文件无更新");
        return false;
    }

    public static void LIZLLL(GameResItem gameResItem, boolean z) {
        String str;
        List<GResourceDownloadInfo> downloadList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GResourceInfo resourceInfo = gameResItem.getResourceInfo();
        if (resourceInfo != null) {
            linkedHashMap.put("res_status", resourceInfo.getResourceStatus());
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, resourceInfo.getPath());
        }
        GResourceInfo resourceInfo2 = gameResItem.getResourceInfo();
        if (resourceInfo2 != null && (downloadList = resourceInfo2.getDownloadList()) != null && (!downloadList.isEmpty())) {
            GResourceDownloadInfo gResourceDownloadInfo = downloadList.get(0);
            linkedHashMap.put("download_url", gResourceDownloadInfo.getDownloadUrl());
            linkedHashMap.put("md5", gResourceDownloadInfo.getMd5());
            linkedHashMap.put("file_name", gResourceDownloadInfo.getPkgFileName());
        }
        if (z) {
            str = "14_day";
        } else {
            str = "7_day";
        }
        linkedHashMap.put("expired_type", str);
        linkedHashMap.put("online_time", Long.valueOf(gameResItem.getShelvedTime() * 1000));
        linkedHashMap.put("cur_time", Long.valueOf(System.currentTimeMillis()));
        C11P0.LIZIZ(linkedHashMap);
    }

    public static void LIZJ(SharedPreferences.Editor editor, C11OX item, GameCustomOrderItem orderItem, JSONObject serverJson) {
        Integer resourceStatus;
        Integer resourceStatus2;
        List<GResourceDownloadInfo> downloadList;
        List<GResourceDownloadInfo> downloadList2;
        String absolutePath;
        List<GResourceDownloadInfo> downloadList3;
        String str;
        List<String> otherPathList;
        boolean z;
        GameOrderNetworkUtils$NetworkType gameOrderNetworkUtils$NetworkType;
        long jLongValue;
        long jLongValue2;
        Long resourceOnlineTime;
        Long resourceOnlineTime2;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderItem, "orderItem");
        Intrinsics.checkNotNullParameter(serverJson, "serverJson");
        if (!C19533811Nt.LJIIIZ()) {
            C11LO.LIZ("GPreDownloadRes", "handleResResponse 对照组，return");
            return;
        }
        if (!orderItem.LJ()) {
            C11LO.LIZ("GPreDownloadRes", "handleResResponse 非联运 return");
            return;
        }
        if (item.LJIIJ == null) {
            C11LO.LIZ("GPreDownloadRes", "handleResResponse 无资源信息下发，return");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResResponse item.resStatus");
        GResourceInfo gResourceInfo = item.LJIIJ;
        if (gResourceInfo != null) {
            resourceStatus = gResourceInfo.getResourceStatus();
        } else {
            resourceStatus = null;
        }
        sb.append(resourceStatus);
        sb.append(", 资源下载状态");
        sb.append(0);
        C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb));
        GResourceInfo gResourceInfo2 = item.LJIIJ;
        if (gResourceInfo2 != null) {
            resourceStatus2 = gResourceInfo2.getResourceStatus();
        } else {
            resourceStatus2 = null;
        }
        int status = GResStatus.NOT_STARTED.getStatus();
        if (resourceStatus2 != null && resourceStatus2.intValue() == status) {
            if (!LIZ(item, orderItem) && orderItem.LJIILL != GResDownloadFlag.NOT_START.getFlag()) {
                C11LO.LIZ("GPreDownloadRes", "已触发下载，return");
                return;
            }
            GResourceInfo gResourceInfo3 = item.LJIIJ;
            if (gResourceInfo3 != null && (resourceOnlineTime2 = gResourceInfo3.getResourceOnlineTime()) != null) {
                jLongValue = resourceOnlineTime2.longValue();
            } else {
                jLongValue = 0;
            }
            GResourceInfo gResourceInfo4 = orderItem.LJIILJJIL;
            if (gResourceInfo4 != null && (resourceOnlineTime = gResourceInfo4.getResourceOnlineTime()) != null) {
                jLongValue2 = resourceOnlineTime.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLongValue != 0) {
                if (jLongValue2 != jLongValue) {
                    if (gResourceInfo4 != null) {
                        gResourceInfo4.setResourceOnlineTime(Long.valueOf(jLongValue));
                    }
                    C11LO.LIZ("GPreDownloadRes", "资源还未上线, 上架时间不为空且与本地保存时间不同, 需要更新并触发下载");
                    C19584311d0.a.LIZJ(jLongValue * 1000, orderItem.LIZ(), TriggerType.RES);
                } else if (jLongValue < System.currentTimeMillis() / 1000) {
                    if (gResourceInfo4 != null) {
                        gResourceInfo4.setResourceOnlineTime(0L);
                    }
                    C11LO.LIZ("GPreDownloadRes", "资源是预约期, 上架时间小于当前时间, 不合法，置为0");
                }
            }
            orderItem.LJIILJJIL = gResourceInfo3;
            editor.putString(item.LIZLLL(), orderItem.toString());
            return;
        }
        int status2 = GResStatus.ON_LINE.getStatus();
        if (resourceStatus2 != null && resourceStatus2.intValue() == status2) {
            GResourceInfo gResourceInfo5 = item.LJIIJ;
            if (gResourceInfo5 != null && (downloadList2 = gResourceInfo5.getDownloadList()) != null && !downloadList2.isEmpty()) {
                if (!LIZ(item, orderItem) && orderItem.LJIILL == GResDownloadFlag.START_DOWNLOAD.getFlag()) {
                    C11LO.LIZ("GPreDownloadRes", "handleResOnline 已触发下载，return");
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handleResOnline 处理资源上线, 是否已触发过下载");
                sb2.append(orderItem.LJIILL);
                sb2.append(" game : ");
                sb2.append(item.LIZLLL);
                C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb2));
                C19584311d0.a.LIZLLL(item.LIZIZ, TriggerType.RES);
                GResourceInfo gResourceInfo6 = item.LJIIJ;
                if (gResourceInfo6 == null) {
                    return;
                }
                Integer resourceType = gResourceInfo6.getResourceType();
                int type = GResType.RES_TYPE_TENCENT.getType();
                if (resourceType == null || resourceType.intValue() != type) {
                    return;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("type", 1);
                GResourceInfo gResourceInfo7 = item.LJIIJ;
                if (gResourceInfo7 == null || (absolutePath = gResourceInfo7.getPath()) == null) {
                    absolutePath = DownloadDirUtils.getExternalFilesDir(C11NV.LIZ(), false).getAbsolutePath();
                }
                jSONObject.putOpt("save_path", absolutePath);
                GResourceInfo gResourceInfo8 = item.LJIIJ;
                if (gResourceInfo8 != null) {
                    downloadList3 = gResourceInfo8.getDownloadList();
                } else {
                    downloadList3 = null;
                }
                String str2 = item.LIZLLL;
                if (str2 != null && str2.length() != 0) {
                    str = item.LIZLLL;
                } else {
                    C11UI c11ui = item.LJFF;
                    if (c11ui != null) {
                        str = c11ui.LJIILIIL;
                    } else {
                        str = null;
                    }
                }
                if (downloadList3 != null) {
                    gResourceDownloadInfo = null;
                    for (GResourceDownloadInfo gResourceDownloadInfo : downloadList3) {
                        jSONObject.putOpt("md5", gResourceDownloadInfo.getMd5());
                        jSONObject.putOpt("size", gResourceDownloadInfo.getSize());
                        jSONObject.putOpt("game_name", str);
                        jSONObject.putOpt("pkg", gResourceDownloadInfo.getPkgFileName());
                        jSONObject.putOpt("user_id", item.LJIIIZ);
                        jSONObject.putOpt("only_wifi", Boolean.TRUE);
                        jSONObject.putOpt("game_id", item.LIZIZ);
                        jSONObject.putOpt("download_url", gResourceDownloadInfo.getDownloadUrl());
                        C11UI c11ui2 = item.LJFF;
                        if (c11ui2 != null) {
                            jSONObject.putOpt(Constants.PACKAGE_NAME, c11ui2.LJFF);
                        }
                        jSONObject.putOpt("start_toast", gResourceDownloadInfo.getStartToastMsg());
                    }
                } else {
                    gResourceDownloadInfo = null;
                }
                GResourceInfo gResourceInfo9 = item.LJIIJ;
                if (gResourceInfo9 != null) {
                    otherPathList = gResourceInfo9.getOtherPathList();
                } else {
                    otherPathList = null;
                }
                JSONArray jSONArray = new JSONArray();
                if (otherPathList != null) {
                    Iterator<T> it = otherPathList.iterator();
                    while (it.hasNext()) {
                        jSONArray.put(it.next());
                    }
                }
                jSONObject.putOpt("other_path", jSONArray);
                C19536211Or.LJIIJ().LIZJ(jSONObject, null);
                if (gResourceDownloadInfo != null && C19536211Or.LJIIJ().LJII(gResourceDownloadInfo.getMd5()) != null) {
                    C11LO.LIZ("GPreDownloadRes", "魔方已经触发了下载，预约链路无须再次触发 ");
                    C11P0.LIZ(5, "pre_fail_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    z = true;
                } else {
                    z = false;
                }
                if (item.LIZJ == 1) {
                    C11LO.LIZ("GPreDownloadRes", "游戏已上架，预约链路无须再次触发 ");
                    C11P0.LIZ(6, "pre_fail_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                } else if (!z) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    Context contextLIZ = C11NV.LIZ();
                    try {
                        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) contextLIZ.getSystemService("connectivity"));
                        if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                            int type2 = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                            if (1 == type2) {
                                gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.WIFI;
                            } else if (type2 == 0) {
                                switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) contextLIZ.getSystemService("phone"))) {
                                    case 1:
                                    case 2:
                                    case 4:
                                    case 7:
                                    case 11:
                                        gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE_2G;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 12:
                                    case 14:
                                    case 15:
                                        gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE_3G;
                                        break;
                                    case 13:
                                        gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE_4G;
                                        break;
                                    default:
                                        gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE;
                                        break;
                                }
                            } else {
                                gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE;
                            }
                        } else {
                            gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.NONE;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.orderdownload.ut.GameOrderNetworkUtils", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
                        gameOrderNetworkUtils$NetworkType = GameOrderNetworkUtils$NetworkType.MOBILE;
                    }
                    if (GameOrderNetworkUtils$NetworkType.MOBILE_2G == gameOrderNetworkUtils$NetworkType || GameOrderNetworkUtils$NetworkType.MOBILE_3G == gameOrderNetworkUtils$NetworkType || GameOrderNetworkUtils$NetworkType.MOBILE_4G == gameOrderNetworkUtils$NetworkType || GameOrderNetworkUtils$NetworkType.MOBILE == gameOrderNetworkUtils$NetworkType) {
                        C11P0.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                    if (!C19536211Or.LJIIJ().LIZ(jSONObject)) {
                        return;
                    }
                }
                orderItem.LJIILL = GResDownloadFlag.START_DOWNLOAD.getFlag();
                orderItem.LJIILJJIL = item.LJIIJ;
                editor.putString(item.LIZLLL(), orderItem.toString());
                return;
            }
            C11LO.LIZ("GPreDownloadRes", "handleResOnline downloadList 为空 return");
            return;
        }
        int status3 = GResStatus.OFF_LINE.getStatus();
        if (resourceStatus2 == null || resourceStatus2.intValue() != status3) {
            return;
        }
        GResourceInfo gResourceInfo10 = item.LJIIJ;
        if (gResourceInfo10 != null && (downloadList = gResourceInfo10.getDownloadList()) != null && !downloadList.isEmpty()) {
            int i = orderItem.LJIILL;
            GResDownloadFlag gResDownloadFlag = GResDownloadFlag.DOWNLOAD_OFFLINE;
            if (i == gResDownloadFlag.getFlag()) {
                C11LO.LIZ("GPreDownloadRes", "已触发下线，return");
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("handleResOffline 是否已触发过下载");
            sb3.append(orderItem.LJIILL);
            C11LO.LIZ("GPreDownloadRes", StringBuilderCache.release(sb3));
            C19584311d0.a.LIZLLL(item.LIZIZ, TriggerType.RES);
            orderItem.LJIILL = gResDownloadFlag.getFlag();
            orderItem.LJIILJJIL = item.LJIIJ;
            editor.putString(item.LIZLLL(), orderItem.toString());
            LJFF(item);
            return;
        }
        C11LO.LIZ("GPreDownloadRes", "handleResOffline downloadList 为空 return");
    }
}
