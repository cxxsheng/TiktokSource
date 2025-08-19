package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0x4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809020x4D {

    @SerializedName("item")
    public final C1808910x42 LIZ;

    @SerializedName("rank")
    public final int LIZIZ;

    @SerializedName("private_setting")
    public final int LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1809020x4D) {
            return CheckNpe.checkEqual(((C1809020x4D) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SelfRankResItem:%s,%s,%s", LIZIZ());
    }

    public final C1808910x42 LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C1809020x4D(C1808910x42 item, int i, int i2) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.LIZ = item;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
