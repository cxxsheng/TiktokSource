package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786320UmB {
    public final JsonObject LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C786320UmB) {
            return CheckNpe.checkEqual(((C786320UmB) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IMLiveRoomRecord:%s,%s", LIZ());
    }

    public C786320UmB(JsonObject roomJson, long j) {
        Intrinsics.checkNotNullParameter(roomJson, "roomJson");
        this.LIZ = roomJson;
        this.LIZIZ = j;
    }
}
