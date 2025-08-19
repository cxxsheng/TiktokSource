package X;

import Y.ACListenerS561S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCPService;
import com.bytedance.android.gamecp.business.compress.AirCompressManager;
import com.bytedance.android.gamecp.business.download.DownloadOuterService;
import com.bytedance.android.gamecp.business.init.GameCpDownloadEventSender;
import com.bytedance.android.gamecp.business.orderdownload.order.impl.GameOrderDownloadWaitDownloadSDKInit;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.download.addownload.compliance.OriginUrlCache;
import com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo;
import com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.AbsOpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XN {
    public static final C11XN LIZ = new C11XN();
    public static final String LIZIZ = "bpea-TTDownloaderFactory_game";
    public static final String LIZJ = "bpea-TTDownloaderFactory_ad";
    public static final String LIZLLL = "bpea-TTDownloaderFactory_common";
    public static volatile boolean LJ;

    /* JADX WARN: Type inference failed for: r2v0, types: [X.11XP] */
    /* JADX WARN: Type inference failed for: r3v0, types: [X.11Xd, X.11Xz] */
    public static void LIZ(Context context, final InterfaceC19543311Rk interfaceC19543311Rk) {
        GameCPLogger.LIZIZ("TTDownloaderFactory", "start init");
        final ?? r2 = new InterfaceC19544711Ry(interfaceC19543311Rk) { // from class: X.11XP
            public final InterfaceC19543311Rk LIZ;

            @Override // X.InterfaceC19544711Ry
            public final void LIZ(C11XH eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
            }

            /* JADX WARN: Type inference failed for: r0v2, types: [X.11Y8] */
            public final C11Y8 LIZLLL() {
                Lazy lazy = GameCpDownloadEventSender.LIZ;
                final InterfaceC19543311Rk controller = this.LIZ;
                Intrinsics.checkNotNullParameter(controller, "controller");
                return new InterfaceC19559511Xq() { // from class: X.11Y8
                    @Override // X.InterfaceC19559511Xq
                    public final void LIZ(C11XH c11xh, int i) throws JSONException {
                        String strOptString;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("interceptDownloadEvent interceptCode:");
                        sb.append(i);
                        GameCPLogger.LIZ("GameCpDownloadEventSender", StringBuilderCache.release(sb));
                        if (!((Boolean) GameCpDownloadEventSender.LIZ.getValue()).booleanValue()) {
                            GameCPLogger.LIZ("GameCpDownloadEventSender", " 开关屏蔽 return");
                            return;
                        }
                        Intrinsics.checkNotNull(c11xh);
                        JSONObject jSONObject = c11xh.LJIILJJIL;
                        Integer numValueOf = null;
                        if (jSONObject != null) {
                            strOptString = jSONObject.optString("product_type");
                        } else {
                            strOptString = null;
                        }
                        if (!Intrinsics.areEqual(strOptString, "live_union")) {
                            GameCPLogger.LIZ("GameCpDownloadEventSender", "非联运，return");
                            return;
                        }
                        InterfaceC19560311Xy interfaceC19560311Xy = new InterfaceC19560311Xy() { // from class: X.11YC
                            @Override // X.InterfaceC19560311Xy
                            public void onClickStartRealDownloadEvent(InterfaceC19543311Rk controller2, C11XH eventModel) {
                                String strOptString2;
                                Intrinsics.checkNotNullParameter(controller2, "controller");
                                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                                JSONObject jSONObject2 = eventModel.LJIILJJIL;
                                if (jSONObject2 != null) {
                                    strOptString2 = jSONObject2.optString("unity_label");
                                } else {
                                    strOptString2 = null;
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("real start label ");
                                sb2.append(strOptString2);
                                GameCPLogger.LIZ("GameCpDownloadEventSender", StringBuilderCache.release(sb2));
                                if (!Intrinsics.areEqual(strOptString2, "real_start_download_for_no_wifi")) {
                                    return;
                                }
                                JSONObject jSONObject3 = eventModel.LJIILJJIL;
                                controller2.getClass();
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("click_start_real_download", jSONObject3, "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
                            }
                        };
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("event1013 ");
                        sb2.append(interfaceC19560311Xy);
                        GameCPLogger.LIZ("GameCpDownloadEventSender", StringBuilderCache.release(sb2));
                        if (i == 1) {
                            if (Intrinsics.areEqual(c11xh.LJIILIIL, "download_failed")) {
                                JSONObject jSONObject2 = c11xh.LJIILJJIL;
                                if (jSONObject2 != null) {
                                    numValueOf = Integer.valueOf(jSONObject2.optInt("fail_status"));
                                }
                                GameCPLogger.LIZ("GameCpDownloadEventSender", "handleSendV3Event eventName:" + c11xh + ".v3EventName fail:" + numValueOf);
                                if (numValueOf != null && numValueOf.intValue() == 1013) {
                                    try {
                                        c11xh.LJIILJJIL.put("gamecp_is_real_download", false);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.a.g.bu.ini.nor11", "apfai2ep", "java/lang/Exception", ProfileManager.VERSION);
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    }
                                    GameCPLogger.LIZ("GameCpDownloadEventSender", "download_fail 1013 新增字段:gamecp_is_real_download");
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i == 2) {
                            if (Intrinsics.areEqual(c11xh.LJIILIIL, "click_start")) {
                                try {
                                    c11xh.LJIILJJIL.put("gamecp_is_real_download", false);
                                    return;
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.b.a.g.bu.ini.nor11", "apclste", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                    return;
                                }
                            }
                            return;
                        }
                        if (i == 3) {
                            interfaceC19560311Xy.onClickStartRealDownloadEvent(controller, c11xh);
                        }
                    }
                };
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC19543311Rk, "controller");
                this.LIZ = interfaceC19543311Rk;
            }

            @Override // X.InterfaceC19544711Ry
            public final void LIZIZ(C11XH eventModel) throws JSONException {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                LIZJ(eventModel);
            }

            @Override // X.InterfaceC19544711Ry
            public final void LIZJ(C11XH eventModel) throws JSONException {
                String strOptString;
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                String str = eventModel.LIZIZ;
                if (str != null && str.equals("lynx_landing_page")) {
                    try {
                        new JSONObject().put("detail", eventModel.toString());
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.g.bu.ini.dow8", "senv3e", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
                Lazy lazy = GameCpDownloadEventSender.LIZ;
                if (((List) GameCpDownloadEventSender.LIZIZ.getValue()).contains(eventModel.LJIILIIL)) {
                    JSONObject jSONObject = eventModel.LJIILJJIL;
                    if (jSONObject != null) {
                        strOptString = jSONObject.optString("product_type");
                    } else {
                        strOptString = null;
                    }
                    if (Intrinsics.areEqual(strOptString, "live_union")) {
                        new GameCPService().handleSendV3Event(eventModel.LJIILIIL, eventModel.LJIILJJIL);
                    }
                }
                InterfaceC19543311Rk interfaceC19543311Rk2 = this.LIZ;
                String str2 = eventModel.LJIILIIL;
                JSONObject jSONObject2 = eventModel.LJIILJJIL;
                interfaceC19543311Rk2.getClass();
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str2, jSONObject2, "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        };
        C19550711Ug c19550711Ug = C19550511Ue.LIZLLL(context).LIZ;
        InterfaceC19566311a6 interfaceC19566311a6 = new InterfaceC19566311a6() { // from class: X.11cN
            @Override // X.InterfaceC19566311a6
            public final void onRequestPermissionsResult(Activity activity, String[] permissions, int[] grantResults) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(grantResults, "grantResults");
            }

            @Override // X.InterfaceC19566311a6
            public final boolean hasPermission(Context context2, String permission) {
                Intrinsics.checkNotNullParameter(context2, "context");
                Intrinsics.checkNotNullParameter(permission, "permission");
                if (ContextCompat.checkSelfPermission(context2, permission) == 0) {
                    return true;
                }
                return false;
            }

            @Override // X.InterfaceC19566311a6
            public final void LIZ(final Activity activity, String[] permissions, InterfaceC19563511Ze interfaceC19563511Ze) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                final C19543111Ri c19543111Ri = (C19543111Ri) interfaceC19543311Rk;
                c19543111Ri.getClass();
                for (final String str : permissions) {
                    if (ContextCompat.checkSelfPermission(activity, permissions[0]) != 0) {
                        EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-ad_download_na_ttdownloaderfactory"));
                        ezPermissionRequestBuilderWith.permissions(str);
                        final C19564311Zm c19564311Zm = (C19564311Zm) interfaceC19563511Ze;
                        ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.11cP
                            @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                            public final void onResult(boolean z, List<String> list, List<String> list2) {
                                if (!z) {
                                    if (!ActivityCompat.shouldShowRequestPermissionRationale(activity, str)) {
                                        C19543111Ri c19543111Ri2 = c19543111Ri;
                                        Activity activity2 = activity;
                                        c19543111Ri2.getClass();
                                        DmtDialog.Builder builder = new DmtDialog.Builder(activity2);
                                        builder.setMessage(R.string.__res_0x7f110662);
                                        builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                                        builder.setPositiveButton(R.string.__res_0x7f111e64, new ACListenerS561S0100000_39(activity2, 11));
                                        builder.create().showDmtDialog();
                                    }
                                    c19564311Zm.onDenied(str);
                                    return;
                                }
                                c19564311Zm.onGranted();
                            }
                        });
                        return;
                    }
                }
                ((C19564311Zm) interfaceC19563511Ze).onGranted();
            }
        };
        c19550711Ug.getClass();
        C11XO.LJ = interfaceC19566311a6;
        C11XO.LIZJ = new InterfaceC19558811Xj() { // from class: X.11Rz
            @Override // X.InterfaceC19558811Xj
            public void onEvent(C11XH eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                r2.LIZIZ(eventModel);
            }

            @Override // X.InterfaceC19558811Xj
            public void onV3Event(C11XH eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                r2.LIZJ(eventModel);
            }
        };
        C11XO.LJIILLIIL = r2.LIZLLL();
        C11XO.LIZLLL = new InterfaceC19569911ag() { // from class: X.11bF
            @Override // X.InterfaceC19569911ag
            public final Dialog LIZIZ(final DownloadAlertDialogInfo downloadAlertDialogInfo) {
                Intrinsics.checkNotNullParameter(downloadAlertDialogInfo, "downloadAlertDialogInfo");
                interfaceC19543311Rk.getClass();
                AlertDialog.Builder builder = new AlertDialog.Builder(downloadAlertDialogInfo.LIZ);
                builder.setTitle(downloadAlertDialogInfo.LIZIZ);
                builder.setMessage(downloadAlertDialogInfo.LIZJ);
                builder.setPositiveButton(downloadAlertDialogInfo.LIZLLL, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 9));
                builder.setNegativeButton(downloadAlertDialogInfo.LJ, new ACListenerS561S0100000_39(downloadAlertDialogInfo, 10));
                builder.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.11bJ
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        InterfaceC19573911bK interfaceC19573911bK = downloadAlertDialogInfo.LJII;
                        if (interfaceC19573911bK != null) {
                            interfaceC19573911bK.onCancel(dialogInterface);
                        }
                    }
                });
                Drawable drawable = downloadAlertDialogInfo.LJI;
                if (drawable != null) {
                    builder.setIcon(drawable);
                }
                AlertDialog alertDialogShow = builder.show();
                Intrinsics.checkNotNullExpressionValue(alertDialogShow, "show(...)");
                alertDialogShow.setCanceledOnTouchOutside(downloadAlertDialogInfo.LJFF);
                return alertDialogShow;
            }

            @Override // X.InterfaceC19569911ag
            public final void LIZ(Context context2, String str) {
                if (str != null) {
                    ToastUtil.LIZIZ(str, 0);
                }
            }
        };
        C19553711Vk c19553711Vk = new C19553711Vk() { // from class: X.11Ui
        };
        C11XO.LJII = c19553711Vk;
        AppDownloader.getInstance().setAppDownloadMonitorListener(c19553711Vk);
        C11XO.LJFF = new C11WA() { // from class: X.11W9
            @Override // X.C11WA
            public final JSONObject get() {
                C11XN.LIZ.getClass();
                JSONObject downloadSettings = GlobalInfo.getDownloadSettings();
                Intrinsics.checkNotNullExpressionValue(downloadSettings, "getDownloadSettings(...)");
                return downloadSettings;
            }
        };
        final ?? r3 = new InterfaceC19560411Xz() { // from class: X.11Xd
            @Override // X.InterfaceC19560411Xz
            public final boolean isAppInBackground() {
                interfaceC19543311Rk.getClass();
                return AppMonitor.INSTANCE.isAppBackground();
            }
        };
        C11XO.LJI = r3;
        AppStatusManager.getInstance().setInnerAppStatusChangeCaller(new AppStatusManager.InnerAppStatusChangeCaller() { // from class: X.11Xg
            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.InnerAppStatusChangeCaller
            public final boolean isAppInBackground() {
                return r3.isAppInBackground();
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append(AppContextManager.INSTANCE.getApplicationContext().getPackageName());
        sb.append(".fileprovider");
        String strRelease = StringBuilderCache.release(sb);
        if (strRelease == null) {
            strRelease = "com.ss.android.ugc.aweme.fileprovider";
        }
        AppDownloader.getInstance().setFileProviderAuthority(strRelease);
        C11XO.LJIIIIZZ = new C11W0() { // from class: X.11Xl
            @Override // X.C11W0
            public final void LIZ(int i, JSONObject logExtr) {
                Intrinsics.checkNotNullParameter(logExtr, "logExtr");
            }
        };
        C11XO.LJIIJ = new C11Y6() { // from class: X.11Xw
        };
        C11XO.LJIIJJI = new InterfaceC19558011Xb() { // from class: X.11XR
            @Override // X.InterfaceC19558011Xb, com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
            public final boolean intercept(AppTaskBuilder appTaskBuilder) {
                return false;
            }

            @Override // X.InterfaceC19558011Xb
            public final TokenCert LIZIZ() {
                return TokenCert.Companion.with(C11XN.LIZJ);
            }

            @Override // X.InterfaceC19558011Xb
            public final TokenCert LIZ(C11XE controller, C11XF eventConfig, C11UI model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(controller, "controller");
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                return TokenCert.Companion.with(C11XN.LIZLLL);
            }

            @Override // X.InterfaceC19558011Xb
            public final TokenCert LIZJ(C11XE controller, C11XF eventConfig, C11UI model) {
                Intrinsics.checkNotNullParameter(model, "model");
                Intrinsics.checkNotNullParameter(controller, "controller");
                Intrinsics.checkNotNullParameter(eventConfig, "eventConfig");
                return TokenCert.Companion.with(C11XN.LIZIZ);
            }
        };
        AppDownloader.getInstance().setAppDownloadInterceptor(new IAppDownloadInterceptor() { // from class: X.11Xa
            @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadInterceptor
            public final boolean intercept(AppTaskBuilder appTaskBuilder) {
                return C11XO.LJIIJJI.intercept(appTaskBuilder);
            }
        });
        C11XO.LJIILIIL = new InterfaceC19552211Uv() { // from class: X.11TY
            @Override // X.InterfaceC19552211Uv
            public final void handleDownloadTask(String taskgroup, JSONObject extJson) {
                Intrinsics.checkNotNullParameter(taskgroup, "taskgroup");
                Intrinsics.checkNotNullParameter(extJson, "extJson");
                new DownloadOuterService().handleDownloadTask(taskgroup, extJson);
            }
        };
        C11XO.LJIIL = new C11Y5() { // from class: X.11SA
            @Override // X.C11Y5
            public final int handleProgress(int i, long j) {
                return new DownloadOuterService().LJLLLL(i, j);
            }
        };
        C11XO.LJIILJJIL = new InterfaceC19559711Xs() { // from class: X.11XS
            @Override // X.InterfaceC19559711Xs
            public final void onUserEvent(String eventName, JSONObject jsonObject) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                interfaceC19543311Rk.getClass();
                TrackerAttributionWrapper.mobClickHelperOnEventV3(eventName, jsonObject, "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "com.bytedance.android.gamecp_business_impl.service.download.init.DownloadController", "onEventV3", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
            }
        };
        C11XO.LJIILL = new InterfaceC19559611Xr() { // from class: X.11Xm
            @Override // X.InterfaceC19559611Xr
            public final void logD(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }

            @Override // X.InterfaceC19559611Xr
            public final void logE(String message) {
                Intrinsics.checkNotNullParameter(message, "message");
            }
        };
        C11XO.LJIJ = new InterfaceC19562711Yw() { // from class: X.11ai
            @Override // X.InterfaceC19562711Yw
            public final void LIZ(Context context2, C11UI downloadModel, C11XE c11xe, C11XF c11xf) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            }

            @Override // X.InterfaceC19562711Yw
            public final void LIZIZ(Context context2, C11UM downloadModel, C11Z1 c11z1, C11Z4 c11z4) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
            }

            @Override // X.InterfaceC19562711Yw
            public final void LIZJ(Context context2, String str) {
            }

            @Override // X.InterfaceC19562711Yw
            public final boolean openUrl(Context context2, String str) {
                final boolean[] zArr = new boolean[1];
                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, str);
                smartRouteBuildRoute.addFlags(536870912);
                smartRouteBuildRoute.withCallback(new AbsOpenResultCallback() { // from class: X.11ak
                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onSuccess() {
                        zArr[0] = true;
                    }

                    @Override // com.bytedance.router.AbsOpenResultCallback, com.bytedance.router.OpenResultCallback
                    public final void onFail(String url, String errorMsg) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                        zArr[0] = false;
                    }
                });
                smartRouteBuildRoute.open();
                return zArr[0];
            }
        };
        C11XO.LJIIZILJ = new C11WO() { // from class: X.11Xc
            @Override // X.C11WO
            public final boolean installInterceptChecker(boolean z) {
                return false;
            }

            @Override // X.C11WO
            public final boolean isAppBackground() {
                interfaceC19543311Rk.getClass();
                return AppMonitor.INSTANCE.isAppBackground();
            }
        };
        C11XO.LJIJI = new C11SB() { // from class: X.11Rw
            @Override // X.C11SB
            public final void onInitFinish() {
                AtomicBoolean atomicBoolean = GameOrderDownloadWaitDownloadSDKInit.LIZIZ;
                synchronized (atomicBoolean) {
                    atomicBoolean.set(true);
                    Iterator it = ((CopyOnWriteArrayList) GameOrderDownloadWaitDownloadSDKInit.LIZ.getValue()).iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        ((C11OK) it.next()).LIZ(false);
                    }
                }
            }

            @Override // X.C11SB
            public void onSendAdEvent(C11XH downloadEventModel) {
                Intrinsics.checkNotNullParameter(downloadEventModel, "downloadEventModel");
                r2.LIZ(downloadEventModel);
            }

            @Override // X.C11SB
            public final void LIZ(C968600bCh appLinkCallbackModel) throws JSONException {
                Intrinsics.checkNotNullParameter(appLinkCallbackModel, "appLinkCallbackModel");
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("deeplink_schema", appLinkCallbackModel.LIZIZ);
                    jSONObject.put(Constants.PACKAGE_NAME, appLinkCallbackModel.LIZJ);
                    jSONObject.put("applink_scene", appLinkCallbackModel.LIZ);
                    C11S0.LIZ.LIZIZ(jSONObject);
                    C19544411Rv.LIZ(jSONObject);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.bu.ini.GameDownloaderFactory$getDownloadBusinessInterceptor$1", "onBeforeAppLink", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        C11XO.LJIJJ = new C11W3() { // from class: X.11XM
            @Override // X.C11W3
            public final C11XK LIZ() {
                interfaceC19543311Rk.getClass();
                User curUser = AccountProxyService.userService().getCurUser();
                C11XL c11xl = new C11XL();
                AppContextManager appContextManager = AppContextManager.INSTANCE;
                c11xl.LIZIZ = String.valueOf(appContextManager.getAppId());
                c11xl.LIZ = appContextManager.getAppName();
                c11xl.LIZJ = appContextManager.getChannel();
                c11xl.LIZLLL = appContextManager.getBussinessVersionName();
                c11xl.LJ = String.valueOf(appContextManager.getBussinessVersionCode());
                c11xl.LJFF = DeviceRegisterManager.getDeviceId();
                c11xl.LJI = AccountProxyService.userService().getCurUserId();
                c11xl.LJII = curUser.getUniqueId();
                c11xl.LJIIIZ = curUser.getSecUid();
                c11xl.LJIIIIZZ = curUser.isPhoneBinded();
                c11xl.LJIIJ = AccountProxyService.userService().isLogin();
                return new C11XK(c11xl);
            }
        };
        boolean zLIZ = C19535111Og.LIZ.LIZ();
        if (C11XO.LIZJ == null || C11XO.LJFF == null || C11XO.LJI == null || C11XO.LJIIJ == null) {
            C1303280juV.LIZ.getClass();
            C19555011Vx.LJ(true, true, "ttdownloader init error");
        }
        Downloader.getInstance(C11XO.LIZ()).setNotificationClickCallback(C11ZN.a);
        C11XO.LJIIIZ = C1303280juV.LIZ;
        AppDownloader.getInstance().setOpenInstallerListener(C11X9.LJIILIIL());
        if (C11XO.LIZIZ().optInt("pre_init_origincache", 0) == 1) {
            OriginUrlCache.getInstance();
        }
        if (!zLIZ) {
            C11XI c11xi = C11XI.LIZ;
            JSONObject jSONObjectLIZIZ = C11XO.LIZIZ();
            c11xi.getClass();
            C11XI.LIZ(jSONObjectLIZIZ);
        } else {
            C11L7.LIZ.LJ(new Runnable() { // from class: X.11XU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C11XI c11xi2 = C11XI.LIZ;
                    JSONObject jSONObjectLIZIZ2 = C11XO.LIZIZ();
                    c11xi2.getClass();
                    C11XI.LIZ(jSONObjectLIZIZ2);
                }
            }, 8000L);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init end, lru_download_info_cache_enable : ");
        JSONObject downloadSettings = GlobalInfo.getDownloadSettings();
        Intrinsics.checkNotNullExpressionValue(downloadSettings, "getDownloadSettings(...)");
        sb2.append(downloadSettings.optInt("lru_download_info_cache_enable"));
        GameCPLogger.LIZIZ("TTDownloaderFactory", StringBuilderCache.release(sb2));
        C19550811Uh c19550811Uh = C19550511Ue.LIZLLL(context).LIZJ;
        JSONObject downloadReverseExperimentValue = GlobalInfo.getDownloadReverseExperimentValue();
        c19550811Uh.getClass();
        C11XO.LJIJJLI = downloadReverseExperimentValue;
        if (C11X5.a == null) {
            C11X5.a = new InterfaceC19549411Tt() { // from class: X.11RO
                @Override // X.InterfaceC19549411Tt
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC19549411Tt
                public final void LIZ(C11PW downloadShortInfo, final C19590811e3 callback) {
                    Intrinsics.checkNotNullParameter(downloadShortInfo, "downloadShortInfo");
                    Intrinsics.checkNotNullParameter(callback, "callback");
                    C11RP c11rp = new C11RP(0);
                    c11rp.LJFF = downloadShortInfo.LJIIJJI;
                    c11rp.LIZJ = downloadShortInfo.LJ;
                    c11rp.LJI = downloadShortInfo.LJIIL;
                    AirCompressManager.LIZ.LJIIZILJ(7, c11rp, new IAirCompressInterceptCallback() { // from class: X.11RN
                        @Override // com.bytedance.android.gamecp.host_api.service.aircompress.IAirCompressInterceptCallback
                        public final void onNext() {
                            callback.onDenied();
                        }
                    });
                }
            };
        }
        GameCPLogger.LIZIZ("TTDownloaderFactory", "init end");
    }
}
