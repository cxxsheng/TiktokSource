package X;

import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vU1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748140vU1 {

    @SerializedName("bubble_id")
    public String LIZ;

    @SerializedName("bubble_source")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1748140vU1)) {
            return false;
        }
        C1748140vU1 c1748140vU1 = (C1748140vU1) obj;
        return Intrinsics.areEqual(this.LIZ, c1748140vU1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1748140vU1.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatBubbleExt(bubbleId=");
        sb.append(this.LIZ);
        sb.append(", bubbleSource=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1748140vU1() {
        this(null, null);
    }

    public final void LIZJ() {
        this.LIZ = GeckoXAdapter.INVALID_BUCKET_ID;
    }

    public C1748140vU1(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
