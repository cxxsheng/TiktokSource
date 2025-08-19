package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1A3h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177381A3h {

    @SerializedName("v")
    public final String LIZ;

    @SerializedName("e")
    public final String LIZIZ;

    @SerializedName("d")
    public final String LIZJ;

    @SerializedName("t")
    public final String LIZLLL;

    @SerializedName("h")
    public final String LJ;

    @SerializedName("r")
    public final int LJFF;

    @SerializedName("c")
    public final int LJI;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2177381A3h) {
            return CheckNpe.checkEqual(((C2177381A3h) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DynamicEventStruct:%s,%s,%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final int LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LIZLLL;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C2177381A3h(String version, String event, String params, String sysTime, String hash, int i, int i2) {
        Intrinsics.checkNotNullParameter(version, "version");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(sysTime, "sysTime");
        Intrinsics.checkNotNullParameter(hash, "hash");
        this.LIZ = version;
        this.LIZIZ = event;
        this.LIZJ = params;
        this.LIZLLL = sysTime;
        this.LJ = hash;
        this.LJFF = i;
        this.LJI = i2;
    }
}
