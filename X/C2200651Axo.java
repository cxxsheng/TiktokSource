package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Axo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2200651Axo {

    @SerializedName("item_id")
    public long LIZ;

    @SerializedName("author_user_id")
    public long LIZIZ;

    @SerializedName("author_name")
    public String LIZJ;

    @SerializedName("author_avatar")
    public UrlStruct LIZLLL;

    @SerializedName("text")
    public String LJ;

    @SerializedName("skii_item_ids")
    public Set<String> LJFF;

    @SerializedName("item_id_list")
    public List<String> LJI;

    @SerializedName("avatar_type")
    public int LJII;

    @SerializedName("user_id")
    public String LJIIIIZZ;

    @SerializedName("user_name")
    public String LJIIIZ;

    @SerializedName("user_avatar")
    public UrlStruct LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2200651Axo)) {
            return false;
        }
        C2200651Axo c2200651Axo = (C2200651Axo) obj;
        return this.LIZ == c2200651Axo.LIZ && this.LIZIZ == c2200651Axo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2200651Axo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2200651Axo.LIZLLL) && Intrinsics.areEqual(this.LJ, c2200651Axo.LJ) && Intrinsics.areEqual(this.LJFF, c2200651Axo.LJFF) && Intrinsics.areEqual(this.LJI, c2200651Axo.LJI) && this.LJII == c2200651Axo.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c2200651Axo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2200651Axo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2200651Axo.LJIIJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int i2 = (i + ((int) ((j2 >>> 32) ^ j2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        UrlStruct urlStruct = this.LIZLLL;
        int iHashCode2 = (iHashCode + (urlStruct == null ? 0 : urlStruct.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Set<String> set = this.LJFF;
        int iHashCode4 = (iHashCode3 + (set == null ? 0 : set.hashCode())) * 31;
        List<String> list = this.LJI;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.LJII) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        UrlStruct urlStruct2 = this.LJIIJ;
        return iHashCode7 + (urlStruct2 != null ? urlStruct2.hashCode() : 0);
    }

    public final String toString() {
        return "FollowTabNewItemInfoStruct(itemId=" + this.LIZ + ", authorUserId=" + this.LIZIZ + ", authorName=" + this.LIZJ + ", authorAvatar=" + this.LIZLLL + ", text=" + this.LJ + ", cfSk2Ids=" + this.LJFF + ", itemIdList=" + this.LJI + ", avatarType=" + this.LJII + ", userId=" + this.LJIIIIZZ + ", name=" + this.LJIIIZ + ", avatar=" + this.LJIIJ + ')';
    }

    public final UrlStruct LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final Set<String> LJ() {
        return this.LJFF;
    }

    public final long LJFF() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LJI;
    }

    public C2200651Axo() {
        this(0L, 0L, null, null, null, null, null, 0, null, null, null);
    }

    public C2200651Axo(long j, long j2, String str, UrlStruct urlStruct, String str2, Set<String> set, List<String> list, int i, String str3, String str4, UrlStruct urlStruct2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = str;
        this.LIZLLL = urlStruct;
        this.LJ = str2;
        this.LJFF = set;
        this.LJI = list;
        this.LJII = i;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = urlStruct2;
    }
}
