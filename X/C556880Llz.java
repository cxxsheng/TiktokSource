package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Llz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C556880Llz {

    @SerializedName("album_id")
    public final String LIZ;

    @SerializedName("conv_short_id")
    public final long LIZIZ;

    @SerializedName("media_id")
    public final String LIZJ;

    @SerializedName("file_id")
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C556880Llz)) {
            return false;
        }
        C556880Llz c556880Llz = (C556880Llz) obj;
        return Intrinsics.areEqual(this.LIZ, c556880Llz.LIZ) && this.LIZIZ == c556880Llz.LIZIZ && Intrinsics.areEqual(this.LIZJ, c556880Llz.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c556880Llz.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (i + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharedAlbumDeleteMediaBody(albumId=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", mediaId=");
        sb.append(this.LIZJ);
        sb.append(", fileId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public C556880Llz() {
        this(null, 0L, null, null);
    }

    public C556880Llz(String str, long j, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
