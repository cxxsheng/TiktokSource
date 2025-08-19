package com.bytedance.android.gamecp.business.download;

import X.AbstractC19782212Lh;
import X.AnonymousClass1208;
import X.C0BIP;
import X.C11N9;
import X.C11PV;
import X.C11QM;
import X.C11S0;
import X.C11S2;
import X.C11S4;
import X.C11S5;
import X.C11S6;
import X.C11S9;
import X.C11SC;
import X.C11SI;
import X.C11TO;
import X.C1478570oTE;
import X.C1627510sLS;
import X.C183P;
import X.C1921320zzL;
import X.C1921420zzV;
import X.C19540511Qi;
import X.C19540711Qk;
import X.C19543711Ro;
import X.C19544411Rv;
import X.C19545211Sd;
import X.C19596811f1;
import X.C19602311fu;
import X.C19617711iO;
import X.InterfaceC19530911Mq;
import Y.AConsumerS126S0100000_39;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IDownloadOuterService;
import com.bytedance.android.gamecp.base.core.service.depend.PlatformSupportPkg;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.api.GamePromoteApi;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.compress.AirCompressOpt;
import com.bytedance.android.gamecp.business.download.DownloadInfoFactory;
import com.bytedance.android.gamecp.business.download.multichannel.LaunchType;
import com.bytedance.android.gamecp.business.download.pause.DownloadPauseManager;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.utils.LiveBroadcastBaseClient;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.google.gson.JsonObject;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadlib.addownload.model.DownloadInstallInfo;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.ALambdaS353S0300000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadOuterService implements IDownloadOuterService {
    public static final /* synthetic */ int b = 0;
    public final CompositeDisposable a = new CompositeDisposable();

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final boolean LJIL(String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        return AirCompressManager.LJJIIJZLJL(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LJJIFFI(String str) {
        AirCompressManager airCompressManager = AirCompressManager.LIZ;
        AirCompressManager.LJIL(null, str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final Map<String, String> getInstallState(String str) {
        return C19543711Ro.LJFF(str);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LJIILLIIL(DownloadShortInfo downloadShortInfo) throws JSONException {
        Lazy lazy = AirCompressOpt.LIZ;
        AirCompressOpt.LJI(C11PV.LIZ(downloadShortInfo));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final boolean LL(String str) {
        if (str == null) {
            return false;
        }
        AtomicBoolean atomicBoolean = DownloadListManager.LIZ;
        if (DownloadListManager.LIZJ(str) == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LLIFFJFJJ(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        C11S0.LIZ.LIZIZ(jsonObject);
        C19544411Rv.LIZ(jsonObject);
    }

    public static void LIZ(JSONObject data) {
        String strOptString;
        Intrinsics.checkNotNullParameter(data, "data");
        String strOptString2 = data.optString("hit_group");
        String strOptString3 = data.optString("status");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("appad");
        if (jSONObjectOptJSONObject != null) {
            strOptString = jSONObjectOptJSONObject.optString("pkg_name");
        } else {
            strOptString = null;
        }
        if (Intrinsics.areEqual(strOptString3, "download_start")) {
            DownloadInstallInfo installedAppInfo = ToolUtils.getInstalledAppInfo(strOptString, 0, "");
            if (!installedAppInfo.isInstall() && !installedAppInfo.isNeedUpgrade()) {
                C19544411Rv.LIZIZ(strOptString2, strOptString, "download", null);
            } else {
                C19544411Rv.LIZIZ(strOptString2, strOptString, "update", null);
            }
        } else if (Intrinsics.areEqual(strOptString3, "jump_install")) {
            if (Intrinsics.areEqual(data.optString("jump_source"), "0")) {
                C19544411Rv.LIZIZ(strOptString2, strOptString, "install", null);
            }
        } else {
            C19544411Rv.LIZ.put(strOptString2, strOptString3);
        }
        String strOptString4 = data.optString("status");
        if (!TextUtils.isEmpty(strOptString4) && !Intrinsics.areEqual(strOptString4, "download_start") && !Intrinsics.areEqual(strOptString4, "jump_install")) {
            String strOptString5 = data.optString("hit_group");
            if (!TextUtils.isEmpty(strOptString5)) {
                C19540511Qi.LIZ.put(strOptString5, strOptString4);
            }
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void updateDownloadStatus(JSONObject jSONObject) {
        Observable<AbstractC19782212Lh<Object>> observableObserveOn;
        Disposable disposableSubscribe;
        if (jSONObject == null) {
            GameCPLogger.LIZ("UpdateDownloadStatus", "updateDownloadStatus jsonObject is null");
            return;
        }
        Lazy lazy = LiveBroadcastBaseClient.LIZ;
        GamePromoteApi gamePromoteApi = (GamePromoteApi) LiveBroadcastBaseClient.LIZ(GamePromoteApi.class);
        String strOptString = jSONObject.optString("game_id");
        String str = "";
        if (strOptString == null) {
            strOptString = "";
        }
        String strOptString2 = jSONObject.optString("game_name");
        if (strOptString2 == null) {
            strOptString2 = "";
        }
        String strOptString3 = jSONObject.optString("anchor_id");
        if (strOptString3 == null) {
            strOptString3 = "";
        }
        int iOptInt = jSONObject.optInt("status");
        int iOptInt2 = jSONObject.optInt(Scene.SCENE_SERVICE);
        String strOptString4 = jSONObject.optString("room_id");
        if (strOptString4 == null) {
            strOptString4 = "";
        }
        String strOptString5 = jSONObject.optString("video_id");
        if (strOptString5 == null) {
            strOptString5 = "";
        }
        int iOptInt3 = jSONObject.optInt("biz_type");
        String strOptString6 = jSONObject.optString("enter_from");
        if (strOptString6 == null) {
            strOptString6 = "";
        }
        String strOptString7 = jSONObject.optString("reserve_id");
        if (strOptString7 == null) {
            strOptString7 = "";
        }
        String strOptString8 = jSONObject.optString("promote_instance_id");
        if (strOptString8 == null) {
            strOptString8 = "";
        }
        String strOptString9 = jSONObject.optString(Constants.PACKAGE_NAME);
        if (strOptString9 != null) {
            str = strOptString9;
        }
        Observable<AbstractC19782212Lh<Object>> observableUpdateDownloadStatus = gamePromoteApi.updateDownloadStatus(strOptString, strOptString2, strOptString3, iOptInt, 0, iOptInt2, strOptString4, strOptString5, iOptInt3, strOptString6, strOptString7, strOptString8, str);
        if (observableUpdateDownloadStatus != null && (observableObserveOn = observableUpdateDownloadStatus.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(85), 15), new AConsumerS126S0100000_39((Function1) AFLambdaS395S0000000_37.get$arr$(11), 15))) != null) {
            AnonymousClass1208.LIZ(disposableSubscribe, this.a);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LJI(DownloadShortInfo downloadShortInfo, int i) {
        Lazy lazy = AirCompressOpt.LIZ;
        AirCompressOpt.LIZIZ(C11PV.LIZ(downloadShortInfo), i);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void stopThrottle(Context context, String[] hosts) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Downloader.getInstance(context).stopThrottle(hosts);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void handleDownloadTask(String taskGroup, JSONObject extra) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        Intrinsics.checkNotNullParameter(taskGroup, "taskGroup");
        Intrinsics.checkNotNullParameter(extra, "extra");
        String strOptString = extra.optString("game_id");
        JSONObject jSONObjectOptJSONObject5 = extra.optJSONObject("nativeDownloadModel");
        String strOptString2 = null;
        if (jSONObjectOptJSONObject5 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject5.optJSONObject("ad_download_model")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA)) != null && (jSONObjectOptJSONObject3 = jSONObjectOptJSONObject2.optJSONObject("dygame_info")) != null && (jSONObjectOptJSONObject4 = jSONObjectOptJSONObject3.optJSONObject("fresh_extra")) != null) {
            strOptString2 = jSONObjectOptJSONObject4.optString("enter_from");
        }
        LJLJLLL(C19596811f1.LIZLLL(), 0, strOptString, strOptString2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDownloadTask：gameId---->");
        sb.append(strOptString);
        sb.append("  taskGroup---->");
        sb.append(taskGroup);
        sb.append("  extra---->");
        sb.append(extra);
        GameCPLogger.LIZJ("GameCPService", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final int LJLLLL(int i, long j) {
        double dLIZ;
        int iIntValue;
        double d;
        double dSqrt;
        double dLog10;
        double d2;
        if (i == 0) {
            long j2 = 1024;
            return C11SC.LIZIZ((j / j2) / j2);
        }
        if (C11S2.LIZ == null) {
            C11S2.LIZ = C1921420zzV.LIZ.getValue();
        }
        Boolean bool = C11S2.LIZ;
        Intrinsics.checkNotNull(bool);
        if (!bool.booleanValue()) {
            dLIZ = C11SC.LIZ(i);
        } else {
            Integer num = C11S2.LIZIZ;
            if (num != null && num.intValue() == -1) {
                C11S2.LIZIZ = new SettingKey<Integer>() { // from class: X.0Fq3
                }.getValue();
            }
            Integer num2 = C11S2.LIZIZ;
            if (num2 != null && (iIntValue = num2.intValue()) != 0) {
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue != 3) {
                            if (iIntValue != 5) {
                                dLIZ = C11SC.LIZ(i);
                            } else {
                                d = 10;
                                dSqrt = Math.sqrt(Math.sqrt(i * 1.0d) * d * 1.0d);
                            }
                        } else {
                            d2 = 50;
                            dLog10 = Math.log10(((int) (Math.log10(i + 1) * d2)) + 1);
                        }
                    } else {
                        dLog10 = Math.log10(i + 1);
                        d2 = 50;
                    }
                    dLIZ = dLog10 * d2;
                } else {
                    d = 10;
                    dSqrt = Math.sqrt(Math.sqrt(Math.sqrt(i * 1.0d) * d * 1.0d) * d * 1.0d);
                }
                dLIZ = dSqrt * d;
            } else {
                dLIZ = C11SC.LIZ(i);
            }
        }
        return (int) dLIZ;
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void openInstalledApp(Context context, JSONObject extra) {
        LaunchType launchType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(extra, "extra");
        C19545211Sd c19545211Sd = new C19545211Sd();
        List<PlatformSupportPkg> listLJIIJ = C19543711Ro.LJIIJ(extra);
        Intrinsics.checkNotNullParameter(listLJIIJ, "<set-?>");
        c19545211Sd.LIZ = listLJIIJ;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        C11QM c11qmLJII = C19543711Ro.LJII(context, c19545211Sd);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取最近安装安装的渠道包: cost time ");
        sb.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
        sb.append(" latestPkg");
        sb.append(c11qmLJII);
        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb));
        if (c11qmLJII.LIZ()) {
            InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
            Map<String, Object> mapLJIILIIL = hostRouteOutCertDataService.LJIILIIL(extra.optString(MiPushMessage.KEY_EXTRA), "open_game");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("全渠道包注入流量海关 :");
            sb2.append(mapLJIILIIL);
            GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb2));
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
            C19544411Rv.LIZIZ(extra.optString("task_group"), c11qmLJII.LIZIZ.LIZ, "launch", launchType);
        }
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final boolean LJJ(String str, String str2, Double d) {
        return C11SI.LIZ(str, str2, d);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final Pair<String, Integer> LJIIIZ(String str, String str2, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        return GameApkMd5Manager.LJ(str, str2, from);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void startThrottle(Context context, String[] hosts, long j) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(hosts, "hosts");
        Downloader.getInstance(context).startThrottle(hosts, j);
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LLII(Context context, JsonObject params, JsonObject jsonObject) throws JSONException, NumberFormatException {
        Intrinsics.checkNotNullParameter(params, "params");
        C19545211Sd c19545211SdLIZ = DownloadInfoFactory.LIZ.LIZ(params, jsonObject);
        String strLJIIIIZZ = DownloadInfoFactory.LJIIIIZZ(params.get("requestExtra"));
        DownloadActionHelper downloadActionHelperLIZ = C11S4.LIZ(c19545211SdLIZ.LJIJI);
        if (context == null) {
            return;
        }
        downloadActionHelperLIZ.LIZIZ(context, c19545211SdLIZ, strLJIIIIZZ, new ALambdaS353S0300000_39(this, context, c19545211SdLIZ, 0), false);
    }

    public static void LIZIZ(Context context, C19545211Sd downloadInfo, boolean z) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        if (downloadInfo.LJJZZIII == 0) {
            C11TO.LIZ.getClass();
            C11TO.LIZ(downloadInfo);
        }
        if (downloadInfo.LJJZZIII == 1) {
            C11S9 value = C11S6.LIZ.getValue();
            TokenCert tokenCert = DownloadPauseManager.LIZ;
            DownloadPauseManager.LIZLLL = downloadInfo.LJFF;
            Observable.timer(value.LIZ(), TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(context, downloadInfo, 12), 15));
        }
        Integer value2 = C1921320zzL.LIZ.getValue();
        if ((value2 != null && value2.intValue() == 0) || downloadInfo.LJJZZIII != 1) {
            C19540711Qk.LIZ.LIZ(context, downloadInfo);
        }
        if (Intrinsics.areEqual(downloadInfo.LJFF, "platform_benefit_detail") || Intrinsics.areEqual(downloadInfo.LJFF, "game_benefit_detail") || Intrinsics.areEqual(downloadInfo.LJFF, "game_ad") || Intrinsics.areEqual(downloadInfo.LJFF, "comment_detail") || Intrinsics.areEqual(downloadInfo.LJFF, "floating_window") || Intrinsics.areEqual(downloadInfo.LJFF, "search")) {
            C1478570oTE.LIZ().LIZIZ(new C11S5(downloadInfo, z));
        }
        if (Intrinsics.areEqual(downloadInfo.LJFF, "platform_benefit_detail") || Intrinsics.areEqual(downloadInfo.LJFF, "game_benefit_detail")) {
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19602311fu.class);
            String str = null;
            if (!(c1627510sLSLJFF instanceof C19602311fu)) {
                c1627510sLSLJFF = null;
            }
            C19602311fu c19602311fu = (C19602311fu) c1627510sLSLJFF;
            if (c19602311fu != null) {
                str = c19602311fu.r;
            }
            if (Intrinsics.areEqual(str, ProfileManager.VERSION) && c19602311fu != null && c19602311fu.q == 1) {
                GameDetailTrackV2.LJIIIIZZ("otherclick", new C19617711iO(c19602311fu.y, c19602311fu.I, c19602311fu.f3982J, c19602311fu.K, c19602311fu.L, c19602311fu.z, GamePromoteTrack.LJI(downloadInfo.LJJZZIII)), c19602311fu.h);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(20:41|(4:93|42|89|43)|48|(1:50)|87|51|(1:53)|54|(12:56|(0)(2:60|63)|64|65|(1:67)(1:68)|91|69|(4:71|(2:74|72)|98|75)|76|81|(1:83)|84)(1:61)|62|64|65|(0)(0)|91|69|(0)|76|81|(0)|84) */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01de, code lost:
    
        r1 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01e1, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.b.a.g.bu.do.mul5.gam1.cen1", "sto2cldowi", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r0 = kotlin.ResultKt.createFailure(r1);
        kotlin.Result.m1866constructorimpl(r0);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0148 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:51:0x0141, B:53:0x0148, B:54:0x016c, B:56:0x0176, B:58:0x0189, B:64:0x0194), top: B:87:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0176 A[Catch: all -> 0x01e0, TryCatch #0 {all -> 0x01e0, blocks: (B:51:0x0141, B:53:0x0148, B:54:0x016c, B:56:0x0176, B:58:0x0189, B:64:0x0194), top: B:87:0x0141 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a3 A[Catch: all -> 0x01de, TryCatch #2 {all -> 0x01de, blocks: (B:69:0x019e, B:71:0x01a3, B:72:0x01b2, B:74:0x01b8, B:75:0x01c6, B:76:0x01cf), top: B:91:0x019e }] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01f3  */
    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Boolean, java.lang.String> LJLJJI(android.content.Context r19, org.json.JSONObject r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 544
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.business.download.DownloadOuterService.LJLJJI(android.content.Context, org.json.JSONObject, boolean):kotlin.Pair");
    }

    @Override // com.bytedance.android.gamecp.base.core.service.IDownloadOuterService
    public final void LJLJLLL(final Context context, final Integer num, final String str, final String str2) throws JSONException {
        if (context != null && str != null && str.length() != 0) {
            C19540711Qk.LIZ.LJ(context, "", new C11N9() { // from class: X.11QU
                @Override // X.C11N9
                public final void LIZ(JSONObject jSONObject) {
                }

                @Override // X.C11N9
                public final void LIZIZ(List<C19545211Sd> downloadList) {
                    int iIntValue;
                    Intrinsics.checkNotNullParameter(downloadList, "downloadList");
                    for (C19545211Sd c19545211Sd : downloadList) {
                        if (Intrinsics.areEqual(c19545211Sd.LJIIJ, str)) {
                            DownloadInfoFactory downloadInfoFactory = DownloadInfoFactory.LIZ;
                            c19545211Sd.LJIJI = Integer.valueOf(DownloadInfoFactory.LJFF());
                            c19545211Sd.LJIILIIL = str2;
                            Integer num2 = num;
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 1;
                            }
                            c19545211Sd.LJLJJI = iIntValue;
                            C19540711Qk.LIZ.LIZ(context, c19545211Sd);
                            return;
                        }
                    }
                }
            });
        }
    }
}
