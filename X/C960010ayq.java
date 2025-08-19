package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ayq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960010ayq {

    @SerializedName("propDefId")
    public final long LIZ;

    @SerializedName("giftCount")
    public final int LIZIZ;

    @SerializedName("giftSource")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C960010ayq) {
            return CheckNpe.checkEqual(((C960010ayq) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PropFromRedPacketLynx:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C960010ayq(long j, int i, String giftSource) {
        Intrinsics.checkNotNullParameter(giftSource, "giftSource");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = giftSource;
    }
}
