package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037M, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037M {

    @SerializedName("fake_inviting")
    public final Boolean LIZ;

    @SerializedName("fake_establish")
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037M)) {
            return false;
        }
        C037M c037m = (C037M) obj;
        return Intrinsics.areEqual(this.LIZ, c037m.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037m.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        return iHashCode + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IncentiveFakeWriteControl(fakeInviting=");
        sb.append(this.LIZ);
        sb.append(", fakeEstablish=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public C037M() {
        this(Boolean.TRUE, Boolean.FALSE);
    }

    public C037M(Boolean bool, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
    }
}
