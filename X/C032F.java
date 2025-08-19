package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.032F, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C032F {

    @SerializedName("arithmetics")
    public final C032E LIZ;

    public final C032E LIZ() {
        return this.LIZ;
    }

    public C032F() {
        this(null);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ArithmeticsData:%s", this.LIZ);
    }

    public C032F(C032E c032e) {
        this.LIZ = c032e;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C032F)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C032F) obj).LIZ}, new Object[]{this.LIZ});
    }
}
