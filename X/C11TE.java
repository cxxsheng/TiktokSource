package X;

import android.util.LruCache;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11TE, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11TE {
    public static final LruCache<String, String> LIZ = new LruCache<>(20);

    public static void LIZ(String str, String str2, String sourceFrom) {
        Intrinsics.checkNotNullParameter(sourceFrom, "sourceFrom");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCurGameIdPkgCache() gameId: ");
        sb.append(str);
        sb.append(", pkgName: ");
        sb.append(str2);
        sb.append(" sourceFrom ");
        sb.append(sourceFrom);
        sb.append(" cacheSize: ");
        LruCache<String, String> lruCache = LIZ;
        sb.append(lruCache.size());
        GameCPLogger.LIZ("IncrementPkgUtils", StringBuilderCache.release(sb));
        if (UtilsKt.LIZIZ(str) && UtilsKt.LIZIZ(str2)) {
            lruCache.put(str, str2);
        }
    }
}
