package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;

/* renamed from: X.0Vob, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C813300Vob {

    @SerializedName("is_delete_old_key")
    public boolean LIZ;

    @SerializedName("challenge")
    public String LIZIZ;

    @SerializedName("is_generate_key")
    public boolean LIZJ;

    @SerializedName("cert_chain_size")
    public int LIZLLL;

    @SerializedName("attestation_adapter")
    public String LJ;

    @SerializedName("old_adapter")
    public String LJFF;

    @SerializedName("has_key")
    public boolean LJI;

    @SerializedName("is_tee_changed")
    public boolean LJII;

    @SerializedName("is_ree_changed")
    public boolean LJIIIIZZ;

    @SerializedName("has_result")
    public boolean LJIIIZ;

    @SerializedName("is_need_upgrade")
    public boolean LJIIJ;

    @SerializedName("extra_app_data")
    public String LJIIJJI;
    public transient Throwable LJIIL;
    public transient Set<String> LJIILIIL;
    public transient String LJIILJJIL;
    public transient String LJIILL;
    public transient String LJIILLIIL;
    public transient String LJIIZILJ;
    public transient String LJIJ;
    public transient Throwable LJIJI;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ, this.LJFF, Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Boolean.valueOf(this.LJIIIIZZ), Boolean.valueOf(this.LJIIIZ), Boolean.valueOf(this.LJIIJ), this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI};
    }

    public final void LJFF() {
        this.LIZ = true;
    }

    public final void LJII() {
        this.LIZJ = true;
    }

    public final void LJIIIIZZ() {
        this.LJI = true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C813300Vob) {
            return CheckNpe.checkEqual(((C813300Vob) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AttestationSnapshot:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LJ;
    }

    public C813300Vob() {
        this(false, null, false, 0, null, null, false, false, false, false, false, "", null, SetsKt__SetsKt.emptySet(), null, null, null, null, null, null);
    }

    public final void LIZJ(String str) {
        this.LJ = str;
    }

    public final void LIZLLL(int i) {
        this.LIZLLL = i;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public final void LJI(String str) {
        this.LJIIJJI = str;
    }

    public final void LJIIIZ(boolean z) {
        this.LJIIIZ = z;
    }

    public final void LJIIJ(boolean z) {
        this.LJIIJ = z;
    }

    public final void LJIIJJI(String str) {
        this.LJFF = str;
    }

    public final void LJIIL(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void LJIILIIL(boolean z) {
        this.LJII = z;
    }

    public C813300Vob(boolean z, String str, boolean z2, int i, String str2, String str3, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, String str4, Throwable th, Set<String> set, String str5, String str6, String str7, String str8, String str9, Throwable th2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = z6;
        this.LJIIJ = z7;
        this.LJIIJJI = str4;
        this.LJIIL = th;
        this.LJIILIIL = set;
        this.LJIILJJIL = str5;
        this.LJIILL = str6;
        this.LJIILLIIL = str7;
        this.LJIIZILJ = str8;
        this.LJIJ = str9;
        this.LJIJI = th2;
    }
}
