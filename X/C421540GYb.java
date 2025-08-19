package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C421540GYb {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("updateTime")
    public final long LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C421540GYb) {
            return CheckNpe.checkEqual(((C421540GYb) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TransferEnsureBundle:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public C421540GYb() {
        this("", 0L);
    }

    public C421540GYb(String id, long j) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = j;
    }
}
