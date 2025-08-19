package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351001Ht {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("interval")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C351001Ht) {
            return CheckNpe.checkEqual(((C351001Ht) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideBindMobileAlertData:%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C351001Ht() {
        this(0, 0L);
    }

    public C351001Ht(int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
    }
}
