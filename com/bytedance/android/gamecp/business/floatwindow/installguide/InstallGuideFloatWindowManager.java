package com.bytedance.android.gamecp.business.floatwindow.installguide;

import X.C11S5;
import X.C11X5;
import X.C1478570oTE;
import X.C1921230zzC;
import X.C19530711Mo;
import X.C19547011Sv;
import X.C19547211Sx;
import X.C19591111e6;
import X.C2510909lw;
import X.C456990HpG;
import X.C637502Ty;
import X.C826890WPc;
import X.C826900WPd;
import X.InterfaceC19547311Sy;
import X.InterfaceC19549411Tt;
import X.InterfaceC2252571CzM;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCpCloudGameService;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.floatwindow.installguide.InstallGuideFloatWindowManager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadlib.install.AppFloatingWindowInterceptor;
import com.ss.android.downloadlib.install.IBeforeInterceptCallback;
import com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class InstallGuideFloatWindowManager {
    public static boolean LIZIZ;
    public static Disposable LIZJ;
    public static Disposable LIZLLL;
    public static Object LJ;
    public static volatile boolean LJI;
    public static final InstallGuideFloatWindowManager LIZ = new InstallGuideFloatWindowManager();
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(53));

    public static Context LIZIZ() {
        Context contextLIZLLL = C826900WPd.LIZLLL();
        Intrinsics.checkNotNullExpressionValue(contextLIZLLL, "getContext(...)");
        return contextLIZLLL;
    }

    public static boolean LIZ() {
        List listLIZJ;
        if (!LJ() || (listLIZJ = LIZJ()) == null || listLIZJ.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        Integer value = C1921230zzC.LIZ.getValue();
        if ((value == null || value.intValue() != 0) && ((C19547011Sv) LJFF.getValue()).LIZJ()) {
            return true;
        }
        return false;
    }

    public static List LIZJ() {
        boolean z;
        GetFloatWindowInstallGuideResponse getFloatWindowInstallGuideResponse;
        List<C2510909lw> list;
        String string = C826890WPc.LIZIZ().getString("live.key.INSTALL_FLOAT_WINDOW_INFO", "");
        if (string != null && string.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z || (getFloatWindowInstallGuideResponse = (GetFloatWindowInstallGuideResponse) C637502Ty.LJII(GetFloatWindowInstallGuideResponse.class, string)) == null || !Intrinsics.areEqual(getFloatWindowInstallGuideResponse.b, Boolean.TRUE) || (list = getFloatWindowInstallGuideResponse.a) == null || list.isEmpty()) {
            return null;
        }
        if (!C456990HpG.LIZ(LIZIZ())) {
            return getFloatWindowInstallGuideResponse.a;
        }
        ArrayList arrayList = new ArrayList();
        List<C2510909lw> list2 = getFloatWindowInstallGuideResponse.a;
        Intrinsics.checkNotNull(list2);
        for (C2510909lw c2510909lw : list2) {
            if (!Intrinsics.areEqual(c2510909lw.c, Boolean.TRUE)) {
                arrayList.add(c2510909lw);
            }
        }
        return arrayList;
    }

    public static void LJFF() {
        Disposable disposable;
        if (!C19591111e6.LIZLLL(LIZIZ()) || !LIZ()) {
            return;
        }
        long jLJI = ((C19547011Sv) LJFF.getValue()).LJI();
        Disposable disposable2 = LIZLLL;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = LIZLLL) != null) {
            disposable.dispose();
        }
        LIZLLL = Observable.timer(jLJI, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(94), 25));
    }

    public static void LJI() {
        Disposable disposable;
        if (!LJ()) {
            return;
        }
        LIZIZ = true;
        long jLJ = ((C19547011Sv) LJFF.getValue()).LJ();
        Disposable disposable2 = LIZJ;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = LIZJ) != null) {
            disposable.dispose();
        }
        LIZJ = Observable.timer(jLJ, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(96), 25));
    }

    public static boolean LJII() {
        if (!LIZ() || C19591111e6.LIZLLL(LIZIZ())) {
            return false;
        }
        if (!((C19547011Sv) LJFF.getValue()).LIZIZ()) {
            return true;
        }
        if (System.currentTimeMillis() - C826890WPc.LIZIZ().getLong("live.key.INSTALL_OVERLAY_PERMISSION_LAST_TIME", 0L) < C19547211Sx.LIZ(C826890WPc.LIZIZ().getInt("live.key.INSTALL_OVERLAY_PERMISSION_FIBONACCO_NUM", 0)) * 86400000) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        if (LJI) {
            return;
        }
        synchronized (this) {
            if (LJI) {
                return;
            }
            LJI = true;
            LIZ.getClass();
            if (((C19547011Sv) LJFF.getValue()).LIZLLL()) {
                if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                    int i = C19530711Mo.LIZ;
                    C11X5.a = new InterfaceC19549411Tt() { // from class: X.11RI
                        @Override // X.InterfaceC19549411Tt
                        public final void LIZIZ() {
                            InstallGuideFloatWindowManager.LIZ.getClass();
                            if (InstallGuideFloatWindowManager.LJ()) {
                                InstallGuideFloatWindowManager.LJFF();
                            }
                        }

                        @Override // X.InterfaceC19549411Tt
                        public final void LIZ(C11PW c11pw, C19590811e3 c19590811e3) {
                            C11RP c11rp = new C11RP(c11pw.LIZ, c11pw.LIZJ, c11pw.LJ, c11pw.LJIIIZ, c11pw.LJIIJ, c11pw.LJIIJJI, c11pw.LJIIL);
                            InstallGuideFloatWindowManager.LIZ.getClass();
                            InstallGuideFloatWindowManager.LJ = c19590811e3;
                            C11QR<C11RP> c11qr = new C11QR<C11RP>() { // from class: X.11RL
                                @Override // X.C11QR
                                public final void next(C11RP info) {
                                    C11RM c11rm;
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    InstallGuideFloatWindowManager.LIZ.getClass();
                                    Object obj = InstallGuideFloatWindowManager.LJ;
                                    if ((obj instanceof C11RM) && (c11rm = (C11RM) obj) != null) {
                                        c11rm.onDenied();
                                    }
                                }

                                @Override // X.C11QR
                                public final void LIZ(Integer num, String str, Object info) {
                                    Intrinsics.checkNotNullParameter(info, "info");
                                }
                            };
                            C11QS c11qs = new C11QS();
                            c11qs.LIZIZ(new C11QT<C11RP>() { // from class: X.11RG
                                @Override // X.C11QT
                                public final void LIZ(C11RP c11rp2, C11QR<C11RP> scheduler) {
                                    final C11RP info = c11rp2;
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                                    final C11QO c11qo = (C11QO) scheduler;
                                    AirCompressManager.LIZ.LJIIZILJ(1, info, new IAirCompressInterceptCallback() { // from class: X.11RF
                                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback
                                        public final void onNext() {
                                            c11qo.next(info);
                                        }
                                    });
                                }
                            });
                            c11qs.LIZIZ(new C11QT<C11RP>() { // from class: X.11RJ
                                @Override // X.C11QT
                                public final void LIZ(C11RP c11rp2, C11QR<C11RP> scheduler) {
                                    boolean z;
                                    boolean z2;
                                    C11RP info = c11rp2;
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                                    IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
                                    if (iGameCpCloudGameService != null && iGameCpCloudGameService.isShow()) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    IGameCpCloudGameService iGameCpCloudGameService2 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
                                    if (iGameCpCloudGameService2 != null && iGameCpCloudGameService2.userHasExecInstall()) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z && !z2) {
                                        C19547411Sz.LJIIIZ(info, true, z, z2);
                                        ((C11QO) scheduler).LIZ(2, "云游正在前台运行", info);
                                    } else {
                                        C19547411Sz.LJIIIZ(info, false, z, z2);
                                        ((C11QO) scheduler).next(info);
                                    }
                                }
                            });
                            c11qs.LIZIZ(new C11QT<C11RP>() { // from class: X.11RK
                                @Override // X.C11QT
                                public final void LIZ(C11RP info, C11QR<C11RP> scheduler) {
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                                    InstallGuideFloatWindowManager.LIZ.getClass();
                                    if (InstallGuideFloatWindowManager.LJ()) {
                                        InstallGuideFloatWindowManager.LJFF();
                                    }
                                    ((C11QO) scheduler).next(info);
                                }
                            });
                            c11qs.LIZIZ(new C11QT<C11RP>() { // from class: X.11RH
                                @Override // X.C11QT
                                public final void LIZ(C11RP c11rp2, C11QR<C11RP> scheduler) throws NumberFormatException {
                                    C11RP info = c11rp2;
                                    Intrinsics.checkNotNullParameter(info, "info");
                                    Intrinsics.checkNotNullParameter(scheduler, "scheduler");
                                    C11T2.LIZJ(info);
                                    ((C11QO) scheduler).next(info);
                                }
                            });
                            C19547411Sz.LJIIL(c11rp);
                            c11qs.LIZ(c11rp, c11qr);
                        }
                    };
                }
                AppFloatingWindowInterceptor.setDownloadInstallFeatureCallback(new IDownloadInstallFeatureCallback() { // from class: X.11RQ
                    @Override // com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback
                    public final void onAfterIntercept(boolean z) {
                        InstallGuideFloatWindowManager.LIZ.getClass();
                        if (InstallGuideFloatWindowManager.LJ()) {
                            InstallGuideFloatWindowManager.LJFF();
                        }
                    }

                    @Override // com.ss.android.downloadlib.install.IDownloadInstallFeatureCallback
                    public final void onBeforeIntercept(DownloadShortInfo downloadShortInfo, IBeforeInterceptCallback iBeforeInterceptCallback) throws NumberFormatException {
                        final C11RP c11rpLIZ = C11PV.LIZ(downloadShortInfo);
                        InstallGuideFloatWindowManager.LIZ.getClass();
                        InstallGuideFloatWindowManager.LJ = iBeforeInterceptCallback;
                        C11T2.LIZJ(c11rpLIZ);
                        C19547411Sz.LJIIL(c11rpLIZ);
                        AirCompressManager.LIZ.LJIIZILJ(1, c11rpLIZ, new IAirCompressInterceptCallback() { // from class: X.11RR
                            @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback
                            public final void onNext() {
                                boolean z;
                                boolean z2;
                                IBeforeInterceptCallback iBeforeInterceptCallback2;
                                IGameCpCloudGameService iGameCpCloudGameService = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
                                if (iGameCpCloudGameService != null && iGameCpCloudGameService.isShow()) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                IGameCpCloudGameService iGameCpCloudGameService2 = (IGameCpCloudGameService) C646030PFm.LIZ(IGameCpCloudGameService.class);
                                if (iGameCpCloudGameService2 != null && iGameCpCloudGameService2.userHasExecInstall()) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                if (z && !z2) {
                                    C19547411Sz.LJIIIZ(c11rpLIZ, true, z, z2);
                                    return;
                                }
                                C19547411Sz.LJIIIZ(c11rpLIZ, false, z, z2);
                                InstallGuideFloatWindowManager.LIZ.getClass();
                                if (InstallGuideFloatWindowManager.LJ()) {
                                    Integer value = C1921230zzC.LIZ.getValue();
                                    if (value != null && value.intValue() == 3 && InstallGuideFloatWindowManager.LJII() && C11TX.LIZ()) {
                                        InstallGuideFloatWindowManager.LJIIIIZZ(2);
                                        return;
                                    }
                                    InstallGuideFloatWindowManager.LJFF();
                                }
                                Object obj = InstallGuideFloatWindowManager.LJ;
                                if (!(obj instanceof IBeforeInterceptCallback) || (iBeforeInterceptCallback2 = (IBeforeInterceptCallback) obj) == null) {
                                    return;
                                }
                                iBeforeInterceptCallback2.onDenied();
                            }
                        });
                    }
                });
            }
            if (!LJ()) {
                return;
            }
            C1478570oTE.LIZ().LIZJ(C11S5.class).subscribe(new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(95), 25));
            HostProxy.getHostService().getHostAppService().registerLiveLifeCycleListener(new InterfaceC2252571CzM() { // from class: X.11TA
                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(outState, "outState");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                }

                @Override // X.InterfaceC2252571CzM
                public final void LJ(boolean z, boolean z2) {
                    if (!z2) {
                        if (!z) {
                            GameCPLogger.LIZIZ("InstallGuideFloatWindowManager", "onDesktopToForeground");
                            AbstractC19599511fS abstractC19599511fSLIZ = C19615311i0.LIZ();
                            if (abstractC19599511fSLIZ != null) {
                                abstractC19599511fSLIZ.LIZ();
                                return;
                            }
                            return;
                        }
                        GameCPLogger.LIZIZ("InstallGuideFloatWindowManager", "onForegroundToDesktop");
                    }
                }
            });
        }
    }

    public static void LJIIIIZZ(final int i) {
        InterfaceC19547311Sy interfaceC19547311Sy;
        Activity currentActivity = HostProxy.getHostService().getHostAppService().getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        if (i == 1) {
            interfaceC19547311Sy = null;
        } else {
            interfaceC19547311Sy = new InterfaceC19547311Sy() { // from class: X.11RS
                @Override // X.InterfaceC19547311Sy
                public final void onGranted() {
                    IBeforeInterceptCallback iBeforeInterceptCallback;
                    C11RM c11rm;
                    if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                        InstallGuideFloatWindowManager.LIZ.getClass();
                        Object obj = InstallGuideFloatWindowManager.LJ;
                        if ((obj instanceof C11RM) && (c11rm = (C11RM) obj) != null) {
                            c11rm.onGranted();
                        }
                    }
                    InstallGuideFloatWindowManager.LIZ.getClass();
                    Object obj2 = InstallGuideFloatWindowManager.LJ;
                    if ((obj2 instanceof IBeforeInterceptCallback) && (iBeforeInterceptCallback = (IBeforeInterceptCallback) obj2) != null) {
                        iBeforeInterceptCallback.onGranted();
                    }
                }
            };
        }
        final OverlayPermissionDialog overlayPermissionDialog = new OverlayPermissionDialog(currentActivity, interfaceC19547311Sy, i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(overlayPermissionDialog);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(overlayPermissionDialog, new DialogInterface.OnDismissListener() { // from class: X.11Sk
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                IBeforeInterceptCallback iBeforeInterceptCallback;
                C11RM c11rm;
                if (i == 2 && !overlayPermissionDialog.getHadClickOk()) {
                    if (HostProxy.getHostService().getHostDownloadService().LJFF()) {
                        InstallGuideFloatWindowManager.LIZ.getClass();
                        Object obj = InstallGuideFloatWindowManager.LJ;
                        if ((obj instanceof C11RM) && (c11rm = (C11RM) obj) != null) {
                            c11rm.onDenied();
                        }
                    }
                    InstallGuideFloatWindowManager.LIZ.getClass();
                    Object obj2 = InstallGuideFloatWindowManager.LJ;
                    if ((obj2 instanceof IBeforeInterceptCallback) && (iBeforeInterceptCallback = (IBeforeInterceptCallback) obj2) != null) {
                        iBeforeInterceptCallback.onDenied();
                    }
                }
                if (overlayPermissionDialog.getHadClickOk()) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    GamePromoteTrack.LIZIZ(linkedHashMap);
                    C19552811Vb.LJI("livesdk_mini_game_window_setting_open", new String[]{"Room", "PageSourceLog"}, linkedHashMap);
                } else if (overlayPermissionDialog.getHadClickIgnore()) {
                    C0WXC.LIZ(ProfileManager.VERSION);
                } else if (overlayPermissionDialog.getHadClickClose()) {
                    C0WXC.LIZ("2");
                } else {
                    C0WXC.LIZ("3");
                }
            }
        });
        int i2 = C826890WPc.LIZIZ().getInt("live.key.INSTALL_OVERLAY_PERMISSION_FIBONACCO_NUM", 0);
        C826890WPc.LIZ().putLong("live.key.INSTALL_OVERLAY_PERMISSION_LAST_TIME", System.currentTimeMillis()).apply();
        C826890WPc.LIZ().putInt("live.key.INSTALL_OVERLAY_PERMISSION_FIBONACCO_NUM", i2 + 1).apply();
    }
}
