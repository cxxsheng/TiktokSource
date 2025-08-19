package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCF {

    @SerializedName("top_icon_type")
    public final int LIZ;

    @SerializedName("top_icon_title")
    public final String LIZIZ;

    @SerializedName("top_icon_image_light")
    public final String LIZJ;

    @SerializedName("top_icon_image_dark")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MCF)) {
            return false;
        }
        C0MCF c0mcf = (C0MCF) obj;
        return this.LIZ == c0mcf.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mcf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mcf.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0mcf.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FindFriendsTopIcon(topIconType=");
        sb.append(this.LIZ);
        sb.append(", topIconTitle=");
        sb.append(this.LIZIZ);
        sb.append(", topIconImageLight=");
        sb.append(this.LIZJ);
        sb.append(", topIconImageDark=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C0MCF() {
        this(-1, "", "", "");
    }

    public C0MCF(int i, String str, String str2, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
