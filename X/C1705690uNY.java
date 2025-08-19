package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uNY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705690uNY {

    @SerializedName("enable_ref")
    public final boolean LIZ;

    @SerializedName("input_ui_opt")
    public final boolean LIZIZ;

    @SerializedName("bullet_jsb_adjust")
    public final boolean LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1705690uNY) {
            return CheckNpe.checkEqual(((C1705690uNY) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareMergeMsgPart3Config:%s,%s,%s", LIZLLL());
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C1705690uNY() {
        this(false, false, true);
    }

    public C1705690uNY(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
