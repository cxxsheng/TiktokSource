package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NDY {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("click_target")
    public final String LIZIZ;

    @SerializedName("specific")
    public final C0NDZ LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NDY)) {
            return false;
        }
        C0NDY c0ndy = (C0NDY) obj;
        return Intrinsics.areEqual(this.LIZ, c0ndy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ndy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ndy.LIZJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        C0NDZ c0ndz = this.LIZJ;
        return iHashCode2 + (c0ndz != null ? c0ndz.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(type=");
        sb.append(this.LIZ);
        sb.append(", clickTarget=");
        sb.append(this.LIZIZ);
        sb.append(", specific=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NDY() {
        this(null, null, null);
    }

    public C0NDY(Integer num, String str, C0NDZ c0ndz) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = c0ndz;
    }
}
