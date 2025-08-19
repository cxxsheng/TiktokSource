package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.xiaomi.clientreport.data.Config;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Pt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19793812Pt {
    public static final Map<String, C12Q3> LIZ = new LinkedHashMap();
    public static final ConcurrentHashMap<String, Integer> LIZIZ = new ConcurrentHashMap<>();

    public static void LIZ(final String str, final String str2, final String resUrl, final String str3, final String str4, final HamletCacheManager.ResType type, final InterfaceC19793612Pr callback, boolean z, boolean z2, int i) {
        final boolean z3 = z2;
        if ((i & 128) != 0) {
            z = false;
        }
        if ((i & 256) != 0) {
            z3 = false;
        }
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<HamletCacheManager.ResType, AbstractC19801112So> map = HamletCacheManager.LIZ;
        HamletCacheManager.LJI();
        Object obj = ((LinkedHashMap) HamletCacheManager.LIZ).get(type);
        Intrinsics.checkNotNull(obj);
        obj.getClass();
        String strLJ = AbstractC19801112So.LJ(resUrl, str4, str3);
        IDownloadListener iDownloadListener = new IDownloadListener() { // from class: X.12Pq
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstStart(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFirstSuccess(DownloadInfo downloadInfo) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetry(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onRetryDelay(DownloadInfo downloadInfo, BaseException baseException) {
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPrepare(DownloadInfo downloadInfo) {
                callback.onPrepare(downloadInfo);
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                C19793812Pt.LIZIZ.remove(resUrl);
                InterfaceC19793612Pr interfaceC19793612Pr = callback;
                if (interfaceC19793612Pr != null) {
                    interfaceC19793612Pr.onCanceled(downloadInfo);
                }
                if (z3) {
                    C19793912Pu.LIZLLL();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onPause(DownloadInfo downloadInfo) {
                InterfaceC19793612Pr interfaceC19793612Pr = callback;
                if (interfaceC19793612Pr != null) {
                    interfaceC19793612Pr.onPause(downloadInfo);
                }
                C19793812Pt.LIZIZ.remove(resUrl);
                if (z3) {
                    C19793912Pu.LIZLLL();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onStart(DownloadInfo downloadInfo) {
                Integer numValueOf;
                callback.onStart(downloadInfo);
                if (z3) {
                    int i2 = C19793912Pu.LIZ;
                    if (downloadInfo != null) {
                        numValueOf = Integer.valueOf(downloadInfo.getId());
                    } else {
                        numValueOf = null;
                    }
                    C19793912Pu.LJIILLIIL = numValueOf;
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0031 A[PHI: r1
              0x0031: PHI (r1v1 float) = (r1v0 float), (r1v7 float) binds: [B:7:0x0029, B:9:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo r14) {
                /*
                    r13 = this;
                    if (r14 == 0) goto L79
                    X.12Pr r8 = r1
                    com.ss.android.ugc.aweme.hamlet.impl.cache.HamletCacheManager$ResType r6 = r3
                    java.lang.String r5 = r4
                    java.lang.String r4 = r5
                    boolean r2 = r2
                    long r9 = r14.getTotalBytes()
                    r11 = 0
                    int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
                    if (r0 > 0) goto L17
                    return
                L17:
                    r0 = 100
                    float r3 = (float) r0
                    long r0 = r14.getCurBytes()
                    float r7 = (float) r0
                    float r3 = r3 * r7
                    long r0 = r14.getTotalBytes()
                    float r7 = (float) r0
                    float r3 = r3 / r7
                    r1 = 0
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 < 0) goto L31
                    r1 = 1120403456(0x42c80000, float:100.0)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 <= 0) goto L32
                L31:
                    r3 = r1
                L32:
                    r8.onProgress(r3)
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = r6.getValue()
                    r1.append(r0)
                    java.lang.String r0 = "@[Downloader] resId="
                    r1.append(r0)
                    r1.append(r5)
                    java.lang.String r0 = ",resUrl="
                    r1.append(r0)
                    r1.append(r4)
                    java.lang.String r0 = ",progress: %"
                    r1.append(r0)
                    r1.append(r3)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "HamletCacheManager"
                    com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r0, r1)
                    if (r2 == 0) goto L79
                    int r0 = X.C19793912Pu.LIZ
                    long r9 = r14.getCurBytes()
                    long r1 = X.C19793912Pu.LJIIIZ
                    int r0 = (r1 > r11 ? 1 : (r1 == r11 ? 0 : -1))
                    if (r0 != 0) goto L7a
                    X.C19793912Pu.LJIIIZ = r9
                    long r0 = java.lang.System.currentTimeMillis()
                    X.C19793912Pu.LJIIJ = r0
                L79:
                    return
                L7a:
                    long r7 = java.lang.System.currentTimeMillis()
                    long r0 = X.C19793912Pu.LJIIIZ
                    long r3 = r9 - r0
                    r0 = 1000(0x3e8, float:1.401E-42)
                    long r0 = (long) r0
                    long r3 = r3 * r0
                    long r5 = X.C19793912Pu.LJIIJ
                    long r0 = r7 - r5
                    long r3 = r3 / r0
                    X.C19793912Pu.LJIIIZ = r9
                    X.C19793912Pu.LJIIJ = r7
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "[res]curSpeed:"
                    r2.append(r0)
                    r0 = 1024(0x400, float:1.435E-42)
                    long r0 = (long) r0
                    long r0 = r3 / r0
                    r2.append(r0)
                    java.lang.String r0 = "KB/s"
                    r2.append(r0)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    java.lang.String r0 = "PreDownloadManager"
                    com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil.LIZ(r0, r1)
                    float r2 = (float) r3
                    r0 = 1048576(0x100000, float:1.469368E-39)
                    float r0 = (float) r0
                    float r2 = r2 / r0
                    X.C19793912Pu.LJIIZILJ = r2
                    X.0WUW r1 = X.C19793912Pu.LJIJI
                    if (r1 == 0) goto L79
                    float r0 = X.C19793912Pu.LJIJ
                    float r2 = r2 + r0
                    r1.LIZ(r2)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19793512Pq.onProgress(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onSuccessed(DownloadInfo downloadInfo) throws JSONException {
                if (downloadInfo != null) {
                    InterfaceC19793612Pr interfaceC19793612Pr = callback;
                    String str5 = resUrl;
                    String str6 = str2;
                    HamletCacheManager.ResType resType = type;
                    String str7 = str;
                    String str8 = str4;
                    String str9 = str3;
                    String targetFilePath = downloadInfo.getTargetFilePath();
                    Intrinsics.checkNotNullExpressionValue(targetFilePath, "getTargetFilePath(...)");
                    interfaceC19793612Pr.onSuccess(targetFilePath);
                    HamletCacheManager.LJIIJ(str7, str5, str8, str9, resType);
                    C12TM.LIZIZ(str6, str5, false);
                    float totalBytes = downloadInfo.getTotalBytes() / Config.DEFAULT_MAX_FILE_LENGTH;
                    float downloadTime = downloadInfo.getDownloadTime() / 1000.0f;
                    float f = 0.0f;
                    if (totalBytes > 0.0f && downloadTime > 0.0f) {
                        f = totalBytes / downloadTime;
                    }
                    long downloadTime2 = downloadInfo.getDownloadTime();
                    long realDownloadTime = downloadInfo.getRealDownloadTime();
                    long totalBytes2 = downloadInfo.getTotalBytes();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("file_size", downloadInfo.getTotalBytes());
                    jSONObject.put("download_time", downloadInfo.getDownloadTime());
                    jSONObject.put("realDownloadTime", downloadInfo.getRealDownloadTime());
                    jSONObject.put("rawRealDownloadTime", downloadInfo.getRawRealDownloadTime());
                    WorldTechMonitor.monitorResCache("download", 1, null, str5, f, downloadTime2, realDownloadTime, totalBytes2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(resType.getValue());
                    sb.append("@[Downloader] resId=");
                    sb.append(str6);
                    sb.append(",resUrl=");
                    sb.append(str5);
                    sb.append(", download success:");
                    sb.append(downloadInfo.getTargetFilePath());
                    sb.append(",speed:");
                    sb.append(f);
                    sb.append("MB/s");
                    LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb));
                }
                C19793812Pt.LIZIZ.remove(resUrl);
                if (z3) {
                    C19793912Pu.LIZLLL();
                }
            }

            @Override // com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) throws JSONException {
                String message;
                String string;
                if (downloadInfo != null) {
                    InterfaceC19793612Pr interfaceC19793612Pr = callback;
                    String str5 = str2;
                    String str6 = resUrl;
                    if (interfaceC19793612Pr != null) {
                        interfaceC19793612Pr.onFailed(baseException);
                    }
                    C12TM.LIZIZ(str5, str6, false);
                }
                Lazy lazy = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(type.getValue());
                sb.append("@[Downloader] resId=");
                sb.append(str2);
                sb.append(",resUrl=");
                sb.append(resUrl);
                sb.append(", download failed:");
                String string2 = null;
                if (baseException != null) {
                    message = baseException.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb));
                if (baseException != null) {
                    string = baseException.toString();
                } else {
                    string = null;
                }
                String str7 = resUrl;
                if (baseException != null) {
                    string2 = Integer.valueOf(baseException.getErrorCode()).toString();
                }
                WorldTechMonitor.monitorResCache("download", 0, string, str7, 0.0f, 0L, 0L, 0L, string2);
                C19793812Pt.LIZIZ.remove(resUrl);
                if (z3) {
                    C19793912Pu.LIZLLL();
                }
            }
        };
        if (z3) {
            C19793912Pu.LIZ(resUrl);
        }
        DownloadTask downloadTaskWith = BaseDownloader.with(C1223300hpV.LIZ());
        downloadTaskWith.url(resUrl);
        downloadTaskWith.savePath(HamletCacheManager.LJFF(type).getAbsolutePath());
        downloadTaskWith.name(strLJ);
        downloadTaskWith.retryCount(3);
        downloadTaskWith.minProgressTimeMsInterval(LivePhotoEditExperiments.DEFAULT);
        downloadTaskWith.monitorScene("hamlet_download_res");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        downloadTaskWith.mainThreadListener(iDownloadListener);
        int iDownload = downloadTaskWith.download();
        if (z) {
            LIZIZ.put(resUrl, Integer.valueOf(iDownload));
        }
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(type.getValue());
        sb.append("@[Downloader] start download:");
        sb.append(resUrl);
        LogUtil.LIZLLL("HamletCacheManager", StringBuilderCache.release(sb));
    }
}
