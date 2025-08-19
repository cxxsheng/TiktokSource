package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0IQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470640IQx {

    @SerializedName("cel")
    public final String LIZ;

    @SerializedName("leaf")
    public final List<C470640IQx> LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470640IQx) {
            return CheckNpe.checkEqual(((C470640IQx) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecursiveRule:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<C470640IQx> LIZIZ() {
        return this.LIZIZ;
    }

    public C470640IQx() {
        this("", null);
    }

    public C470640IQx(String str, List<C470640IQx> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
