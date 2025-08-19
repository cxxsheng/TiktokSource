package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0FsH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407900FsH {

    @SerializedName("switch")
    public final boolean LIZ;

    @SerializedName("hide_growth_timeout_duration")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C407900FsH) {
            return CheckNpe.checkEqual(((C407900FsH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CommonPageBackEvent:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C407900FsH() {
        this(false, 300L);
    }

    public C407900FsH(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
