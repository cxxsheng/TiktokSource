package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Adf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188161Adf {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2188161Adf)) {
            return false;
        }
        C2188161Adf c2188161Adf = (C2188161Adf) obj;
        return Intrinsics.areEqual(this.LIZ, c2188161Adf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2188161Adf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2188161Adf.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaylistInfo(playlistId=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2188161Adf(String playlistId, String title, String str) {
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = playlistId;
        this.LIZIZ = title;
        this.LIZJ = str;
    }
}
