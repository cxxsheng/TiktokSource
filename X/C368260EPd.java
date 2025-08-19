package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0EPd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C368260EPd {

    @SerializedName("tips_click_retain")
    public final boolean LIZ;

    @SerializedName("tips_post_refresh")
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C368260EPd) {
            return CheckNpe.checkEqual(((C368260EPd) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ClientControl:%s,%s", LIZ());
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C368260EPd() {
        this(false, false);
    }

    public C368260EPd(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
