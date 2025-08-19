package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408910Ftu {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("uri")
    public final String LIZIZ;

    @SerializedName("big_image_style")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408910Ftu)) {
            return false;
        }
        C408910Ftu c408910Ftu = (C408910Ftu) obj;
        return Intrinsics.areEqual(this.LIZ, c408910Ftu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408910Ftu.LIZIZ) && this.LIZJ == c408910Ftu.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PicInfo(url=");
        sb.append(this.LIZ);
        sb.append(", uri=");
        sb.append(this.LIZIZ);
        sb.append(", bigImageStyle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C408910Ftu() {
        this(null, null, false);
    }

    public C408910Ftu(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
