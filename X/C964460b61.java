package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964460b61 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("color")
    public final String LIZIZ;

    @SerializedName("font_size")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964460b61)) {
            return false;
        }
        C964460b61 c964460b61 = (C964460b61) obj;
        return Intrinsics.areEqual(this.LIZ, c964460b61.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964460b61.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964460b61.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmallWindowText(text=");
        sb.append(this.LIZ);
        sb.append(", color=");
        sb.append(this.LIZIZ);
        sb.append(", fontSize=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C964460b61() {
        this(null, null, null);
    }

    public C964460b61(String str, String str2, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
    }
}
