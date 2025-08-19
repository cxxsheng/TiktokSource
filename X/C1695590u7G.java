package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695590u7G {

    @SerializedName("AdPlaying")
    public String LIZ;

    @SerializedName("AdCompleted")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695590u7G)) {
            return false;
        }
        C1695590u7G c1695590u7G = (C1695590u7G) obj;
        return Intrinsics.areEqual(this.LIZ, c1695590u7G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1695590u7G.LIZIZ);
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

    public C1695590u7G() {
        this(null, null);
    }

    public C1695590u7G(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
