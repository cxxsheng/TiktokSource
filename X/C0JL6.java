package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0JL6, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JL6 {
    public String LIZ;
    public String LIZIZ;
    public JSONObject LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public String LJIIJ;
    public final boolean LJIIJJI;

    public C0JL6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0JL6)) {
            return false;
        }
        C0JL6 c0jl6 = (C0JL6) obj;
        return Intrinsics.areEqual(this.LIZ, c0jl6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0jl6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0jl6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0jl6.LIZLLL) && Intrinsics.areEqual(this.LJ, c0jl6.LJ) && Intrinsics.areEqual(this.LJFF, c0jl6.LJFF) && Intrinsics.areEqual(this.LJI, c0jl6.LJI) && Intrinsics.areEqual(this.LJII, c0jl6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0jl6.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0jl6.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0jl6.LJIIJ) && this.LJIIJJI == c0jl6.LJIIJJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        JSONObject jSONObject = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJ;
        return ((iHashCode10 + (str10 != null ? str10.hashCode() : 0)) * 31) + (this.LJIIJJI ? 1231 : 1237);
    }

    public final String toString() {
        return "ShareParams(title=" + this.LIZ + ", desc=" + this.LIZIZ + ", extra=" + this.LIZJ + ", channel=" + this.LIZLLL + ", query=" + this.LJ + ", templateId=" + this.LJFF + ", imageUrl=" + this.LJI + ", path=" + this.LJII + ", entryPath=" + this.LJIIIIZZ + ", linkTitle=" + this.LJIIIZ + ", callback_id=" + this.LJIIJ + ", withShareTicket=" + this.LJIIJJI + ')';
    }

    public C0JL6(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = false;
    }
}
