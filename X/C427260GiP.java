package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GiP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C427260GiP {

    @SerializedName("event_name")
    public final String LIZ;

    @SerializedName("old_db_version")
    public final int LIZIZ;

    @SerializedName("new_db_version")
    public final int LIZJ;

    @SerializedName("update_version_code")
    public final int LIZLLL;

    @SerializedName("timestamp")
    public final long LJ;

    @SerializedName("utc_time")
    public final String LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Long.valueOf(this.LJ), this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C427260GiP) {
            return CheckNpe.checkEqual(((C427260GiP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DBEvent:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C427260GiP() {
        this("", -1, -1, -1, 0L, "");
    }

    public C427260GiP(String eventName, int i, int i2, int i3, long j, String utcTime) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(utcTime, "utcTime");
        this.LIZ = eventName;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = j;
        this.LJFF = utcTime;
    }
}
