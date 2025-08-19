package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0G9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415250G9w {

    @SerializedName("response_status")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C415250G9w) {
            return CheckNpe.checkEqual(((C415250G9w) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ResponseData:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C415250G9w() {
        this(0);
    }

    public C415250G9w(int i) {
        this.LIZ = i;
    }
}
