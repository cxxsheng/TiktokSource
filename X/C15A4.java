package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15A4, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15A4 {

    @SerializedName("left_icon")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("right_text_color")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15A4)) {
            return false;
        }
        C15A4 c15a4 = (C15A4) obj;
        return Intrinsics.areEqual(this.LIZ, c15a4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c15a4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c15a4.LIZJ);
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
        sb.append("NoticeSchemaUIItem(leftIcon=");
        sb.append(this.LIZ);
        sb.append(", leftTextColor=");
        sb.append(this.LIZIZ);
        sb.append(", rightTextColor=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C15A4() {
        this(null, "", "");
    }

    public C15A4(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
