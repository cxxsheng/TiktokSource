package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D3B, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D3B {

    @SerializedName("cover_img_uri")
    public String LIZ;

    @SerializedName("cover_video_uri")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0D3B)) {
            return false;
        }
        C0D3B c0d3b = (C0D3B) obj;
        return Intrinsics.areEqual(this.LIZ, c0d3b.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0d3b.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(coverImgUri=");
        sb.append(this.LIZ);
        sb.append(", coverVideoUri=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C0D3B() {
        this(null, null);
    }

    public C0D3B(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
