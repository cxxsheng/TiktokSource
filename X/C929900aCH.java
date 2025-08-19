package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0aCH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C929900aCH {

    @SerializedName("card_load_opt_enable")
    public final boolean LIZ;

    @SerializedName("enter_room_cancel_enable")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C929900aCH) {
            return CheckNpe.checkEqual(((C929900aCH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GameCardOptConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public C929900aCH() {
        this(false, false);
    }

    public C929900aCH(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
