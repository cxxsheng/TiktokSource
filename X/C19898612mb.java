package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.12mb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19898612mb {

    @SerializedName("minVideoTime")
    public final int LIZ;

    @SerializedName("maxVideoTime")
    public final int LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19898612mb) {
            return CheckNpe.checkEqual(((C19898612mb) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChapterSynchronousExperiment$Config:%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C19898612mb() {
        this(180, 300);
    }

    public C19898612mb(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
