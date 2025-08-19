package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0IQu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470610IQu {

    @SerializedName("pay_show_channel")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C470610IQu) {
            return CheckNpe.checkEqual(((C470610IQu) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoPasswordSignData:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C470610IQu(int i) {
        this.LIZ = i;
    }
}
