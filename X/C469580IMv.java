package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherListener;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.HashMap;
import org.json.JSONObject;

/* renamed from: X.0IMv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469580IMv implements AVMDLURLFetcherInterface {
    public WeakReference<InterfaceC469610IMy> LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String[] LIZLLL;
    public VideoInfoFetcher LJ;
    public AVMDLURLFetcherListener LJFF;
    public String LJI;
    public VideoModel LJII;

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public final void close() {
        VideoInfoFetcher videoInfoFetcher = this.LJ;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
            this.LJ = null;
        }
        this.LIZ = null;
    }

    public final InterfaceC469610IMy LIZ() {
        WeakReference<InterfaceC469610IMy> weakReference = this.LIZ;
        if (weakReference == null) {
            TTVideoEngineLog.d("MDLFetcherNew", "getMDLFetcherListener is null");
            return null;
        }
        return weakReference.get();
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public final String[] getURLs() {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mdl getURLs ");
            sb.append(Arrays.toString(this.LIZLLL));
            TTVideoEngineLog.i("MDLFetcherNew", StringBuilderCache.release(sb));
        }
        return this.LIZLLL;
    }

    public C469580IMv(InterfaceC469610IMy interfaceC469610IMy) {
        this.LIZ = new WeakReference<>(interfaceC469610IMy);
    }

    public static boolean LIZJ(String str, String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        for (String str2 : strArr) {
            if (TextUtils.equals(str2, str)) {
                TTVideoEngineLog.d("MDLFetcherNew", "new urls is invalid");
                return false;
            }
        }
        return true;
    }

    public static String[] LIZIZ(String str, VideoModel videoModel) {
        if (videoModel != null && !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put(15, str);
            if (str.startsWith("fileid")) {
                try {
                    map.put(28, str.substring(6));
                } catch (IndexOutOfBoundsException e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.fet.mdl3.mdl4", "gurlfvimodbfihas", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
                    TTVideoEngineLog.e("MDLFetcherNew", "fileid index out of bounds");
                }
            }
            VideoInfo videoInfo = videoModel.getVideoInfo(map);
            if (videoInfo == null) {
                TTVideoEngineLog.i("MDLFetcherNew", "getUrlsFromVideoModelByFileHash videoInfo is null");
                return null;
            }
            String[] valueStrArr = videoInfo.getValueStrArr(16);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("MDLFetcherNew", O.C("getUrlsFromVideoModelByFileHash ", Arrays.toString(valueStrArr)));
            }
            return valueStrArr;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i("MDLFetcherNew", O.C("getUrlsFromVideoModelByFileHash videoModel is null or fileHash is empty ", str));
        }
        return null;
    }

    public final void LIZLLL(Error error, boolean z) {
        VideoModel videoModelLIZLLL;
        JSONObject mediaInfo;
        if (z) {
            this.LJFF.onCompletion(error.code, this.LIZIZ, this.LIZJ, null);
        }
        InterfaceC469610IMy interfaceC469610IMyLIZ = LIZ();
        if (interfaceC469610IMyLIZ != null) {
            interfaceC469610IMyLIZ.LIZ(error, this.LIZJ);
            if (error.code == -10003 && (videoModelLIZLLL = interfaceC469610IMyLIZ.LIZLLL()) != null && (mediaInfo = videoModelLIZLLL.getMediaInfo()) != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("MDLFetcherNew", String.format("old video model: %s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo)));
            }
        }
        close();
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public final int start(String str, String str2, String str3, AVMDLURLFetcherListener aVMDLURLFetcherListener) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start rawKey ");
            sb.append(str);
            sb.append(", fileKey ");
            sb.append(str2);
            sb.append(", olderUrl ");
            sb.append(str3);
            sb.append(", listener ");
            sb.append(aVMDLURLFetcherListener);
            TTVideoEngineLog.i("MDLFetcherNew", StringBuilderCache.release(sb));
        }
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LJFF = aVMDLURLFetcherListener;
        this.LJI = str3;
        InterfaceC469610IMy interfaceC469610IMyLIZ = LIZ();
        boolean z = true;
        if (interfaceC469610IMyLIZ == null) {
            TTVideoEngineLog.i("MDLFetcherNew", "start MDLFetcherListener is null return MDL_GET_URLS");
            LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -10001, "MDLFetcherListener is empty"), false);
            return 1;
        }
        String strLIZIZ = interfaceC469610IMyLIZ.LIZIZ();
        if (TextUtils.isEmpty(strLIZIZ)) {
            TTVideoEngineLog.i("MDLFetcherNew", "start fallbackApi is empty return MDL_GET_URLS");
            LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -10002, "fallbackApi is empty"), false);
            return 1;
        }
        C469550IMs c469550IMsLIZ = C469540IMr.LIZIZ().LIZ(this.LIZIZ, strLIZIZ);
        if (c469550IMsLIZ != null && !c469550IMsLIZ.LIZJ) {
            VideoModel videoModel = c469550IMsLIZ.LIZ;
            this.LJII = videoModel;
            String[] strArrLIZIZ = LIZIZ(this.LIZJ, videoModel);
            if (strArrLIZIZ != null && strArrLIZIZ.length > 0) {
                if (!LIZJ(str3, strArrLIZIZ)) {
                    C469540IMr.LIZIZ().LJFF(this.LIZIZ, strLIZIZ);
                    TTVideoEngineLog.i("MDLFetcherNew", "getURLsFromCache urls is invalid");
                } else {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getURLsFromCache ");
                        sb2.append(Arrays.toString(strArrLIZIZ));
                        TTVideoEngineLog.i("MDLFetcherNew", StringBuilderCache.release(sb2));
                    }
                    if (strArrLIZIZ.length > 0) {
                        this.LIZLLL = strArrLIZIZ;
                        TTVideoEngineLog.i("MDLFetcherNew", "start return MDL_GET_URLS");
                        VideoModel videoModel2 = this.LJII;
                        InterfaceC469610IMy interfaceC469610IMyLIZ2 = LIZ();
                        if (interfaceC469610IMyLIZ2 != null) {
                            interfaceC469610IMyLIZ2.LIZJ(videoModel2, this.LIZJ, false);
                        }
                        close();
                        return 1;
                    }
                }
            } else {
                TTVideoEngineLog.i("MDLFetcherNew", "getURLsFromCache temUrls is null");
            }
        } else {
            TTVideoEngineLog.i("MDLFetcherNew", "getURLsFromCache cacheInfo is null or isExpired");
        }
        Context context = interfaceC469610IMyLIZ.getContext();
        VideoInfoFetcher videoInfoFetcher = new VideoInfoFetcher(context, null);
        this.LJ = videoInfoFetcher;
        if (context == null) {
            z = false;
        }
        videoInfoFetcher.setUseVideoModelCache(z);
        this.LJ.setVideoID(str);
        this.LJ.setListener(new VideoInfoFetcher.FetcherListener(this) { // from class: X.0IMw
            public final WeakReference<C469580IMv> LIZ;

            {
                this.LIZ = new WeakReference<>(this);
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onLog(String str4) {
                C469580IMv c469580IMv = this.LIZ.get();
                if (c469580IMv != null && c469580IMv.LIZ() != null) {
                    c469580IMv.LIZ().onLog(str4);
                }
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onRetry(Error error) {
                C469580IMv c469580IMv = this.LIZ.get();
                if (c469580IMv != null && c469580IMv.LIZ() != null) {
                    c469580IMv.LIZ().onRetry(error);
                }
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onStatusException(int i, String str4) {
                C469580IMv c469580IMv = this.LIZ.get();
                if (c469580IMv == null) {
                    TTVideoEngineLog.i("MDLFetcherNew", "onStatusException but fetcher is null");
                } else {
                    c469580IMv.LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -10005, i, str4), true);
                }
            }

            @Override // com.ss.ttvideoengine.fetcher.VideoInfoFetcher.FetcherListener
            public final void onCompletion(VideoModel videoModel3, Error error) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("onCompletion model ");
                    sb3.append(videoModel3);
                    sb3.append(", error ");
                    sb3.append(error);
                    TTVideoEngineLog.i("MDLFetcherNew", StringBuilderCache.release(sb3));
                }
                C469580IMv c469580IMv = this.LIZ.get();
                if (c469580IMv == null) {
                    TTVideoEngineLog.i("MDLFetcherNew", "onCompletion but fetcher is null");
                    return;
                }
                if (error != null) {
                    c469580IMv.LIZLLL(error, true);
                    return;
                }
                if (videoModel3 == null) {
                    c469580IMv.LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -9997, "fetch empty"), true);
                    return;
                }
                c469580IMv.LIZLLL = C469580IMv.LIZIZ(c469580IMv.LIZJ, videoModel3);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("onCompletion newUrls ");
                    sb4.append(Arrays.toString(c469580IMv.LIZLLL));
                    TTVideoEngineLog.i("MDLFetcherNew", StringBuilderCache.release(sb4));
                }
                String[] strArr = c469580IMv.LIZLLL;
                if (strArr != null && strArr.length != 0) {
                    if (C469580IMv.LIZJ(c469580IMv.LJI, strArr)) {
                        c469580IMv.LJFF.onCompletion(0, c469580IMv.LIZIZ, c469580IMv.LIZJ, c469580IMv.LIZLLL);
                        InterfaceC469610IMy interfaceC469610IMyLIZ3 = c469580IMv.LIZ();
                        if (interfaceC469610IMyLIZ3 != null) {
                            interfaceC469610IMyLIZ3.LIZJ(videoModel3, c469580IMv.LIZJ, true);
                        }
                        c469580IMv.close();
                        return;
                    }
                    c469580IMv.LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -10004, "fetch videoModel is expired"), true);
                    return;
                }
                c469580IMv.LIZLLL(new Error("kTTVideoErrorDomainMDLRetry", -10003, "file hash invalid"), true);
                JSONObject mediaInfo = videoModel3.getMediaInfo();
                if (mediaInfo != null && TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.i("MDLFetcherNew", String.format("new video model: %s", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(mediaInfo)));
                }
            }
        });
        this.LJ.setUseFallbakApi(Boolean.TRUE);
        this.LJ.fetchInfo(strLIZIZ, null, 0, null);
        TTVideoEngineLog.i("MDLFetcherNew", "start return CALLBACK_URLS_TO_MDL");
        return 0;
    }
}
