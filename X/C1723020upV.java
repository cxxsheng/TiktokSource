package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0upV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723020upV {

    @SerializedName("enterprise_uid")
    public final long LIZ;

    @SerializedName("customer_uid")
    public final long LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1723020upV) {
            return CheckNpe.checkEqual(((C1723020upV) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EnterChatResponse$EnterpriseSendRoleInfo:%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final long LIZIZ() {
        return this.LIZ;
    }

    public C1723020upV() {
        this(0L, 0L);
    }

    public C1723020upV(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
