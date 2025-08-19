package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C654640PfH {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C654640PfH)) {
            return false;
        }
        C654640PfH c654640PfH = (C654640PfH) obj;
        return Intrinsics.areEqual(this.LIZ, c654640PfH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c654640PfH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreviewMvInfo(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", videoUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C654640PfH(String str, String videoUrl) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        this.LIZ = str;
        this.LIZIZ = videoUrl;
    }
}
