package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0az0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960110az0 {

    @SerializedName("last_msg_reverse")
    public final int LIZ;

    @SerializedName("last_greet_reverse")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960110az0) {
            return CheckNpe.checkEqual(((C960110az0) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ImSessionGreetConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C960110az0() {
        this(30, 180);
    }

    public C960110az0(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
