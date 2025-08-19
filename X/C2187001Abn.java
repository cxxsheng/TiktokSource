package X;

import android.graphics.drawable.BitmapDrawable;
import com.bytedance.ies.logic.model.api.data.ProfileNaviFeatureDataModel;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Abn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2187001Abn {
    public String LIZ;

    @SerializedName("gender")
    public final int LIZIZ;

    @SerializedName("virtual_avatar")
    public final String LIZJ;
    public final String LIZLLL;

    @SerializedName("background_color")
    public final String LJ;

    @SerializedName("icon")
    public final String LJFF;

    @SerializedName("is_original")
    public final Boolean LJI;
    public final String LJII;
    public BitmapDrawable LJIIIIZZ;
    public int LJIIIZ;

    @Expose
    public final List<ProfileNaviFeatureDataModel> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2187001Abn)) {
            return false;
        }
        C2187001Abn c2187001Abn = (C2187001Abn) obj;
        return Intrinsics.areEqual(this.LIZ, c2187001Abn.LIZ) && this.LIZIZ == c2187001Abn.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2187001Abn.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2187001Abn.LIZLLL) && Intrinsics.areEqual(this.LJ, c2187001Abn.LJ) && Intrinsics.areEqual(this.LJFF, c2187001Abn.LJFF) && Intrinsics.areEqual(this.LJI, c2187001Abn.LJI) && Intrinsics.areEqual(this.LJII, c2187001Abn.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2187001Abn.LJIIIIZZ) && this.LJIIIZ == c2187001Abn.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c2187001Abn.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        BitmapDrawable bitmapDrawable = this.LJIIIIZZ;
        int iHashCode8 = (((iHashCode7 + (bitmapDrawable == null ? 0 : bitmapDrawable.hashCode())) * 31) + this.LJIIIZ) * 31;
        List<ProfileNaviFeatureDataModel> list = this.LJIIJ;
        return iHashCode8 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        return "ProfileNaviStarterAvatarModel(id=" + this.LIZ + ", gender=" + this.LIZIZ + ", virtualAvatarRelativePath=" + this.LIZJ + ", virtualAvatarPath=" + this.LIZLLL + ", bgColor=" + this.LJ + ", iconRelativePath=" + this.LJFF + ", isOriginal=" + this.LJI + ", iconPath=" + this.LJII + ", bgBitmap=" + this.LJIIIIZZ + ", headerColor=" + this.LJIIIZ + ", features=" + this.LJIIJ + ')';
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final Boolean LJFF() {
        return this.LJI;
    }

    public static C2187001Abn LIZ(C2187001Abn c2187001Abn, String str, String str2) {
        String id = c2187001Abn.LIZ;
        int i = c2187001Abn.LIZIZ;
        String str3 = c2187001Abn.LIZJ;
        String str4 = c2187001Abn.LJ;
        String str5 = c2187001Abn.LJFF;
        Boolean bool = c2187001Abn.LJI;
        BitmapDrawable bitmapDrawable = c2187001Abn.LJIIIIZZ;
        int i2 = c2187001Abn.LJIIIZ;
        List<ProfileNaviFeatureDataModel> list = c2187001Abn.LJIIJ;
        Intrinsics.checkNotNullParameter(id, "id");
        return new C2187001Abn(id, i, str3, str, str4, str5, bool, str2, bitmapDrawable, i2, list);
    }

    public C2187001Abn(String id, int i, String str, String str2, String str3, String str4, Boolean bool, String str5, BitmapDrawable bitmapDrawable, int i2, List<ProfileNaviFeatureDataModel> list) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = bool;
        this.LJII = str5;
        this.LJIIIIZZ = bitmapDrawable;
        this.LJIIIZ = i2;
        this.LJIIJ = list;
    }
}
