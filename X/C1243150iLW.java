package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0iLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243150iLW {

    @SerializedName("sign_map")
    public final Map<String, String> LIZ;

    @SerializedName("data_version")
    public final long LIZIZ;

    @SerializedName("down_grade_level")
    public final long LIZJ;

    @SerializedName("limit_time")
    public final long LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Object LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243150iLW) {
            return CheckNpe.checkEqual(((C1243150iLW) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SensitiveDataInfoResponse:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final Map<String, String> LJ() {
        return this.LIZ;
    }

    public C1243150iLW() {
        this(MapsKt__MapsKt.emptyMap(), 0L, 0L, 0L, null);
    }

    public static C1243150iLW LIZ(C1243150iLW c1243150iLW, long j) {
        return new C1243150iLW(c1243150iLW.LIZ, c1243150iLW.LIZIZ, j, c1243150iLW.LIZLLL, c1243150iLW.LJ);
    }

    public C1243150iLW(Map<String, String> map, long j, long j2, long j3, Object obj) {
        this.LIZ = map;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = obj;
    }
}
