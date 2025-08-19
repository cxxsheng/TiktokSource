package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108130epk {

    @SerializedName("default")
    public final C1108040epb LIZ;

    @SerializedName("professional")
    public final C1108040epb LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108130epk)) {
            return false;
        }
        C1108130epk c1108130epk = (C1108130epk) obj;
        return Intrinsics.areEqual(this.LIZ, c1108130epk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108130epk.LIZIZ);
    }

    public final int hashCode() {
        C1108040epb c1108040epb = this.LIZ;
        int iHashCode = (c1108040epb == null ? 0 : c1108040epb.hashCode()) * 31;
        C1108040epb c1108040epb2 = this.LIZIZ;
        return iHashCode + (c1108040epb2 != null ? c1108040epb2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImTabBannerConfigModel(normalUserBanner=");
        sb.append(this.LIZ);
        sb.append(", professionalUserBanner=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1108040epb LIZ() {
        return this.LIZ;
    }

    public final C1108040epb LIZIZ() {
        return this.LIZIZ;
    }

    public C1108130epk() {
        this(null, null);
    }

    public C1108130epk(C1108040epb c1108040epb, C1108040epb c1108040epb2) {
        this.LIZ = c1108040epb;
        this.LIZIZ = c1108040epb2;
    }
}
