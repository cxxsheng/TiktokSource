package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899220zPh {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadRequest{mUrl='");
        sb.append(this.LIZ);
        sb.append("', mRange=");
        sb.append(0L);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1899220zPh(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }
}
