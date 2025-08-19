package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PVF, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PVF {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("state")
    public final String LIZ;

    @SerializedName("stateTs")
    public final long LIZIZ;

    @SerializedName("statePos")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PVF) {
            return CheckNpe.checkEqual(((C0PVF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KtvRoomState:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C0PVF(String state, long j, long j2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.LIZ = state;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
