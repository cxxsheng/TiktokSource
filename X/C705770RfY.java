package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RfY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705770RfY {

    @SerializedName("beautify_on")
    public final int LIZ;

    @SerializedName("is_mbeautify")
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C705770RfY) {
            return CheckNpe.checkEqual(((C705770RfY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MBeautyStateInfoCopy:%s,%s", LIZ());
    }

    public C705770RfY() {
        this(0, 0);
    }

    public C705770RfY(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
