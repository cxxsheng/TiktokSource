package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UYU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UYU {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("receive_enable")
    public final boolean LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0UYU) {
            return CheckNpe.checkEqual(((C0UYU) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReceiveDraftBeginInfo:%s,%s", LIZIZ());
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public C0UYU() {
        this("", false);
    }

    public C0UYU(String id, boolean z) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
        this.LIZIZ = z;
    }
}
