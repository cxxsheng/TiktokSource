package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableSet;
import com.google.common.io.FileWriteMode;
import java.io.File;

/* renamed from: X.187h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212746187h extends AbstractC212747187i {
    public final File LIZ;
    public final ImmutableSet<FileWriteMode> LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Files.asByteSink(");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C212746187h(File file, FileWriteMode[] fileWriteModeArr) {
        Preconditions.checkNotNull(file);
        this.LIZ = file;
        this.LIZIZ = ImmutableSet.copyOf(fileWriteModeArr);
    }
}
