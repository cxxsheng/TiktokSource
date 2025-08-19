package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.GameCenterLog;
import com.bytedance.gamecenter.base.NetworkUtils$NetworkType;
import com.bytedance.gamecenter.base.OrderDownloadInfoTrigger;
import com.bytedance.gamecenter.base.TriggerType;
import com.bytedance.gamecenter.base.order.preres.GGameResItem;
import com.bytedance.gamecenter.base.order.preres.GResDownloadFlag;
import com.bytedance.gamecenter.base.order.preres.GResStatus;
import com.bytedance.gamecenter.base.order.preres.GResType;
import com.bytedance.gamecenter.base.order.preres.GResourceDownloadInfo;
import com.bytedance.gamecenter.base.order.preres.GResourceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.download.AdDownloadModel;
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

/* renamed from: X.11Ol, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19535611Ol {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C11OY item) {
        boolean z;
        List<GResourceDownloadInfo> downloadList;
        List<GResourceDownloadInfo> downloadList2;
        Map<String, ?> all;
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
                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_order_game_online", 0);
                GResourceInfo gResourceInfo2 = item.LJIIJ;
                if (gResourceInfo2 != null) {
                    GGameResItem gGameResItem = new GGameResItem(item.LJIIIIZZ, gResourceInfo2, false);
                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                    String str2 = item.LIZIZ;
                    String strLIZ = C0PKN.LIZ(gGameResItem);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("handleGameOnline save gameResItem:");
                    sb.append(strLIZ);
                    StringBuilderCache.release(sb);
                    editorEdit.putString(str2, strLIZ).apply();
                    GResourceInfo resourceInfo = gGameResItem.getResourceInfo();
                    if (resourceInfo != null && (downloadList2 = resourceInfo.getDownloadList()) != null && (true ^ downloadList2.isEmpty())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("doRemoveResDownloadByResItem 执行清理操作 downloadUrl:");
                        sb2.append(downloadList2.get(0).getDownloadUrl());
                        StringBuilderCache.release(sb2);
                        C19536311Os c19536311OsLJIIIIZZ = C19536311Os.LJIIIIZZ();
                        String md5 = downloadList2.get(0).getMd5();
                        String packageName = item.LJFF.getPackageName();
                        c19536311OsLJIIIIZZ.getClass();
                        if (!TextUtils.isEmpty(md5) && !TextUtils.isEmpty(packageName) && (all = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_game_res_download_info", 0).getAll()) != null && all.size() != 0) {
                            try {
                                Iterator<Map.Entry<String, ?>> it = all.entrySet().iterator();
                                while (it.hasNext()) {
                                    JSONObject jSONObject = new JSONObject(String.valueOf(it.next().getValue()));
                                    String strOptString = jSONObject.optString("md5");
                                    if (md5.equals(strOptString)) {
                                        if (!TextUtils.isEmpty(jSONObject.optString(Constants.PACKAGE_NAME))) {
                                            break;
                                        }
                                        jSONObject.putOpt(Constants.PACKAGE_NAME, packageName);
                                        ((ConcurrentHashMap) c19536311OsLJIIIIZZ.LIZLLL).put(strOptString, C19536311Os.LJIILLIIL(jSONObject));
                                        C11NH.LIZLLL(md5, jSONObject);
                                    }
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.gam1.ba.pre1.gf", "ugares4i", "java/lang/Throwable", ProfileManager.VERSION);
                                if (GameCenterLog.LIZ) {
                                    Log.getStackTraceString(th);
                                }
                            }
                        }
                    }
                }
                LJFF(item);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleGameOnline shelvedTime:");
        sb3.append(item.LJIIIIZZ);
        StringBuilderCache.release(sb3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0111 A[Catch: all -> 0x0182, PHI: r6
      0x0111: PHI (r6v4 boolean) = (r6v3 boolean), (r6v7 boolean) binds: [B:27:0x0106, B:29:0x010f] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0182, blocks: (B:15:0x005f, B:16:0x0067, B:18:0x006d, B:20:0x008a, B:22:0x0098, B:24:0x00d6, B:26:0x00df, B:28:0x0108, B:30:0x0111, B:32:0x013f, B:34:0x0148, B:36:0x0176), top: B:43:0x005f }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0148 A[Catch: all -> 0x0182, PHI: r6
      0x0148: PHI (r6v5 boolean) = (r6v4 boolean), (r6v6 boolean) binds: [B:31:0x013d, B:33:0x0146] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0182, blocks: (B:15:0x005f, B:16:0x0067, B:18:0x006d, B:20:0x008a, B:22:0x0098, B:24:0x00d6, B:26:0x00df, B:28:0x0108, B:30:0x0111, B:32:0x013f, B:34:0x0148, B:36:0x0176), top: B:43:0x005f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.gamecenter.base.order.preres.GGameResItem r8) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19535611Ol.LJ(com.bytedance.gamecenter.base.order.preres.GGameResItem):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00e5 A[Catch: all -> 0x013d, PHI: r4 r5
      0x00e5: PHI (r4v3 boolean) = (r4v6 boolean), (r4v7 boolean) binds: [B:31:0x00e3, B:27:0x00bb] A[DONT_GENERATE, DONT_INLINE]
      0x00e5: PHI (r5v2 java.io.File) = (r5v4 java.io.File), (r5v1 java.io.File) binds: [B:31:0x00e3, B:27:0x00bb] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x013d, blocks: (B:15:0x0042, B:16:0x004a, B:18:0x0050, B:20:0x006d, B:22:0x007b, B:24:0x0085, B:26:0x00b7, B:28:0x00bd, B:30:0x00df, B:33:0x00eb, B:36:0x00f6, B:38:0x00fc, B:32:0x00e5), top: B:51:0x0042 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C11OY r12) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19535611Ol.LJFF(X.11OY):void");
    }

    public static boolean LIZ(C11OY c11oy, C11OP c11op) {
        List<String> md5List;
        List<String> md5List2;
        GResourceInfo gResourceInfo = c11op.LJI;
        if (gResourceInfo != null) {
            md5List = gResourceInfo.getMd5List();
        } else {
            md5List = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUpdate 本地存储的md5 列表：");
        sb.append(md5List);
        StringBuilderCache.release(sb);
        GResourceInfo gResourceInfo2 = c11oy.LJIIJ;
        if (gResourceInfo2 != null && (md5List2 = gResourceInfo2.getMd5List()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("下发的md5 列表：");
            sb2.append(md5List);
            StringBuilderCache.release(sb2);
            for (Object obj : md5List2) {
                if (md5List != null && !md5List.contains(obj)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL(GGameResItem gGameResItem, boolean z) {
        String str;
        List<GResourceDownloadInfo> downloadList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        GResourceInfo resourceInfo = gGameResItem.getResourceInfo();
        if (resourceInfo != null) {
            linkedHashMap.put("res_status", resourceInfo.getResourceStatus());
            linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, resourceInfo.getPath());
        }
        GResourceInfo resourceInfo2 = gGameResItem.getResourceInfo();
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
        linkedHashMap.put("online_time", Long.valueOf(gGameResItem.getShelvedTime() * 1000));
        linkedHashMap.put("cur_time", Long.valueOf(System.currentTimeMillis()));
        C11P1.LIZIZ(linkedHashMap);
    }

    public static void LIZJ(SharedPreferences.Editor editor, C11OY item, C11OP orderItem, JSONObject serverJson) {
        Integer resourceStatus;
        Integer resourceStatus2;
        GResourceInfo gResourceInfo;
        List<GResourceDownloadInfo> downloadList;
        List<GResourceDownloadInfo> downloadList2;
        String absolutePath;
        List<GResourceDownloadInfo> downloadList3;
        String name;
        List<String> otherPathList;
        boolean z;
        NetworkUtils$NetworkType networkUtils$NetworkType;
        long jLongValue;
        long jLongValue2;
        Long resourceOnlineTime;
        Long resourceOnlineTime2;
        Intrinsics.checkNotNullParameter(editor, "editor");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(orderItem, "orderItem");
        Intrinsics.checkNotNullParameter(serverJson, "serverJson");
        if (!C19533711Ns.LJIIIZ() || !orderItem.LJ() || item.LJIIJ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResResponse item.resStatus");
        GResourceInfo gResourceInfo2 = item.LJIIJ;
        if (gResourceInfo2 != null) {
            resourceStatus = gResourceInfo2.getResourceStatus();
        } else {
            resourceStatus = null;
        }
        sb.append(resourceStatus);
        sb.append(", 资源下载状态");
        sb.append(0);
        StringBuilderCache.release(sb);
        GResourceInfo gResourceInfo3 = item.LJIIJ;
        if (gResourceInfo3 != null) {
            resourceStatus2 = gResourceInfo3.getResourceStatus();
        } else {
            resourceStatus2 = null;
        }
        int status = GResStatus.NOT_STARTED.getStatus();
        if (resourceStatus2 != null && resourceStatus2.intValue() == status) {
            if (!LIZ(item, orderItem) && orderItem.LJII != GResDownloadFlag.NOT_START.getFlag()) {
                return;
            }
            GResourceInfo gResourceInfo4 = item.LJIIJ;
            if (gResourceInfo4 != null && (resourceOnlineTime2 = gResourceInfo4.getResourceOnlineTime()) != null) {
                jLongValue = resourceOnlineTime2.longValue();
            } else {
                jLongValue = 0;
            }
            GResourceInfo gResourceInfo5 = orderItem.LJI;
            if (gResourceInfo5 != null && (resourceOnlineTime = gResourceInfo5.getResourceOnlineTime()) != null) {
                jLongValue2 = resourceOnlineTime.longValue();
            } else {
                jLongValue2 = 0;
            }
            if (jLongValue != 0) {
                if (jLongValue2 != jLongValue) {
                    if (gResourceInfo5 != null) {
                        gResourceInfo5.setResourceOnlineTime(Long.valueOf(jLongValue));
                    }
                    OrderDownloadInfoTrigger.INSTANCE.startCheck(jLongValue * 1000, orderItem.getKey(), TriggerType.RES);
                } else if (jLongValue < System.currentTimeMillis() / 1000 && gResourceInfo5 != null) {
                    gResourceInfo5.setResourceOnlineTime(0L);
                }
            }
            orderItem.LJI = gResourceInfo4;
            editor.putString(item.LIZJ(), orderItem.toString());
            return;
        }
        int status2 = GResStatus.ON_LINE.getStatus();
        if (resourceStatus2 != null && resourceStatus2.intValue() == status2) {
            GResourceInfo gResourceInfo6 = item.LJIIJ;
            if (gResourceInfo6 == null || (downloadList2 = gResourceInfo6.getDownloadList()) == null || downloadList2.isEmpty()) {
                return;
            }
            if (!LIZ(item, orderItem) && orderItem.LJII == GResDownloadFlag.START_DOWNLOAD.getFlag()) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("handleResOnline 处理资源上线, 是否已触发过下载");
            sb2.append(orderItem.LJII);
            sb2.append(" game : ");
            sb2.append(item.LIZLLL);
            StringBuilderCache.release(sb2);
            OrderDownloadInfoTrigger.INSTANCE.stopAlarmCheck(item.LIZIZ, TriggerType.RES);
            GResourceInfo gResourceInfo7 = item.LJIIJ;
            if (gResourceInfo7 == null) {
                return;
            }
            Integer resourceType = gResourceInfo7.getResourceType();
            int type = GResType.RES_TYPE_TENCENT.getType();
            if (resourceType == null || resourceType.intValue() != type) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.putOpt("action_type", 3);
            jSONObject2.putOpt("type", 1);
            GResourceInfo gResourceInfo8 = item.LJIIJ;
            if (gResourceInfo8 == null || (absolutePath = gResourceInfo8.getPath()) == null) {
                absolutePath = DownloadDirUtils.getExternalFilesDir(C11NB.LIZ(), false).getAbsolutePath();
            }
            jSONObject2.putOpt("save_path", absolutePath);
            GResourceInfo gResourceInfo9 = item.LJIIJ;
            if (gResourceInfo9 != null) {
                downloadList3 = gResourceInfo9.getDownloadList();
            } else {
                downloadList3 = null;
            }
            String str = item.LIZLLL;
            if (str != null && str.length() != 0) {
                name = item.LIZLLL;
            } else {
                AdDownloadModel adDownloadModel = item.LJFF;
                if (adDownloadModel != null) {
                    name = adDownloadModel.getName();
                } else {
                    name = null;
                }
            }
            if (downloadList3 != null) {
                gResourceDownloadInfo = null;
                for (GResourceDownloadInfo gResourceDownloadInfo : downloadList3) {
                    jSONObject2.putOpt("md5", gResourceDownloadInfo.getMd5());
                    jSONObject2.putOpt("size", gResourceDownloadInfo.getSize());
                    jSONObject2.putOpt("game_name", name);
                    jSONObject2.putOpt("pkg", gResourceDownloadInfo.getPkgFileName());
                    jSONObject2.putOpt("user_id", item.LJIIIZ);
                    jSONObject2.putOpt("only_wifi", Boolean.TRUE);
                    jSONObject2.putOpt("game_id", item.LIZIZ);
                    jSONObject2.putOpt("download_url", gResourceDownloadInfo.getDownloadUrl());
                    AdDownloadModel adDownloadModel2 = item.LJFF;
                    if (adDownloadModel2 != null) {
                        jSONObject2.putOpt(Constants.PACKAGE_NAME, adDownloadModel2.getPackageName());
                    }
                    jSONObject2.putOpt("start_toast", gResourceDownloadInfo.getStartToastMsg());
                }
            } else {
                gResourceDownloadInfo = null;
            }
            GResourceInfo gResourceInfo10 = item.LJIIJ;
            if (gResourceInfo10 != null) {
                otherPathList = gResourceInfo10.getOtherPathList();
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
            jSONObject2.putOpt("other_path", jSONArray);
            jSONObject.putOpt("download_info", jSONObject2);
            GameCenterBase.LJIIIIZZ().LJIIJJI(C11NB.LIZ(), jSONObject, null, null);
            if (gResourceDownloadInfo != null && C19536311Os.LJIIIIZZ().LJFF(gResourceDownloadInfo.getMd5()) != null) {
                C11P1.LIZ(5, "pre_fail_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                z = true;
            } else {
                z = false;
            }
            if (item.LIZJ == 1) {
                C11P1.LIZ(6, "pre_fail_start", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } else if (!z) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                Context contextLIZ = C11NB.LIZ();
                try {
                    NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) contextLIZ.getSystemService("connectivity"));
                    if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null && networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                        int type2 = networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.getType();
                        if (1 == type2) {
                            networkUtils$NetworkType = NetworkUtils$NetworkType.WIFI;
                        } else if (type2 == 0) {
                            switch (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet_getNetworkType((TelephonyManager) contextLIZ.getSystemService("phone"))) {
                                case 1:
                                case 2:
                                case 4:
                                case 7:
                                case 11:
                                    networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE_2G;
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
                                    networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE_3G;
                                    break;
                                case 13:
                                    networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE_4G;
                                    break;
                                default:
                                    networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE;
                                    break;
                            }
                        } else {
                            networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE;
                        }
                    } else {
                        networkUtils$NetworkType = NetworkUtils$NetworkType.NONE;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.gam1.ba.net4", "gnetty", "java/lang/Throwable", ProfileManager.VERSION);
                    networkUtils$NetworkType = NetworkUtils$NetworkType.MOBILE;
                }
                if (NetworkUtils$NetworkType.MOBILE_2G == networkUtils$NetworkType || NetworkUtils$NetworkType.MOBILE_3G == networkUtils$NetworkType || NetworkUtils$NetworkType.MOBILE_4G == networkUtils$NetworkType || NetworkUtils$NetworkType.MOBILE == networkUtils$NetworkType) {
                    C11P1.LIZ(4, "pre_fail_start", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                }
                if (!GameCenterBase.LJIIIIZZ().LIZ(C11NB.LIZ(), jSONObject, null)) {
                    return;
                }
            }
            orderItem.LJII = GResDownloadFlag.START_DOWNLOAD.getFlag();
            orderItem.LJI = item.LJIIJ;
            editor.putString(item.LIZJ(), orderItem.toString());
            return;
        }
        int status3 = GResStatus.OFF_LINE.getStatus();
        if (resourceStatus2 == null || resourceStatus2.intValue() != status3 || (gResourceInfo = item.LJIIJ) == null || (downloadList = gResourceInfo.getDownloadList()) == null || downloadList.isEmpty()) {
            return;
        }
        int i = orderItem.LJII;
        GResDownloadFlag gResDownloadFlag = GResDownloadFlag.DOWNLOAD_OFFLINE;
        if (i == gResDownloadFlag.getFlag()) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("handleResOffline 是否已触发过下载");
        sb3.append(orderItem.LJII);
        StringBuilderCache.release(sb3);
        OrderDownloadInfoTrigger.INSTANCE.stopAlarmCheck(item.LIZIZ, TriggerType.RES);
        orderItem.LJII = gResDownloadFlag.getFlag();
        orderItem.LJI = item.LJIIJ;
        editor.putString(item.LIZJ(), orderItem.toString());
        LJFF(item);
    }
}
