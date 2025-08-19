package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0vRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746650vRc {

    @SerializedName("pet_elf_id")
    public int LIZ;

    @SerializedName("msg_id")
    public String LIZIZ;

    @SerializedName("target_exps")
    public List<Integer> LIZJ;

    @SerializedName("conv_short_id")
    public String LIZLLL;

    @SerializedName("operation")
    public int LJ;

    @SerializedName("name")
    public String LJFF;

    @SerializedName("head_url")
    public String LJI;

    public final void LJ() {
        this.LJ = 2;
    }

    public C1746650vRc() {
        this(0, null, null, null, 0, null, null);
    }

    public final void LIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LIZIZ(String str) {
        this.LJI = str;
    }

    public final void LIZJ(String str) {
        this.LIZIZ = str;
    }

    public final void LIZLLL(String str) {
        this.LJFF = str;
    }

    public final void LJFF(int i) {
        this.LIZ = i;
    }

    public final void LJI(List<Integer> list) {
        this.LIZJ = list;
    }

    public C1746650vRc(int i, String str, List<Integer> list, String str2, int i2, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = str2;
        this.LJ = i2;
        this.LJFF = str3;
        this.LJI = str4;
    }
}
