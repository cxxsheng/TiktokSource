package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2554809t1 {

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
        if (!(obj instanceof C2554809t1)) {
            return false;
        }
        C2554809t1 c2554809t1 = (C2554809t1) obj;
        return Intrinsics.areEqual(this.LIZ, c2554809t1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2554809t1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2554809t1.LIZJ);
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
        sb.append("KproPopupButtonSetting(label=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", backGroundImageUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2554809t1(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
