package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gZ5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1174680gZ5 {

    @SerializedName("text")
    public String LIZ;

    @SerializedName("text_color")
    public String LIZIZ;

    @SerializedName("left_icon_id")
    public Integer LIZJ;

    @SerializedName("right_icon_id")
    public Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1174680gZ5)) {
            return false;
        }
        C1174680gZ5 c1174680gZ5 = (C1174680gZ5) obj;
        return Intrinsics.areEqual(this.LIZ, c1174680gZ5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1174680gZ5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1174680gZ5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1174680gZ5.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStruct(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", leftIconId=");
        sb.append(this.LIZJ);
        sb.append(", rightIconId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1174680gZ5() {
        this(null, null, null, null);
    }

    public C1174680gZ5(String str, String str2, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
