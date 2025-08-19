package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790100UsH {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewAttachEvent(url=");
        sb.append(this.LIZ);
        sb.append(", timestamp=");
        sb.append(this.LIZIZ);
        sb.append(", sessionId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C790100UsH) {
            return Intrinsics.areEqual(this.LIZ, ((C790100UsH) obj).LIZ);
        }
        return false;
    }

    public C790100UsH(String url, long j, String str) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
        this.LIZIZ = j;
        this.LIZJ = str;
    }
}
