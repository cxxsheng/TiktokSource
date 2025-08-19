package X;

import android.app.Application;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.info.BdpAppInfoUtil;
import com.bytedance.bdp.appbase.base.permission.PermissionRequestCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback;
import com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkRequest;
import com.bytedance.bdp.appbase.service.shortcut.MicroApkManager;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.permission.subpage.microapk.MicroApkApiHelper;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457040HpL {
    public final LinkedHashMap<String, ArrayList<ApkInstallStatusCallback>> LIZ = new LinkedHashMap<>();
    public final Queue<ApkRequest> LIZIZ = new LinkedList();
    public int LIZJ = 0;
    public final /* synthetic */ MicroApkManager LIZLLL;

    public final int LIZJ() {
        int i;
        synchronized (this) {
            i = this.LIZJ;
        }
        return i;
    }

    public final void LJ() {
        Object objPoll;
        MicroApkManager microApkManager = this.LIZLLL;
        synchronized (this) {
            objPoll = ((LinkedList) this.LIZIZ).poll();
            if (objPoll != null) {
                microApkManager.LIZLLL = (ApkRequest) objPoll;
                LIZLLL(1);
            } else {
                LIZLLL(0);
            }
        }
        final ApkRequest apkRequest = (ApkRequest) objPoll;
        if (apkRequest != null) {
            MicroApkManager microApkManager2 = this.LIZLLL;
            int i = apkRequest.LJII;
            if (i != Integer.MAX_VALUE) {
                LIZIZ(apkRequest, i);
            } else {
                microApkManager2.LIZJ(apkRequest, new ApkInstallStatusCallback() { // from class: X.0HpQ
                    @Override // com.bytedance.bdp.appbase.service.protocol.shortcut.entity.ApkInstallStatusCallback
                    public final void onResult(int i2) {
                        this.LIZ.LIZIZ(apkRequest, i2);
                    }
                });
            }
        }
    }

    public final void LIZLLL(int i) {
        synchronized (this) {
            this.LIZJ = i;
        }
    }

    public C457040HpL(MicroApkManager microApkManager) {
        this.LIZLLL = microApkManager;
    }

    public final void LIZ(ApkRequest request, int i) {
        ArrayList<ApkInstallStatusCallback> arrayListRemove;
        Intrinsics.checkNotNullParameter(request, "request");
        String appId = request.getAppId();
        synchronized (this) {
            arrayListRemove = this.LIZ.remove(appId);
        }
        if (arrayListRemove != null && (i == 5 || i == 9 || i == 11)) {
            ToastUtils toastUtils = ToastUtils.INSTANCE;
            Application applicationContext = this.LIZLLL.LIZ.getApplicationContext();
            String string = this.LIZLLL.LIZ.getApplicationContext().getString(R.string.bdpapp_m_added_desktop);
            Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…g.bdpapp_m_added_desktop)");
            toastUtils.showToast(applicationContext, string, 0);
        }
        ArrayList<ApkInstallStatusCallback> arrayList = arrayListRemove;
        if (arrayList != null) {
            Iterator<ApkInstallStatusCallback> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onResult(i);
            }
            arrayList.clear();
        }
        LJ();
    }

    public final void LIZIZ(final ApkRequest req, int i) {
        Intrinsics.checkNotNullParameter(req, "req");
        final C457070HpO c457070HpO = new C457070HpO(this, req);
        if (i == 10) {
            final MicroApkManager microApkManager = this.LIZLLL;
            PermissionRequestCallback permissionRequestCallback = new PermissionRequestCallback() { // from class: X.0HpM
                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final void onGranted() throws JSONException {
                    final MicroApkManager microApkManager2 = microApkManager;
                    final ApkRequest apkRequest = req;
                    final C457070HpO c457070HpO2 = c457070HpO;
                    microApkManager2.getClass();
                    String downloadUrl = apkRequest.getDownloadUrl();
                    if (downloadUrl == null) {
                        if (c457070HpO2 != null) {
                            c457070HpO2.LIZ(apkRequest, 7);
                            return;
                        }
                        return;
                    }
                    if (((Boolean) microApkManager2.LJIIIZ.getValue()).booleanValue()) {
                        String deviceId = BdpAppInfoUtil.getInstance().getDeviceId(microApkManager2.LIZ.getAppInfo().getAppId());
                        if (!TextUtils.isEmpty(deviceId)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("\"hume_channel_id\":\"");
                            sb.append(deviceId);
                            sb.append('\"');
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(downloadUrl);
                            sb2.append("?append={");
                            sb2.append(URLEncoder.encode(strRelease));
                            sb2.append('}');
                            downloadUrl = StringBuilderCache.release(sb2);
                        } else {
                            MicroApkApiHelper.INSTANCE.reportMicroApkApiError(microApkManager2.LIZ, "installEntranceApk", false, null, "deviceId is null");
                        }
                    }
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("guid", downloadUrl);
                    jSONObject.put("app_name", microApkManager2.LIZ.getAppInfo().getAppName());
                    jSONObject.put("pkg_name", apkRequest.getPackageName());
                    jSONObject.put("download_url", downloadUrl);
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("product_type", "shortcut_apk");
                    jSONObject.put(MiPushMessage.KEY_EXTRA, jSONObject2);
                    ((DownloadService) microApkManager2.LIZ.getService(DownloadService.class)).createDownloadTask(DownloadModel.fromJson(jSONObject), new DownloadCallback() { // from class: X.0HpN
                        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                        public final void onSuccess(JSONObject jSONObject3) {
                        }

                        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                        public final void onFailure(int i2, String str) {
                            C1804890wxY.LIZLLL(microApkManager2.LIZ, "fail", C1804890wxY.LIZ(apkRequest.getRequestCaller()));
                            InterfaceC457100HpR interfaceC457100HpR = c457070HpO2;
                            if (interfaceC457100HpR != null) {
                                interfaceC457100HpR.LIZ(apkRequest, 2);
                            }
                        }

                        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
                        @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
                        public final void onDownloadTaskStateChanged(String str, JSONObject jSONObject3) {
                            if (str == null) {
                                return;
                            }
                            switch (str.hashCode()) {
                                case -1367724422:
                                    if (str.equals("cancel")) {
                                        C1804890wxY.LIZLLL(microApkManager2.LIZ, "cancel", C1804890wxY.LIZ(apkRequest.getRequestCaller()));
                                        InterfaceC457100HpR interfaceC457100HpR = c457070HpO2;
                                        if (interfaceC457100HpR != null) {
                                            interfaceC457100HpR.LIZ(apkRequest, 18);
                                            break;
                                        }
                                    }
                                    break;
                                case -1274442605:
                                    if (str.equals("finish")) {
                                        MicroApkManager microApkManager3 = microApkManager2;
                                        microApkManager3.LIZJ = true;
                                        C1804890wxY.LIZLLL(microApkManager3.LIZ, "success", C1804890wxY.LIZ(apkRequest.getRequestCaller()));
                                        if (!((Boolean) microApkManager2.LJIILIIL.getValue()).booleanValue()) {
                                            MicroApkApiHelper.INSTANCE.requestUploadUser(microApkManager2.LIZ, null);
                                        }
                                        if (microApkManager2.LJ()) {
                                            BdpPool.postMain(((Number) microApkManager2.LJIIJ.getValue()).intValue(), microApkManager2.LJIIZILJ);
                                            break;
                                        }
                                    }
                                    break;
                                case 3135262:
                                    if (str.equals("fail")) {
                                        C1804890wxY.LIZLLL(microApkManager2.LIZ, "fail", C1804890wxY.LIZ(apkRequest.getRequestCaller()));
                                        InterfaceC457100HpR interfaceC457100HpR2 = c457070HpO2;
                                        if (interfaceC457100HpR2 != null) {
                                            interfaceC457100HpR2.LIZ(apkRequest, 2);
                                            break;
                                        }
                                    }
                                    break;
                                case 96784904:
                                    if (str.equals("error") && microApkManager2.LJ()) {
                                        BdpPool.cancelRunnable(microApkManager2.LJIIZILJ);
                                        microApkManager2.LIZ(4);
                                        break;
                                    }
                                    break;
                                case 109757538:
                                    if (str.equals("start")) {
                                        ToastUtils toastUtils = ToastUtils.INSTANCE;
                                        Application applicationContext = microApkManager2.LIZ.getApplicationContext();
                                        String string = microApkManager2.LIZ.getApplicationContext().getString(R.string.bdpapp_m_micro_apk_start_download);
                                        Intrinsics.checkNotNullExpressionValue(string, "context.applicationConte…micro_apk_start_download)");
                                        toastUtils.showToast(applicationContext, string, 1);
                                        break;
                                    }
                                    break;
                                case 1957569947:
                                    if (str.equals("install") && microApkManager2.LJ()) {
                                        BdpPool.cancelRunnable(microApkManager2.LJIIZILJ);
                                        microApkManager2.LIZ(5);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                public final void onDenied(List<BdpPermissionResult> permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    c457070HpO.LIZ(req, 0);
                }
            };
            if (!((Boolean) microApkManager.LJIILL.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 26 && !microApkManager.LIZ.getApplicationContext().getPackageManager().canRequestPackageInstalls()) {
                permissionRequestCallback.onDenied(CollectionsKt__CollectionsJVMKt.listOf(new BdpPermissionResult(BdpPermissionResult.ResultType.DENIED, "", true)));
                return;
            }
            BdpPermissionService bdpPermissionService = (BdpPermissionService) BdpManager.getInst().getService(BdpPermissionService.class);
            if (Build.VERSION.SDK_INT < 33 && !bdpPermissionService.hasPermission(microApkManager.LIZ.getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE") && !((Boolean) microApkManager.LJIILLIIL.getValue()).booleanValue()) {
                AuthorizeManager authorizeManager = ((AuthorizationService) microApkManager.LIZ.getService(AuthorizationService.class)).getAuthorizeManager();
                LinkedHashSet<String> linkedHashSet = new LinkedHashSet<>();
                linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
                authorizeManager.requestSystemPermission(linkedHashSet, permissionRequestCallback, "bpea-miniapp_MicroApkManager_permission");
                return;
            }
            permissionRequestCallback.onGranted();
            return;
        }
        c457070HpO.LIZ(req, i);
    }
}
