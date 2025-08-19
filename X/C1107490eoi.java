package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107490eoi {
    public final File LIZ;
    public final File LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107490eoi)) {
            return false;
        }
        C1107490eoi c1107490eoi = (C1107490eoi) obj;
        return Intrinsics.areEqual(this.LIZ, c1107490eoi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107490eoi.LIZIZ);
    }

    public final int hashCode() {
        File file = this.LIZ;
        int iHashCode = (file == null ? 0 : file.hashCode()) * 31;
        File file2 = this.LIZIZ;
        return iHashCode + (file2 != null ? file2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieResource(json=");
        sb.append(this.LIZ);
        sb.append(", asset=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1107490eoi(File file, File file2) {
        this.LIZ = file;
        this.LIZIZ = file2;
    }
}
