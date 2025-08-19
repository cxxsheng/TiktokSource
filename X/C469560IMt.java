package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherListener;
import com.ss.ttvideoengine.fetcher.VideoInfoFetcher;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Arrays;
import java.util.HashMap;

/* renamed from: X.0IMt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469560IMt implements AVMDLURLFetcherInterface {
    public final String LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String[] LJ;
    public VideoInfoFetcher LJFF;
    public AVMDLURLFetcherListener LJI;
    public final Context LJII;
    public String LJIIIIZZ;

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public final void close() {
        VideoInfoFetcher videoInfoFetcher = this.LJFF;
        if (videoInfoFetcher != null) {
            videoInfoFetcher.cancel();
            this.LJFF = null;
        }
        this.LJ = null;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    public final String[] getURLs() {
        String[] strArr = this.LJ;
        if (strArr != null && strArr.length > 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get urls from cache. + urls.length = ");
                sb.append(this.LJ.length);
                TTVideoEngineLog.d("MDLFetcher", StringBuilderCache.release(sb));
            }
            return this.LJ;
        }
        return null;
    }

    public static String[] LIZ(String str, VideoModel videoModel) {
        if (videoModel != null && !TextUtils.isEmpty(str)) {
            HashMap map = new HashMap();
            map.put(15, str);
            VideoInfo videoInfo = videoModel.getVideoInfo(map);
            if (videoInfo != null) {
                String[] valueStrArr = videoInfo.getValueStrArr(16);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("_getUrlsFromVideoModel ");
                    sb.append(Arrays.toString(valueStrArr));
                    TTVideoEngineLog.d("MDLFetcher", StringBuilderCache.release(sb));
                }
                if (valueStrArr == null || valueStrArr.length <= 0) {
                    return null;
                }
                return valueStrArr;
            }
            TTVideoEngineLog.d("MDLFetcher", "_getUrlsFromVideoModel videoInfo is null");
            return null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("_getUrlsFromVideoModel videoModel is null or fileHash is empty ");
        sb2.append(str);
        TTVideoEngineLog.d("MDLFetcher", StringBuilderCache.release(sb2));
        return null;
    }

    public C469560IMt(Context context, String str, String str2) {
        this.LJII = context;
        this.LIZ = C0HKT.LIZ(str);
        this.LIZIZ = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00ae  */
    @Override // com.ss.mediakit.fetcher.AVMDLURLFetcherInterface
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int start(java.lang.String r9, java.lang.String r10, java.lang.String r11, com.ss.mediakit.fetcher.AVMDLURLFetcherListener r12) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C469560IMt.start(java.lang.String, java.lang.String, java.lang.String, com.ss.mediakit.fetcher.AVMDLURLFetcherListener):int");
    }
}
