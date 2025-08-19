package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Bpx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221261Bpx {
    public final C2221271Bpy LIZ;
    public final int LIZIZ;
    public final C2221321Bq3 LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSCDCChunkInfo(id=");
        sb.append(this.LIZ);
        sb.append(", from=");
        sb.append(this.LIZIZ);
        sb.append(", bytes=");
        sb.append(this.LIZJ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221261Bpx)) {
            return false;
        }
        C2221261Bpx c2221261Bpx = (C2221261Bpx) obj;
        if (!(!Intrinsics.areEqual(this.LIZ, c2221261Bpx.LIZ)) && this.LIZIZ == c2221261Bpx.LIZIZ) {
            return true;
        }
        return false;
    }

    public C2221261Bpx(C2221271Bpy c2221271Bpy, int i, C2221321Bq3 c2221321Bq3) {
        this.LIZ = c2221271Bpy;
        this.LIZIZ = i;
        this.LIZJ = c2221321Bq3;
    }
}
