package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kEY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1315710kEY {

    @SerializedName("album_id")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("cover_url")
    public final UrlStruct LIZJ;

    @SerializedName("clip_cover")
    public final UrlStruct LIZLLL;

    @SerializedName("status")
    public C1315730kEa LJ;

    @SerializedName("source")
    public final int LJFF;

    @SerializedName("fake_album_type")
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1315710kEY)) {
            return false;
        }
        C1315710kEY c1315710kEY = (C1315710kEY) obj;
        return Intrinsics.areEqual(this.LIZ, c1315710kEY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1315710kEY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1315710kEY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1315710kEY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1315710kEY.LJ) && this.LJFF == c1315710kEY.LJFF && this.LJI == c1315710kEY.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlStruct urlStruct = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        UrlStruct urlStruct2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (urlStruct2 == null ? 0 : urlStruct2.hashCode())) * 31;
        C1315730kEa c1315730kEa = this.LJ;
        return ((((iHashCode4 + (c1315730kEa != null ? c1315730kEa.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MinorAlbumStruct(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", coverUrl=");
        sb.append(this.LIZJ);
        sb.append(", clipCover=");
        sb.append(this.LIZLLL);
        sb.append(", status=");
        sb.append(this.LJ);
        sb.append(", source=");
        sb.append(this.LJFF);
        sb.append(", fakeAlbumType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlStruct LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final C1315730kEa LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C1315710kEY() {
        this(null, null, null, null, null, 0, 0);
    }

    public C1315710kEY(String str, String str2, UrlStruct urlStruct, UrlStruct urlStruct2, C1315730kEa c1315730kEa, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = urlStruct;
        this.LIZLLL = urlStruct2;
        this.LJ = c1315730kEa;
        this.LJFF = i;
        this.LJI = i2;
    }
}
