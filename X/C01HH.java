package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01HH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HH {

    @SerializedName("gesture_guide_card_position")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01HH) {
            return CheckNpe.checkEqual(((C01HH) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecondConfigContent:%s", LIZ());
    }

    public C01HH() {
        this(3);
    }

    public C01HH(int i) {
        this.LIZ = i;
    }
}
