package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.13wP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20214213wP {

    @SerializedName("api")
    public final int LIZ;

    @SerializedName("download")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20214213wP) {
            return CheckNpe.checkEqual(((C20214213wP) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NetworkThreadPoolExperiment$ThreadPoolConfig:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C20214213wP() {
        this(0, 0);
    }

    public C20214213wP(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
