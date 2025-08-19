package com.bytedance.android.gamecp.business.downloadopt;

import X.C11LE;
import X.C11MF;
import X.C11P4;
import X.C11PW;
import X.C11PX;
import X.C11QP;
import X.C11QR;
import X.C11QS;
import X.C11QT;
import X.C11QV;
import X.C11TD;
import X.C11U6;
import X.C11UL;
import X.C11UM;
import X.C19540711Qk;
import X.C19542011Qx;
import X.C19543711Ro;
import X.C19545211Sd;
import X.C646030PFm;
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
import com.bytedance.android.gamecp.business.downloadopt.GameCenterStrategyOpt;
import com.bytedance.android.gamecp.business.downloadopt.localinfo.DownloadLocalInfoManager;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS127S0201000_39;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS313S0300000_39;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.ALambdaS72S0301000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS95S0210000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameCenterStrategyOpt implements InterfaceC19541411Qr {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(4));

    @Override // X.InterfaceC19541411Qr
    public final void LIZ(final Context context, final C19545211Sd downloadInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        C11UL c11ul = C11MF.LIZ;
        Runnable runnable = new Runnable() { // from class: X.11P7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C11UI c11ui = (C11UI) C11P4.LIZLLL(context, downloadInfo, false).getFirst();
                C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context);
                String str = c11ui.LJIIJ;
                c19550511UeLIZLLL.getClass();
                C11UO.LIZ(new RunnableC19536811Ox(c19550511UeLIZLLL, str));
            }
        };
        c11ul.getClass();
        runnable.run();
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZIZ(final Context context, final C19545211Sd downloadInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        String str = downloadInfo.LJIIJ;
        if (str != null) {
            C19543711Ro.LIZ.remove(str);
        }
        C11UL c11ul = C11MF.LIZ;
        Runnable runnable = new Runnable() { // from class: X.11QC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int iHashCode;
                int iHashCode2;
                C11UI c11ui = (C11UI) C11P4.LIZLLL(context, downloadInfo, false).getFirst();
                C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context);
                String str2 = c11ui.LJIIJ;
                Integer num = downloadInfo.LJIJI;
                if (num != null) {
                    iHashCode = num.intValue();
                } else {
                    iHashCode = this.hashCode();
                }
                c19550511UeLIZLLL.getClass();
                C11UO.LIZ(new RunnableC19549811Tx(c19550511UeLIZLLL, str2, iHashCode));
                AirCompressManager airCompressManager = AirCompressManager.LIZ;
                C19545211Sd c19545211Sd = downloadInfo;
                String str3 = c19545211Sd.LJIIJ;
                Integer num2 = c19545211Sd.LJIJI;
                if (num2 != null) {
                    iHashCode2 = num2.intValue();
                } else {
                    iHashCode2 = this.hashCode();
                }
                AirCompressManager.LJJJJ(str3, iHashCode2);
            }
        };
        c11ul.getClass();
        runnable.run();
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZJ(final Context context, C19545211Sd downloadInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadInfo?.downloadStatus:");
        sb.append(downloadInfo.LJJZZIII);
        GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb));
        final Pair pairLIZLLL = C11P4.LIZLLL(context, downloadInfo, true);
        JSONObject downloadInfoParams = (JSONObject) pairLIZLLL.getSecond();
        C11QR<C11QP> c11qr = new C11QR<C11QP>() { // from class: X.11Q5
            @Override // X.C11QR
            public final void next(C11QP info) {
                Intrinsics.checkNotNullParameter(info, "info");
                try {
                    final C11UI first = pairLIZLLL.getFirst();
                    final C11XF c11xfLIZJ = C11P4.LIZJ(pairLIZLLL.getSecond());
                    final C11XE c11xeLIZIZ = C11P4.LIZIZ(pairLIZLLL.getSecond());
                    if (first.LJJJJJL != null) {
                        c11xeLIZIZ.LJIILIIL = true;
                    }
                    C11UL c11ul = C11MF.LIZ;
                    final Context context2 = context;
                    Runnable runnable = new Runnable() { // from class: X.11Q4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            int i = C19530711Mo.LIZ;
                            final C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context2);
                            final C11UI c11ui = first;
                            final String str = c11ui.LJIIJ;
                            final long j = c11ui.LIZ;
                            final C11XF c11xf = c11xfLIZJ;
                            final C11XE c11xe = c11xeLIZIZ;
                            c19550511UeLIZLLL.getClass();
                            C11UO.LIZ(new Runnable() { // from class: X.11Q3
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C19550011Tz c19550011Tz = c19550511UeLIZLLL.LIZIZ;
                                    String str2 = str;
                                    long j2 = j;
                                    C11Z4 c11z4 = c11xf;
                                    C11Z1 c11z1 = c11xe;
                                    C11UM c11um = c11ui;
                                    c19550011Tz.getClass();
                                    String str3 = C19550011Tz.LJFF;
                                    C11W1.LJ(str3, "action", "执行action方法,使用了允许修改DownloadModel的接口");
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("传入的数据为:");
                                    sb2.append(C11ZL.LJIIJ(c11z1, c11z4, c11um));
                                    C11W1.LJ(str3, "action", StringBuilderCache.release(sb2));
                                    String strLJIIJ = C19550011Tz.LJIIJ(str2);
                                    if (!TextUtils.isEmpty(strLJIIJ) && c11um != null) {
                                        InterfaceC19549911Ty interfaceC19549911Ty = (InterfaceC19549911Ty) ((ConcurrentHashMap) c19550011Tz.LIZJ).get(strLJIIJ);
                                        if (interfaceC19549911Ty != null) {
                                            interfaceC19549911Ty.LIZ(c11um, 1);
                                        }
                                        c19550011Tz.LIZ(strLJIIJ, j2, c11z4, c11z1);
                                    }
                                }
                            });
                        }
                    };
                    c11ul.getClass();
                    runnable.run();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.GameCenterStrategyOpt$action$1", "nex", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    e.getMessage();
                }
            }

            @Override // X.C11QR
            public final void LIZ(Integer num, String str, Object info) {
                Intrinsics.checkNotNullParameter(info, "info");
            }
        };
        Intrinsics.checkNotNullParameter(downloadInfoParams, "downloadInfoParams");
        C11QP c11qp = new C11QP(context, downloadInfo, downloadInfoParams);
        C11QS c11qs = new C11QS();
        c11qs.LIZIZ(new C11QT<C11QP>() { // from class: X.11QK
            @Override // X.C11QT
            public final void LIZ(C11QP c11qp2, C11QR<C11QP> scheduler) throws JSONException {
                C11QP info = c11qp2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                C19545211Sd c19545211Sd = info.LIZIZ;
                if (c19545211Sd.LJJZZIII == 0) {
                    C11TO c11to = C11TO.LIZ;
                    String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
                    long j = c19545211Sd.LJLJJLL.LJIIL;
                    c11to.getClass();
                    C11TO.LJ(j, str, false);
                    boolean z = C19597111f4.LIZ;
                    C19597111f4.LIZJ(c19545211Sd.LJIIL, c19545211Sd.LJIIIIZZ, c19545211Sd.LJIIZILJ, c19545211Sd.LJIIJ);
                }
                ((C11QO) scheduler).next(info);
            }
        });
        c11qs.LIZIZ(new C11QT<C11QP>() { // from class: X.11QN
            @Override // X.C11QT
            public final void LIZ(C11QP c11qp2, C11QR<C11QP> scheduler) {
                C11QP info = c11qp2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                C11T2.LIZIZ(info.LIZIZ);
                ((C11QO) scheduler).next(info);
            }
        });
        c11qs.LIZIZ(new C11QT<C11QP>() { // from class: X.11QJ
            @Override // X.C11QT
            public final void LIZ(C11QP c11qp2, C11QR<C11QP> scheduler) {
                C11QP info = c11qp2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                C19545211Sd c19545211Sd = info.LIZIZ;
                String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = c19545211Sd.LJJLIIIJJIZ;
                if (str3 == null) {
                    str3 = "";
                }
                String str4 = c19545211Sd.LJFF;
                if (str4 != null) {
                    str2 = str4;
                }
                JSONObject jSONObjectOptJSONObject = info.LIZJ.optJSONObject(MiPushMessage.KEY_EXTRA);
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                C11S0.LIZJ(str, new C11S1(str3, str, str2, jSONObjectOptJSONObject, Intrinsics.areEqual(c19545211Sd.LJIILIIL, "cloud_game"), c19545211Sd.LJJLL, c19545211Sd.LIZ, c19545211Sd.LJIJ));
                ((C11QO) scheduler).next(info);
            }
        });
        c11qs.LIZIZ(new C11QT<C11QP>() { // from class: X.11QI
            @Override // X.C11QT
            public final void LIZ(C11QP c11qp2, C11QR<C11QP> scheduler) {
                LaunchType launchType;
                C11QP info = c11qp2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                C19545211Sd c19545211Sd = info.LIZIZ;
                Context context2 = info.LIZ;
                if (c19545211Sd.LJLJL.LIZIZ && c19545211Sd.LJJZZIII == 6 && C19543711Ro.LIZIZ(context2, c19545211Sd)) {
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    C11QM c11qmLJII = C19543711Ro.LJII(context2, c19545211Sd);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("获取最近安装安装的渠道包: cost time ");
                    sb2.append(SystemClock.elapsedRealtime() - jElapsedRealtime);
                    sb2.append(" latestPkg");
                    sb2.append(c11qmLJII);
                    GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb2));
                    if (c11qmLJII.LIZ()) {
                        JSONObject jSONObjectOptJSONObject = info.LIZJ.optJSONObject(MiPushMessage.KEY_EXTRA);
                        if (jSONObjectOptJSONObject == null) {
                            jSONObjectOptJSONObject = new JSONObject();
                        }
                        InterfaceC19530911Mq hostRouteOutCertDataService = HostProxy.getHostService().getHostRouteOutCertDataService();
                        Map<String, Object> mapLJIILIIL = hostRouteOutCertDataService.LJIILIIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject), "open_game");
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("全渠道包注入流量海关 :");
                        sb3.append(mapLJIILIIL);
                        GameCPLogger.LIZ("GameCenterStrategy", StringBuilderCache.release(sb3));
                        hostRouteOutCertDataService.LJIJ(mapLJIILIIL, null);
                        if (TextUtils.isEmpty(c11qmLJII.LIZ)) {
                            C0BIP.LIZ(context2, c11qmLJII.LIZIZ.LIZ);
                            launchType = LaunchType.NO_SCHEMA;
                        } else {
                            Uri uri = Uri.parse(c11qmLJII.LIZ);
                            Intent intent = new Intent();
                            intent.setData(uri);
                            if (context2.getPackageManager().resolveActivity(intent, 0) != null) {
                                intent.addFlags(268435456);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                                launchType = LaunchType.SCHEMA_SCHEMA;
                            } else {
                                C0BIP.LIZ(context2, c11qmLJII.LIZIZ.LIZ);
                                launchType = LaunchType.SCHEMA_PACKAGE;
                            }
                        }
                        String str = c19545211Sd.LJJLIIIJLLLLLLLZ;
                        if (str == null) {
                            str = "";
                        }
                        C11S0.LIZ.onOpenEvent(str, c11qmLJII.LIZIZ.LIZ, launchType);
                        ((C11QO) scheduler).LIZ(null, null, info);
                        return;
                    }
                }
                ((C11QO) scheduler).next(info);
            }
        });
        c11qs.LIZIZ(new C11QT<C11QP>() { // from class: X.11QL
            @Override // X.C11QT
            public final void LIZ(C11QP c11qp2, C11QR<C11QP> scheduler) {
                final C11QP info = c11qp2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                C19545211Sd c19545211Sd = info.LIZIZ;
                if (!c19545211Sd.LJLJL.LIZJ) {
                    ((C11QO) scheduler).next(info);
                } else {
                    final C11QO c11qo = (C11QO) scheduler;
                    DownloadActionInterceptor.LIZJ(c19545211Sd, false, new Runnable() { // from class: X.11QQ
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            c11qo.next(info);
                        }
                    });
                }
            }
        });
        c11qs.LIZ(c11qp, c11qr);
    }

    public static void LJ(GameCenterStrategyOpt gameCenterStrategyOpt, int i, IGameDownloadListener iGameDownloadListener) {
        gameCenterStrategyOpt.getClass();
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS183S0101000_39(iGameDownloadListener, i, 2));
    }

    @Override // X.InterfaceC19541411Qr
    public final void LIZLLL(final Context context, final C19545211Sd downloadInfo, final C11QV listener) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("通过RoomContext获取：");
        InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
        if (interfaceC19606011gV != null) {
            numValueOf = Integer.valueOf(interfaceC19606011gV.getAllChannelInstallEnable());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb));
        if (downloadInfo.LJLJL.LIZIZ && C19543711Ro.LIZIZ(context, downloadInfo) && C19543711Ro.LIZ(context, downloadInfo.LIZ, downloadInfo)) {
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS183S0101000_39(listener, 6, 2));
            UtilityKotlinExtentionsKt.LJI(0L, false, true, new ALambdaS72S0301000_39(downloadInfo, 6, listener, new InstalledFinishData(true, C19543711Ro.LJI(context, downloadInfo)), 1));
            LIZ(context, downloadInfo);
        } else {
            C11UL c11ul = C11MF.LIZ;
            Runnable runnable = new Runnable() { // from class: X.11QB
                public CallbackRunnable _d_p;

                /* JADX WARN: Type inference failed for: r2v1, types: [com.bytedance.android.gamecp.business.downloadopt.GameCenterStrategyOpt$doSubscribe$1] */
                @Override // java.lang.Runnable
                public final void run() {
                    final Context appContext;
                    final int iHashCode;
                    final GameCenterStrategyOpt gameCenterStrategyOpt = this.a;
                    final Context context2 = context;
                    final C19545211Sd c19545211Sd = downloadInfo;
                    final IGameDownloadListener iGameDownloadListener = listener;
                    gameCenterStrategyOpt.getClass();
                    if (context2 != null) {
                        appContext = context2.getApplicationContext();
                    } else {
                        appContext = HostProxy.getHostService().getHostContext().getAppContext();
                    }
                    LruCache<String, String> lruCache = C11TE.LIZ;
                    C11TE.LIZ(c19545211Sd.LJIIJ, c19545211Sd.LJJLIIIJJIZ, "Subscribe");
                    Pair pairLIZLLL = C11P4.LIZLLL(context2, c19545211Sd, false);
                    final C11UI c11ui = (C11UI) pairLIZLLL.getFirst();
                    final JSONObject jSONObject = (JSONObject) pairLIZLLL.getSecond();
                    final C19550511Ue c19550511UeLIZLLL = C19550511Ue.LIZLLL(context2);
                    Integer num = c19545211Sd.LJIJI;
                    if (num != null) {
                        iHashCode = num.intValue();
                    } else {
                        iHashCode = gameCenterStrategyOpt.hashCode();
                    }
                    final ?? r2 = new InterfaceC19539611Pz() { // from class: com.bytedance.android.gamecp.business.downloadopt.GameCenterStrategyOpt$doSubscribe$1
                        public boolean LIZ;

                        @Override // X.InterfaceC19536711Ow
                        public final void LIZJ(C11PW c11pw) {
                            C11PX.LIZ(c19545211Sd, c11pw, 6);
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 6, iGameDownloadListener);
                            GameCenterStrategyOpt gameCenterStrategyOpt2 = gameCenterStrategyOpt;
                            C19545211Sd c19545211Sd2 = c19545211Sd;
                            IGameDownloadListener iGameDownloadListener2 = iGameDownloadListener;
                            InstalledFinishData installedFinishData = new InstalledFinishData(false, null);
                            gameCenterStrategyOpt2.getClass();
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS72S0301000_39(c19545211Sd2, 6, iGameDownloadListener2, installedFinishData, 1));
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJFF(boolean z) {
                            if (z) {
                                C11PX.LIZ(c19545211Sd, null, 7);
                                GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 7, iGameDownloadListener);
                            } else {
                                C11PX.LIZ(c19545211Sd, null, 0);
                                GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 0, iGameDownloadListener);
                            }
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS95S0210000_39(c19545211Sd, z, iGameDownloadListener, 0));
                        }

                        @Override // X.InterfaceC19539611Pz
                        public final void LJIIIZ(C11PW c11pw) {
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 4, iGameDownloadListener);
                            C11PX.LIZ(c19545211Sd, c11pw, 4);
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(iGameDownloadListener, 62));
                            C19540711Qk.LJFF(c19545211Sd);
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LIZ(C11UM downloadModel) {
                            Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                            C11PX.LIZ(c19545211Sd, null, null);
                            this.LIZ = false;
                            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(downloadModel.getDownloadUrl())) {
                                DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
                                Context appContext2 = HostProxy.getHostService().getHostContext().getAppContext();
                                String str = c19545211Sd.LJJJLL;
                                JSONObject appInfo = jSONObject;
                                Intrinsics.checkNotNullParameter(appInfo, "appInfo");
                                DownloadComponentManager.getInstance().submitCPUTask(new C11LE(appContext2, str, appInfo, true));
                            }
                            IGameDownloadListener iGameDownloadListener2 = iGameDownloadListener;
                            if (iGameDownloadListener2 instanceof C11QV) {
                                UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(iGameDownloadListener2, 63));
                            }
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LIZIZ(C11PW c11pw) {
                            int i;
                            JSONObject jSONObject2;
                            C11PX.LIZ(c19545211Sd, c11pw, 5);
                            C19542011Qx c19542011Qx = c19545211Sd.LJLJJLL;
                            if (c11pw != null) {
                                i = c11pw.LJFF;
                            } else {
                                i = 0;
                            }
                            c19542011Qx.LJFF = i;
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 5, iGameDownloadListener);
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd, iGameDownloadListener, c11pw, 12));
                            Integer numValueOf2 = null;
                            if (c11pw != null) {
                                jSONObject2 = c11pw.LJIIJJI;
                            } else {
                                jSONObject2 = null;
                            }
                            if (!C11TD.LJ(jSONObject2)) {
                                ExecutorService executorService = (ExecutorService) gameCenterStrategyOpt.LIZ.getValue();
                                final C19545211Sd c19545211Sd2 = c19545211Sd;
                                executorService.submit(new Runnable() { // from class: X.11Qd
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Lazy lazy = AirCompressOpt.LIZ;
                                        AirCompressOpt.LIZIZ(c19545211Sd2.LJLJJLL.LIZ, 5);
                                    }
                                });
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("下载失败 错误码 ");
                            if (c11pw != null) {
                                numValueOf2 = Integer.valueOf(c11pw.LJFF);
                            }
                            sb2.append(numValueOf2);
                            GameCPLogger.LIZJ("GameCenterStrategyOpt", StringBuilderCache.release(sb2));
                            if (c11pw != null && c11pw.LJFF == 1004) {
                                C19540711Qk.LIZ.LIZIZ(appContext, c19545211Sd);
                            }
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJIIIIZZ(final C11PW c11pw) {
                            JSONObject jSONObject2;
                            String str;
                            int iHashCode2;
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 3, iGameDownloadListener);
                            AirCompressReport airCompressReport = AirCompressReport.LIZ;
                            AirCompressReport.LJIIIZ(c19545211Sd.LJLJJLL.LIZ);
                            String str2 = null;
                            if (c11pw != null) {
                                jSONObject2 = c11pw.LJIIJJI;
                            } else {
                                jSONObject2 = null;
                            }
                            boolean zLJ = C11TD.LJ(jSONObject2);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("下载完成，是否是增量更新任务:");
                            sb2.append(zLJ);
                            GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb2));
                            if (zLJ) {
                                AirCompressManager airCompressManager = AirCompressManager.LIZ;
                                if (c11pw != null) {
                                    str = c11pw.LJ;
                                } else {
                                    str = null;
                                }
                                if (AirCompressManager.LJJIIJ(null, str)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("下载完成，注册增量合成回调，gameId:");
                                    sb3.append(c19545211Sd.LJIIJ);
                                    sb3.append(", fileName:");
                                    if (c11pw != null) {
                                        str2 = c11pw.LJ;
                                    }
                                    sb3.append(str2);
                                    GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb3));
                                    C19545211Sd c19545211Sd2 = c19545211Sd;
                                    String str3 = c19545211Sd2.LJIIJ;
                                    Integer num2 = c19545211Sd2.LJIJI;
                                    if (num2 != null) {
                                        iHashCode2 = num2.intValue();
                                    } else {
                                        iHashCode2 = hashCode();
                                    }
                                    final C19545211Sd c19545211Sd3 = c19545211Sd;
                                    final IGameDownloadListener iGameDownloadListener2 = iGameDownloadListener;
                                    AirCompressManager.LJJIJIL(str3, iHashCode2, new IAirCompressListener() { // from class: com.bytedance.android.gamecp.business.downloadopt.GameCenterStrategyOpt$doSubscribe$1$onDownloadFinished$2
                                        @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                        public final void onAirCompressFailed() {
                                            GameCPLogger.LIZ("GameCenterStrategyOpt", "onAirCompressFailed");
                                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd3, c11pw, iGameDownloadListener2, 14));
                                        }

                                        @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                        public final void LIZ(int i) {
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("onAirCompressSuccess checkSumAndChannelInfoErrno:");
                                            sb4.append(i);
                                            GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb4));
                                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd3, c11pw, iGameDownloadListener2, 15));
                                        }

                                        @Override // com.bytedance.android.gamecp.base.core.service.depend.IAirCompressListener
                                        public final void LIZIZ(double d) {
                                            long j;
                                            long j2;
                                            JSONObject jSONObject3;
                                            Long lValueOf;
                                            try {
                                                C11PX.LIZ(c19545211Sd3, c11pw, 1);
                                                float f = 99;
                                                double dLIZIZ = (C11TD.LIZIZ() * f) + (f * (1 - C11TD.LIZIZ()) * (d / 100.0d));
                                                long jCurrentTimeMillis = System.currentTimeMillis();
                                                C11PW c11pw2 = c11pw;
                                                long j3 = 0;
                                                if (c11pw2 != null) {
                                                    j = c11pw2.LIZLLL;
                                                    j2 = c11pw2.LJIIIZ;
                                                    j3 = c11pw2.LIZJ;
                                                } else {
                                                    j = 0;
                                                    j2 = 0;
                                                }
                                                C19545211Sd c19545211Sd4 = c19545211Sd3;
                                                Long lValueOf2 = null;
                                                if (c11pw2 != null) {
                                                    jSONObject3 = c11pw2.LJIIJJI;
                                                } else {
                                                    jSONObject3 = null;
                                                }
                                                ProgressData progressDataLIZLLL = C11U6.LIZLLL(j, j2, j3, c19545211Sd4, jSONObject3);
                                                C11PW c11pw3 = c11pw;
                                                if (c11pw3 != null) {
                                                    c19545211Sd3.LJLJJLL.LIZLLL = c11pw3.LJIIIZ;
                                                }
                                                C19542011Qx c19542011Qx = c19545211Sd3.LJLJJLL;
                                                c19542011Qx.LJ = jCurrentTimeMillis;
                                                c19542011Qx.LJIIJ = progressDataLIZLLL;
                                                progressDataLIZLLL.setDisguisedProgress((int) dLIZIZ);
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("onAirCompressProgress 还原进度:");
                                                sb4.append(d);
                                                sb4.append(" , 实际展示进度:");
                                                sb4.append(progressDataLIZLLL.getDisguisedProgress());
                                                sb4.append(" currentBytes:");
                                                C11PW c11pw4 = c11pw;
                                                if (c11pw4 != null) {
                                                    lValueOf = Long.valueOf(c11pw4.LIZLLL);
                                                } else {
                                                    lValueOf = null;
                                                }
                                                sb4.append(lValueOf);
                                                sb4.append(" realCurrentBytes:");
                                                C11PW c11pw5 = c11pw;
                                                if (c11pw5 != null) {
                                                    lValueOf2 = Long.valueOf(c11pw5.LJIIIZ);
                                                }
                                                sb4.append(lValueOf2);
                                                GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb4));
                                                UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(iGameDownloadListener2, progressDataLIZLLL, 13));
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.GameCenterStrategyOpt$doSubscribe$1$onDownloadFinished$2", "onAirCompressProgress", "java/lang/Exception", ProfileManager.VERSION);
                                                StringBuilder sb5 = StringBuilderCache.get();
                                                sb5.append("onAirCompressProgress:");
                                                sb5.append(Log.getStackTraceString(e));
                                                GameCPLogger.LIZ("GameCenterStrategyOpt", StringBuilderCache.release(sb5));
                                            }
                                        }
                                    });
                                    return;
                                }
                            }
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c19545211Sd, c11pw, iGameDownloadListener, 13));
                        }

                        @Override // X.InterfaceC19539611Pz
                        public final void LIZLLL(C11PW c11pw, int i) {
                            C11PX.LIZ(c19545211Sd, c11pw, null);
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 12, iGameDownloadListener);
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS127S0201000_39(c11pw, iGameDownloadListener, i, 2));
                        }

                        @Override // X.InterfaceC19539611Pz
                        public final void LJII(C11PW c11pw, int i) {
                            C11PX.LIZ(c19545211Sd, c11pw, null);
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 13, iGameDownloadListener);
                            iGameDownloadListener.R(i);
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJ(C11PW c11pw, int i) {
                            JSONObject jSONObject2;
                            C11PX.LIZ(c19545211Sd, c11pw, 2);
                            this.LIZ = true;
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 2, iGameDownloadListener);
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c11pw, c19545211Sd, iGameDownloadListener, 16));
                            if (c11pw != null) {
                                jSONObject2 = c11pw.LJIIJJI;
                            } else {
                                jSONObject2 = null;
                            }
                            if (!C11TD.LJ(jSONObject2)) {
                                ExecutorService executorService = (ExecutorService) gameCenterStrategyOpt.LIZ.getValue();
                                final C19545211Sd c19545211Sd2 = c19545211Sd;
                                executorService.submit(new Runnable() { // from class: X.11Qe
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        Lazy lazy = AirCompressOpt.LIZ;
                                        AirCompressOpt.LIZIZ(c19545211Sd2.LJLJJLL.LIZ, 2);
                                    }
                                });
                            }
                        }

                        @Override // X.InterfaceC19536711Ow
                        public final void LJI(C11PW c11pw, int i) {
                            String str;
                            JSONObject jSONObjectLIZLLL;
                            C11PX.LIZ(c19545211Sd, c11pw, 1);
                            GameCenterStrategyOpt.LJ(gameCenterStrategyOpt, 1, iGameDownloadListener);
                            JSONObject jSONObject2 = null;
                            if (this.LIZ) {
                                DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
                                if (c11pw != null && (str = c11pw.LJIIL) != null && (jSONObjectLIZLLL = DownloadLocalInfoManager.LIZLLL(str)) != null) {
                                    JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("raw_data");
                                    if (jSONObjectOptJSONObject == null) {
                                        jSONObjectOptJSONObject = new JSONObject();
                                    }
                                    DownloadLocalInfoManager.LJI(str, jSONObjectOptJSONObject);
                                }
                            }
                            this.LIZ = false;
                            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS313S0300000_39(c11pw, c19545211Sd, iGameDownloadListener, 11));
                            if (c11pw != null) {
                                jSONObject2 = c11pw.LJIIJJI;
                            }
                            if (!C11TD.LJ(jSONObject2)) {
                                GameCPLogger.LIZ("GameCenterStrategyOpt", "下载中 调用还原");
                                ExecutorService executorService = (ExecutorService) gameCenterStrategyOpt.LIZ.getValue();
                                final C19545211Sd c19545211Sd2 = c19545211Sd;
                                executorService.submit(new Runnable() { // from class: X.11Qa
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() throws JSONException {
                                        Lazy lazy = AirCompressOpt.LIZ;
                                        AirCompressOpt.LJI(c19545211Sd2.LJLJJLL.LIZ);
                                    }
                                });
                            }
                        }
                    };
                    c19550511UeLIZLLL.getClass();
                    C11UO.LIZ(new Runnable() { // from class: X.11Q2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws NoSuchAlgorithmException {
                            c19550511UeLIZLLL.LIZIZ.LIZIZ(context2, iHashCode, r2, c11ui);
                        }
                    });
                    int i = C19530711Mo.LIZ;
                }
            };
            c11ul.getClass();
            runnable.run();
        }
    }
}
