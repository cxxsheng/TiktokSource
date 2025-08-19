package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FNJ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FNJ {
    public final String LIZ;
    public final C1FNO LIZIZ;

    public C1FNJ(String path, C1FNO expireConfig) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(expireConfig, "expireConfig");
        this.LIZ = path;
        this.LIZIZ = expireConfig;
    }

    public final C1FNJ LIZ(String childName, C1FNO expireConfig) {
        Intrinsics.checkNotNullParameter(childName, "childName");
        Intrinsics.checkNotNullParameter(expireConfig, "expireConfig");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('/');
        sb.append(childName);
        String strRelease = StringBuilderCache.release(sb);
        if (expireConfig instanceof C1FNN) {
            if (!(this.LIZIZ instanceof C1FNN)) {
                C1FNI.LIZIZ.put(strRelease, Integer.valueOf(((C1FNN) expireConfig).LIZ));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append(" 清理过期天数配置失败，建议在未配置过期清理天数的父目录下创建子目录");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
        }
        return new C1FNJ(strRelease, expireConfig);
    }
}
