package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.business.orderdownload.order.constant.GameOrderConstant$RESERVE_TYPE;
import com.bytedance.android.gamecp.business.orderdownload.order.model.GameCustomOrderItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11OR, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11OR {
    public static int LIZ(C11OX c11ox) {
        boolean z;
        List<DownloadInfo> unCompletedDownloadInfosWithMimeType;
        C11XA c11xaLJI;
        List<DownloadInfo> downloadingDownloadInfosWithMimeType;
        C11XA c11xaLJI2;
        IDownloadOuterService iDownloadOuterServiceP;
        Pair<Boolean, String> pairLJLJJI;
        InterfaceC19549911Ty interfaceC19549911Ty;
        if (C11ZL.LJJIFFI(c11ox.LJFF)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doOrderDownloadCheck: orderId = ");
            sb.append(c11ox.LIZIZ);
            sb.append(",has isInstalledApp");
            C11LO.LJ(StringBuilderCache.release(sb));
            return 2;
        }
        C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(C11NV.LIZ());
        String str = c11ox.LJFF.LJIIJ;
        C19550011Tz c19550011Tz = c19550511UeLIZLLL.LIZIZ;
        c19550011Tz.getClass();
        String strLJIIJ = C19550011Tz.LJIIJ(str);
        if (!TextUtils.isEmpty(strLJIIJ) && (interfaceC19549911Ty = (InterfaceC19549911Ty) ((ConcurrentHashMap) c19550011Tz.LIZJ).get(strLJIIJ)) != null && interfaceC19549911Ty.isDownloadStarted()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doOrderDownloadCheck: orderId = ");
            sb2.append(c11ox.LIZIZ);
            sb2.append(",has start Download");
            C11LO.LJ(StringBuilderCache.release(sb2));
            return 3;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("doOrderDownloadCheck: orderId = ");
        sb3.append(c11ox.LIZIZ);
        sb3.append(",reserveType=");
        sb3.append(c11ox.LJFF());
        C11LO.LJ(StringBuilderCache.release(sb3));
        if (c11ox.LJFF()) {
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService != null && (iDownloadOuterServiceP = iGameCPService.p()) != null && (pairLJLJJI = iDownloadOuterServiceP.LJLJJI(C11NV.LIZ(), c11ox.LJII, false)) != null && pairLJLJJI.getFirst().booleanValue()) {
                return 6;
            }
            ArrayList arrayList = new ArrayList();
            C19550511Ue.LIZLLL(C11NV.LIZ()).getClass();
            ArrayList arrayList2 = new ArrayList();
            Context contextLIZ = C11XO.LIZ();
            if (contextLIZ != null && (downloadingDownloadInfosWithMimeType = AppDownloader.getInstance().getDownloadingDownloadInfosWithMimeType(contextLIZ)) != null && downloadingDownloadInfosWithMimeType.size() != 0) {
                for (DownloadInfo downloadInfo : downloadingDownloadInfosWithMimeType) {
                    if (DownloadStatus.isDownloading(downloadInfo.getStatus()) && (c11xaLJI2 = C11MF.LIZ.LJI(downloadInfo)) != null) {
                        arrayList2.add(c11xaLJI2.LIZ);
                    }
                }
            }
            arrayList.addAll(arrayList2);
            C19550511Ue.LIZLLL(C11NV.LIZ()).getClass();
            ArrayList arrayList3 = new ArrayList();
            if (C11XO.LIZ() != null && (unCompletedDownloadInfosWithMimeType = Downloader.getInstance(C11XO.LIZ()).getUnCompletedDownloadInfosWithMimeType(DownloadConstants.MIME_APK)) != null && unCompletedDownloadInfosWithMimeType.size() != 0) {
                for (DownloadInfo downloadInfo2 : unCompletedDownloadInfosWithMimeType) {
                    if (-2 == downloadInfo2.getStatus() && (c11xaLJI = C11MF.LIZ.LJI(downloadInfo2)) != null) {
                        arrayList3.add(c11xaLJI.LIZ);
                    }
                }
            }
            arrayList.addAll(arrayList3);
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C11UM c11um = (C11UM) it.next();
                    if (c11um != null && c11um.getExtra() != null && c11ox.LJFF.LJIIIZ.optString("unified_game_id", "").equals(c11um.getExtra().optString("unified_game_id", ""))) {
                        if (c11ox.LJFF.LJJI <= c11um.getVersionCode()) {
                            return 3;
                        }
                        JSONObject extra = c11um.getExtra();
                        if (extra != null && extra.optInt("reserve_type", GameOrderConstant$RESERVE_TYPE.ORDER_DOWNLOAD.getType()) == GameOrderConstant$RESERVE_TYPE.ORDER_UPDATE.getType()) {
                            final C19550511Ue c19550511UeLIZLLL2 = C19550511Ue.LIZLLL(C11NV.LIZ());
                            final String downloadUrl = c11um.getDownloadUrl();
                            c19550511UeLIZLLL2.getClass();
                            C11UO.LIZ(new Runnable() { // from class: X.11OT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c19550511UeLIZLLL2.LIZIZ.LIZJ(downloadUrl, false, null);
                                }
                            });
                        }
                        return 1;
                    }
                }
            }
        }
        return 1;
    }

    public static boolean LIZIZ(String str, boolean z, C11OM c11om) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_g_order_download", 0);
        if (!sharedPreferences.contains(str)) {
            return false;
        }
        GameCustomOrderItem gameCustomOrderItemLIZIZ = GameCustomOrderItem.LIZIZ(String.valueOf(sharedPreferences.getString(str, "")));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("game_name", gameCustomOrderItemLIZIZ.LJIIJJI);
            jSONObject.putOpt("game_id", gameCustomOrderItemLIZIZ.LIZJ);
            jSONObject.putOpt("is_new_order_data", Boolean.valueOf(z));
            jSONObject.putOpt("reserve_type", Integer.valueOf(c11om.LIZLLL));
            jSONObject.putOpt("promote_scene", Integer.valueOf(c11om.LIZIZ));
            jSONObject.putOpt("client_timestamp", Long.valueOf(System.currentTimeMillis()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.orderdownload.ord.ut.GameOrderDownloaderUtils", "gcan1ordext1j", "java/lang/Exception", ProfileManager.VERSION);
            C11LO.LIZ("GAppOrderDownloaderUtils", "getCancelOrderExtJson exception = " + e);
        }
        C11OW.LJFF("game_cancel_order", jSONObject, null);
        sharedPreferences.edit().remove(str).apply();
        return true;
    }
}
