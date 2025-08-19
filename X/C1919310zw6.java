package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zw6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919310zw6 {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("is_cache")
    public final boolean LIZIZ;

    @SerializedName("post_front")
    public final boolean LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1919310zw6) {
            return CheckNpe.checkEqual(((C1919310zw6) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMNotificationTabNotDelayData:%s,%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C1919310zw6() {
        this(false, false, false);
    }

    public C1919310zw6(boolean z, boolean z2, boolean z3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
    }
}
