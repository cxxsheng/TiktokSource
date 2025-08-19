package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gdd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1177500gdd implements C0ZDS {
    public final String LIZ;
    public final SearchBackgroundConfig LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1177500gdd)) {
            return false;
        }
        C1177500gdd c1177500gdd = (C1177500gdd) obj;
        return Intrinsics.areEqual(this.LIZ, c1177500gdd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1177500gdd.LIZIZ) && this.LIZJ == c1177500gdd.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SearchBackgroundConfig searchBackgroundConfig = this.LIZIZ;
        return ((iHashCode + (searchBackgroundConfig != null ? searchBackgroundConfig.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BackgroundData(tabType=");
        sb.append(this.LIZ);
        sb.append(", searchBackgroundConfig=");
        sb.append(this.LIZIZ);
        sb.append(", enableAddResultMask=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1177500gdd(String str, SearchBackgroundConfig searchBackgroundConfig, boolean z) {
        this.LIZ = str;
        this.LIZIZ = searchBackgroundConfig;
        this.LIZJ = z;
    }
}
