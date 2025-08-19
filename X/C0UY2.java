package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UY2, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UY2 {

    @SerializedName("time_manager_bubble_title")
    public final String LIZ;

    @SerializedName("time_manager_bubble_show_limit")
    public final int LIZIZ;

    @SerializedName("time_manager_bubble_tag")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UY2)) {
            return false;
        }
        C0UY2 c0uy2 = (C0UY2) obj;
        return Intrinsics.areEqual(this.LIZ, c0uy2.LIZ) && this.LIZIZ == c0uy2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0uy2.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeManagerBubbleConfig(title=");
        sb.append(this.LIZ);
        sb.append(", showTimeLimit=");
        sb.append(this.LIZIZ);
        sb.append(", tag=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C0UY2() {
        this(null, 0, null);
    }

    public C0UY2(String str, int i, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
    }
}
