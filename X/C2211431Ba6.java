package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ba6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211431Ba6 {

    @SerializedName("static_image")
    public final String LIZ;

    @SerializedName("anim_image")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2211431Ba6)) {
            return false;
        }
        C2211431Ba6 c2211431Ba6 = (C2211431Ba6) obj;
        return Intrinsics.areEqual(this.LIZ, c2211431Ba6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2211431Ba6.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IconStyleInfo(staticImageUrl=");
        sb.append(this.LIZ);
        sb.append(", animImageUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2211431Ba6() {
        this(null, null);
    }

    public C2211431Ba6(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
