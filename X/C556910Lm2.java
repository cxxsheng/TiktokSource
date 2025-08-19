package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556910Lm2 {

    @SerializedName("album_id")
    public final String LIZ;

    @SerializedName("conv_short_id")
    public final long LIZIZ;

    @SerializedName("source_info")
    public C556920Lm3 LIZJ;

    @SerializedName("source_type")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C556910Lm2)) {
            return false;
        }
        C556910Lm2 c556910Lm2 = (C556910Lm2) obj;
        return Intrinsics.areEqual(this.LIZ, c556910Lm2.LIZ) && this.LIZIZ == c556910Lm2.LIZIZ && Intrinsics.areEqual(this.LIZJ, c556910Lm2.LIZJ) && this.LIZLLL == c556910Lm2.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        C556920Lm3 c556920Lm3 = this.LIZJ;
        return ((i + (c556920Lm3 != null ? c556920Lm3.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharedAlbumAddMediaBody(albumId=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", sourceInfo=");
        sb.append(this.LIZJ);
        sb.append(", sourceType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C556910Lm2() {
        this(null, 0L, null, 2);
    }

    public C556910Lm2(String str, long j, C556920Lm3 c556920Lm3, int i) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = c556920Lm3;
        this.LIZLLL = i;
    }
}
