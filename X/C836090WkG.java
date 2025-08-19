package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WkG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C836090WkG {
    public int LIZ;
    public String LIZIZ;
    public UrlModel LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;

    public C836090WkG() {
        this(null, null, null, null, 0, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C836090WkG)) {
            return false;
        }
        C836090WkG c836090WkG = (C836090WkG) obj;
        return this.LIZ == c836090WkG.LIZ && Intrinsics.areEqual(this.LIZIZ, c836090WkG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c836090WkG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c836090WkG.LIZLLL) && Intrinsics.areEqual(this.LJ, c836090WkG.LJ) && Intrinsics.areEqual(this.LJFF, c836090WkG.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LIZJ;
        int iHashCode2 = (iHashCode + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicStickerBizModel(type=");
        sb.append(this.LIZ);
        sb.append(", musicId=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", musicName=");
        sb.append(this.LIZLLL);
        sb.append(", authorName=");
        sb.append(this.LJ);
        sb.append(", deleteType=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C836090WkG(String str, UrlModel urlModel, String str2, String str3, int i, int i2) {
        i = (i2 & 1) != 0 ? 0 : i;
        str = (i2 & 2) != 0 ? null : str;
        urlModel = (i2 & 4) != 0 ? null : urlModel;
        str2 = (i2 & 8) != 0 ? null : str2;
        str3 = (i2 & 16) != 0 ? null : str3;
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = urlModel;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = null;
    }
}
