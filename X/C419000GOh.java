package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GOh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C419000GOh {

    @SerializedName("max_count")
    public final int LIZ;

    @SerializedName("min_count")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C419000GOh) {
            return CheckNpe.checkEqual(((C419000GOh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationLoraUploadConfig$Config:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C419000GOh() {
        this(15, 5);
    }

    public C419000GOh(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
