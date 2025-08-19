package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FdM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315371FdM {
    public final String LIZ;
    public final File LIZIZ;

    public final String toString() throws IOException {
        String canonicalPath;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[component=");
        sb.append((Object) this.LIZ);
        sb.append(", canonicalPath=");
        File file = this.LIZIZ;
        String absolutePath = null;
        if (file == null) {
            canonicalPath = null;
        } else {
            canonicalPath = file.getCanonicalPath();
        }
        sb.append((Object) canonicalPath);
        sb.append(", absolutePath=");
        File file2 = this.LIZIZ;
        if (file2 != null) {
            absolutePath = file2.getAbsolutePath();
        }
        sb.append((Object) absolutePath);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public C2315371FdM(String str) {
        File absoluteFile;
        this.LIZ = str;
        if (str != null) {
            absoluteFile = new File(str).getAbsoluteFile();
        } else {
            absoluteFile = null;
        }
        this.LIZIZ = absoluteFile;
    }

    public final C2315371FdM LIZ(String component) {
        Intrinsics.checkNotNullParameter(component, "component");
        if (this.LIZIZ == null) {
            return null;
        }
        return new C2315371FdM(new File(this.LIZIZ.getAbsolutePath(), component).getAbsoluteFile().getAbsolutePath());
    }
}
