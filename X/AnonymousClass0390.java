package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.0390, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0390 {

    @SerializedName("entry")
    public final List<C8377038y> LIZ;

    @SerializedName("enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AnonymousClass0390) {
            return CheckNpe.checkEqual(((AnonymousClass0390) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProtocolConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final List<C8377038y> LIZIZ() {
        return this.LIZ;
    }

    public AnonymousClass0390(List<C8377038y> list, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
    }
}
