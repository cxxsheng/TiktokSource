package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bkV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C989560bkV implements InterfaceC989540bkT {

    @SerializedName("diamond_process_duration")
    public long LIZ;

    @SerializedName("diamond_fmp_duration")
    public long LIZIZ;

    @SerializedName("element_id")
    public String LIZJ;

    @SerializedName("reuse_element_id")
    public String LIZLLL;

    @Override // X.InterfaceC989540bkT
    public final String LIZ() {
        return "sdk_process";
    }

    public final Object[] LIZLLL() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C989560bkV) {
            return CheckNpe.checkEqual(((C989560bkV) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DiamondPerfSDKProcess:%s,%s,%s,%s", LIZLLL());
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public C989560bkV() {
        this(0L, 0L, "", "");
    }

    @Override // X.InterfaceC989540bkT
    public final void LIZIZ(long j) {
        this.LIZIZ = j;
    }

    public final void LJFF(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZJ = str;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public C989560bkV(long j, long j2, String elementId, String reuseElementId) {
        Intrinsics.checkNotNullParameter(elementId, "elementId");
        Intrinsics.checkNotNullParameter(reuseElementId, "reuseElementId");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = elementId;
        this.LIZLLL = reuseElementId;
    }
}
