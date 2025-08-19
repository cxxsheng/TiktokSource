package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UcH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780180UcH {
    public final int LIZ;
    public final Aweme LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL = false;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780180UcH)) {
            return false;
        }
        C780180UcH c780180UcH = (C780180UcH) obj;
        return this.LIZ == c780180UcH.LIZ && Intrinsics.areEqual(this.LIZIZ, c780180UcH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c780180UcH.LIZJ) && this.LIZLLL == c780180UcH.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        Aweme aweme = this.LIZIZ;
        int iHashCode = (i + (aweme == null ? 0 : aweme.hashCode())) * 31;
        String str = this.LIZJ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageSelectData(position=");
        sb.append(this.LIZ);
        sb.append(", aweme=");
        sb.append(this.LIZIZ);
        sb.append(", eventType=");
        sb.append(this.LIZJ);
        sb.append(", isDowngrade=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C780180UcH(int i, Aweme aweme, String str) {
        this.LIZ = i;
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
