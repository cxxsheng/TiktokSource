package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1138790fdC {

    @SerializedName("keyword")
    public final String LIZ;

    @SerializedName("enable_click")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1138790fdC)) {
            return false;
        }
        C1138790fdC c1138790fdC = (C1138790fdC) obj;
        return Intrinsics.areEqual(this.LIZ, c1138790fdC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1138790fdC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecisionTitleTagValue(keyword=");
        sb.append(this.LIZ);
        sb.append(", enableClick=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1138790fdC() {
        this(null, Boolean.FALSE);
    }

    public C1138790fdC(String str, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = bool;
    }
}
