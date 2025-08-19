package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CY4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CY4 {

    @SerializedName("bubble_show_seconds")
    public final Integer LIZ;

    @SerializedName("bubble_subtitle")
    public final String LIZIZ;

    @SerializedName("bubble_title")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CY4)) {
            return false;
        }
        C0CY4 c0cy4 = (C0CY4) obj;
        return Intrinsics.areEqual(this.LIZ, c0cy4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cy4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0cy4.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SidebarFirstShow(bubbleShowSeconds=");
        sb.append(this.LIZ);
        sb.append(", bubbleSubtitle=");
        sb.append(this.LIZIZ);
        sb.append(", bubbleTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CY4() {
        this(3, null, null);
    }

    public C0CY4(Integer num, String str, String str2) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
