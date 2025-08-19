package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695580u7F {

    @SerializedName("re_watch_config")
    public C2237441Cax LIZ;

    @SerializedName("retain_config")
    public C2237441Cax LIZIZ;

    @SerializedName("close_text_top_right")
    public C1695590u7G LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695580u7F)) {
            return false;
        }
        C1695580u7F c1695580u7F = (C1695580u7F) obj;
        return Intrinsics.areEqual(this.LIZ, c1695580u7F.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695580u7F.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1695580u7F.LIZJ);
    }

    public final int hashCode() {
        C2237441Cax c2237441Cax = this.LIZ;
        int iHashCode = (c2237441Cax == null ? 0 : c2237441Cax.hashCode()) * 31;
        C2237441Cax c2237441Cax2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2237441Cax2 == null ? 0 : c2237441Cax2.hashCode())) * 31;
        C1695590u7G c1695590u7G = this.LIZJ;
        return iHashCode2 + (c1695590u7G != null ? c1695590u7G.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwardUIConfig(rewatchConfig=");
        sb.append(this.LIZ);
        sb.append(", retainConfig=");
        sb.append(this.LIZIZ);
        sb.append(", closeRightText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1695580u7F() {
        this(null, null, null);
    }

    public C1695580u7F(C2237441Cax c2237441Cax, C2237441Cax c2237441Cax2, C1695590u7G c1695590u7G) {
        this.LIZ = c2237441Cax;
        this.LIZIZ = c2237441Cax2;
        this.LIZJ = c1695590u7G;
    }
}
