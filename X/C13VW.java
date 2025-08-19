package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;

/* renamed from: X.13VW, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13VW extends AbstractC20141513kg {
    public final File LIZ;

    @Override // X.AbstractC20141513kg
    public final File LIZJ(String str) {
        return new File(this.LIZ, str);
    }

    @Override // X.AbstractC20141513kg
    public final File LJ(String str) {
        return new File(this.LIZ, str);
    }

    public C13VW(File file) throws IOException {
        if (file.exists() && file.isDirectory() && file.canRead() && file.canWrite()) {
            this.LIZ = file;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("exists: ");
        sb.append(file.exists());
        sb.append(", isDirectory: ");
        sb.append(file.isDirectory());
        sb.append(", canRead: ");
        sb.append(file.canRead());
        sb.append(", canWrite: ");
        sb.append(file.canWrite());
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dir error! ");
        sb2.append(strRelease);
        throw new IOException(StringBuilderCache.release(sb2));
    }
}
