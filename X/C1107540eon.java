package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107540eon {

    @SerializedName("bubble_type")
    public final String LIZ;

    @SerializedName("bubble_text")
    public final String LIZIZ;

    @SerializedName("bubble_show_seconds")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107540eon)) {
            return false;
        }
        C1107540eon c1107540eon = (C1107540eon) obj;
        return Intrinsics.areEqual(this.LIZ, c1107540eon.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1107540eon.LIZIZ) && this.LIZJ == c1107540eon.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeBubble(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", showSeconds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C1107540eon() {
        this("drag", "", 3);
    }

    public C1107540eon(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
