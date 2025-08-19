package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695570u7E {

    @SerializedName("re_watch_config")
    public C2237431Caw LIZ;

    @SerializedName("retain_config")
    public C2237431Caw LIZIZ;

    @SerializedName("close_text_top_right")
    public C1695600u7H LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695570u7E)) {
            return false;
        }
        C1695570u7E c1695570u7E = (C1695570u7E) obj;
        return Intrinsics.areEqual(this.LIZ, c1695570u7E.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695570u7E.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1695570u7E.LIZJ);
    }

    public final int hashCode() {
        C2237431Caw c2237431Caw = this.LIZ;
        int iHashCode = (c2237431Caw == null ? 0 : c2237431Caw.hashCode()) * 31;
        C2237431Caw c2237431Caw2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c2237431Caw2 == null ? 0 : c2237431Caw2.hashCode())) * 31;
        C1695600u7H c1695600u7H = this.LIZJ;
        return iHashCode2 + (c1695600u7H != null ? c1695600u7H.hashCode() : 0);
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

    public final C1695600u7H LIZ() {
        return this.LIZJ;
    }

    public final C2237431Caw LIZIZ() {
        return this.LIZIZ;
    }

    public final C2237431Caw LIZJ() {
        return this.LIZ;
    }

    public C1695570u7E() {
        this(null, null, null);
    }

    public final void LIZLLL(C2237431Caw c2237431Caw) {
        this.LIZIZ = c2237431Caw;
    }

    public final void LJ(C2237431Caw c2237431Caw) {
        this.LIZ = c2237431Caw;
    }

    public C1695570u7E(C2237431Caw c2237431Caw, C2237431Caw c2237431Caw2, C1695600u7H c1695600u7H) {
        this.LIZ = c2237431Caw;
        this.LIZIZ = c2237431Caw2;
        this.LIZJ = c1695600u7H;
    }
}
