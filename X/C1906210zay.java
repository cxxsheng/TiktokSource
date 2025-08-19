package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906210zay {

    @SerializedName("nodeTag")
    public final String LIZ;

    @SerializedName("stringifyCost")
    public final long LIZIZ;

    @SerializedName("decodeCost")
    public final long LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1906210zay) {
            return CheckNpe.checkEqual(((C1906210zay) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LynxDataDecodeCostModel:%s,%s,%s", LIZJ());
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final long LIZLLL() {
        return this.LIZIZ;
    }

    public C1906210zay(String nodeTag, long j, long j2) {
        Intrinsics.checkNotNullParameter(nodeTag, "nodeTag");
        this.LIZ = nodeTag;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
