package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.mediakit.fetcher.AVMDLFetcherMakerInterface;
import com.ss.mediakit.fetcher.AVMDLURLFetcherInterface;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Hashtable;

/* renamed from: X.0IMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C469600IMx implements AVMDLFetcherMakerInterface {
    public static final Hashtable<String, C469620IMz> LIZIZ = new Hashtable<>();
    public final Context LIZ;

    public C469600IMx() {
    }

    public C469600IMx(Context context) {
        this.LIZ = context;
    }

    @Override // com.ss.mediakit.fetcher.AVMDLFetcherMakerInterface
    public final AVMDLURLFetcherInterface getFetcher(String str, String str2, String str3) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getFetcher rawKey ");
            sb.append(str);
            sb.append(", fileKey ");
            sb.append(str2);
            sb.append(", oldURL ");
            sb.append(str3);
            TTVideoEngineLog.i("FetcherMaker", StringBuilderCache.release(sb));
        }
        C469620IMz c469620IMz = LIZIZ.get(str);
        if (c469620IMz == null) {
            TTVideoEngineLog.i("FetcherMaker", "getFetcher FetcherBase is null");
            return null;
        }
        String str4 = c469620IMz.LIZ;
        String str5 = c469620IMz.LIZIZ;
        int i = c469620IMz.LIZJ;
        if (TextUtils.isEmpty(str5) || (i != 3 && TextUtils.isEmpty(str4))) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFetcher FetcherBase is error ");
                sb2.append(c469620IMz);
                TTVideoEngineLog.i("FetcherMaker", StringBuilderCache.release(sb2));
            }
            return null;
        }
        C469560IMt c469560IMt = new C469560IMt(this.LIZ, str5, str4);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("return fetcher to mdl ");
        sb3.append(c469560IMt);
        TTVideoEngineLog.i("FetcherMaker", StringBuilderCache.release(sb3));
        return c469560IMt;
    }

    public static void LIZ(int i, String str, String str2, String str3) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("store videoId ");
            sb.append(str);
            sb.append(", keyseed ");
            sb.append(str2);
            sb.append(", fallbackAPI ");
            sb.append(str3);
            sb.append(", version ");
            sb.append(i);
            TTVideoEngineLog.i("FetcherMaker", StringBuilderCache.release(sb));
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str3) || (i != 3 && TextUtils.isEmpty(str2))) {
            TTVideoEngineLog.i("FetcherMaker", "mdlFetch store fail");
        } else {
            LIZIZ.put(str, new C469620IMz(str2, str3, i));
        }
    }
}
