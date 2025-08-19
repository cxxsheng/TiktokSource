package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0z8M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1888470z8M {
    public static boolean LIZ;
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();

    public static boolean isOptReuseBitmapCache() {
        return LIZ;
    }

    public static void clearReuseBitmapCacheMap() {
        if (LIZ) {
            try {
                LIZIZ.clear();
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearDiskCacheVisitCountMap mImageLoadDurationMap clear failed! t = ");
                sb.append(th);
                FLog.d("MemoryCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }

    public static void setOptReuseBitmapCache(boolean z) {
        LIZ = z;
    }

    public static void removeReuseBitmapCache(String str) {
        if (LIZ && !TextUtils.isEmpty(str) && str.contains("_uri_end") && str.contains("resizeOption:")) {
            try {
                LIZIZ.remove(str.substring(0, str.indexOf("resizeOption:")));
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeReuseBitmapCache: Throwable = ");
                sb.append(th);
                FLog.d("MemoryCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }
}
