package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.gamecp.download.api.model.DownloadAlertDialogInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11XI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11XI {
    public static final C11XI LIZ = new C11XI();
    public static final String LIZIZ = C11XI.class.getSimpleName();
    public static final AtomicBoolean LIZJ = new AtomicBoolean();
    public static final AtomicBoolean LIZLLL = new AtomicBoolean();
    public static final AtomicBoolean LJ = new AtomicBoolean();
    public static final AtomicBoolean LJFF = new AtomicBoolean();

    public static void LIZ(JSONObject settings) {
        Intrinsics.checkNotNullParameter(settings, "settings");
        AtomicBoolean atomicBoolean = LIZJ;
        if (atomicBoolean.get()) {
            return;
        }
        C11W1.LJ(LIZIZ, "innerInit", "Runtime替换逻辑初始化完成");
        C19565611Zz.LIZJ(C11PA.class, new C11PA() { // from class: X.11W7
            public static final AtomicBoolean LIZJ = new AtomicBoolean();
            public JSONObject LIZ;
            public final AtomicInteger LIZIZ = new AtomicInteger(8);

            @Override // X.C11PA
            public final JSONObject getTTDownloaderAdSettings() {
                JSONObject jSONObjectLIZIZ = C11XO.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(jSONObjectLIZIZ, "getDownloadSettings(...)");
                AtomicBoolean atomicBoolean2 = LIZJ;
                if (!atomicBoolean2.get()) {
                    C11W1.LJ("AdSDKSettingsProviderImpl", "getTTDownloaderSettings", "使用Runtime能力,对初始化注入的settings做补充");
                    atomicBoolean2.set(true);
                    this.LIZ = jSONObjectLIZIZ;
                }
                if (this.LIZIZ.decrementAndGet() >= 0) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("最终生成的settings值为:");
                    sb.append(jSONObjectLIZIZ);
                    C11W1.LJ("AdSDKSettingsProviderImpl", "getTTDownloaderSettings", StringBuilderCache.release(sb));
                }
                JSONObject jSONObject = this.LIZ;
                if (jSONObject != null) {
                    return jSONObject;
                }
                return jSONObjectLIZIZ;
            }
        });
        C19565611Zz.LIZJ(InterfaceC19558411Xf.class, new InterfaceC19558411Xf() { // from class: X.11XQ
            @Override // X.InterfaceC19558411Xf
            public void onAdEvent(C11XH eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                C11W1.LJ("AdEventProviderImpl", "onEvent", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的广告侧埋点");
                InterfaceC19558811Xj interfaceC19558811Xj = C11XO.LIZJ;
                if (interfaceC19558811Xj != null) {
                    interfaceC19558811Xj.onEvent(eventModel);
                }
            }

            @Override // X.InterfaceC19558411Xf
            public void onAdV3Event(C11XH eventModel) {
                Intrinsics.checkNotNullParameter(eventModel, "eventModel");
                C11W1.LJ("AdEventProviderImpl", "onEventV3", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的v3广告侧埋点");
                InterfaceC19558811Xj interfaceC19558811Xj = C11XO.LIZJ;
                if (interfaceC19558811Xj != null) {
                    interfaceC19558811Xj.onV3Event(eventModel);
                }
            }

            @Override // X.InterfaceC19558411Xf
            public final void sendUserEvent(String label, JSONObject extJson) {
                Intrinsics.checkNotNullParameter(label, "label");
                Intrinsics.checkNotNullParameter(extJson, "extJson");
                C11W1.LJ("AdEventProviderImpl", "sendUserEvent", "未采用Runtime能力,使用初始化注入的能力,发送下载SDK的用户侧埋点");
                InterfaceC19559711Xs interfaceC19559711Xs = C11XO.LJIILJJIL;
                if (interfaceC19559711Xs != null) {
                    interfaceC19559711Xs.onUserEvent(label, extJson);
                }
            }
        });
        C19565611Zz.LIZJ(C11W2.class, new C11W2() { // from class: X.11XZ
            @Override // X.C11W2
            public final void d() {
            }

            @Override // X.C11W2
            public final void e() {
            }

            @Override // X.C11W2
            public final void onSendLog(String message, int i) {
                Intrinsics.checkNotNullParameter(message, "message");
                InterfaceC19559611Xr interfaceC19559611Xr = C11XO.LJIILL;
                if (interfaceC19559611Xr != null) {
                    if (i <= 3) {
                        interfaceC19559611Xr.logD(message);
                    } else {
                        interfaceC19559611Xr.logE(message);
                    }
                }
            }
        });
        C19565611Zz.LIZJ(InterfaceC19564511Zo.class, new InterfaceC19564511Zo() { // from class: X.11af
            public final boolean LIZ;
            public final C19574111bM LIZIZ;

            {
                boolean z;
                if (C11XO.LIZLLL == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ = z;
                this.LIZIZ = new C19574111bM();
            }

            @Override // X.InterfaceC19564511Zo
            public final Dialog LIZIZ(DownloadAlertDialogInfo downloadAlertDialogInfo) {
                Intrinsics.checkNotNullParameter(downloadAlertDialogInfo, "downloadAlertDialogInfo");
                if (this.LIZ) {
                    C11W1.LJ("AdHostUIProviderImpl", "showDialog", "未使用Runtime能力且初始化未注入UI能力, 使用SDK内置的能力展示AlertDialog");
                    return this.LIZIZ.LIZIZ(downloadAlertDialogInfo);
                }
                C11W1.LJ("AdHostUIProviderImpl", "showDialog", "使用初始化注入的UI能力展示AlertDialog");
                return C11XO.LIZLLL.LIZIZ(downloadAlertDialogInfo);
            }

            @Override // X.InterfaceC19564511Zo
            public final void LIZ(int i, Context context, C11UM c11um, String message, int i2) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(message, "message");
                if (this.LIZ) {
                    C11W1.LJ("AdHostUIProviderImpl", "showToast", "未使用Runtime能力且初始化未注入UI能力, 使用SDK内置的能力展示Toast");
                    this.LIZIZ.LIZ(context, message);
                } else {
                    C11W1.LJ("AdHostUIProviderImpl", "showToast", "使用初始化注入的UI能力展示Toast");
                    C11XO.LIZLLL.LIZ(context, message);
                }
            }
        });
        C19565611Zz.LIZJ(C11WD.class, new C11WD() { // from class: X.11WF
            @Override // X.C11WC
            public final void LIZ(C11WE httpCallback) throws JSONException {
                Intrinsics.checkNotNullParameter(httpCallback, "httpCallback");
                JSONObject jSONObject = C11XO.LIZ;
                C11W1.LJ("AdNetworkProviderImpl", "postBody", "初始化未注入网络请求实现");
                new IllegalStateException("初始化未注入网络请求实现");
                C11WB c11wb = httpCallback.LJ;
                C11XA c11xa = httpCallback.LIZ;
                String str = httpCallback.LIZIZ;
                byte[] bArr = httpCallback.LIZJ;
                C11WD c11wd = httpCallback.LIZLLL;
                if (c11wb.LJ.get() < 6) {
                    c11wb.LJ.incrementAndGet();
                    c11wb.LIZ(c11xa, str, bArr, c11wd);
                } else {
                    C11WB.LJFF("当前网络不佳，请稍后再试");
                    c11wb.LJ.set(0);
                    C11WU.LIZJ(107, c11xa.LIZ.LIZ);
                }
            }
        });
        C19565611Zz.LIZJ(InterfaceC19564011Zj.class, new InterfaceC19564011Zj() { // from class: X.11Zy
            public final boolean LIZ;
            public final C19565711a0 LIZIZ;

            {
                boolean z;
                if (C11XO.LJ == null) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ = z;
                this.LIZIZ = new C19565711a0();
            }

            @Override // X.InterfaceC19564011Zj
            public final boolean hasPermissions(Context context, List<String> permissions) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                C11W1.LJ("AdPermissionProviderImpl", "hasPermissions", "未开启Runtime能力,使用初始化注入能力检查权限");
                boolean z = true;
                for (String str : permissions) {
                    if ((this.LIZ && !this.LIZIZ.hasPermission(context, str)) || (!this.LIZ && !C11XO.LJ.hasPermission(context, str))) {
                        z = false;
                    }
                }
                return z;
            }

            @Override // X.InterfaceC19564011Zj
            public final boolean LIZ(Activity activity, final List permissions, final C19563911Zi callback) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(callback, "callback");
                try {
                    C11W1.LJ("AdPermissionProviderImpl", "requestPermission", "未采用Runtime的能力,依然使用初始化注入的能力请求权限");
                    if (this.LIZ) {
                        C11W1.LJ("AdPermissionProviderImpl", "requestPermission", "初始化未注入权限申请能力,采用SDK内置的默认能力申请权限");
                        this.LIZIZ.LIZ(activity, (String[]) permissions.toArray(new String[0]), new InterfaceC19563511Ze() { // from class: X.11Zl
                            @Override // X.InterfaceC19563511Ze
                            public final void onGranted() {
                                ((C19563911Zi) callback).LIZ(true, new ArrayList());
                            }

                            @Override // X.InterfaceC19563511Ze
                            public final void onDenied(String str) {
                                InterfaceC19564111Zk interfaceC19564111Zk = callback;
                                new ArrayList();
                                ((C19563911Zi) interfaceC19564111Zk).LIZ(false, permissions);
                            }
                        });
                        return true;
                    }
                    C11W1.LJ("AdPermissionProviderImpl", "requestPermission", "使用初始化注入的权限申请能力申请权限");
                    C11XO.LJ.LIZ(activity, (String[]) permissions.toArray(new String[0]), new C19564311Zm(callback, permissions));
                    return true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.do.ru.im.AdPermissionProviderImpl", "repe", "java/lang/Exception", ProfileManager.VERSION);
                    C11W1.LJFF("AdPermissionProviderImpl", "requestPermission", "申请权限过程中抛出异常,返回错误的结果");
                    return false;
                }
            }

            @Override // X.InterfaceC19564011Zj
            public final void onRequestPermissionsResult(Activity activity, int i, List<String> permissions, int[] grantResults) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(permissions, "permissions");
                Intrinsics.checkNotNullParameter(grantResults, "grantResults");
                if (this.LIZ) {
                    this.LIZIZ.onRequestPermissionsResult(activity, (String[]) permissions.toArray(new String[0]), grantResults);
                } else {
                    C11W1.LJ("AdPermissionProviderImpl", "onRequestPermissionsResult", "使用初始化注入的能力,暴露SDK内部Activity的onRequestPermissionsResult回调");
                    C11XO.LJ.onRequestPermissionsResult(activity, (String[]) permissions.toArray(new String[0]), grantResults);
                }
            }
        });
        C19565611Zz.LIZJ(InterfaceC19559411Xp.class, new InterfaceC19559411Xp() { // from class: X.11aG
            @Override // X.InterfaceC19559411Xp
            public final void LIZ(String serviceName, JSONObject category, JSONObject metric) {
                Intrinsics.checkNotNullParameter(serviceName, "serviceName");
                Intrinsics.checkNotNullParameter(category, "category");
                Intrinsics.checkNotNullParameter(metric, "metric");
                if (C19567111aE.LIZIZ == null) {
                    synchronized (C19567111aE.class) {
                        if (C19567111aE.LIZIZ == null) {
                            C19567111aE.LIZIZ = new C19567111aE();
                        }
                    }
                }
                C19567111aE.LIZIZ.getClass();
                C19567111aE.LIZJ(serviceName, category, metric);
            }
        });
        C19565611Zz.LIZJ(InterfaceC19555211Vz.class, new InterfaceC19555211Vz() { // from class: X.11W4
            @Override // X.InterfaceC19555211Vz
            public final C11XK getAppUserInfo() {
                C11XK c11xkLIZ;
                C11W3 c11w3 = C11XO.LJIJJ;
                if (c11w3 != null) {
                    c11xkLIZ = c11w3.LIZ();
                } else {
                    c11xkLIZ = null;
                }
                Intrinsics.checkNotNullExpressionValue(c11xkLIZ, "getAppInfo(...)");
                return c11xkLIZ;
            }
        });
        C19565611Zz.LIZJ(C11WO.class, new C11WO() { // from class: X.11XY
            @Override // X.C11WO
            public final boolean isAppBackground() {
                C11WO c11wo = C11XO.LJIIZILJ;
                if (c11wo != null) {
                    return c11wo.isAppBackground();
                }
                return false;
            }

            @Override // X.C11WO
            public final boolean installInterceptChecker(boolean z) {
                C11WO c11wo = C11XO.LJIIZILJ;
                if (c11wo != null) {
                    return c11wo.installInterceptChecker(z);
                }
                return false;
            }
        });
        C19565611Zz.LIZJ(InterfaceC19562711Yw.class, new InterfaceC19562711Yw() { // from class: X.11Yo
            public final boolean LIZ;

            {
                boolean z;
                if (C11XO.LJIJ != null) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ = z;
            }

            @Override // X.InterfaceC19562711Yw
            public final void LIZJ(Context context, String str) {
                if (this.LIZ) {
                    InterfaceC19562711Yw interfaceC19562711Yw = C11XO.LJIJ;
                    if (interfaceC19562711Yw != null) {
                        interfaceC19562711Yw.LIZJ(context, str);
                        return;
                    }
                    return;
                }
                C11W1.LJFF("AdDownloadActionProviderImpl", "onOpenApp", "未注入跳转能力,执行失败");
            }

            @Override // X.InterfaceC19562711Yw
            public final boolean openUrl(Context context, String str) {
                if (this.LIZ) {
                    InterfaceC19562711Yw interfaceC19562711Yw = C11XO.LJIJ;
                    if (interfaceC19562711Yw != null) {
                        return interfaceC19562711Yw.openUrl(context, str);
                    }
                    return false;
                }
                C11W1.LJFF("AdDownloadActionProviderImpl", "openUrl", "未注入跳转能力,执行失败");
                return false;
            }

            @Override // X.InterfaceC19562711Yw
            public final void LIZ(Context context, C11UI downloadModel, C11XE c11xe, C11XF c11xf) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                if (this.LIZ) {
                    InterfaceC19562711Yw interfaceC19562711Yw = C11XO.LJIJ;
                    if (interfaceC19562711Yw != null) {
                        interfaceC19562711Yw.LIZ(context, downloadModel, c11xe, c11xf);
                        return;
                    }
                    return;
                }
                C11W1.LJFF("AdDownloadActionProviderImpl", "onJumpManagementPage", "未注入跳转能力,执行失败");
            }

            @Override // X.InterfaceC19562711Yw
            public final void LIZIZ(Context context, C11UM downloadModel, C11Z1 c11z1, C11Z4 c11z4) {
                Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
                if (this.LIZ) {
                    InterfaceC19562711Yw interfaceC19562711Yw = C11XO.LJIJ;
                    if (interfaceC19562711Yw != null) {
                        interfaceC19562711Yw.LIZIZ(context, downloadModel, c11z1, c11z4);
                        return;
                    }
                    return;
                }
                C11W1.LJFF("AdDownloadActionProviderImpl", "onItemClick", "未注入跳转能力,执行失败");
            }
        });
        atomicBoolean.set(true);
        C11XO.LJIJI.onInitFinish();
    }
}
