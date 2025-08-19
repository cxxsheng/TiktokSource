package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960680azv {

    @SerializedName("user_id")
    public final String LIZ;

    @SerializedName("last_timestamp")
    public long LIZIZ;

    @SerializedName("type")
    public int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960680azv) {
            return CheckNpe.checkEqual(((C960680azv) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendGiftRelation:%s,%s,%s", LIZIZ());
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final void LJ(long j) {
        this.LIZIZ = j;
    }

    public final void LJFF(int i) {
        this.LIZJ = i;
    }

    public C960680azv(String userId, long j, int i) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        this.LIZ = userId;
        this.LIZIZ = j;
        this.LIZJ = i;
    }
}
