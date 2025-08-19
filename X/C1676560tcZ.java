package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tcZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1676560tcZ {
    public final int LIZ;
    public final Aweme LIZIZ;
    public final Object LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1676560tcZ)) {
            return false;
        }
        C1676560tcZ c1676560tcZ = (C1676560tcZ) obj;
        return this.LIZ == c1676560tcZ.LIZ && Intrinsics.areEqual(this.LIZIZ, c1676560tcZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1676560tcZ.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        Object obj = this.LIZJ;
        return iHashCode + (obj != null ? obj.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeEvent(eventType=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", extra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1676560tcZ(int i, Aweme aweme, Object obj) {
        this.LIZ = i;
        this.LIZIZ = aweme;
        this.LIZJ = obj;
    }
}
