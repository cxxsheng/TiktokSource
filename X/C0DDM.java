package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDM {

    @SerializedName("img")
    public final String LIZ;

    @SerializedName("tag_icon")
    public final String LIZIZ;

    @SerializedName("id")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DDM)) {
            return false;
        }
        C0DDM c0ddm = (C0DDM) obj;
        return Intrinsics.areEqual(this.LIZ, c0ddm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ddm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ddm.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardData(img=");
        sb.append(this.LIZ);
        sb.append(", tagIcon=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public C0DDM(String img, String str, String id) {
        Intrinsics.checkNotNullParameter(img, "img");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = img;
        this.LIZIZ = str;
        this.LIZJ = id;
    }
}
