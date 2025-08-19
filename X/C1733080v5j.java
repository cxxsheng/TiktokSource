package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v5j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1733080v5j {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Long LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1733080v5j)) {
            return false;
        }
        C1733080v5j c1733080v5j = (C1733080v5j) obj;
        return Intrinsics.areEqual(this.LIZ, c1733080v5j.LIZ) && this.LIZIZ == c1733080v5j.LIZIZ && this.LIZJ == c1733080v5j.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1733080v5j.LIZLLL) && Intrinsics.areEqual(this.LJ, c1733080v5j.LJ) && Intrinsics.areEqual(this.LJFF, c1733080v5j.LJFF) && Intrinsics.areEqual(this.LJI, c1733080v5j.LJI) && Intrinsics.areEqual(this.LJII, c1733080v5j.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31;
        String str3 = this.LJI;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJII;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeRecEmojiRequest(awemeId=");
        sb.append(this.LIZ);
        sb.append(", topK=");
        sb.append(this.LIZIZ);
        sb.append(", stickerType=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", source=");
        sb.append(this.LJ);
        sb.append(", queryType=");
        sb.append(this.LJFF);
        sb.append(", conversationId=");
        sb.append(this.LJI);
        sb.append(", timeout=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1733080v5j(String str, int i, String str2, String source, String queryType, Long l, int i2) {
        queryType = (i2 & 32) != 0 ? "share_video" : queryType;
        l = (i2 & 128) != 0 ? null : l;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        this.LIZ = str;
        this.LIZIZ = 3;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = source;
        this.LJFF = queryType;
        this.LJI = null;
        this.LJII = l;
    }
}
