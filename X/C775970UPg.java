package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0UPg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775970UPg {

    @SerializedName("raw_type_name")
    public final String LIZ;

    @SerializedName("owner_type_name")
    public final String LIZIZ;

    @SerializedName("argument_type_names")
    public final List<C775970UPg> LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775970UPg) {
            return CheckNpe.checkEqual(((C775970UPg) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TypeInfo:%s,%s,%s", LIZIZ());
    }

    public final List<C775970UPg> LIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C775970UPg() {
        this("", null, null);
    }

    public C775970UPg(String str, String str2, List<C775970UPg> list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = list;
    }
}
