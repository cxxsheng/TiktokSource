package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02ul, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C782002ul {

    @SerializedName("photo_search_middle_search_entrance")
    public final int LIZ;

    @SerializedName("photo_search_result_search_entrance")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C782002ul) {
            return CheckNpe.checkEqual(((C782002ul) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PhotoSearchIndependentEntrance:%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C782002ul() {
        this(1, 1);
    }

    public C782002ul(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
