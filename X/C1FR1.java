package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FR1, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FR1 {

    @SerializedName("label")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("background_image_url")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1FR1)) {
            return false;
        }
        C1FR1 c1fr1 = (C1FR1) obj;
        return Intrinsics.areEqual(this.LIZ, c1fr1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1fr1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1fr1.LIZJ);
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
        sb.append("GlobalPopupButtonSetting(label=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundImageUrl=");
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

    public C1FR1(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
