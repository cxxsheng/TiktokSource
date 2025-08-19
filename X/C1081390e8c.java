package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e8c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081390e8c {

    @SerializedName("change_icon_enable")
    public final Boolean LIZ;

    @SerializedName("change_text_enable")
    public final Boolean LIZIZ;

    @SerializedName("btn_text")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1081390e8c)) {
            return false;
        }
        C1081390e8c c1081390e8c = (C1081390e8c) obj;
        return Intrinsics.areEqual(this.LIZ, c1081390e8c.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1081390e8c.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1081390e8c.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImSharePanelMoreBtnConfig(changeIcon=");
        sb.append(this.LIZ);
        sb.append(", changeText=");
        sb.append(this.LIZIZ);
        sb.append(", btnText=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1081390e8c() {
        this(Boolean.FALSE, Boolean.FALSE, "更多朋友");
    }

    public C1081390e8c(Boolean bool, Boolean bool2, String str) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = str;
    }
}
