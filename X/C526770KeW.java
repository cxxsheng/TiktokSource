package X;

import Y.ACallableS0S1010000_12;
import Y.AContinuationS57S0110000_12;
import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import bytedance.io.BdFile;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KeW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C526770KeW extends AbstractC1506330pC0 implements IDownloadListener {
    public String a;
    public String b;
    public Integer c;
    public String d;
    public final String e;
    public IBridgeMethod.Access f;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.f;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.e;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        Integer num = this.c;
        if (num != null) {
            Downloader.getInstance(getContext()).cancel(num.intValue(), false);
        }
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.f = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C526770KeW(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.e = "downloadMedia";
        this.f = IBridgeMethod.Access.PROTECT;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "cancel");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "pause");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onProgress(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("progress", downloadInfo);
        jSONObject2.put("type", "progress");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "start");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) {
        if (downloadInfo == null || downloadInfo.getSavePath() == null || downloadInfo.getName() == null) {
            return;
        }
        String path = new File(downloadInfo.getSavePath(), downloadInfo.getName()).getPath();
        Intrinsics.checkNotNull(path);
        boolean zEquals = TextUtils.equals(this.b, "image");
        Task.callInBackground(new ACallableS0S1010000_12(path, zEquals, 1)).continueWith(new AContinuationS57S0110000_12(this, zEquals, 1), Task.UI_THREAD_EXECUTOR);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "restart");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "restart");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(final JSONObject params, final InterfaceC537170KvI iReturn) throws JSONException {
        final Activity activity;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            if (Build.VERSION.SDK_INT < 29 && !EzPermission.isGranted(activity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(activity, TokenCert.Companion.with("bpea-fe_method_DownloadFileMethod"));
                ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
                ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.07wn
                    @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                    public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                        Intrinsics.checkNotNullParameter(list, "<unused var>");
                        Intrinsics.checkNotNullParameter(list2, "<unused var>");
                        if (z) {
                            this.a.LIZIZ(iReturn, params);
                        } else {
                            Activity activity2 = activity;
                            DmtToast.makeNeutralToast(activity2, activity2.getString(R.string.__res_0x7f110662)).show();
                        }
                    }
                });
                return;
            }
            LIZIZ(iReturn, params);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        Context context;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "error");
        jSONObject.put("data", jSONObject2);
        jSONObject.put("id", this.d);
        jSONObject.put("eventName", "download_status_change");
        sendEvent("notification", jSONObject);
        if (TextUtils.equals(this.b, "image") && (context = getContext()) != null) {
            DmtToast.makePositiveToast(context, context.getString(R.string.__res_0x7f117765), 1).show();
        }
    }

    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, JSONObject jSONObject) throws JSONException {
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String strOptString6;
        String strLIZ;
        String strOptString7;
        boolean z;
        boolean z2;
        final List listSplit$default;
        List listSplit$default2;
        List<BdMediaItem> videos;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("code", -1);
        Context context = getContext();
        if (context != null) {
            jSONObject2.put(MiPushCommandMessage.KEY_REASON, "params insufficient");
            if (jSONObject != null) {
                strOptString = jSONObject.optString("url");
            } else {
                strOptString = null;
            }
            if (!TextUtils.isEmpty(strOptString)) {
                if (jSONObject != null) {
                    strOptString2 = jSONObject.optString("suffix");
                } else {
                    strOptString2 = null;
                }
                if (!TextUtils.isEmpty(strOptString2) && jSONObject != null && (strOptString3 = jSONObject.optString("suffix")) != null && !StringsKt__StringsKt.contains$default((CharSequence) strOptString3, (CharSequence) "../", false, 2, (Object) null)) {
                    if (jSONObject != null) {
                        strOptString4 = jSONObject.optString("url");
                    } else {
                        strOptString4 = null;
                    }
                    this.a = strOptString4;
                    if (jSONObject != null) {
                        strOptString5 = jSONObject.optString("type");
                    } else {
                        strOptString5 = null;
                    }
                    this.b = strOptString5;
                    if (jSONObject != null) {
                        strOptString6 = jSONObject.optString("id");
                    } else {
                        strOptString6 = null;
                    }
                    this.d = strOptString6;
                    StringBuilder sb = StringBuilderCache.get();
                    if (Intrinsics.areEqual(this.b, "image")) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(C0H83.LIZ(this.a));
                        sb2.append(System.currentTimeMillis());
                        strLIZ = StringBuilderCache.release(sb2);
                    } else {
                        strLIZ = C0H83.LIZ(this.a);
                    }
                    sb.append(strLIZ);
                    if (jSONObject == null || (strOptString7 = jSONObject.optString("suffix")) == null) {
                        strOptString7 = "";
                    }
                    sb.append(strOptString7);
                    String strRelease = StringBuilderCache.release(sb);
                    if (!Intrinsics.areEqual(this.b, "image") && (videos = BdMediaFileSystem.getVideos(context, "title=?", new String[]{strRelease}, "DESC", -1, -1)) != null && !videos.isEmpty()) {
                        jSONObject2.put(MiPushCommandMessage.KEY_REASON, "file already exists");
                        jSONObject2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), videos.get(0).getUri()));
                    } else {
                        String str = this.a;
                        if (Intrinsics.areEqual(this.b, "image") && str != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() == 2) {
                            z = false;
                            String str2 = (String) listSplit$default2.get(0);
                            if (StringsKt__StringsJVMKt.startsWith$default(str2, "data:image", false, 2, null) && StringsKt__StringsJVMKt.endsWith$default(str2, ";base64", false, 2, null)) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                        } else {
                            z = false;
                            z2 = false;
                        }
                        if (z2) {
                            String str3 = this.a;
                            StringBuilder sb3 = new StringBuilder();
                            EnterpriseServiceImpl.LJJJJLL().LJJJIL();
                            String absolutePath = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZA76rH").getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            sb3.append(absolutePath);
                            sb3.append(strRelease);
                            final String string = sb3.toString();
                            if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default(str3, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, z, z ? 1 : 0, 6, (Object) null)) != null && listSplit$default.size() == 2) {
                                final File file = new File(string);
                                if (!file.getParentFile().exists()) {
                                    file.mkdirs();
                                }
                                Task.callInBackground(new Callable() { // from class: X.0KeU
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() throws IOException {
                                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                                        try {
                                            try {
                                                fileOutputStream.write(Base64.decode(listSplit$default.get(1), 0));
                                                IOUtils.close(fileOutputStream);
                                                C526770KeW c526770KeW = this;
                                                String str4 = string;
                                                c526770KeW.getClass();
                                                Task.callInBackground(new ACallableS0S1010000_12(str4, true, 1)).continueWith(new AContinuationS57S0110000_12(c526770KeW, true, 1), Task.UI_THREAD_EXECUTOR);
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fe.met.DownloadFileMethodV3$saveBase64Image$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                                IOUtils.close(fileOutputStream);
                                            }
                                            return Unit.INSTANCE;
                                        } catch (Throwable th) {
                                            IOUtils.close(fileOutputStream);
                                            throw th;
                                        }
                                    }
                                });
                            }
                        } else {
                            AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(this.a);
                            absDownloadTaskWith.name(strRelease);
                            EnterpriseServiceImpl.LJJJJLL().LJJJIL();
                            String absolutePath2 = new BdFile("y+2T0e/qfIqkZDbYHfFiN/8XI5fyqrwX5d+bZ2FLxi1E6LD99U2nJP3Ye36baTAhFJZA76rH").getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                            absDownloadTaskWith.savePath(absolutePath2);
                            absDownloadTaskWith.monitorScene("js_file_download_method");
                            absDownloadTaskWith.subThreadListener(this);
                            this.c = Integer.valueOf(absDownloadTaskWith.download());
                        }
                        jSONObject2.remove(MiPushCommandMessage.KEY_REASON);
                        jSONObject2.put("code", 1);
                    }
                }
            }
        }
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject2);
        }
    }
}
