package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Aq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19244910Aq {

    @SerializedName("section_type")
    public int LIZ;

    @SerializedName("section_interact_type")
    public final int LIZIZ;

    @SerializedName("card_size_formula")
    public final C19245410Av LIZJ;

    @SerializedName("section_header")
    public final C19244510Am LIZLLL;

    @SerializedName("card_list")
    public ArrayList<C19244810Ap> LJ;

    @SerializedName("section_id")
    public final String LJFF;

    @SerializedName("config_info")
    public final String LJI;

    @SerializedName("section_config")
    public final C19243410Ab LJII;
    public final boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @SerializedName("section_grid_config")
    public final C10AH LJIIJ;

    @SerializedName("enable_light")
    public final int LJIIJJI;

    @SerializedName("card_config")
    public final HashMap<String, C19244710Ao> LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19244910Aq)) {
            return false;
        }
        C19244910Aq c19244910Aq = (C19244910Aq) obj;
        return this.LIZ == c19244910Aq.LIZ && this.LIZIZ == c19244910Aq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19244910Aq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19244910Aq.LIZLLL) && Intrinsics.areEqual(this.LJ, c19244910Aq.LJ) && Intrinsics.areEqual(this.LJFF, c19244910Aq.LJFF) && Intrinsics.areEqual(this.LJI, c19244910Aq.LJI) && Intrinsics.areEqual(this.LJII, c19244910Aq.LJII) && this.LJIIIIZZ == c19244910Aq.LJIIIIZZ && this.LJIIIZ == c19244910Aq.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c19244910Aq.LJIIJ) && this.LJIIJJI == c19244910Aq.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c19244910Aq.LJIIL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        C19245410Av c19245410Av = this.LIZJ;
        int iHashCode = (i + (c19245410Av == null ? 0 : c19245410Av.hashCode())) * 31;
        C19244510Am c19244510Am = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c19244510Am == null ? 0 : c19244510Am.hashCode())) * 31;
        ArrayList<C19244810Ap> arrayList = this.LJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C19243410Ab c19243410Ab = this.LJII;
        int iHashCode6 = (((((iHashCode5 + (c19243410Ab == null ? 0 : c19243410Ab.hashCode())) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31;
        C10AH c10ah = this.LJIIJ;
        int iHashCode7 = (((iHashCode6 + (c10ah == null ? 0 : c10ah.hashCode())) * 31) + this.LJIIJJI) * 31;
        HashMap<String, C19244710Ao> map = this.LJIIL;
        return iHashCode7 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "Section(sectionType=" + this.LIZ + ", sectionInteractType=" + this.LIZIZ + ", cardSizeFormula=" + this.LIZJ + ", sectionHeader=" + this.LIZLLL + ", cardList=" + this.LJ + ", sectionId=" + this.LJFF + ", configInfo=" + this.LJI + ", sectionConfig=" + this.LJII + ", isSectionRefresh=" + this.LJIIIIZZ + ", isMobbed=" + this.LJIIIZ + ", sectionGridConfig=" + this.LJIIJ + ", enableLight=" + this.LJIIJJI + ", cardConfig=" + this.LJIIL + ')';
    }

    public final HashMap<String, C19244710Ao> LIZIZ() {
        return this.LJIIL;
    }

    public final ArrayList<C19244810Ap> LIZJ() {
        return this.LJ;
    }

    public final C19245410Av LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final C19243410Ab LJI() {
        return this.LJII;
    }

    public final C10AH LJII() {
        return this.LJIIJ;
    }

    public final C19244510Am LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LIZIZ;
    }

    public final int LJIIJJI() {
        return this.LIZ;
    }

    public C19244910Aq() {
        this(0, 0, null, null, null, null, null, null, false, false, null, 0, null);
    }

    public final void LJIIL(ArrayList<C19244810Ap> arrayList) {
        this.LJ = arrayList;
    }

    public static C19244910Aq LIZ(C19244910Aq c19244910Aq, C10AH c10ah, HashMap map) {
        int i = c19244910Aq.LIZ;
        int i2 = c19244910Aq.LIZIZ;
        C19245410Av c19245410Av = c19244910Aq.LIZJ;
        C19244510Am c19244510Am = c19244910Aq.LIZLLL;
        ArrayList<C19244810Ap> arrayList = c19244910Aq.LJ;
        String str = c19244910Aq.LJFF;
        String str2 = c19244910Aq.LJI;
        C19243410Ab c19243410Ab = c19244910Aq.LJII;
        boolean z = c19244910Aq.LJIIIIZZ;
        boolean z2 = c19244910Aq.LJIIIZ;
        int i3 = c19244910Aq.LJIIJJI;
        c19244910Aq.getClass();
        return new C19244910Aq(i, i2, c19245410Av, c19244510Am, arrayList, str, str2, c19243410Ab, z, z2, c10ah, i3, map);
    }

    public C19244910Aq(int i, int i2, C19245410Av c19245410Av, C19244510Am c19244510Am, ArrayList<C19244810Ap> arrayList, String str, String str2, C19243410Ab c19243410Ab, boolean z, boolean z2, C10AH c10ah, int i3, HashMap<String, C19244710Ao> map) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = c19245410Av;
        this.LIZLLL = c19244510Am;
        this.LJ = arrayList;
        this.LJFF = str;
        this.LJI = str2;
        this.LJII = c19243410Ab;
        this.LJIIIIZZ = z;
        this.LJIIIZ = z2;
        this.LJIIJ = c10ah;
        this.LJIIJJI = i3;
        this.LJIIL = map;
    }
}
