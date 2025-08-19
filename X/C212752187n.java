package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import java.io.File;

/* renamed from: X.187n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212752187n extends AbstractC212755187q {
    public final File LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Files.asByteSource(");
        sb.append(this.LIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C212752187n(File file) {
        Preconditions.checkNotNull(file);
        this.LIZ = file;
    }
}
