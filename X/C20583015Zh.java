package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.15Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20583015Zh {

    @SerializedName("time_stamp_s")
    public final long LIZ;

    @SerializedName("enabled")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Long.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20583015Zh) {
            return CheckNpe.checkEqual(((C20583015Zh) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FakeValidChecker$ServerControlInfo:%s,%s", LIZJ());
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZ;
    }

    public C20583015Zh(long j, boolean z) {
        this.LIZ = j;
        this.LIZIZ = z;
    }

    public static C20583015Zh LIZ(C20583015Zh c20583015Zh, long j) {
        return new C20583015Zh(j, c20583015Zh.LIZIZ);
    }
}
