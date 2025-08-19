package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uca, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780370Uca {
    public final String LIZ;
    public final Aweme LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780370Uca)) {
            return false;
        }
        C780370Uca c780370Uca = (C780370Uca) obj;
        return Intrinsics.areEqual(this.LIZ, c780370Uca.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780370Uca.LIZIZ) && this.LIZJ == c780370Uca.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Aweme aweme = this.LIZIZ;
        return ((iHashCode + (aweme != null ? aweme.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DiggRequestParam(eventType=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", isDigg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780370Uca(String str, Aweme aweme, boolean z) {
        this.LIZ = str;
        this.LIZIZ = aweme;
        this.LIZJ = z;
    }
}
