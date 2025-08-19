package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17Fs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21041717Fs {

    @SerializedName("layout_type")
    public int LIZIZ;

    @SerializedName("owner_index")
    public int LIZJ;

    @SerializedName("mix_owner_index")
    public int LIZLLL;

    @SerializedName("scale_type")
    public int LJ;

    @SerializedName("align_mode")
    public int LJFF;

    @SerializedName("is_horizontal")
    public int LJI;

    @SerializedName("focus_id")
    public String LIZ = "0";

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public C17FU LJII = new C17FU();

    public final C17FU LIZ() {
        return this.LJII;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LJI;
    }

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        return (((((((iHashCode * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LJ) * 31) + this.LJFF;
    }

    public final void LJFF(int i) {
        this.LJFF = i;
    }

    public final void LJII(String str) {
        this.LIZ = str;
    }

    public final void LJIIIIZZ(int i) {
        this.LJI = i;
    }

    public final void LJIIIZ(int i) {
        this.LIZIZ = i;
    }

    public final void LJIIJ(int i) {
        this.LIZLLL = i;
    }

    public final void LJIIJJI(int i) {
        this.LIZJ = i;
    }

    public final void LJIIL(int i) {
        this.LJ = i;
    }

    public final void LJI(C17FU c17fu) {
        Intrinsics.checkNotNullParameter(c17fu, "<set-?>");
        this.LJII = c17fu;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !Reflection.getOrCreateKotlinClass(obj.getClass()).isInstance(this)) {
            return false;
        }
        C21041717Fs c21041717Fs = (C21041717Fs) obj;
        if (Intrinsics.areEqual(this.LIZ, c21041717Fs.LIZ) && this.LIZIZ == c21041717Fs.LIZIZ && this.LIZJ == c21041717Fs.LIZJ && this.LJ == c21041717Fs.LJ && this.LJFF == c21041717Fs.LJFF) {
            return true;
        }
        return false;
    }
}
