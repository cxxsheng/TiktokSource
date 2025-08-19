package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05k7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1480405k7 {
    public final File LIZ;
    public final long LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filePath ");
        sb.append(this.LIZ.getAbsoluteFile());
        sb.append(" size ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1480405k7(File file, long j) {
        Intrinsics.checkNotNullParameter(file, "file");
        this.LIZ = file;
        this.LIZIZ = j;
    }
}
