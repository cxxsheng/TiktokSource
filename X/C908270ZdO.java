package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZdO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C908270ZdO {
    public int LIZ;
    public String LIZIZ;
    public int LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FetchResult(status=");
        sb.append(this.LIZ);
        sb.append(", path='");
        sb.append(this.LIZIZ);
        sb.append("', tryCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C908270ZdO(int i, String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZ = i;
        this.LIZIZ = path;
        this.LIZJ = 0;
    }
}
