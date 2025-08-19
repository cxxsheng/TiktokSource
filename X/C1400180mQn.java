package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mQn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400180mQn {

    @SerializedName("weak_hint")
    public final int LIZ;

    @SerializedName("strong_hint")
    public final int LIZIZ;

    @SerializedName("video_time")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1400180mQn) {
            return CheckNpe.checkEqual(((C1400180mQn) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompilationPlayFinishStrategy:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C1400180mQn() {
        this(5, 5, 10);
    }

    public C1400180mQn(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
