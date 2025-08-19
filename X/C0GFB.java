package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GFB, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GFB {
    public final String LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0GFB)) {
            return false;
        }
        C0GFB c0gfb = (C0GFB) obj;
        return Intrinsics.areEqual(this.LIZ, c0gfb.LIZ) && this.LIZIZ == c0gfb.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0gfb.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DownloadConfig(downloadDir=");
        sb.append(this.LIZ);
        sb.append(", enableFileNamePrefix=");
        sb.append(this.LIZIZ);
        sb.append(", taskId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0GFB(String str) {
        this(str, false, null);
    }

    public C0GFB(String downloadDir, boolean z, String str) {
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        this.LIZ = downloadDir;
        this.LIZIZ = z;
        this.LIZJ = str;
    }
}
