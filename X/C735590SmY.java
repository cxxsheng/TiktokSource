package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C735590SmY {

    @SerializedName("version")
    public final String LIZ;

    @SerializedName("oneLineTruncated")
    public final boolean LIZIZ;

    @SerializedName("text")
    public final String LIZJ;

    @SerializedName("fontSize")
    public final int LIZLLL;

    @SerializedName("typeSettingKind")
    public final int LJ;

    @SerializedName("alignType")
    public final int LJFF;

    @SerializedName("lineMaxWidth")
    public final float LJI;

    @SerializedName("boldWidth")
    public final Float LJII;

    @SerializedName("textColor")
    public final List<Float> LJIIIIZZ;

    @SerializedName("effectPath")
    public final String LJIIIZ;

    @SerializedName("shapePath")
    public final String LJIIJ;

    @SerializedName("fontPath")
    public final String LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C735590SmY)) {
            return false;
        }
        C735590SmY c735590SmY = (C735590SmY) obj;
        return Intrinsics.areEqual(this.LIZ, c735590SmY.LIZ) && this.LIZIZ == c735590SmY.LIZIZ && Intrinsics.areEqual(this.LIZJ, c735590SmY.LIZJ) && this.LIZLLL == c735590SmY.LIZLLL && this.LJ == c735590SmY.LJ && this.LJFF == c735590SmY.LJFF && Float.compare(this.LJI, c735590SmY.LJI) == 0 && Intrinsics.areEqual((Object) this.LJII, (Object) c735590SmY.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c735590SmY.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c735590SmY.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c735590SmY.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c735590SmY.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31) + Float.floatToIntBits(this.LJI)) * 31;
        Float f = this.LJII;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        List<Float> list = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJJI;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        return "PoiStyleEffectParam(version=" + this.LIZ + ", oneLineTruncated=" + this.LIZIZ + ", text=" + this.LIZJ + ", fontSize=" + this.LIZLLL + ", typeSettingKind=" + this.LJ + ", alignType=" + this.LJFF + ", lineMaxWidth=" + this.LJI + ", boldWidth=" + this.LJII + ", textColor=" + this.LJIIIIZZ + ", effectPath=" + this.LJIIIZ + ", shapePath=" + this.LJIIJ + ", fontPath=" + this.LJIIJJI + ')';
    }

    public final float LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final List<Float> LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C735590SmY() {
        this(ProfileManager.VERSION, true, "", 12, 0, 0, 0.7f, null, CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(1.0f)), null, null, null);
    }

    public static C735590SmY LIZ(C735590SmY c735590SmY, String str, String str2, Float f, List list, String str3, String str4, String str5, int i) {
        boolean z;
        int i2;
        int i3;
        int i4;
        float f2;
        String str6 = str4;
        String str7 = str3;
        List list2 = list;
        Float f3 = f;
        String str8 = str2;
        String str9 = str5;
        String str10 = str;
        if ((i & 1) != 0) {
            str10 = c735590SmY.LIZ;
        }
        if ((i & 2) != 0) {
            z = c735590SmY.LIZIZ;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            str8 = c735590SmY.LIZJ;
        }
        if ((i & 8) != 0) {
            i2 = c735590SmY.LIZLLL;
        } else {
            i2 = 0;
        }
        if ((i & 16) != 0) {
            i3 = c735590SmY.LJ;
        } else {
            i3 = 0;
        }
        if ((i & 32) != 0) {
            i4 = c735590SmY.LJFF;
        } else {
            i4 = 0;
        }
        if ((i & 64) != 0) {
            f2 = c735590SmY.LJI;
        } else {
            f2 = 0.0f;
        }
        if ((i & 128) != 0) {
            f3 = c735590SmY.LJII;
        }
        if ((i & 256) != 0) {
            list2 = c735590SmY.LJIIIIZZ;
        }
        if ((i & 512) != 0) {
            str7 = c735590SmY.LJIIIZ;
        }
        if ((i & 1024) != 0) {
            str6 = c735590SmY.LJIIJ;
        }
        if ((i & 2048) != 0) {
            str9 = c735590SmY.LJIIJJI;
        }
        c735590SmY.getClass();
        return new C735590SmY(str10, z, str8, i2, i3, i4, f2, f3, list2, str7, str6, str9);
    }

    public C735590SmY(String str, boolean z, String str2, int i, int i2, int i3, float f, Float f2, List<Float> list, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = str2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = list;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = str5;
    }
}
