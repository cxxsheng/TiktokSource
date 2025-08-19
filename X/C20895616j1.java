package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16j1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20895616j1 {

    @SerializedName("invite_type")
    public final long LIZ;

    @SerializedName("match_type")
    public final long LIZIZ;

    @SerializedName("invitee_list")
    public final String LIZJ;

    @SerializedName("request_id")
    public final String LIZLLL;

    @SerializedName("flex_activity_id")
    public final String LJ;

    @SerializedName("log_map")
    public final Map<String, String> LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20895616j1) {
            return CheckNpe.checkEqual(((C20895616j1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LinkerLogInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C20895616j1(long j, long j2, String inviteeList, String requestId, String flexActivityId, Map<String, String> logMap) {
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        Intrinsics.checkNotNullParameter(requestId, "requestId");
        Intrinsics.checkNotNullParameter(flexActivityId, "flexActivityId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = inviteeList;
        this.LIZLLL = requestId;
        this.LJ = flexActivityId;
        this.LJFF = logMap;
    }
}
