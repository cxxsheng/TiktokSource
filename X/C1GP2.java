package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1GP2, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GP2 {
    public final ConcurrentHashMap<Integer, ConcurrentHashMap<String, DataLoaderHelper.DataLoaderTaskLoadProgress>> LIZ = new ConcurrentHashMap<>();

    public final void LIZJ(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e("MediaTaskCenter", "[preload] remove, param is invalid key is null");
            return;
        }
        ConcurrentHashMap<String, DataLoaderHelper.DataLoaderTaskLoadProgress> concurrentHashMap = this.LIZ.get(Integer.valueOf(i));
        if (concurrentHashMap != null) {
            concurrentHashMap.remove(str);
        }
    }

    public final DataLoaderHelper.DataLoaderTaskLoadProgress LIZ(int i, String str) {
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e("MediaTaskCenter", "[preload] get, param is invalid key is null");
            return null;
        }
        ConcurrentHashMap<String, DataLoaderHelper.DataLoaderTaskLoadProgress> concurrentHashMap = this.LIZ.get(Integer.valueOf(i));
        if (concurrentHashMap == null) {
            return null;
        }
        return concurrentHashMap.get(str);
    }

    public final void LIZIZ(String str, int i, DataLoaderHelper.DataLoaderTaskLoadProgress dataLoaderTaskLoadProgress) {
        if (!TextUtils.isEmpty(str)) {
            if (!this.LIZ.contains(Integer.valueOf(i))) {
                this.LIZ.put(Integer.valueOf(i), new ConcurrentHashMap<>());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[preload] get DataLoaderTaskLoadProgress ,key = ");
            sb.append(str);
            sb.append("dataLoaderTaskLoadProgress = ");
            sb.append(dataLoaderTaskLoadProgress);
            TTVideoEngineLog.e("MediaTaskCenter", StringBuilderCache.release(sb));
            this.LIZ.get(Integer.valueOf(i)).put(str, dataLoaderTaskLoadProgress);
            return;
        }
        TTVideoEngineLog.e("MediaTaskCenter", "[preload] param is invalid");
    }
}
