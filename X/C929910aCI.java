package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929910aCI {

    @SerializedName("card_load_opt_enable")
    public final boolean LIZ;

    @SerializedName("enter_room_cancel_enable")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C929910aCI) {
            return CheckNpe.checkEqual(((C929910aCI) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCardOptConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public C929910aCI() {
        this(false, false);
    }

    public C929910aCI(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
