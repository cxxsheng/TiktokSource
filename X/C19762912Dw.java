package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scx.core.ISCXGameProxy;
import com.bytedance.scx.recorder.RecorderEvent;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Dw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19762912Dw implements InterfaceC1775540wCD {
    public static final C19762912Dw LIZ = new C19762912Dw();
    public static final ArrayList<InterfaceC1775540wCD> LIZIZ = new ArrayList<>();
    public static InterfaceC19763012Dx LIZJ;
    public static C0BK8 LIZLLL;
    public static int LJ;
    public static boolean LJFF;

    @Override // X.InterfaceC1775540wCD
    public final void onRecordCancel(String str) {
    }

    public static boolean LIZLLL() {
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            return iSCXGameProxyLIZIZ.LJIIJ();
        }
        return false;
    }

    public static File LIZJ() {
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        String path = HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getPath();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hamlet_snapshot_");
        sb.append(System.currentTimeMillis());
        sb.append(".jpg");
        return new File(path, StringBuilderCache.release(sb));
    }

    public final void LIZIZ() {
        LogUtil.LIZ("VideoRecorderMgr", "cancelRecording");
        Iterator<InterfaceC1775540wCD> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRecordCancel("user cancel.");
        }
        LJ(this);
        LJIIIIZZ(false, null);
        if (LJ != 0) {
            DownloadServiceManager downloadServiceManager = DownloadServiceManager.INSTANCE;
            if (downloadServiceManager.getDownloadService().isDownloading(LJ)) {
                downloadServiceManager.getDownloadService().cancel(LJ);
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancelRecording downloadVideoId:");
                sb.append(LJ);
                LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZ(InterfaceC1775540wCD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<InterfaceC1775540wCD> arrayList = LIZIZ;
        if (!arrayList.contains(callback)) {
            arrayList.add(callback);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addRecordCallback: ");
            sb.append(callback);
            LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        }
    }

    public static void LJ(InterfaceC1775540wCD callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ArrayList<InterfaceC1775540wCD> arrayList = LIZIZ;
        if (arrayList.contains(callback)) {
            arrayList.remove(callback);
            Lazy lazy = LogUtil.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeRecordCallback: ");
            sb.append(callback);
            LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        }
    }

    public static void LJFF(boolean z) {
        WorldTechMonitor.setRecording(z);
        C12RG.LIZ("fps").LIZIZ();
        C12RG.LIZ("memory_main").LIZIZ();
        if (!C12R8.LJIIJ()) {
            C12RG.LIZ("memory_unity").LIZIZ();
        }
    }

    public static void LJIIIIZZ(boolean z, C0BK8 c0bk8) {
        LogUtil.LIZ("VideoRecorderMgr", "stopRecording");
        LIZLLL = c0bk8;
        if (!LIZLLL()) {
            LogUtil.LIZ("VideoRecorderMgr", "stopRecording ignore");
            if (c0bk8 != null) {
                c0bk8.LIZ(0, "not recording");
                return;
            }
            return;
        }
        if (z) {
            VBridgeManager.call(VBridgeManager.TUNNEL_FE, "recordResult", MapsKt__MapsKt.mapOf(TuplesKt.to("msg", ""), TuplesKt.to("result", 1), TuplesKt.to("biz_code", 0)), null);
        }
        ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ != null) {
            iSCXGameProxyLIZIZ.LJJII();
        }
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordError(Integer num, String str) throws JSONException {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordError: code:");
        sb.append(num);
        sb.append(",message:");
        sb.append(str);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        Iterator<InterfaceC1775540wCD> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRecordError(num, str);
        }
        String strLIZJ = C12R8.LIZJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", num);
        jSONObject.put("message", str);
        WorldTechMonitor.containerFlow(0L, "recordError", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordStart(String str, JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2;
        if (jSONObject == null) {
            jSONObject2 = new JSONObject();
        } else {
            jSONObject2 = jSONObject;
        }
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        jSONObject2.put("saveDir", HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getPath());
        Iterator<InterfaceC1775540wCD> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRecordStart(str, jSONObject2);
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordStart: recorderType:");
        sb.append(str);
        sb.append(",extra:");
        sb.append(jSONObject);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
    }

    public static void LJI(InterfaceC1757820vjd interfaceC1757820vjd, String filePath) {
        ISCXGameProxy.State state;
        ISCXGameProxy.State state2;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("snapshot: ");
        sb.append(filePath);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        String strName = null;
        if (C12R8.LIZIZ() != null) {
            ISCXGameProxy iSCXGameProxyLIZIZ = C12R8.LIZIZ();
            if (iSCXGameProxyLIZIZ != null) {
                state2 = iSCXGameProxyLIZIZ.LIZ;
            } else {
                state2 = null;
            }
            if (state2 == ISCXGameProxy.State.PLAYING) {
                String strLIZJ = C12R8.LIZJ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("filePath", filePath);
                WorldTechMonitor.containerFlow(0L, "snapshotStart", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                ISCXGameProxy iSCXGameProxyLIZIZ2 = C12R8.LIZIZ();
                if (iSCXGameProxyLIZIZ2 != null) {
                    iSCXGameProxyLIZIZ2.LJJ(new C19762712Du(interfaceC1757820vjd), filePath);
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        ISCXGameProxy iSCXGameProxyLIZIZ3 = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ3 != null && (state = iSCXGameProxyLIZIZ3.LIZ) != null) {
            strName = state.name();
        }
        jSONObject2.put("engineState", strName);
        jSONObject2.put("filePath", filePath);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        WorldTechMonitor.containerFlow(0L, "snapshotIgnore", C12R8.LIZJ(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("engine not ready:");
        sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        interfaceC1757820vjd.onCancel(StringBuilderCache.release(sb2));
    }

    @Override // X.InterfaceC1775540wCD
    public final void onRecordResult(final String str, String str2) throws JSONException {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordResult: tosUrl:");
        sb.append(str);
        sb.append(",filePath:");
        sb.append(str2);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        String strLIZJ = C12R8.LIZJ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tosUrl", str);
        jSONObject.put("filePath", str2);
        WorldTechMonitor.containerFlow(0L, "recordResult", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (str != null && str.length() != 0 && (str2 == null || str2.length() == 0)) {
            if (!LIZIZ.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hamlet_recording_");
                sb2.append(System.currentTimeMillis());
                sb2.append(".mp4");
                String strRelease = StringBuilderCache.release(sb2);
                String strLIZJ2 = C12R8.LIZJ();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("url", str);
                jSONObject2.put("fileName", strRelease);
                WorldTechMonitor.containerFlow(0L, "downloadRecordStart", strLIZJ2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str, "");
                Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
                absDownloadTaskWith.savePath(HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getPath());
                absDownloadTaskWith.name(strRelease);
                absDownloadTaskWith.retryCount(3);
                absDownloadTaskWith.mimeType("video/mp4");
                absDownloadTaskWith.monitorScene("hamlet_download_video");
                absDownloadTaskWith.setCacheLifeTimeMax(1209600L);
                absDownloadTaskWith.mainThreadListener(new IDownloadListener() { // from class: X.12Dt
                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstStart(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFirstSuccess(DownloadInfo downloadInfo) {
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onCanceled(DownloadInfo downloadInfo) {
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_CANCEL.getValue(), "onDownloadCancel", null);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPause(DownloadInfo downloadInfo) {
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_PAUSE.getValue(), "onDownloadPause", null);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onPrepare(DownloadInfo downloadInfo) {
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_PREPARE.getValue(), "onDownloadPrepare", null);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onStart(DownloadInfo downloadInfo) {
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_START.getValue(), "onDownloadStart", null);
                        }
                    }

                    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r1
                      0x0029: PHI (r1v4 float) = (r1v3 float), (r1v8 float) binds: [B:7:0x0021, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo r9) throws org.json.JSONException {
                        /*
                            r8 = this;
                            if (r9 == 0) goto L75
                            java.lang.String r6 = r1
                            long r3 = r9.getTotalBytes()
                            r1 = 0
                            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                            if (r0 > 0) goto Lf
                            return
                        Lf:
                            r0 = 100
                            float r5 = (float) r0
                            long r1 = r9.getCurBytes()
                            float r0 = (float) r1
                            float r5 = r5 * r0
                            long r1 = r9.getTotalBytes()
                            float r0 = (float) r1
                            float r5 = r5 / r0
                            r1 = 0
                            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                            if (r0 < 0) goto L29
                            r1 = 1120403456(0x42c80000, float:100.0)
                            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
                            if (r0 <= 0) goto L2a
                        L29:
                            r5 = r1
                        L2a:
                            java.util.ArrayList<X.0wCD> r0 = X.C19762912Dw.LIZIZ
                            java.util.Iterator r7 = r0.iterator()
                        L30:
                            boolean r0 = r7.hasNext()
                            if (r0 == 0) goto L56
                            java.lang.Object r4 = r7.next()
                            X.0wCD r4 = (X.InterfaceC1775540wCD) r4
                            com.bytedance.scx.recorder.RecorderEvent r0 = com.bytedance.scx.recorder.RecorderEvent.ON_CLOUD_DOWNLOAD_PROGRESS
                            java.lang.String r3 = r0.getValue()
                            org.json.JSONObject r2 = new org.json.JSONObject
                            r2.<init>()
                            java.lang.String r1 = "progress"
                            java.lang.Float r0 = java.lang.Float.valueOf(r5)
                            r2.put(r1, r0)
                            java.lang.String r0 = "onDownloadProgress"
                            r4.onRecordEvent(r3, r0, r2)
                            goto L30
                        L56:
                            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
                            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "[Downloader] Url="
                            r1.append(r0)
                            r1.append(r6)
                            java.lang.String r0 = ",progress: %"
                            r1.append(r0)
                            r1.append(r5)
                            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                            java.lang.String r0 = "VideoRecorderMgr"
                            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r0, r1)
                        L75:
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C19762612Dt.onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                        String targetFilePath;
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[Downloader] Url=");
                        sb3.append(str);
                        sb3.append(",progress: %100");
                        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb3));
                        if (downloadInfo != null && (targetFilePath = downloadInfo.getTargetFilePath()) != null) {
                            String str3 = str;
                            Map<HamletCacheManager.ResType, AbstractC19801112So> map2 = HamletCacheManager.LIZ;
                            String absolutePath = HamletCacheManager.LJFF(HamletCacheManager.ResType.MEDIA).getAbsolutePath();
                            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                            if (StringsKt__StringsJVMKt.startsWith$default(targetFilePath, absolutePath, false, 2, null)) {
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("[handleDownloadSuccess] filePath:");
                                sb4.append(targetFilePath);
                                LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb4));
                                JSONObject jSONObject3 = new JSONObject();
                                jSONObject3.put("url", str3);
                                jSONObject3.put("filePath", targetFilePath);
                                Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                                while (it.hasNext()) {
                                    InterfaceC1775540wCD next = it.next();
                                    next.onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_SUCCESS.getValue(), "onDownloadSuccess", jSONObject3);
                                    next.onRecordResult(str3, targetFilePath);
                                }
                                Map<HamletCacheManager.ResType, AbstractC19801112So> map3 = HamletCacheManager.LIZ;
                                HamletCacheManager.ResType resType = HamletCacheManager.ResType.MEDIA;
                                String absolutePath2 = HamletCacheManager.LJFF(resType).getAbsolutePath();
                                Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                                if (StringsKt__StringsJVMKt.startsWith$default(targetFilePath, absolutePath2, false, 2, null)) {
                                    HamletCacheManager.LJIIIZ("recorder", targetFilePath, resType);
                                }
                                WorldTechMonitor.containerFlow(0L, "downloadRecordSuccess", C12R8.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                            }
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_RETRY.getValue(), "onDownloadRetry", null);
                        }
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
                        String errorMessage;
                        Integer numValueOf;
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (true) {
                            errorMessage = null;
                            if (!it.hasNext()) {
                                break;
                            } else {
                                it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_RETRY_DELAY.getValue(), "onRetryDelay", null);
                            }
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("[onRetryDelay] Url=");
                        sb3.append(str);
                        sb3.append(",errorCode:");
                        if (baseException != null) {
                            numValueOf = Integer.valueOf(baseException.getErrorCode());
                        } else {
                            numValueOf = null;
                        }
                        sb3.append(numValueOf);
                        sb3.append(",errorMsg:");
                        if (baseException != null) {
                            errorMessage = baseException.getErrorMessage();
                        }
                        sb3.append(errorMessage);
                        LogUtil.LIZIZ("VideoRecorderMgr", StringBuilderCache.release(sb3));
                    }

                    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
                    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                        String targetFilePath;
                        Integer numValueOf;
                        String errorMessage;
                        Integer numValueOf2;
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("url", str);
                        String errorMessage2 = null;
                        if (downloadInfo != null) {
                            targetFilePath = downloadInfo.getTargetFilePath();
                        } else {
                            targetFilePath = null;
                        }
                        jSONObject3.put("filePath", targetFilePath);
                        if (baseException != null) {
                            numValueOf = Integer.valueOf(baseException.getErrorCode());
                        } else {
                            numValueOf = null;
                        }
                        jSONObject3.put("errorCode", numValueOf);
                        if (baseException != null) {
                            errorMessage = baseException.getErrorMessage();
                        } else {
                            errorMessage = null;
                        }
                        jSONObject3.put("errorMsg", errorMessage);
                        Iterator<InterfaceC1775540wCD> it = C19762912Dw.LIZIZ.iterator();
                        while (it.hasNext()) {
                            it.next().onRecordEvent(RecorderEvent.ON_CLOUD_DOWNLOAD_FAILED.getValue(), "onDownloadFailed", jSONObject3);
                        }
                        WorldTechMonitor.containerFlow(0L, "downloadRecordFailed", C12R8.LIZJ(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                        Lazy lazy2 = LogUtil.LIZ;
                        StringBuilder sb3 = new StringBuilder("[onFailed] Url=");
                        sb3.append(str);
                        sb3.append(",errorCode:");
                        if (baseException != null) {
                            numValueOf2 = Integer.valueOf(baseException.getErrorCode());
                        } else {
                            numValueOf2 = null;
                        }
                        sb3.append(numValueOf2);
                        sb3.append(",errorMsg:");
                        if (baseException != null) {
                            errorMessage2 = baseException.getErrorMessage();
                        }
                        sb3.append(errorMessage2);
                        LogUtil.LIZIZ("VideoRecorderMgr", sb3.toString());
                    }
                });
                LJ = absDownloadTaskWith.download();
            }
        } else {
            Iterator<InterfaceC1775540wCD> it = LIZIZ.iterator();
            while (it.hasNext()) {
                it.next().onRecordResult(str, str2);
            }
            if (str2 != null) {
                Map<HamletCacheManager.ResType, AbstractC19801112So> map2 = HamletCacheManager.LIZ;
                HamletCacheManager.LJIIIZ("recorder", str2, HamletCacheManager.ResType.MEDIA);
            }
        }
        LJFF(true);
    }

    public final void LJII(String filePath, InterfaceC1775540wCD callback, InterfaceC19763012Dx interfaceC19763012Dx) {
        String strName;
        ISCXGameProxy.State state;
        ISCXGameProxy.State state2;
        ISCXGameProxy iSCXGameProxyLIZIZ;
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRecording: ");
        sb.append(filePath);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        LIZJ = interfaceC19763012Dx;
        if (LIZLLL()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startRecording ignore: ");
            sb2.append(filePath);
            LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb2));
            if (interfaceC19763012Dx != null) {
                interfaceC19763012Dx.LIZ(-1, "recording,ignore this time.");
                return;
            }
            return;
        }
        Boolean boolValueOf = null;
        if (C12R8.LIZIZ() != null) {
            ISCXGameProxy iSCXGameProxyLIZIZ2 = C12R8.LIZIZ();
            if (iSCXGameProxyLIZIZ2 != null) {
                state2 = iSCXGameProxyLIZIZ2.LIZ;
            } else {
                state2 = null;
            }
            if (state2 == ISCXGameProxy.State.PLAYING && ((iSCXGameProxyLIZIZ = C12R8.LIZIZ()) == null || !iSCXGameProxyLIZIZ.LJIIJ())) {
                String strLIZJ = C12R8.LIZJ();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("filePath", filePath);
                WorldTechMonitor.containerFlow(0L, "startRecording", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                LJFF(false);
                LIZ(callback);
                ISCXGameProxy iSCXGameProxyLIZIZ3 = C12R8.LIZIZ();
                if (iSCXGameProxyLIZIZ3 != null) {
                    iSCXGameProxyLIZIZ3.LJJIFFI(LJFF, filePath, this);
                    return;
                }
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        ISCXGameProxy iSCXGameProxyLIZIZ4 = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ4 != null && (state = iSCXGameProxyLIZIZ4.LIZ) != null) {
            strName = state.name();
        } else {
            strName = null;
        }
        jSONObject2.put("engineState", strName);
        ISCXGameProxy iSCXGameProxyLIZIZ5 = C12R8.LIZIZ();
        if (iSCXGameProxyLIZIZ5 != null) {
            boolValueOf = Boolean.valueOf(iSCXGameProxyLIZIZ5.LJIIJ());
        }
        jSONObject2.put("isRecording", boolValueOf);
        jSONObject2.put("filePath", filePath);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        WorldTechMonitor.containerFlow(0L, "startRecordingIgnore", C12R8.LIZJ(), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("engine is not playing or is recording:");
        sb3.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        callback.onRecordCancel(StringBuilderCache.release(sb3));
        if (interfaceC19763012Dx != null) {
            interfaceC19763012Dx.LIZ(-1, "engine is not playing or is recording");
        }
    }

    @Override // X.InterfaceC1775540wCD
    public void onRecordEvent(String str, String str2, JSONObject jSONObject) throws JSONException {
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordEvent: event:");
        sb.append(str);
        sb.append(",message:");
        sb.append(str2);
        sb.append(",data:");
        sb.append(jSONObject);
        LogUtil.LIZ("VideoRecorderMgr", StringBuilderCache.release(sb));
        Iterator<InterfaceC1775540wCD> it = LIZIZ.iterator();
        while (it.hasNext()) {
            it.next().onRecordEvent(str, str2, jSONObject);
        }
        String strLIZJ = C12R8.LIZJ();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("event", str);
        jSONObject2.put("message", str2);
        jSONObject2.put("data", jSONObject);
        WorldTechMonitor.containerFlow(0L, "recordEvent", strLIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
        int i = -1;
        if (Intrinsics.areEqual(str, RecorderEvent.ON_CLOUD_RECORD_START.getValue())) {
            InterfaceC19763012Dx interfaceC19763012Dx = LIZJ;
            if (interfaceC19763012Dx != null) {
                if (jSONObject != null && Intrinsics.areEqual(jSONObject.opt("code"), (Object) 0)) {
                    i = 0;
                }
                interfaceC19763012Dx.LIZ(Integer.valueOf(i), str2);
            }
            LIZJ = null;
            return;
        }
        if (Intrinsics.areEqual(str, RecorderEvent.ON_V1_RECORD_START.getValue())) {
            InterfaceC19763012Dx interfaceC19763012Dx2 = LIZJ;
            if (interfaceC19763012Dx2 != null) {
                interfaceC19763012Dx2.LIZ(0, str2);
            }
            LIZJ = null;
            return;
        }
        if (Intrinsics.areEqual(str, RecorderEvent.ON_CLOUD_RECORD_STOP.getValue())) {
            C0BK8 c0bk8 = LIZLLL;
            if (c0bk8 != null) {
                if (jSONObject != null && Intrinsics.areEqual(jSONObject.opt("code"), (Object) 0)) {
                    i = 0;
                }
                c0bk8.LIZ(Integer.valueOf(i), str2);
            }
            LIZLLL = null;
            return;
        }
        if (!Intrinsics.areEqual(str, RecorderEvent.ON_V1_RECORD_STOP.getValue())) {
            return;
        }
        C0BK8 c0bk82 = LIZLLL;
        if (c0bk82 != null) {
            c0bk82.LIZ(0, str2);
        }
        LIZLLL = null;
    }
}
