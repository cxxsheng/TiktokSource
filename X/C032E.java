package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.032E, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032E {

    @SerializedName("cakeCook")
    public final List<C965630b7u> LIZ;

    public final List<C965630b7u> LIZ() {
        return this.LIZ;
    }

    public C032E() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Arithmetics:%s", this.LIZ);
    }

    public C032E(List<C965630b7u> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C032E)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C032E) obj).LIZ}, new Object[]{this.LIZ});
    }
}
