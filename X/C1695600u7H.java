package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695600u7H {

    @SerializedName("AdPlaying")
    public String LIZ;

    @SerializedName("AdCompleted")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695600u7H)) {
            return false;
        }
        C1695600u7H c1695600u7H = (C1695600u7H) obj;
        return Intrinsics.areEqual(this.LIZ, c1695600u7H.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695600u7H.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RightTopCloseText(playingText=");
        sb.append(this.LIZ);
        sb.append(", completeText=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1695600u7H() {
        this(null, null);
    }

    public C1695600u7H(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
