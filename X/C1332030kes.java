package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kes, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1332030kes {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1332030kes)) {
            return false;
        }
        C1332030kes c1332030kes = (C1332030kes) obj;
        return Intrinsics.areEqual(this.LIZ, c1332030kes.LIZ) && this.LIZIZ == c1332030kes.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateFeedDetailPageCollectEvent(id=");
        sb.append(this.LIZ);
        sb.append(", isCollected=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1332030kes(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
