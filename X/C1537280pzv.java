package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pzv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1537280pzv {
    public final String LIZ;
    public final String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LatchJSError(file='");
        sb.append(this.LIZ);
        sb.append("', errMessage='");
        sb.append(this.LIZIZ);
        sb.append("')");
        return StringBuilderCache.release(sb);
    }

    public C1537280pzv(String file, String errMsg) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
        this.LIZ = file;
        this.LIZIZ = errMsg;
    }
}
