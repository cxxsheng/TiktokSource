package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.hamlet.impl.api.InternalErrorCode;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Px, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19794212Px implements IDownloadListener {
    public final /* synthetic */ InterfaceC19793612Pr a;
    public final /* synthetic */ C12Q4<C12Q5> b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstStart(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFirstSuccess(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPause(DownloadInfo downloadInfo) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onCanceled(DownloadInfo downloadInfo) {
        InterfaceC19793612Pr interfaceC19793612Pr = this.a;
        if (interfaceC19793612Pr != null) {
            interfaceC19793612Pr.onCanceled(downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onPrepare(DownloadInfo downloadInfo) {
        InterfaceC19793612Pr interfaceC19793612Pr = this.a;
        if (interfaceC19793612Pr != null) {
            interfaceC19793612Pr.onPrepare(downloadInfo);
        }
        C405550FoU.LIZ("prepareSCApk", "download_prepare", null);
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onStart(DownloadInfo downloadInfo) {
        long startOffset;
        InterfaceC19793612Pr interfaceC19793612Pr = this.a;
        if (interfaceC19793612Pr != null) {
            interfaceC19793612Pr.onStart(downloadInfo);
        }
        Pair[] pairArr = new Pair[1];
        if (downloadInfo != null) {
            startOffset = downloadInfo.getStartOffset();
        } else {
            startOffset = 0;
        }
        pairArr[0] = TuplesKt.to("start_offset", Long.valueOf(startOffset));
        C405550FoU.LIZ("prepareSCApk", "download_start", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[PHI: r1
      0x0029: PHI (r1v4 float) = (r1v3 float), (r1v7 float) binds: [B:7:0x0021, B:9:0x0027] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo r8) {
        /*
            r7 = this;
            if (r8 == 0) goto L46
            X.12Pr r4 = r7.a
            long r5 = r8.getTotalBytes()
            r1 = 0
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 > 0) goto Lf
            return
        Lf:
            r0 = 100
            float r3 = (float) r0
            long r1 = r8.getCurBytes()
            float r0 = (float) r1
            float r3 = r3 * r0
            long r1 = r8.getTotalBytes()
            float r0 = (float) r1
            float r3 = r3 / r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L29
            r1 = 1120403456(0x42c80000, float:100.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L2a
        L29:
            r3 = r1
        L2a:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "prepareSCApk, download progress:%"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SCEngineLoader"
            com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r0, r1)
            if (r4 == 0) goto L46
            r4.onProgress(r3)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19794212Px.onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
        String targetFilePath;
        final String localPath;
        float f;
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareSCApk, download success:");
        if (downloadInfo != null) {
            targetFilePath = downloadInfo.getTargetFilePath();
        } else {
            targetFilePath = null;
        }
        sb.append(targetFilePath);
        LogUtil.LIZ("SCEngineLoader", StringBuilderCache.release(sb));
        if (downloadInfo != null && (localPath = downloadInfo.getTargetFilePath()) != null && localPath.length() != 0) {
            File file = new File(localPath);
            InterfaceC19793612Pr interfaceC19793612Pr = this.a;
            if (interfaceC19793612Pr != null) {
                interfaceC19793612Pr.onProgress(100.0f);
            }
            InterfaceC19793612Pr interfaceC19793612Pr2 = this.a;
            if (interfaceC19793612Pr2 != null) {
                interfaceC19793612Pr2.onSuccess(localPath);
            }
            HashMap map = new HashMap();
            if (file.exists()) {
                map.put("apk_size", Long.valueOf(file.length()));
                map.put("scene_state", new C405570FoW("download"));
            }
            C405550FoU.LIZJ("prepareSCApk", map);
            WorldTechMonitor.containerFlow(0L, "DownloadApk", "Success", null);
            if (downloadInfo != null) {
                String str = this.d;
                float totalBytes = downloadInfo.getTotalBytes() / Config.DEFAULT_MAX_FILE_LENGTH;
                float downloadTime = downloadInfo.getDownloadTime() / 1000.0f;
                if (totalBytes > 0.0f && downloadTime > 0.0f) {
                    f = totalBytes / downloadTime;
                } else {
                    f = 0.0f;
                }
                long downloadTime2 = downloadInfo.getDownloadTime();
                long realDownloadTime = downloadInfo.getRealDownloadTime();
                long totalBytes2 = downloadInfo.getTotalBytes();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("file_size", downloadInfo.getTotalBytes());
                jSONObject.put("download_time", downloadInfo.getDownloadTime());
                jSONObject.put("realDownloadTime", downloadInfo.getRealDownloadTime());
                jSONObject.put("rawRealDownloadTime", downloadInfo.getRawRealDownloadTime());
                WorldTechMonitor.monitorResCache("DownloadApk", 1, null, str, f, downloadTime2, realDownloadTime, totalBytes2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            if (!TextUtils.isEmpty(this.c)) {
                Lazy lazy2 = HamletPool.LIZ;
                final String str2 = this.c;
                final String str3 = this.d;
                final String str4 = this.e;
                final C12Q4<C12Q5> c12q4 = this.b;
                HamletPool.LIZ(new Runnable() { // from class: X.12Py
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C405550FoU.LJ("apkMd5", null);
                        String strLIZIZ = C0HG0.LIZIZ(localPath);
                        C405550FoU.LIZJ("apkMd5", null);
                        if (Intrinsics.areEqual(strLIZIZ, str2)) {
                            WorldTechMonitor.containerFlow(0L, "validateApk", "Success", null);
                            C19794212Px c19794212Px = this;
                            String localPath2 = localPath;
                            c19794212Px.getClass();
                            Intrinsics.checkNotNullParameter(localPath2, "localPath");
                            Lazy lazy3 = HamletPool.LIZ;
                            HamletPool.LIZJ(new C12Q1(c19794212Px.b, localPath2, c19794212Px.e, c19794212Px.c));
                            return;
                        }
                        Lazy lazy4 = LogUtil.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("prepareSCApk, apk md5 not match, url:");
                        sb2.append(str3);
                        sb2.append(",md5:");
                        sb2.append(strLIZIZ);
                        sb2.append(",expect md5:");
                        sb2.append(str2);
                        LogUtil.LIZIZ("SCEngineLoader", StringBuilderCache.release(sb2));
                        WorldTechMonitor.containerFlow(0L, "validateApk", "Failed", null);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("url:");
                        sb3.append(str3);
                        sb3.append(",md5:");
                        sb3.append(strLIZIZ);
                        sb3.append(",expect md5:");
                        sb3.append(str2);
                        WorldTechMonitor.monitorException("apk_md5_not_match", StringBuilderCache.release(sb3));
                        C12QZ.LJ(str4);
                        Lazy lazy5 = HamletPool.LIZ;
                        final C12Q4<C12Q5> c12q42 = c12q4;
                        HamletPool.LIZJ(new Runnable() { // from class: X.12Q2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C12Q4<C12Q5> c12q43 = c12q42;
                                if (c12q43 != null) {
                                    c12q43.LIZ(new C12Q5(null, InternalErrorCode.MD5_CHECK_FAIL));
                                }
                            }
                        });
                    }
                });
                return;
            }
            WorldTechMonitor.containerFlow(0L, "validateApk", "Success", null);
            Intrinsics.checkNotNullParameter(localPath, "localPath");
            Lazy lazy3 = HamletPool.LIZ;
            HamletPool.LIZJ(new C12Q1(this.b, localPath, this.e, this.c));
            return;
        }
        WorldTechMonitor.monitorException("download_apk_failed", "entity.targetFilePath empty");
        C12Q4<C12Q5> c12q42 = this.b;
        if (c12q42 != null) {
            c12q42.LIZ(new C12Q5(null, InternalErrorCode.DOWNLOAD_FAIL));
        }
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
    public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
        Lazy lazy = LogUtil.LIZ;
        LogUtil.LIZJ("SCEngineLoader", "prepareSCApk, download onFailed", baseException);
        String string = null;
        WorldTechMonitor.containerFlow(0L, "DownloadApk", "Failed", null);
        WorldTechMonitor.monitorException("download_apk_failed", baseException);
        InterfaceC19793612Pr interfaceC19793612Pr = this.a;
        if (interfaceC19793612Pr != null) {
            interfaceC19793612Pr.onFailed(baseException);
        }
        C12Q4<C12Q5> c12q4 = this.b;
        String string2 = null;
        if (c12q4 != null) {
            c12q4.LIZ(new C12Q5(null, InternalErrorCode.DOWNLOAD_FAIL));
        }
        if (baseException != null) {
            string = baseException.toString();
        }
        String str = this.d;
        if (baseException != null) {
            string2 = Integer.valueOf(baseException.getErrorCode()).toString();
        }
        WorldTechMonitor.monitorResCache("DownloadApk", 0, string, str, 0.0f, 0L, 0L, 0L, string2);
    }

    public C19794212Px(InterfaceC19793612Pr interfaceC19793612Pr, C12Q4<C12Q5> c12q4, String str, String str2, String str3) {
        this.a = interfaceC19793612Pr;
        this.b = c12q4;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }
}
