package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rLf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1589200rLf implements C039O {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLottieResource[");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C1589200rLf(String assetFilePath) {
        Intrinsics.checkNotNullParameter(assetFilePath, "assetFilePath");
        this.LIZ = assetFilePath;
    }
}
