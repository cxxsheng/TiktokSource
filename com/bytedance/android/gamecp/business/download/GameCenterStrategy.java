package com.bytedance.android.gamecp.business.download;

import X.C0BIP;
import X.C11NN;
import X.C11NO;
import X.C11NP;
import X.C11NQ;
import X.C11OZ;
import X.C11QM;
import X.C11QV;
import X.C11RP;
import X.C11S0;
import X.C11S1;
import X.C11T2;
import X.C11TD;
import X.C11TE;
import X.C11TO;
import X.C11U6;
import X.C19540711Qk;
import X.C19542011Qx;
import X.C19543711Ro;
import X.C19545211Sd;
import X.C19597111f4;
import X.C407040Fqt;
import X.C646030PFm;
import X.InterfaceC19528811Lv;
import X.InterfaceC19530911Mq;
import X.InterfaceC19541411Qr;
import X.InterfaceC19606011gV;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.InstalledFinishData;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressOpt;
import com.bytedance.android.gamecp.business.compress.AirCompressReport;
import com.bytedance.android.gamecp.business.download.multichannel.DownloadActionInterceptor;
import com.bytedance.android.gamecp.business.download.multichannel.LaunchType;
import com.bytedance.android.gamecp.common.download.GameCenterDownloader;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS158S0400000_39;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS72S0301000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCenterStrategy implements InterfaceC19541411Qr {
    public final GameCenterDownloader LIZ = new GameCenterDownloader();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(3));

    public static Pair LJ(C19545211Sd c19545211Sd) throws JSONException {
        JSONObject jSONObjectOptJSONObject;
        DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
        JSONObject jSONObjectLIZLLL = DownloadInfoFactory.LIZLLL(c19545211Sd);
        JSONObject jSONObjectLIZJ = DownloadInfoFactory.LIZJ(c19545211Sd);
        Integer value = C407040Fqt.LIZ.getValue();
        if (value != null && value.intValue() == 1 && Intrinsics.areEqual(jSONObjectLIZJ.optString("gamecp_biz_type"), "star") && c19545211Sd != null && !TextUtils.isEmpty(c19545211Sd.LJJLIIIJJIZ) && c19545211Sd.LJJLIIIJILLIZJL != 0 && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("download_info")) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c19545211Sd.LJJLIIIJJIZ);
            sb.append('_');
            sb.append(c19545211Sd.LJJLIIIJILLIZJL);
            sb.append(".apk");
            jSONObjectOptJSONObject.put("file_name", StringBuilderCache.release(sb));
        }
        return new Pair(jSONObjectLIZLLL, jSONObjectLIZJ);
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZ(Context context, C19545211Sd downloadInfo) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Pair pairLJ = LJ(downloadInfo);
        GameCenterDownloader gameCenterDownloader = this.LIZ;
        JSONObject params = (JSONObject) pairLJ.getFirst();
        JSONObject extra = (JSONObject) pairLJ.getSecond();
        gameCenterDownloader.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C11NQ.LIZJ(context);
        GameCenterDownloader.LIZIZ(context, params, extra);
        if (C11NN.LIZ(params)) {
            C11NQ.LIZIZ(params);
            C11NQ.LIZ(context, params);
            C11NP c11npLJIIIIZZ = HostProxy.getHostService().getLiveService().LJIIIIZZ();
            if (c11npLJIIIIZZ != null) {
                c11npLJIIIIZZ.cancelDownload(context, params, extra);
                return;
            }
            return;
        }
        GameCenterBase gameCenterBaseLJIIIIZZ = GameCenterBase.LJIIIIZZ();
        gameCenterBaseLJIIIIZZ.getClass();
        if (params.optInt("action_type") != 0) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = params.optJSONObject("download_info");
        GameCenterBase.LIZIZ(jSONObjectOptJSONObject, extra);
        C11OZ c11oz = gameCenterBaseLJIIIIZZ.LJII;
        if (c11oz == null) {
            return;
        }
        c11oz.LIZ(context, jSONObjectOptJSONObject);
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZIZ(Context context, C19545211Sd downloadInfo) throws JSONException {
        int iHashCode;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Pair pairLJ = LJ(downloadInfo);
        GameCenterDownloader gameCenterDownloader = this.LIZ;
        JSONObject params = (JSONObject) pairLJ.getFirst();
        JSONObject extra = (JSONObject) pairLJ.getSecond();
        gameCenterDownloader.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C11NQ.LIZJ(context);
        GameCenterDownloader.LIZIZ(context, params, extra);
        if (C11NN.LIZ(params)) {
            C11NQ.LIZIZ(params);
            C11NQ.LIZ(context, params);
            C11NP c11npLJIIIIZZ = HostProxy.getHostService().getLiveService().LJIIIIZZ();
            if (c11npLJIIIIZZ != null) {
                c11npLJIIIIZZ.unSubscribe(context, params, extra);
            }
        } else {
            GameCenterBase.LJIIIIZZ().LJIIL(context, params, extra);
        }
        String str = downloadInfo.LJIIJ;
        if (str != null) {
            C19543711Ro.LIZ.remove(str);
        }
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        String str2 = downloadInfo.LJIIJ;
        Integer num = downloadInfo.LJIJI;
        if (num != null) {
            iHashCode = num.intValue();
        } else {
            iHashCode = hashCode();
        }
        AirCompressManager.LJJJJ(str2, iHashCode);
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZJ(final Context context, C19545211Sd downloadInfo) throws JSONException {
        String strOptString;
        LaunchType launchType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadInfo?.downloadStatus:");
        sb.append(downloadInfo.LJJZZIII);
        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb));
        if (downloadInfo.LJJZZIII == 0) {
            downloadInfo.LJLJJLL.LJIIL = System.currentTimeMillis();
            C11TO c11to = C11TO.LIZ;
            String str = downloadInfo.LJJLIIIJLLLLLLLZ;
            long j = downloadInfo.LJLJJLL.LJIIL;
            c11to.getClass();
            C11TO.LJ(j, str, false);
            boolean z = C19597111f4.LIZ;
            C19597111f4.LIZJ(downloadInfo.LJIIL, downloadInfo.LJIIIIZZ, downloadInfo.LJIIZILJ, downloadInfo.LJIIJ);
        }
        final Pair pairLJ = LJ(downloadInfo);
        C11T2.LIZIZ(downloadInfo);
        JSONObject jSONObjectOptJSONObject = ((JSONObject) pairLJ.getFirst()).optJSONObject("download_info");
        String str2 = "";
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("task_group", "")) == null) {
            strOptString = "";
        }
        C11S0 c11s0 = C11S0.LIZ;
        String str3 = downloadInfo.LJJLIIIJJIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = downloadInfo.LJFF;
        if (str4 != null) {
            str2 = str4;
        }
        C11S0.LIZJ(strOptString, new C11S1(str3, strOptString, str2, (JSONObject) pairLJ.getSecond(), Intrinsics.areEqual(downloadInfo.LJIILIIL, "cloud_game"), downloadInfo.LJJLL, downloadInfo.LIZ, downloadInfo.LJIJ));
        if (downloadInfo.LJLJL.LIZIZ && downloadInfo.LJJZZIII == 6 && C19543711Ro.LIZIZ(context, downloadInfo)) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            C11QM c11qmLJII = C19543711Ro.LJII(context, downloadInfo);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("获取最近安装安装的渠道包: cost time ");
            sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
            sb2.append(" latestPkg");
            sb2.append(c11qmLJII);
            GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb2));
            if (c11qmLJII.LIZ()) {
                InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
                Map<String, Object> mapLJIILIIL = hostRouteOutCertDataService.LJIILIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) pairLJ.getSecond()), "open_game");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("全渠道包注入流量海关 :");
                sb3.append(mapLJIILIIL);
                GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb3));
                hostRouteOutCertDataService.LJIJ(mapLJIILIIL, null);
                if (TextUtils.isEmpty(c11qmLJII.LIZ)) {
                    C0BIP.LIZ(context, c11qmLJII.LIZIZ.LIZ);
                    launchType = LaunchType.NO_SCHEMA;
                } else {
                    Uri uri = Uri.parse(c11qmLJII.LIZ);
                    Intent intent = new Intent();
                    intent.setData(uri);
                    if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                        intent.addFlags(268435456);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                        launchType = LaunchType.SCHEMA_SCHEMA;
                    } else {
                        C0BIP.LIZ(context, c11qmLJII.LIZIZ.LIZ);
                        launchType = LaunchType.SCHEMA_PACKAGE;
                    }
                }
                c11s0.onOpenEvent(strOptString, c11qmLJII.LIZIZ.LIZ, launchType);
                return;
            }
        }
        if (!downloadInfo.LJLJL.LIZJ) {
            GameCenterDownloader gameCenterDownloader = this.LIZ;
            JSONObject jSONObject = (JSONObject) pairLJ.getFirst();
            JSONObject jSONObject2 = (JSONObject) pairLJ.getSecond();
            gameCenterDownloader.getClass();
            GameCenterDownloader.LIZ(context, jSONObject, jSONObject2);
            return;
        }
        DownloadActionInterceptor.LIZJ(downloadInfo, false, new Runnable() { // from class: X.11NT
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                GameCenterDownloader gameCenterDownloader2 = this.a.LIZ;
                Context context2 = context;
                JSONObject first = pairLJ.getFirst();
                JSONObject second = pairLJ.getSecond();
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZ(context2, first, second);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.gamecp.business.download.GameCenterStrategy$doSubscribe$1] */
    /* JADX WARN: Type inference failed for: r8v0, types: [X.11QW] */
    @Override // X.InterfaceC19541411Qr
    public final void LIZLLL(Context context, final C19545211Sd downloadInfo, final C11QV listener) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通过RoomContext获取：");
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        JSONObject jSONObjectOptJSONObject = null;
        if (interfaceC19606011gV != null) {
            numValueOf = Integer.valueOf(interfaceC19606011gV.getAllChannelInstallEnable());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb));
        if (downloadInfo.LJLJL.LIZIZ && C19543711Ro.LIZIZ(context, downloadInfo) && C19543711Ro.LIZ(context, downloadInfo.LIZ, downloadInfo)) {
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS183S0101000_39(listener, 6, 1));
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS72S0301000_39(downloadInfo, 6, listener, new InstalledFinishData(true, C19543711Ro.LJI(context, downloadInfo)), 0));
            LIZ(context, downloadInfo);
            return;
        }
        final ?? r8 = new C11QV() { // from class: X.11QW
            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onCancel() {
                listener.onCancel();
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onReady() {
                listener.onReady();
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onUpdate() {
                listener.onUpdate();
            }

            @Override // X.C11QV
            public final void onDownloadStart() {
                IGameDownloadListener iGameDownloadListener = listener;
                if (iGameDownloadListener instanceof C11QV) {
                    ((C11QV) iGameDownloadListener).onDownloadStart();
                }
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJIJJ(int i) {
                listener.LJIJJ(i);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJI(String str) {
                listener.LJJI(str);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LLJJ(int i) {
                listener.LLJJ(i);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void R(int i) {
                listener.R(i);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onError(int i) {
                listener.onError(i);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIIJ(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                listener.LJJLIIIIJ(progressData);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void LJJLIIIJJI(ProgressData progressData) {
                Intrinsics.checkNotNullParameter(progressData, "progressData");
                listener.LJJLIIIJJI(progressData);
            }

            @Override // com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener
            public final void onInstalled(InstalledFinishData installedFinishData) {
                Intrinsics.checkNotNullParameter(installedFinishData, "installedFinishData");
                listener.onInstalled(installedFinishData);
            }
        };
        final Context applicationContext = context.getApplicationContext();
        Pair pairLJ = LJ(downloadInfo);
        LruCache<String, String> lruCache = C11TE.LIZ;
        C11TE.LIZ(downloadInfo.LJIIJ, downloadInfo.LJJLIIIJJIZ, "Subscribe");
        final GameCenterDownloader gameCenterDownloader = this.LIZ;
        JSONObject params = (JSONObject) pairLJ.getFirst();
        JSONObject extra = (JSONObject) pairLJ.getSecond();
        final ?? r2 = new C11NO() { // from class: com.bytedance.android.gamecp.business.download.GameCenterStrategy$doSubscribe$1
            @Override // X.C11NO
            public final void LIZ(final GameDownloadInfo gameDownloadInfo) {
                int iHashCode;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("status:");
                sb2.append(gameDownloadInfo.getStatus());
                sb2.append(", totalBytes:");
                sb2.append(gameDownloadInfo.getTotalBytes());
                sb2.append(", currentBytes:");
                sb2.append(gameDownloadInfo.getCurrentBytes());
                sb2.append(", realCurrentBytes:");
                sb2.append(gameDownloadInfo.getRealCurrentBytes());
                sb2.append(", downloadTime:");
                sb2.append(gameDownloadInfo.getDownloadTime());
                sb2.append(", fileName:");
                sb2.append(gameDownloadInfo.getFileName());
                sb2.append(", failStatus:");
                sb2.append(gameDownloadInfo.getFailStatus());
                sb2.append(", onlyWifi:");
                sb2.append(gameDownloadInfo.getOnlyWifi());
                sb2.append(", token:");
                sb2.append(downloadInfo.LJIJI);
                sb2.append(", page:");
                sb2.append(downloadInfo.LJFF);
                GameCPLogger.LIZJ("GameCenterStrategy", StringBuilderCache.release(sb2));
                C19545211Sd downloadInfo2 = downloadInfo;
                Intrinsics.checkNotNullParameter(downloadInfo2, "downloadInfo");
                C19542011Qx c19542011Qx = downloadInfo2.LJLJJLL;
                long downloadId = gameDownloadInfo.getDownloadId();
                gameDownloadInfo.getStatus();
                long totalBytes = gameDownloadInfo.getTotalBytes();
                gameDownloadInfo.getCurrentBytes();
                String fileName = gameDownloadInfo.getFileName();
                gameDownloadInfo.getFailStatus();
                gameDownloadInfo.getOnlyWifi();
                gameDownloadInfo.getDownloadTime();
                gameDownloadInfo.getRealPercent();
                c19542011Qx.LIZ = new C11RP(downloadId, totalBytes, fileName, gameDownloadInfo.getRealCurrentBytes(), gameDownloadInfo.getCallScene(), gameDownloadInfo.getExtra(), gameDownloadInfo.getDownloadUrl());
                downloadInfo2.LJLJJLL.LIZIZ = gameDownloadInfo.getTotalBytes();
                downloadInfo2.LJLJJLL.LIZJ = gameDownloadInfo.getRealCurrentBytes();
                long downloadTime = gameDownloadInfo.getDownloadTime();
                if (downloadTime > 0) {
                    downloadInfo2.LJLJJLL.LJIILIIL = downloadTime;
                }
                if (gameDownloadInfo.getStatus() != 14) {
                    GameCenterStrategy gameCenterStrategy = this;
                    int status = gameDownloadInfo.getStatus();
                    C11QV c11qv = r8;
                    gameCenterStrategy.getClass();
                    UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS183S0101000_39(c11qv, status, 1));
                }
                switch (gameDownloadInfo.getStatus()) {
                    case 0:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 4));
                        break;
                    case 1:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 5));
                        if (!C11TD.LJ(gameDownloadInfo.getExtra())) {
                            GameCPLogger.LIZ("GameCenterStrategy", "下载中 调用还原");
                            ExecutorService executorService = (ExecutorService) this.LIZIZ.getValue();
                            final C19545211Sd c19545211Sd = downloadInfo;
                            executorService.submit(new Runnable() { // from class: X.11QZ
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() throws JSONException {
                                    Lazy lazy = AirCompressOpt.LIZ;
                                    AirCompressOpt.LJI(c19545211Sd.LJLJJLL.LIZ);
                                }
                            });
                            break;
                        }
                        break;
                    case 2:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS158S0400000_39(downloadInfo, gameDownloadInfo, r8, this, 1));
                        break;
                    case 3:
                        AirCompressReport airCompressReport = AirCompressReport.LIZ;
                        AirCompressReport.LJIIIZ(downloadInfo.LJLJJLL.LIZ);
                        boolean zLJ = C11TD.LJ(gameDownloadInfo.getExtra());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("下载完成，是否是增量更新任务:");
                        sb3.append(zLJ);
                        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb3));
                        if (zLJ) {
                            AirCompressManager airCompressManager = AirCompressManager.LIZ;
                            if (AirCompressManager.LJJIIJ(null, gameDownloadInfo.getFileName())) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("下载完成，注册增量合成回调，gameId:");
                                sb4.append(downloadInfo.LJIIJ);
                                sb4.append(", fileName:");
                                sb4.append(gameDownloadInfo.getFileName());
                                GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb4));
                                C19545211Sd c19545211Sd2 = downloadInfo;
                                String str = c19545211Sd2.LJIIJ;
                                Integer num = c19545211Sd2.LJIJI;
                                if (num != null) {
                                    iHashCode = num.intValue();
                                } else {
                                    iHashCode = hashCode();
                                }
                                final C19545211Sd c19545211Sd3 = downloadInfo;
                                final C11QV c11qv2 = r8;
                                AirCompressManager.LJJIJIL(str, iHashCode, new IAirCompressListener() { // from class: com.bytedance.android.gamecp.business.download.GameCenterStrategy$doSubscribe$1$downloadStateChange$6
                                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                    public final void onAirCompressFailed() {
                                        GameCPLogger.LIZ("GameCenterStrategy", "onAirCompressFailed");
                                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd3, gameDownloadInfo, c11qv2, 7));
                                    }

                                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                    public final void LIZ(int i) {
                                        StringBuilder sb5 = StringBuilderCache.get();
                                        sb5.append("onAirCompressSuccess checkSumAndChannelInfoErrno:");
                                        sb5.append(i);
                                        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb5));
                                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd3, c11qv2, gameDownloadInfo, 8));
                                    }

                                    @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                    public final void LIZIZ(double d) {
                                        try {
                                            c19545211Sd3.LJJZZIII = 1;
                                            float f = 99;
                                            long jCurrentTimeMillis = System.currentTimeMillis();
                                            ProgressData progressDataLIZLLL = C11U6.LIZLLL(gameDownloadInfo.getCurrentBytes(), gameDownloadInfo.getRealCurrentBytes(), gameDownloadInfo.getTotalBytes(), c19545211Sd3, gameDownloadInfo.getExtra());
                                            c19545211Sd3.LJLJJLL.LIZLLL = gameDownloadInfo.getRealCurrentBytes();
                                            C19542011Qx c19542011Qx2 = c19545211Sd3.LJLJJLL;
                                            c19542011Qx2.LJ = jCurrentTimeMillis;
                                            c19542011Qx2.LJIIJ = progressDataLIZLLL;
                                            progressDataLIZLLL.setDisguisedProgress((int) ((C11TD.LIZIZ() * f) + (f * (1 - C11TD.LIZIZ()) * (d / 100.0d))));
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("onAirCompressProgress 还原进度:");
                                            sb5.append(d);
                                            sb5.append(" , 实际展示进度:");
                                            sb5.append(progressDataLIZLLL.getDisguisedProgress());
                                            sb5.append(" currentBytes:");
                                            sb5.append(gameDownloadInfo.getCurrentBytes());
                                            sb5.append(" realCurrentBytes:");
                                            sb5.append(gameDownloadInfo.getRealCurrentBytes());
                                            GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb5));
                                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(c11qv2, progressDataLIZLLL, 12));
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.do.GameCenterStrategy$doSubscribe$1$downloadStateChange$6", "onAirCompressProgress", "java/lang/Exception", ProfileManager.VERSION);
                                            StringBuilder sb6 = StringBuilderCache.get();
                                            sb6.append("onAirCompressProgress:");
                                            sb6.append(Log.getStackTraceString(e));
                                            GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb6));
                                        }
                                    }
                                });
                                break;
                            }
                        }
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 6));
                        break;
                    case 4:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 2));
                        C19540711Qk.LJFF(downloadInfo);
                        break;
                    case 5:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 9));
                        if (!C11TD.LJ(gameDownloadInfo.getExtra())) {
                            ExecutorService executorService2 = (ExecutorService) this.LIZIZ.getValue();
                            final C19545211Sd c19545211Sd4 = downloadInfo;
                            executorService2.submit(new Runnable() { // from class: X.11Qb
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Lazy lazy = AirCompressOpt.LIZ;
                                    AirCompressOpt.LIZIZ(c19545211Sd4.LJLJJLL.LIZ, 5);
                                }
                            });
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("下载失败 错误码 ");
                        sb5.append(gameDownloadInfo.getFailStatus());
                        GameCPLogger.LIZJ("GameCenterStrategy", StringBuilderCache.release(sb5));
                        if (gameDownloadInfo.getFailStatus() == 1004) {
                            C19540711Qk.LIZ.LIZIZ(applicationContext, downloadInfo);
                            break;
                        }
                        break;
                    case 6:
                        GameCenterStrategy gameCenterStrategy2 = this;
                        C19545211Sd c19545211Sd5 = downloadInfo;
                        int status2 = gameDownloadInfo.getStatus();
                        C11QV c11qv3 = r8;
                        InstalledFinishData installedFinishData = new InstalledFinishData(false, null);
                        gameCenterStrategy2.getClass();
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS72S0301000_39(c19545211Sd5, status2, c11qv3, installedFinishData, 0));
                        break;
                    case 7:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 10));
                        break;
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                    default:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(downloadInfo, gameDownloadInfo, r8, 3));
                        break;
                    case 12:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(gameDownloadInfo, r8, 11));
                        break;
                    case 13:
                        r8.R(gameDownloadInfo.getFailStatus());
                        break;
                    case 14:
                        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(r8, 49));
                        break;
                }
            }
        };
        gameCenterDownloader.getClass();
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C11NQ.LIZJ(context);
        GameCenterDownloader.LIZIZ(context, params, extra);
        if (C11NN.LIZ(params)) {
            C11NQ.LIZIZ(params);
            C11NQ.LIZ(context, params);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("商业化广告下载 ");
            JSONObject jSONObjectOptJSONObject2 = params.optJSONObject("download_info");
            if (jSONObjectOptJSONObject2 != null) {
                jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("ad_info");
            }
            sb2.append(jSONObjectOptJSONObject);
            Logger.i("game-promote", StringBuilderCache.release(sb2));
            C11NP c11npLJIIIIZZ = HostProxy.getHostService().getLiveService().LJIIIIZZ();
            if (c11npLJIIIIZZ != 0) {
                c11npLJIIIIZZ.LIZ(context, params, extra, r2);
                return;
            }
            return;
        }
        GameCenterBase.LJIIIIZZ().LJIIJJI(context, params, extra, new InterfaceC19528811Lv() { // from class: X.11NM
            @Override // X.InterfaceC19528811Lv
            public final void k(DownloadInfo downloadInfo2) {
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener2
            public final void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo2) {
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onIdle() {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(0, null, c11no);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onUpdate() {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(7, null, c11no);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onShow() {
                C11NO c11no = r2;
                if (c11no != null) {
                    c11no.LIZ(new GameDownloadInfo(11, -1L, -1L, -1L, -1L, null, 0, false, null, null, -1L, "", 0, 0, null));
                }
            }

            @Override // X.InterfaceC19528811Lv
            public final void C0(DownloadShortInfo downloadShortInfo) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(4, downloadShortInfo, c11no);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(5, downloadShortInfo, c11no);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(3, downloadShortInfo, c11no);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onInstalled(DownloadShortInfo downloadShortInfo) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(6, downloadShortInfo, c11no);
            }

            @Override // X.InterfaceC19528811Lv
            public final void LLLFF(JSONObject jSONObject) {
                C11NO c11no = r2;
                if (c11no != null) {
                    c11no.LIZ(new GameDownloadInfo(10, -1L, -1L, -1L, -1L, null, 0, false, jSONObject, null, -1L, "", 0, 0, null));
                }
            }

            @Override // X.InterfaceC19528811Lv
            public final void Q0(JSONObject jSONObject) {
                C11NO c11no = r2;
                if (c11no != null) {
                    c11no.LIZ(new GameDownloadInfo(9, -1L, -1L, -1L, -1L, null, 0, false, null, jSONObject, -1L, "", 0, 0, null));
                }
            }

            @Override // X.InterfaceC19528811Lv
            public final void S0(JSONObject jSONObject) {
                C11NO c11no = r2;
                if (c11no != null) {
                    c11no.LIZ(new GameDownloadInfo(8, -1L, -1L, -1L, -1L, null, 0, false, null, jSONObject, -1L, "", 0, 0, null));
                }
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(1, downloadShortInfo, c11no);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(2, downloadShortInfo, c11no);
            }

            @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
            public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(14, null, c11no);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onInstallFailed(DownloadShortInfo downloadShortInfo, int i) {
                if (downloadShortInfo != null) {
                    downloadShortInfo.failStatus = i;
                }
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(13, downloadShortInfo, c11no);
            }

            @Override // X.InterfaceC19528811Lv
            public final void onJumpInstall(DownloadShortInfo downloadShortInfo, int i) {
                if (downloadShortInfo != null) {
                    downloadShortInfo.failStatus = i;
                }
                GameCenterDownloader gameCenterDownloader2 = gameCenterDownloader;
                C11NO c11no = r2;
                gameCenterDownloader2.getClass();
                GameCenterDownloader.LIZJ(12, downloadShortInfo, c11no);
            }
        });
    }
}
