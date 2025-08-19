package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968570bCe {

    @SerializedName("component_id")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    @SerializedName("show_time")
    public final long LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C968570bCe) {
            return CheckNpe.checkEqual(((C968570bCe) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MsgReachRequestBody$ComponentStatus:%s,%s,%s", LIZ());
    }

    public C968570bCe(String componentId, String type, long j) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = componentId;
        this.LIZIZ = type;
        this.LIZJ = j;
    }
}
