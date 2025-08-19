package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0gTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171280gTb {

    @SerializedName("label_name")
    public String LIZ;

    @SerializedName("tab_name")
    public String LIZIZ;

    @SerializedName("mob_name")
    public String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1171280gTb) {
            return CheckNpe.checkEqual(((C1171280gTb) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoSearchTab:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C1171280gTb() {
        this("", "", "");
    }

    public C1171280gTb(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
