package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z9X, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z9X {
    public Aweme LIZ;
    public Integer LIZIZ;
    public String LIZJ;
    public Boolean LIZLLL;

    public C0Z9X() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0Z9X)) {
            return false;
        }
        C0Z9X c0z9x = (C0Z9X) obj;
        return Intrinsics.areEqual(this.LIZ, c0z9x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0z9x.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0z9x.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0z9x.LIZLLL);
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        int iHashCode = (aweme == null ? 0 : aweme.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode3 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAiOriginalCommentModuleConfig(data=");
        sb.append(this.LIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZJ);
        sb.append(", whetherFromDual=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0Z9X(int i) {
        Integer numValueOf = Integer.valueOf(R.color.BGPrimary);
        Boolean bool = Boolean.FALSE;
        this.LIZ = null;
        this.LIZIZ = numValueOf;
        this.LIZJ = null;
        this.LIZLLL = bool;
    }
}
