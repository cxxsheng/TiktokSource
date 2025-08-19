package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.miniluna.share.SharedMediaType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1At4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2197711At4 {
    public final String LIZ;
    public final SharedMediaType LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2197711At4)) {
            return false;
        }
        C2197711At4 c2197711At4 = (C2197711At4) obj;
        return Intrinsics.areEqual(this.LIZ, c2197711At4.LIZ) && this.LIZIZ == c2197711At4.LIZIZ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        SharedMediaType sharedMediaType = this.LIZIZ;
        return iHashCode + (sharedMediaType == null ? 0 : sharedMediaType.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharedMedia(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2197711At4(String id, SharedMediaType sharedMediaType) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = sharedMediaType;
    }
}
