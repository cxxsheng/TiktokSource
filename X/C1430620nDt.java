package X;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.mime.DigestUtil;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nDt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430620nDt extends BaseStatelessMethod<JSONObject, JSONObject> {
    public static void LJIIIZ(String str) throws JSONException {
        boolean z;
        IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBrowserService.class);
        JSONObject jSONObject = new JSONObject();
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        jSONObject.put("extra_success", true ^ z);
        jSONObject.put("extra_file_path", str);
        iBaseBrowserService.sendEventToAllJsBridges("download_media_callback", jSONObject);
    }

    public static Uri LJIIIIZZ(String str, String str2) {
        if (StringsKt__StringsJVMKt.startsWith$default(str, "image", false, 2, null)) {
            Uri uriCreateImageUri = BdMediaFileSystem.createImageUri(C1621630sBy.LJI(), str2);
            Intrinsics.checkNotNullExpressionValue(uriCreateImageUri, "createImageUri(...)");
            return uriCreateImageUri;
        }
        if (StringsKt__StringsJVMKt.startsWith$default(str, "audio", false, 2, null)) {
            Uri uriLIZIZ = BdMediaFileSystem.LIZIZ(C1621630sBy.LJI(), str2);
            Intrinsics.checkNotNullExpressionValue(uriLIZIZ, "createMusicUri(...)");
            return uriLIZIZ;
        }
        Uri uriLIZJ = BdMediaFileSystem.LIZJ(C1621630sBy.LJI(), str2);
        Intrinsics.checkNotNullExpressionValue(uriLIZJ, "createVideoUri(...)");
        return uriLIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v45, types: [T, java.util.HashMap] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    public final JSONObject invoke(JSONObject jSONObject, final CallContext context) throws Throwable {
        Uri uriLJIIIIZZ;
        JSONObject params = jSONObject;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        final String strOptString = params.optString("url", "");
        final String strOptString2 = params.optString("mime", "");
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = MapsKt__MapsKt.emptyMap();
        if (C15941065w.LIZ.getValue().booleanValue()) {
            String strOptString3 = params.optString("meta_data", "");
            Intrinsics.checkNotNull(strOptString3);
            if (strOptString3.length() > 0) {
                objectRef.element = MapsKt__MapsKt.hashMapOf(TuplesKt.to("LvMetaInfo", strOptString3));
            }
        }
        final String strOptString4 = params.optString("success_toast", "");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C1621630sBy.LJI());
        StringBuilder sb = StringBuilderCache.get();
        Intrinsics.checkNotNull(strOptString);
        byte[] bytes = strOptString.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        sb.append(DigestUtil.md5Hex(bytes));
        sb.append('.');
        Intrinsics.checkNotNull(strOptString2);
        sb.append(StringsKt__StringsKt.substringAfter$default(strOptString2, '/', (String) null, 2, (Object) null));
        final String strRelease = StringBuilderCache.release(sb);
        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir != null && !StringsKt__StringsKt.isBlank(strOptString2) && !StringsKt__StringsKt.endsWith$default((CharSequence) strRelease, '.', false, 2, (Object) null)) {
            if (StringsKt__StringsJVMKt.startsWith$default(strOptString2, "image", false, 2, null)) {
                uriLJIIIIZZ = BdMediaFileSystem.LJFF(C1621630sBy.LJI(), strRelease);
            } else if (StringsKt__StringsJVMKt.startsWith$default(strOptString2, "audio", false, 2, null)) {
                uriLJIIIIZZ = BdMediaFileSystem.LJI(C1621630sBy.LJI(), strRelease);
            } else {
                uriLJIIIIZZ = BdMediaFileSystem.LJIIIIZZ(C1621630sBy.LJI(), strRelease);
            }
            if (uriLJIIIIZZ != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("file already downloaded(at ");
                sb2.append(strRelease);
                sb2.append("), callback success");
                ALogger.i("JSB_DownloadMedia", StringBuilderCache.release(sb2));
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("success", true);
                jSONObject2.put("msg", "already downloaded");
                return jSONObject2;
            }
            DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
            downloadTaskWith.url(strOptString);
            downloadTaskWith.monitorScene("live_jsb_download_media");
            downloadTaskWith.name(strRelease);
            downloadTaskWith.savePath(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir.getAbsolutePath());
            downloadTaskWith.retryCount(3);
            downloadTaskWith.mainThreadListener(new AbsDownloadListener() { // from class: X.0nRP
                /* JADX WARN: Type inference failed for: r5v0, types: [T, java.lang.String] */
                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onSuccessed(final DownloadInfo entity) throws JSONException {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    super.onSuccessed(entity);
                    final ?? targetFilePath = entity.getTargetFilePath();
                    try {
                        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                        objectRef2.element = targetFilePath;
                        C1430620nDt c1430620nDt = this.a;
                        String str = strOptString2;
                        Intrinsics.checkNotNull(str);
                        String str2 = strRelease;
                        c1430620nDt.getClass();
                        final ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContext().getContentResolver().openFileDescriptor(C1430620nDt.LJIIIIZZ(str, str2), "w");
                        ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                        final Ref.ObjectRef<Map<String, String>> objectRef3 = objectRef;
                        final C1430620nDt c1430620nDt2 = this.a;
                        final String str3 = strOptString4;
                        normalExecutor.submit(new Runnable() { // from class: X.0nRS
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Type inference failed for: r0v38, types: [T, java.lang.String] */
                            @Override // java.lang.Runnable
                            public final void run() throws Throwable {
                                FileDescriptor fileDescriptor;
                                if (!objectRef3.element.isEmpty()) {
                                    Ref.ObjectRef<String> objectRef4 = objectRef2;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(entity.getTargetFilePath());
                                    sb3.append(".temp");
                                    objectRef4.element = StringBuilderCache.release(sb3);
                                    IBroadcastService iBroadcastService = (IBroadcastService) ServiceManager.getService(IBroadcastService.class);
                                    if (iBroadcastService != null) {
                                        iBroadcastService.setMetadata(targetFilePath, objectRef2.element, objectRef3.element);
                                    }
                                    c1430620nDt2.getClass();
                                    C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_high_light_metadata_monitor", LiveTracingMonitor.EventModule.OPEN_LIVE);
                                    c944720aaB.LJIILIIL(0);
                                    c944720aaB.LJ("type", "jsb_download");
                                    c944720aaB.LJFF = true;
                                    c944720aaB.LIZ().LIZ();
                                }
                                FileInputStream fileInputStream = new FileInputStream(objectRef2.element);
                                ParcelFileDescriptor parcelFileDescriptor = parcelFileDescriptorOpenFileDescriptor;
                                if (parcelFileDescriptor != null) {
                                    fileDescriptor = parcelFileDescriptor.getFileDescriptor();
                                } else {
                                    fileDescriptor = null;
                                }
                                FileOutputStream fileOutputStream = new FileOutputStream(fileDescriptor);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("copy from ");
                                sb4.append(fileInputStream);
                                sb4.append(" to ");
                                sb4.append(fileOutputStream);
                                ALogger.i("JSB_DownloadMedia", StringBuilderCache.release(sb4));
                                FileUtils.fileChannelCopy(fileInputStream, fileOutputStream);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(entity.getTargetFilePath()));
                                if (!objectRef3.element.isEmpty()) {
                                    C1430620nDt c1430620nDt3 = c1430620nDt2;
                                    File file = new File(objectRef2.element);
                                    c1430620nDt3.getClass();
                                    try {
                                        if (file.exists()) {
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.DownloadMediaMethod", "delfi", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                C1430620nDt c1430620nDt4 = c1430620nDt2;
                                String str4 = targetFilePath;
                                c1430620nDt4.getClass();
                                C1430620nDt.LJIIIZ(str4);
                                Intrinsics.checkNotNull(str3);
                                if (!StringsKt__StringsKt.isBlank(r0)) {
                                    final String str5 = str3;
                                    MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0ZMl
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ToastUtil.centerToast(str5);
                                        }
                                    });
                                }
                                ALogger.i("JSB_DownloadMedia", "copy complete, updating media index");
                            }
                        });
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.DownloadMediaMethod$invoke$1", "osuc3", "java/lang/Throwable", ProfileManager.VERSION);
                        this.a.getClass();
                        C1430620nDt.LJIIIZ(null);
                        ALogger.w("JSB_DownloadMedia", th.getMessage());
                    }
                }

                @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                public final void onFailed(DownloadInfo entity, BaseException e) throws JSONException {
                    Intrinsics.checkNotNullParameter(entity, "entity");
                    Intrinsics.checkNotNullParameter(e, "e");
                    super.onFailed(entity, e);
                    this.a.getClass();
                    C1430620nDt.LJIIIZ(null);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download failed, with url ");
                    sb3.append(strOptString);
                    ALogger.w("JSB_DownloadMedia", StringBuilderCache.release(sb3));
                }
            });
            downloadTaskWith.download();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("success", true);
            jSONObject3.put("msg", "begin download");
            return jSONObject3;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("file name invalid suffix, params mime is: ");
        sb3.append(strOptString2);
        sb3.append(", tmp path: ");
        sb3.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir);
        String strRelease2 = StringBuilderCache.release(sb3);
        ALogger.w("JSB_DownloadMedia", strRelease2);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("success", false);
        jSONObject4.put("msg", strRelease2);
        return jSONObject4;
    }
}
