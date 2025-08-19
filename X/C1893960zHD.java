package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import java.util.HashMap;

/* renamed from: X.0zHD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1893960zHD {
    public static int LIZ = 1000;
    public static boolean LIZIZ;
    public static final HashMap<String, Integer> LIZJ = new HashMap<>();

    public static void LIZ() {
        if (LIZIZ) {
            try {
                LIZJ.clear();
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("clearDiskCacheVisitCountMap mImageLoadDurationMap clear failed! t = ");
                sb.append(th);
                FLog.d("DiskCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZIZ(String str) {
        if (LIZIZ) {
            try {
                LIZJ.remove(str);
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("deleteDiskCacheVisitCountById: Throwable = ");
                sb.append(th);
                FLog.d("DiskCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }

    public static void LIZJ(String str) {
        if (LIZIZ) {
            try {
                HashMap<String, Integer> map = LIZJ;
                if (map.size() > LIZ) {
                    map.clear();
                }
                if (!map.containsKey(str)) {
                    map.put(str, 1);
                } else {
                    map.put(str, Integer.valueOf(map.get(str).intValue() + 1));
                }
            } catch (Throwable th) {
                LIZJ.put(str, 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateDiskCacheVisitCount: Throwable = ");
                sb.append(th);
                FLog.d("DiskCacheUtil", StringBuilderCache.release(sb));
            }
        }
    }
}
