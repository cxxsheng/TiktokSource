package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UPe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C775950UPe {

    @SerializedName("click_dismiss_count")
    public final int LIZ;

    @SerializedName("show_dismiss_count")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C775950UPe) {
            return CheckNpe.checkEqual(((C775950UPe) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatAvatarExitConfig:%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C775950UPe() {
        this(0, 0);
    }

    public C775950UPe(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
