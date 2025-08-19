package X;

import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U2L, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0U2L {
    public static final ConcurrentHashMap<String, String> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LIZIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, String> LIZJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1375900lnd> LIZLLL = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C714450RtY> LJ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C714460RtZ> LJFF = new ConcurrentHashMap<>();

    public static String LIZIZ(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        String secUid = C2268221DjV.LIZ().getAccountService().getCurUser().getSecUid();
        ConcurrentHashMap<String, String> concurrentHashMap = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append(cacheKey);
        return concurrentHashMap.get(StringBuilderCache.release(sb));
    }

    public static String LIZJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        String secUid = C2268221DjV.LIZ().getAccountService().getCurUser().getSecUid();
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append(path);
        return concurrentHashMap.get(StringBuilderCache.release(sb));
    }

    public static String LIZ(String path, Size size) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(size, "size");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(path);
        sb.append('_');
        sb.append(size.getWidth());
        sb.append('x');
        sb.append(size.getHeight());
        return StringBuilderCache.release(sb);
    }

    public static void LIZLLL(String cacheKey, String eraseCompressPath) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        Intrinsics.checkNotNullParameter(eraseCompressPath, "eraseCompressPath");
        String secUid = C2268221DjV.LIZ().getAccountService().getCurUser().getSecUid();
        ConcurrentHashMap<String, String> concurrentHashMap = LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append(cacheKey);
        concurrentHashMap.put(StringBuilderCache.release(sb), eraseCompressPath);
    }

    public static void LJ(String path, String tos) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(tos, "tos");
        String secUid = C2268221DjV.LIZ().getAccountService().getCurUser().getSecUid();
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(secUid);
        sb.append(path);
        concurrentHashMap.put(StringBuilderCache.release(sb), tos);
    }
}
