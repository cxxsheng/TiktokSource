package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.07qn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2031407qn {

    @SerializedName("sticker_type")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2031407qn) {
            return CheckNpe.checkEqual(((C2031407qn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerExtra:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2031407qn(int i) {
        this.LIZ = i;
    }
}
