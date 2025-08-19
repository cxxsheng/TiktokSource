package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C705760RfX implements InterfaceC705780RfZ {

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
        if (obj instanceof C705760RfX) {
            return CheckNpe.checkEqual(((C705760RfX) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MBeautyStateInfo:%s,%s", LIZ());
    }

    @Override // X.InterfaceC705780RfZ
    public final int getBeautyStatus() {
        return this.LIZ;
    }

    public C705760RfX() {
        this(0, 0);
    }

    public C705760RfX(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
