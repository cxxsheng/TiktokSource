package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Kik, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529390Kik {

    @SerializedName("source")
    public final String LIZ;

    @SerializedName("conv_short_id")
    public final String LIZIZ;

    @SerializedName("need_basic_info")
    public final boolean LIZJ;

    @SerializedName("need_secret_key")
    public final boolean LIZLLL;

    @SerializedName("need_delete_record")
    public final boolean LJ;

    @SerializedName("delete_record_request")
    public C039E LJFF;

    @SerializedName("get_character_request")
    public C262930ACa LJI;

    @SerializedName("secret_key_request")
    public C529380Kij LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C529390Kik)) {
            return false;
        }
        C529390Kik c529390Kik = (C529390Kik) obj;
        return Intrinsics.areEqual(this.LIZ, c529390Kik.LIZ) && Intrinsics.areEqual(this.LIZIZ, c529390Kik.LIZIZ) && this.LIZJ == c529390Kik.LIZJ && this.LIZLLL == c529390Kik.LIZLLL && this.LJ == c529390Kik.LJ && Intrinsics.areEqual(this.LJFF, c529390Kik.LJFF) && Intrinsics.areEqual(this.LJI, c529390Kik.LJI) && Intrinsics.areEqual(this.LJII, c529390Kik.LJII);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        C039E c039e = this.LJFF;
        int iHashCode3 = (iHashCode2 + (c039e == null ? 0 : c039e.hashCode())) * 31;
        C262930ACa c262930ACa = this.LJI;
        int iHashCode4 = (iHashCode3 + (c262930ACa == null ? 0 : c262930ACa.hashCode())) * 31;
        C529380Kij c529380Kij = this.LJII;
        return iHashCode4 + (c529380Kij != null ? c529380Kij.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AggrInfoRequest(source=");
        sb.append(this.LIZ);
        sb.append(", convShortId=");
        sb.append(this.LIZIZ);
        sb.append(", needBasicInfo=");
        sb.append(this.LIZJ);
        sb.append(", needSecretKey=");
        sb.append(this.LIZLLL);
        sb.append(", needDeleteRecord=");
        sb.append(this.LJ);
        sb.append(", deleteRecordRequest=");
        sb.append(this.LJFF);
        sb.append(", getCharacterRequest=");
        sb.append(this.LJI);
        sb.append(", secretKeyRequest=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final C529380Kij LJ() {
        return this.LJII;
    }

    public final boolean LJIIIIZZ() {
        if (!this.LIZJ && !this.LIZLLL && !this.LJ) {
            return false;
        }
        return true;
    }

    public final void LJFF(C039E c039e) {
        this.LJFF = c039e;
    }

    public final void LJI(C262930ACa c262930ACa) {
        this.LJI = c262930ACa;
    }

    public final void LJII(C529380Kij c529380Kij) {
        this.LJII = c529380Kij;
    }

    public C529390Kik(String source, String str, boolean z, boolean z2, boolean z3, C039E c039e, C262930ACa c262930ACa, C529380Kij c529380Kij) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = z3;
        this.LJFF = c039e;
        this.LJI = c262930ACa;
        this.LJII = c529380Kij;
    }
}
