package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fnk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C405090Fnk {

    @SerializedName("quit_style")
    public boolean LIZ;

    @SerializedName("open_detail_delay_ms")
    public long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C405090Fnk) {
            return CheckNpe.checkEqual(((C405090Fnk) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorCgCofig:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C405090Fnk() {
        this(true, 500L);
    }

    public C405090Fnk(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
