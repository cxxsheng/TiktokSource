package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0g24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154210g24 {

    @SerializedName("switch")
    public final boolean LIZ;

    @SerializedName("hide_money_growth_timeout_duration")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1154210g24) {
            return CheckNpe.checkEqual(((C1154210g24) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskPageBackEvent:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public C1154210g24() {
        this(false, 300L);
    }

    public C1154210g24(boolean z, long j) {
        this.LIZ = z;
        this.LIZIZ = j;
    }
}
