package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19521211Ix {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19521211Ix)) {
            return false;
        }
        C19521211Ix c19521211Ix = (C19521211Ix) obj;
        return Intrinsics.areEqual(this.LIZ, c19521211Ix.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19521211Ix.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineData(content=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19521211Ix(String content, String str) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = content;
        this.LIZIZ = str;
    }
}
