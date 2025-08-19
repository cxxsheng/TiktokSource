package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0awd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958640awd {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("expire_time")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958640awd) {
            return CheckNpe.checkEqual(((C958640awd) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditMsgShowRedDotConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C958640awd() {
        this(false, 5);
    }

    public C958640awd(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
