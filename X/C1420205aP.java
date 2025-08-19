package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1420205aP {

    @SerializedName("id")
    public final long LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    @SerializedName("icon")
    public final String LIZJ;

    @SerializedName("count")
    public final int LIZLLL;

    @SerializedName("review_status")
    public final int LJ;

    @SerializedName("relate_type")
    public final int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1420205aP) {
            return CheckNpe.checkEqual(((C1420205aP) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GamePropsItem:%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1420205aP(long j, String name, String icon, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(icon, "icon");
        this.LIZ = j;
        this.LIZIZ = name;
        this.LIZJ = icon;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
    }
}
