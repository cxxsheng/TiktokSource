package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03U3, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03U3 {

    @SerializedName("icon_light")
    public String LIZ;

    @SerializedName("icon_dark")
    public String LIZIZ;

    @SerializedName("desc")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03U3)) {
            return false;
        }
        C03U3 c03u3 = (C03U3) obj;
        return Intrinsics.areEqual(this.LIZ, c03u3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03u3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03u3.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupActiveRuleItem(iconLight=");
        sb.append(this.LIZ);
        sb.append(", iconDark=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C03U3() {
        this("", "", "");
    }

    public C03U3(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
