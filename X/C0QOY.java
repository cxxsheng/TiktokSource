package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QOY, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QOY {

    @SerializedName("hint_int")
    public final int LIZ;

    @SerializedName("hint_str")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0QOY) {
            return CheckNpe.checkEqual(((C0QOY) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlotHitStringConfig:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C0QOY() {
        this(0, "");
    }

    public C0QOY(int i, String hintString) {
        Intrinsics.checkNotNullParameter(hintString, "hintString");
        this.LIZ = i;
        this.LIZIZ = hintString;
    }
}
